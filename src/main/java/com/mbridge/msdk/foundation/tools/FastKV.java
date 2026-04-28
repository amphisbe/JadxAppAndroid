package com.mbridge.msdk.foundation.tools;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    private static final byte[] EMPTY_ARRAY = new byte[0];
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private static final int[] TYPE_SIZE;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private int dataEnd;
    private final Map<String, b> encoderMap;
    private a0 fastBuffer;
    private int invalidBytes;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;
    private final Map<String, i> data = new HashMap();
    private final Executor executor = new d0();
    private final ArrayList<d> invalids = new ArrayList<>();
    private final c logger = b0.f25856b;
    private boolean autoCommit = true;

    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private b[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            this.path = str.endsWith("/") ? str : str.concat("/");
            this.name = str2;
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV = map.get(str);
            if (fastKV == null) {
                synchronized (Builder.class) {
                    try {
                        fastKV = map.get(str);
                        if (fastKV == null) {
                            fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                            map.put(str, fastKV);
                        }
                    } finally {
                    }
                }
            }
            return fastKV;
        }

        public Builder encoder(b[] bVarArr) {
            this.encoders = bVarArr;
            return this;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FastKV.this.writeToCFile();
        }
    }

    public interface b<T> {
        T a(byte[] bArr, int i7, int i9);

        String a();

        byte[] a(T t10);
    }

    public interface c {
        void a(String str, Exception exc);

        void a(String str, String str2);

        void b(String str, Exception exc);
    }

    public static class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25811b;

        public d(int i7, int i9) {
            this.f25811b = i7;
            this.f25810a = i9;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f25811b - dVar.f25811b;
        }
    }

    static {
        int iA = c1.a();
        PAGE_SIZE = iA;
        int iMax = Math.max(iA << 1, 16384);
        DOUBLE_LIMIT = iMax;
        TRUNCATE_THRESHOLD = iMax << 1;
        TYPE_SIZE = new int[]{0, 1, 4, 4, 8, 8};
    }

    public FastKV(String str, String str2, b[] bVarArr, int i7) {
        this.path = str;
        this.name = str2;
        this.writingMode = i7;
        HashMap map = new HashMap();
        y0 y0Var = y0.f26002a;
        map.put(y0Var.a(), y0Var);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                String strA = bVar.a();
                if (map.containsKey(strA)) {
                    error(Z1.a.l("duplicate encoder tag:", strA));
                } else {
                    map.put(strA, bVar);
                }
            }
        }
        this.encoderMap = map;
        loadData();
    }

    private void addObject(String str, Object obj, byte[] bArr, byte b8) {
        Object obj2;
        int length;
        int iSaveArray = saveArray(str, bArr, b8);
        if (iSaveArray != 0) {
            String str2 = this.tempExternalName;
            boolean z3 = str2 != null;
            if (z3) {
                this.tempExternalName = null;
                length = 32;
                obj2 = str2;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            this.data.put(str, b8 == 6 ? new p(this.updateStart, iSaveArray, (String) obj2, length, z3) : b8 == 7 ? new h(this.updateStart, iSaveArray, obj2, length, z3) : new o(this.updateStart, iSaveArray, obj2, length, z3));
            updateChange();
        }
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, q qVar, byte b8) {
        if (qVar == null) {
            addObject(str, obj, bArr, b8);
        } else if (qVar.f25954b || qVar.f25957e != bArr.length) {
            updateObject(str, obj, bArr, qVar);
        } else {
            updateBytes(qVar.f25905a, bArr);
            qVar.f25956d = obj;
        }
        checkIfCommit();
    }

    private int bytesThreshold() {
        int i7 = this.dataEnd;
        if (i7 <= 16384) {
            return 4096;
        }
        return i7 <= 65536 ? 8192 : 16384;
    }

    private void checkGC() {
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            if (this.invalids.size() < (this.dataEnd < 16384 ? 80 : 160)) {
                return;
            }
        }
        gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode == 0 || !this.autoCommit) {
            return;
        }
        commitToCFile();
    }

    private void checkKey(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void checkKeySize(int i7) {
        if (i7 > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private void checkValueSize(int i7, boolean z3) {
        if (z3) {
            if (i7 != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i7 < 0 || i7 >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0L;
        clearInvalid();
        this.data.clear();
        a0 a0Var = this.fastBuffer;
        if (a0Var == null || a0Var.f25840a.length != PAGE_SIZE) {
            this.fastBuffer = new a0(PAGE_SIZE);
        } else {
            a0Var.b(0, 0);
            this.fastBuffer.a(4, 0L);
        }
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int i7 = this.writingMode;
        if (i7 == 1) {
            this.executor.execute(new a());
        } else if (i7 == 2) {
            return writeToCFile();
        }
        return true;
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i7) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bBuffer ? this.bChannel : this.aChannel).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e2) {
                error(e2);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i7);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void countInvalid(int i7, int i9) {
        this.invalidBytes = (i9 - i7) + this.invalidBytes;
        this.invalids.add(new d(i7, i9));
    }

    private void deleteCFiles() {
        try {
            c1.a(new File(this.path, this.name + C_SUFFIX));
            c1.a(new File(this.path, this.name + ".tmp"));
        } catch (Exception e2) {
            error(e2);
        }
    }

    private void ensureSize(int i7) {
        int length = this.fastBuffer.f25840a.length;
        int i9 = this.dataEnd + i7;
        if (i9 >= length) {
            int i10 = this.invalidBytes;
            if (i10 > i7 && i10 > bytesThreshold()) {
                gc(i7);
                return;
            }
            int newCapacity = getNewCapacity(length, i9);
            byte[] bArr = new byte[newCapacity];
            System.arraycopy(this.fastBuffer.f25840a, 0, bArr, 0, this.dataEnd);
            this.fastBuffer.f25840a = bArr;
            if (this.writingMode == 0) {
                try {
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = newCapacity;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                } catch (IOException e2) {
                    error(new Exception(MAP_FAILED, e2));
                    this.fastBuffer.b(0, this.dataEnd - 12);
                    this.fastBuffer.a(4, this.checksum);
                    toBlockingMode();
                }
            }
        }
    }

    private void error(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, exc);
        }
    }

    private void fastPutString(String str, String str2, p pVar) {
        int iB = a0.b(str2);
        if (pVar == null) {
            int iB2 = a0.b(str);
            checkKeySize(iB2);
            int i7 = iB2 + 4;
            this.updateSize = i7 + iB;
            preparePutBytes();
            this.fastBuffer.a((byte) 6);
            putKey(str, iB2);
            putStringValue(str2, iB);
            Map<String, i> map = this.data;
            int i9 = this.updateStart;
            map.put(str, new p(i9, i9 + i7, str2, iB, false));
            updateChange();
        } else {
            int i10 = pVar.f25905a;
            int i11 = i10 - pVar.f25955c;
            int i12 = pVar.f25957e;
            boolean z3 = false;
            if (i12 == iB) {
                this.checksum ^= this.fastBuffer.a(i10, i12);
                if (iB == str2.length()) {
                    str2.getBytes(0, iB, this.fastBuffer.f25840a, pVar.f25905a);
                } else {
                    a0 a0Var = this.fastBuffer;
                    a0Var.f25841b = pVar.f25905a;
                    a0Var.c(str2);
                }
                this.updateStart = pVar.f25905a;
                this.updateSize = iB;
            } else {
                this.updateSize = i11 + iB;
                preparePutBytes();
                this.fastBuffer.a((byte) 6);
                int i13 = i11 - 3;
                a0 a0Var2 = this.fastBuffer;
                byte[] bArr = a0Var2.f25840a;
                System.arraycopy(bArr, pVar.f25955c + 1, bArr, a0Var2.f25841b, i13);
                this.fastBuffer.f25841b += i13;
                putStringValue(str2, iB);
                remove((byte) 6, pVar.f25955c, pVar.f25905a + pVar.f25957e);
                str = pVar.f25954b ? (String) pVar.f25956d : null;
                pVar.f25954b = false;
                int i14 = this.updateStart;
                pVar.f25955c = i14;
                pVar.f25905a = i14 + i11;
                pVar.f25957e = iB;
                z3 = true;
            }
            pVar.f25956d = str2;
            updateChange();
            if (z3) {
                checkGC();
            }
            if (str != null) {
                c1.a(new File(this.path + this.name, str));
            }
        }
        checkIfCommit();
    }

    private byte[] getArrayFromFile(h hVar) {
        try {
            byte[] bArrC = c1.c(new File(this.path + this.name, (String) hVar.f25956d));
            return bArrC != null ? bArrC : EMPTY_ARRAY;
        } catch (Exception e2) {
            error(e2);
            return EMPTY_ARRAY;
        }
    }

    private int getNewCapacity(int i7, int i9) {
        if (i9 > 536870912) {
            throw new IllegalStateException("data size out of limit");
        }
        int i10 = PAGE_SIZE;
        if (i9 <= i10) {
            return i10;
        }
        while (i7 < i9) {
            int i11 = DOUBLE_LIMIT;
            i7 = i7 <= i11 ? i7 << 1 : i7 + i11;
        }
        return i7;
    }

    private Object getObjectFromFile(o oVar) {
        try {
            byte[] bArrC = c1.c(new File(this.path + this.name, (String) oVar.f25956d));
            if (bArrC == null) {
                warning(new Exception("Read object data failed"));
                return null;
            }
            int i7 = bArrC[0] & 255;
            String str = new String(bArrC, 1, i7, StandardCharsets.UTF_8);
            b bVar = this.encoderMap.get(str);
            if (bVar != null) {
                int i9 = i7 + 1;
                return bVar.a(bArrC, i9, bArrC.length - i9);
            }
            warning(new Exception("No encoder for tag:".concat(str)));
            return null;
        } catch (Exception e2) {
            error(e2);
            return null;
        }
    }

    private String getStringFromFile(p pVar) {
        try {
            byte[] bArrC = c1.c(new File(this.path + this.name, (String) pVar.f25956d));
            if (bArrC != null && bArrC.length != 0) {
                return new String(bArrC, StandardCharsets.UTF_8);
            }
            return "";
        } catch (Exception e2) {
            error(e2);
        }
        return "";
    }

    private void info(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, str);
        }
    }

    private boolean isABFileEqual() {
        a0 a0Var = new a0(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(a0Var.f25840a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.f25840a;
        byte[] bArr2 = a0Var.f25840a;
        for (int i7 = 0; i7 < this.dataEnd; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void loadData() {
        try {
            long jNanoTime = System.nanoTime();
            if (!loadFromCFile() && this.writingMode == 0) {
                loadFromABFile();
            }
            if (this.fastBuffer == null) {
                this.fastBuffer = new a0(PAGE_SIZE);
            }
            if (this.logger != null) {
                info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void loadFromABFile() {
        FastKV fastKV = this;
        File file = new File(fastKV.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), fastKV.name, A_SUFFIX));
        File file2 = new File(fastKV.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), fastKV.name, B_SUFFIX));
        try {
            if (c1.d(file) && c1.d(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                fastKV.aChannel = randomAccessFile.getChannel();
                fastKV.bChannel = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = fastKV.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : PAGE_SIZE);
                    fastKV.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = fastKV.bChannel.map(mapMode, 0L, length2 > 0 ? length2 : PAGE_SIZE);
                    fastKV.bBuffer = map2;
                    map2.order(byteOrder);
                    fastKV.fastBuffer = new a0(fastKV.aBuffer.capacity());
                    if (length == 0 && length2 == 0) {
                        fastKV.dataEnd = 12;
                        return;
                    }
                    int i7 = fastKV.aBuffer.getInt();
                    long j = fastKV.aBuffer.getLong();
                    int i9 = fastKV.bBuffer.getInt();
                    long j9 = fastKV.bBuffer.getLong();
                    if (i7 >= 0) {
                        if (i7 <= length - 12) {
                            fastKV = this;
                            fastKV.dataEnd = i7 + 12;
                            fastKV.aBuffer.rewind();
                            fastKV.aBuffer.get(fastKV.fastBuffer.f25840a, 0, fastKV.dataEnd);
                            if (j == fastKV.fastBuffer.a(12, i7) && parseData() == 0) {
                                fastKV.checksum = j;
                                if (length == length2 && isABFileEqual()) {
                                    return;
                                }
                                fastKV.warning(new Exception("B file error"));
                                fastKV.copyBuffer(fastKV.aBuffer, fastKV.bBuffer, fastKV.dataEnd);
                                return;
                            }
                        } else {
                            fastKV = this;
                        }
                    }
                    if (i9 >= 0 && i9 <= length2 - 12) {
                        fastKV.data.clear();
                        clearInvalid();
                        fastKV.dataEnd = i9 + 12;
                        if (fastKV.fastBuffer.f25840a.length != fastKV.bBuffer.capacity()) {
                            fastKV.fastBuffer = new a0(fastKV.bBuffer.capacity());
                        }
                        fastKV.bBuffer.rewind();
                        fastKV.bBuffer.get(fastKV.fastBuffer.f25840a, 0, fastKV.dataEnd);
                        if (j9 == fastKV.fastBuffer.a(12, i9) && parseData() == 0) {
                            fastKV.warning(new Exception("A file error"));
                            fastKV.copyBuffer(fastKV.bBuffer, fastKV.aBuffer, fastKV.dataEnd);
                            fastKV.checksum = j9;
                            return;
                        }
                    }
                    fastKV.error(BOTH_FILES_ERROR);
                    resetData();
                    return;
                } catch (IOException e2) {
                    fastKV.error(e2);
                    toBlockingMode();
                    fastKV.tryBlockingIO(file, file2);
                    return;
                }
            }
            fastKV.error(new Exception(OPEN_FILE_FAILED));
            toBlockingMode();
        } catch (Exception e10) {
            fastKV.error(e10);
            clearData();
            toBlockingMode();
        }
    }

    private boolean loadFromCFile() {
        File file = new File(this.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.name, C_SUFFIX));
        File file2 = new File(this.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.name, ".tmp"));
        boolean z3 = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!loadWithBlockingIO(file)) {
                    clearData();
                    deleteCFiles();
                    return false;
                }
                if (this.writingMode != 0) {
                    return false;
                }
                if (!writeToABFile(this.fastBuffer)) {
                    this.writingMode = 1;
                    return false;
                }
                info("recover from c file");
                try {
                    deleteCFiles();
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    z3 = true;
                    error(e);
                    return z3;
                }
            }
            if (this.writingMode == 0) {
                return false;
            }
            File file3 = new File(this.path, this.name + A_SUFFIX);
            File file4 = new File(this.path, this.name + B_SUFFIX);
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            tryBlockingIO(file3, file4);
            return false;
        } catch (Exception e10) {
            e = e10;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i7 = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i7);
            a0 a0Var = this.fastBuffer;
            if (a0Var == null || a0Var.f25840a.length != newCapacity) {
                a0Var = new a0(new byte[newCapacity]);
                this.fastBuffer = a0Var;
            } else {
                a0Var.f25841b = 0;
            }
            c1.a(file, a0Var.f25840a, i7);
            int iD = a0Var.d();
            long jE = a0Var.e();
            this.dataEnd = iD + 12;
            if (iD >= 0 && iD <= i7 - 12 && jE == a0Var.a(12, iD) && parseData() == 0) {
                this.checksum = jE;
                return true;
            }
        }
        return false;
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        d dVar = this.invalids.get(size);
        while (size > 0) {
            int i7 = size - 1;
            d dVar2 = this.invalids.get(i7);
            if (dVar.f25811b == dVar2.f25810a) {
                dVar2.f25810a = dVar.f25810a;
                this.invalids.remove(size);
            }
            dVar = dVar2;
            size = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x016d, code lost:
    
        throw new java.lang.Exception(com.mbridge.msdk.foundation.tools.FastKV.PARSE_DATA_FAILED);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int parseData() {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.parseData():int");
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i7 = this.dataEnd;
        this.updateStart = i7;
        this.dataEnd = this.updateSize + i7;
        this.fastBuffer.f25841b = i7;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i7) {
        this.fastBuffer.a((byte) i7);
        if (i7 != str.length()) {
            this.fastBuffer.c(str);
            return;
        }
        a0 a0Var = this.fastBuffer;
        str.getBytes(0, i7, a0Var.f25840a, a0Var.f25841b);
        this.fastBuffer.f25841b += i7;
    }

    private void putStringValue(String str, int i7) {
        this.fastBuffer.a((short) i7);
        if (i7 != str.length()) {
            this.fastBuffer.c(str);
        } else {
            a0 a0Var = this.fastBuffer;
            str.getBytes(0, i7, a0Var.f25840a, a0Var.f25841b);
        }
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i7 = PAGE_SIZE;
        if (iCapacity != i7) {
            FileChannel fileChannel = mappedByteBuffer == this.aBuffer ? this.aChannel : this.bChannel;
            long j = i7;
            fileChannel.truncate(j);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        c1.a(new File(this.path + this.name));
    }

    private int saveArray(String str, byte[] bArr, byte b8) {
        this.tempExternalName = null;
        if (bArr.length < 2048) {
            return wrapArray(str, bArr, b8);
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("large value, key: ", str, ", size: ");
        sbK.append(bArr.length);
        info(sbK.toString());
        String strB = c1.b();
        if (!c1.a(new File(this.path + this.name, strB), bArr)) {
            error("save large value failed");
            return 0;
        }
        this.tempExternalName = strB;
        byte[] bArr2 = new byte[32];
        strB.getBytes(0, 32, bArr2, 0);
        return wrapArray(str, bArr2, (byte) (b8 | 64));
    }

    private long shiftCheckSum(long j, int i7) {
        int i9 = (i7 & 7) << 3;
        return (j >>> (64 - i9)) | (j << i9);
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i7 = this.removeStart;
        if (i7 != 0) {
            mappedByteBuffer.put(i7, this.fastBuffer.f25840a[i7]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.f25840a, this.updateStart, this.updateSize);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        c1.a(this.aChannel);
        c1.a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int i7) {
        int i9 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i9, i7 + i9);
        byte[] bArr = this.fastBuffer.f25840a;
        if (newCapacity >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[newCapacity];
        System.arraycopy(bArr, 0, bArr2, 0, this.dataEnd);
        this.fastBuffer.f25840a = bArr2;
        if (this.writingMode == 0) {
            try {
                long j = newCapacity;
                this.aChannel.truncate(j);
                FileChannel fileChannel = this.aChannel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.aBuffer = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.bChannel.truncate(j);
                MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                this.bBuffer = map2;
                map2.order(byteOrder);
            } catch (IOException e2) {
                error(new Exception(MAP_FAILED, e2));
                toBlockingMode();
            }
        }
        info(TRUNCATE_FINISH);
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e2) {
            warning(e2);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e10) {
            warning(e10);
        }
        clearData();
    }

    private void updateBoolean(byte b8, int i7) {
        long jShiftCheckSum = this.checksum ^ shiftCheckSum(1L, i7);
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.put(i7, b8);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i7, b8);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.f25840a[i7] = b8;
    }

    private void updateBytes(int i7, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.a(i7, length);
        a0 a0Var = this.fastBuffer;
        a0Var.f25841b = i7;
        a0Var.a(bArr);
        long jA = this.checksum ^ this.fastBuffer.a(i7, length);
        this.checksum = jA;
        if (this.writingMode != 0) {
            this.fastBuffer.a(4, jA);
            return;
        }
        this.aBuffer.putInt(0, -1);
        this.aBuffer.putLong(4, this.checksum);
        this.aBuffer.position(i7);
        this.aBuffer.put(bArr);
        this.aBuffer.putInt(0, this.dataEnd - 12);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.position(i7);
        this.bBuffer.put(bArr);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.a(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.b(0, this.dataEnd - 12);
            }
            this.fastBuffer.a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void updateInt32(int i7, long j, int i9) {
        long jShiftCheckSum = shiftCheckSum(j, i9) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putInt(i9, i7);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i9, i7);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.b(i9, i7);
    }

    private void updateInt64(long j, long j9, int i7) {
        long jShiftCheckSum = shiftCheckSum(j9, i7) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putLong(i7, j);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i7, j);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.a(i7, j);
    }

    private void updateObject(String str, Object obj, byte[] bArr, q qVar) {
        int iSaveArray = saveArray(str, bArr, qVar.a());
        if (iSaveArray != 0) {
            String str2 = qVar.f25954b ? (String) qVar.f25956d : null;
            remove(qVar.a(), qVar.f25955c, qVar.f25905a + qVar.f25957e);
            String str3 = this.tempExternalName;
            boolean z3 = str3 != null;
            qVar.f25955c = this.updateStart;
            qVar.f25905a = iSaveArray;
            qVar.f25954b = z3;
            if (z3) {
                qVar.f25956d = str3;
                qVar.f25957e = 32;
                this.tempExternalName = null;
            } else {
                qVar.f25956d = obj;
                qVar.f25957e = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                c1.a(new File(this.path + this.name, str2));
            }
        }
    }

    private void updateOffset(int i7, int[] iArr) {
        for (i iVar : this.data.values()) {
            int i9 = iVar.f25905a;
            if (i9 > i7) {
                int i10 = iArr[(c1.a(iArr, i9) << 1) + 1];
                iVar.f25905a -= i10;
                if (iVar.a() >= 6) {
                    ((q) iVar).f25955c -= i10;
                }
            }
        }
    }

    private void warning(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, exc);
        }
    }

    private int wrapArray(String str, byte[] bArr, byte b8) {
        wrapHeader(str, b8, bArr.length + 2);
        this.fastBuffer.a((short) bArr.length);
        a0 a0Var = this.fastBuffer;
        int i7 = a0Var.f25841b;
        a0Var.a(bArr);
        return i7;
    }

    private void wrapHeader(String str, byte b8) {
        wrapHeader(str, b8, TYPE_SIZE[b8]);
    }

    private boolean writeToABFile(a0 a0Var) {
        int length = a0Var.f25840a.length;
        File file = new File(this.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.name, A_SUFFIX));
        File file2 = new File(this.path, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.name, B_SUFFIX));
        try {
            if (!c1.d(file) || !c1.d(file2)) {
                throw new Exception(OPEN_FILE_FAILED);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j = length;
            randomAccessFile.setLength(j);
            randomAccessFile2.setLength(j);
            this.aChannel = randomAccessFile.getChannel();
            this.bChannel = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.aChannel;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
            this.aBuffer = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
            this.bBuffer = map2;
            map2.order(byteOrder);
            this.aBuffer.put(a0Var.f25840a, 0, this.dataEnd);
            this.bBuffer.put(a0Var.f25840a, 0, this.dataEnd);
            return true;
        } catch (Exception e2) {
            error(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            try {
                File file = new File(this.path, this.name + ".tmp");
                if (c1.d(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.dataEnd);
                    randomAccessFile.write(this.fastBuffer.f25840a, 0, this.dataEnd);
                    randomAccessFile.close();
                    File file2 = new File(this.path, this.name + C_SUFFIX);
                    if (!file2.exists() || file2.delete()) {
                        if (file.renameTo(file2)) {
                            return true;
                        }
                        warning(new Exception("rename failed"));
                    }
                }
            } catch (Exception e2) {
                error(e2);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    public void gc(int i7) {
        Collections.sort(this.invalids);
        mergeInvalids();
        d dVar = this.invalids.get(0);
        int i9 = dVar.f25811b;
        int i10 = this.dataEnd;
        int i11 = i10 - this.invalidBytes;
        int i12 = i11 - 12;
        int i13 = i11 - i9;
        int i14 = i10 - i9;
        boolean z3 = i12 < i14 + i13;
        if (!z3) {
            this.checksum ^= this.fastBuffer.a(i9, i14);
        }
        int size = this.invalids.size();
        int i15 = size - 1;
        int i16 = this.dataEnd - this.invalids.get(i15).f25810a;
        int[] iArr = new int[(i16 > 0 ? size : i15) << 1];
        int i17 = dVar.f25811b;
        int i18 = dVar.f25810a;
        for (int i19 = 1; i19 < size; i19++) {
            d dVar2 = this.invalids.get(i19);
            int i20 = dVar2.f25811b - i18;
            byte[] bArr = this.fastBuffer.f25840a;
            System.arraycopy(bArr, i18, bArr, i17, i20);
            int i21 = (i19 - 1) << 1;
            iArr[i21] = i18;
            iArr[i21 + 1] = i18 - i17;
            i17 += i20;
            i18 = dVar2.f25810a;
        }
        if (i16 > 0) {
            byte[] bArr2 = this.fastBuffer.f25840a;
            System.arraycopy(bArr2, i18, bArr2, i17, i16);
            int i22 = i15 << 1;
            iArr[i22] = i18;
            iArr[i22 + 1] = i18 - i17;
        }
        clearInvalid();
        if (z3) {
            this.checksum = this.fastBuffer.a(12, i12);
        } else {
            this.checksum ^= this.fastBuffer.a(i9, i13);
        }
        this.dataEnd = i11;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i9);
            this.aBuffer.put(this.fastBuffer.f25840a, i9, i13);
            this.aBuffer.putInt(0, i12);
            this.bBuffer.putInt(0, i12);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i9);
            this.bBuffer.put(this.fastBuffer.f25840a, i9, i13);
        } else {
            this.fastBuffer.b(0, i12);
            this.fastBuffer.a(4, this.checksum);
        }
        updateOffset(i9, iArr);
        int i23 = i11 + i7;
        if (this.fastBuffer.f25840a.length - i23 > TRUNCATE_THRESHOLD) {
            truncate(i23);
        }
        info(GC_FINISH);
    }

    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, i> entry : this.data.entrySet()) {
            String key = entry.getKey();
            i value = entry.getValue();
            switch (value.a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((j) value).f25908b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((m) value).f25941b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((l) value).f25914b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((n) value).f25945b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((k) value).f25913b);
                    break;
                case 6:
                    p pVar = (p) value;
                    objValueOf = pVar.f25954b ? getStringFromFile(pVar) : pVar.f25956d;
                    break;
                case 7:
                    h hVar = (h) value;
                    objValueOf = hVar.f25954b ? getArrayFromFile(hVar) : hVar.f25956d;
                    break;
                case 8:
                    o oVar = (o) value;
                    objValueOf = oVar.f25954b ? getObjectFromFile(oVar) : oVar.f25956d;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            map.put(key, objValueOf);
        }
        return map;
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized long getLong(String str) {
        n nVar;
        nVar = (n) this.data.get(str);
        return nVar == null ? 0L : nVar.f25945b;
    }

    public synchronized <T> T getObject(String str) {
        try {
            o oVar = (o) this.data.get(str);
            if (oVar != null) {
                return oVar.f25954b ? (T) getObjectFromFile(oVar) : (T) oVar.f25956d;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, null);
    }

    public synchronized void putArray(String str, byte[] bArr) {
        try {
            checkKey(str);
            if (bArr == null) {
                remove(str);
            } else {
                addOrUpdate(str, bArr, bArr, (h) this.data.get(str), (byte) 7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putBoolean(String str, boolean z3) {
        try {
            checkKey(str);
            j jVar = (j) this.data.get(str);
            if (jVar == null) {
                wrapHeader(str, (byte) 1);
                a0 a0Var = this.fastBuffer;
                int i7 = a0Var.f25841b;
                a0Var.a(z3 ? (byte) 1 : (byte) 0);
                updateChange();
                this.data.put(str, new j(i7, z3));
                checkIfCommit();
            } else if (jVar.f25908b != z3) {
                jVar.f25908b = z3;
                updateBoolean(z3 ? (byte) 1 : (byte) 0, jVar.f25905a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putDouble(String str, double d9) {
        try {
            checkKey(str);
            k kVar = (k) this.data.get(str);
            if (kVar == null) {
                wrapHeader(str, (byte) 5);
                a0 a0Var = this.fastBuffer;
                int i7 = a0Var.f25841b;
                a0Var.a(Double.doubleToRawLongBits(d9));
                updateChange();
                this.data.put(str, new k(i7, d9));
                checkIfCommit();
            } else if (kVar.f25913b != d9) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d9);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(kVar.f25913b) ^ jDoubleToRawLongBits;
                kVar.f25913b = d9;
                updateInt64(jDoubleToRawLongBits, jDoubleToRawLongBits2, kVar.f25905a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putFloat(String str, float f5) {
        try {
            checkKey(str);
            l lVar = (l) this.data.get(str);
            if (lVar == null) {
                wrapHeader(str, (byte) 3);
                a0 a0Var = this.fastBuffer;
                int i7 = a0Var.f25841b;
                a0Var.g(Float.floatToRawIntBits(f5));
                updateChange();
                this.data.put(str, new l(i7, f5));
                checkIfCommit();
            } else if (lVar.f25914b != f5) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(f5);
                long jFloatToRawIntBits = ((long) (Float.floatToRawIntBits(lVar.f25914b) ^ iFloatToRawIntBits)) & 4294967295L;
                lVar.f25914b = f5;
                updateInt32(iFloatToRawIntBits, jFloatToRawIntBits, lVar.f25905a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putInt(String str, int i7) {
        try {
            checkKey(str);
            m mVar = (m) this.data.get(str);
            if (mVar == null) {
                wrapHeader(str, (byte) 2);
                a0 a0Var = this.fastBuffer;
                int i9 = a0Var.f25841b;
                a0Var.g(i7);
                updateChange();
                this.data.put(str, new m(i9, i7));
                checkIfCommit();
            } else {
                int i10 = mVar.f25941b;
                if (i10 != i7) {
                    mVar.f25941b = i7;
                    updateInt32(i7, ((long) (i10 ^ i7)) & 4294967295L, mVar.f25905a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putLong(String str, long j) {
        try {
            checkKey(str);
            n nVar = (n) this.data.get(str);
            if (nVar == null) {
                wrapHeader(str, (byte) 4);
                a0 a0Var = this.fastBuffer;
                int i7 = a0Var.f25841b;
                a0Var.a(j);
                updateChange();
                this.data.put(str, new n(i7, j));
                checkIfCommit();
            } else {
                long j9 = nVar.f25945b;
                if (j9 != j) {
                    nVar.f25945b = j;
                    updateInt64(j, j ^ j9, nVar.f25905a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized <T> void putObject(String str, T t10, b<T> bVar) {
        byte[] bArrA;
        checkKey(str);
        if (bVar == null) {
            throw new IllegalArgumentException("Encoder is null");
        }
        String strA = bVar.a();
        if (strA == null || strA.isEmpty() || strA.length() > 50) {
            throw new IllegalArgumentException("Invalid encoder tag:" + strA);
        }
        if (!this.encoderMap.containsKey(strA)) {
            throw new IllegalArgumentException("Encoder hasn't been registered");
        }
        if (t10 == null) {
            remove(str);
            return;
        }
        try {
            bArrA = bVar.a(t10);
        } catch (Exception e2) {
            error(e2);
            bArrA = null;
        }
        if (bArrA == null) {
            remove(str);
            return;
        }
        int iB = a0.b(strA);
        a0 a0Var = new a0(iB + 1 + bArrA.length);
        a0Var.a((byte) iB);
        a0Var.c(strA);
        a0Var.a(bArrA);
        addOrUpdate(str, t10, a0Var.f25840a, (o) this.data.get(str), (byte) 8);
    }

    public synchronized void putString(String str, String str2) {
        try {
            checkKey(str);
            if (str2 == null) {
                remove(str);
            } else {
                p pVar = (p) this.data.get(str);
                if (str2.length() * 3 < 2048) {
                    fastPutString(str, str2, pVar);
                } else {
                    addOrUpdate(str, str2, str2.isEmpty() ? EMPTY_ARRAY : str2.getBytes(StandardCharsets.UTF_8), pVar, (byte) 6);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                putObject(str, set, y0.f26002a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(String str) {
        try {
            i iVar = this.data.get(str);
            if (iVar != null) {
                this.data.remove(str);
                byte bA = iVar.a();
                String str2 = null;
                if (bA <= 5) {
                    int iB = a0.b(str);
                    int i7 = iVar.f25905a;
                    remove(bA, i7 - (iB + 2), i7 + TYPE_SIZE[bA]);
                } else {
                    q qVar = (q) iVar;
                    remove(bA, qVar.f25955c, qVar.f25905a + qVar.f25957e);
                    if (qVar.f25954b) {
                        str2 = (String) qVar.f25956d;
                    }
                }
                byte b8 = (byte) (bA | ByteCompanionObject.MIN_VALUE);
                if (this.writingMode == 0) {
                    this.aBuffer.putLong(4, this.checksum);
                    this.aBuffer.put(this.removeStart, b8);
                    this.bBuffer.putLong(4, this.checksum);
                    this.bBuffer.put(this.removeStart, b8);
                } else {
                    this.fastBuffer.a(4, this.checksum);
                }
                this.removeStart = 0;
                if (str2 != null) {
                    c1.a(new File(this.path + this.name, str2));
                }
                checkGC();
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }

    private void wrapHeader(String str, byte b8, int i7) {
        int iB = a0.b(str);
        checkKeySize(iB);
        this.updateSize = iB + 2 + i7;
        preparePutBytes();
        this.fastBuffer.a(b8);
        putKey(str, iB);
    }

    public synchronized byte[] getArray(String str, byte[] bArr) {
        try {
            h hVar = (h) this.data.get(str);
            if (hVar != null) {
                return hVar.f25954b ? getArrayFromFile(hVar) : (byte[]) hVar.f25956d;
            }
            return bArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean getBoolean(String str, boolean z3) {
        j jVar = (j) this.data.get(str);
        if (jVar != null) {
            z3 = jVar.f25908b;
        }
        return z3;
    }

    public synchronized double getDouble(String str, double d9) {
        k kVar = (k) this.data.get(str);
        if (kVar != null) {
            d9 = kVar.f25913b;
        }
        return d9;
    }

    public synchronized float getFloat(String str, float f5) {
        l lVar = (l) this.data.get(str);
        if (lVar != null) {
            f5 = lVar.f25914b;
        }
        return f5;
    }

    public synchronized int getInt(String str, int i7) {
        m mVar = (m) this.data.get(str);
        if (mVar != null) {
            i7 = mVar.f25941b;
        }
        return i7;
    }

    public synchronized String getString(String str, String str2) {
        try {
            p pVar = (p) this.data.get(str);
            if (pVar != null) {
                return pVar.f25954b ? getStringFromFile(pVar) : (String) pVar.f25956d;
            }
            return str2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, b> map2) {
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set<String> set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, set);
                        }
                    } else if (value instanceof byte[]) {
                        putArray(key, (byte[]) value);
                    } else if (map2 != null) {
                        b bVar = map2.get(value.getClass());
                        if (bVar != null) {
                            putObject(key, value, bVar);
                        } else {
                            warning(new Exception("missing encoder for type:" + value.getClass()));
                        }
                    } else {
                        warning(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void error(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, new Exception(str));
        }
    }

    public synchronized long getLong(String str, long j) {
        n nVar = (n) this.data.get(str);
        if (nVar != null) {
            j = nVar.f25945b;
        }
        return j;
    }

    private void remove(byte b8, int i7, int i9) {
        countInvalid(i7, i9);
        byte b10 = (byte) (b8 | ByteCompanionObject.MIN_VALUE);
        byte[] bArr = this.fastBuffer.f25840a;
        this.checksum = ((((long) (bArr[i7] ^ b10)) & 255) << ((i7 & 7) << 3)) ^ this.checksum;
        bArr[i7] = b10;
        this.removeStart = i7;
    }
}
