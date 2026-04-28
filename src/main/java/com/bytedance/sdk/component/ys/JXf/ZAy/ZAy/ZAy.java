package com.bytedance.sdk.component.ys.JXf.ZAy.ZAy;

import android.util.Log;
import com.bytedance.sdk.component.utils.cMH;
import com.kuaishou.weapon.p0.bg;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy implements Closeable {
    private final int CjQ;
    private final File HFI;
    private long JEb;
    private Writer QgL;
    private int bzE;
    private final int cMH;
    final ExecutorService ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final File f18265pc;
    private final File qQ;
    private final File ys;
    static final Pattern ZAy = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream JXf = new OutputStream() { // from class: com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy.2
        @Override // java.io.OutputStream
        public void write(int i7) throws IOException {
        }
    };
    private long par = 0;
    private final LinkedHashMap<String, ed> TH = new LinkedHashMap<>(0, 0.75f, true);
    private long GEA = -1;
    private long NJ = 0;
    private final Callable<Void> uLe = new Callable<Void>() { // from class: com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (ZAy.this) {
                try {
                    if (ZAy.this.QgL == null) {
                        return null;
                    }
                    ZAy.this.CjQ();
                    if (ZAy.this.HFI()) {
                        ZAy.this.ys();
                        ZAy.this.bzE = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public final class JXf implements Closeable {
        private final long JXf;
        private final String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final InputStream[] f18266pc;
        private final long[] ys;

        public InputStream ZAy(int i7) {
            return this.f18266pc[i7];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f18266pc) {
                cMH.ZAy(inputStream);
            }
        }

        private JXf(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.ed = str;
            this.JXf = j;
            this.f18266pc = inputStreamArr;
            this.ys = jArr;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public final class C0091ZAy {
        private final boolean[] JXf;
        private final ed ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18267pc;
        private boolean ys;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy$ZAy$ZAy, reason: collision with other inner class name */
        public class C0092ZAy extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0091ZAy.this.f18267pc = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0091ZAy.this.f18267pc = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i7) {
                try {
                    ((FilterOutputStream) this).out.write(i7);
                } catch (IOException unused) {
                    C0091ZAy.this.f18267pc = true;
                }
            }

            private C0092ZAy(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i7, int i9) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i7, i9);
                } catch (IOException unused) {
                    C0091ZAy.this.f18267pc = true;
                }
            }
        }

        private C0091ZAy(ed edVar) {
            this.ed = edVar;
            this.JXf = edVar.f18268pc ? null : new boolean[ZAy.this.cMH];
        }

        public void ed() throws IOException {
            ZAy.this.ZAy(this, false);
        }

        public OutputStream ZAy(int i7) throws IOException {
            FileOutputStream fileOutputStream;
            C0092ZAy c0092ZAy;
            if (i7 >= 0 && i7 < ZAy.this.cMH) {
                synchronized (ZAy.this) {
                    try {
                        if (this.ed.ys == this) {
                            if (!this.ed.f18268pc) {
                                this.JXf[i7] = true;
                            }
                            File fileEd = this.ed.ed(i7);
                            try {
                                fileOutputStream = new FileOutputStream(fileEd);
                            } catch (FileNotFoundException unused) {
                                ZAy.this.f18265pc.mkdirs();
                                try {
                                    fileOutputStream = new FileOutputStream(fileEd);
                                } catch (FileNotFoundException unused2) {
                                    return ZAy.JXf;
                                }
                            }
                            c0092ZAy = new C0092ZAy(fileOutputStream);
                        } else {
                            throw new IllegalStateException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c0092ZAy;
            }
            StringBuilder sbQ = AbstractC3879d.q(i7, "Expected index ", " to be greater than 0 and less than the maximum value count of ");
            sbQ.append(ZAy.this.cMH);
            throw new IllegalArgumentException(sbQ.toString());
        }

        public void ZAy() throws IOException {
            if (this.f18267pc) {
                ZAy.this.ZAy(this, false);
                ZAy.this.JXf(this.ed.ed);
            } else {
                ZAy.this.ZAy(this, true);
            }
            this.ys = true;
        }
    }

    public final class ed {
        private long HFI;
        private final long[] JXf;
        private final String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18268pc;
        private C0091ZAy ys;

        private ed(String str) {
            this.ed = str;
            this.JXf = new long[ZAy.this.cMH];
        }

        private IOException ed(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File ed(int i7) {
            return new File(ZAy.this.f18265pc, this.ed + "." + i7 + bg.k);
        }

        public String ZAy() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j : this.JXf) {
                sb2.append(' ');
                sb2.append(j);
            }
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ZAy(String[] strArr) throws IOException {
            if (strArr.length == ZAy.this.cMH) {
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    try {
                        this.JXf[i7] = Long.parseLong(strArr[i7]);
                    } catch (NumberFormatException unused) {
                        throw ed(strArr);
                    }
                }
                return;
            }
            throw ed(strArr);
        }

        public File ZAy(int i7) {
            return new File(ZAy.this.f18265pc, this.ed + "." + i7);
        }
    }

    private ZAy(File file, int i7, int i9, long j, ExecutorService executorService) {
        this.f18265pc = file;
        this.CjQ = i7;
        this.ys = new File(file, "journal");
        this.HFI = new File(file, "journal.tmp");
        this.qQ = new File(file, "journal.bkp");
        this.cMH = i9;
        this.JEb = j;
        this.ed = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CjQ() throws IOException {
        long j = this.JEb;
        long j9 = this.GEA;
        if (j9 >= 0) {
            j = j9;
        }
        while (this.par > j) {
            JXf(this.TH.entrySet().iterator().next().getKey());
        }
        this.GEA = -1L;
    }

    private void qQ() {
        if (this.QgL == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.QgL == null) {
                return;
            }
            for (ed edVar : new ArrayList(this.TH.values())) {
                if (edVar.ys != null) {
                    edVar.ys.ed();
                }
            }
            CjQ();
            this.QgL.close();
            this.QgL = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean HFI() {
        int i7 = this.bzE;
        return i7 >= 2000 && i7 >= this.TH.size();
    }

    private void JXf() throws IOException {
        com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.JXf jXf = new com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.JXf(new FileInputStream(this.ys), pc.ZAy);
        try {
            String strZAy = jXf.ZAy();
            String strZAy2 = jXf.ZAy();
            String strZAy3 = jXf.ZAy();
            String strZAy4 = jXf.ZAy();
            String strZAy5 = jXf.ZAy();
            if (!"libcore.io.DiskLruCache".equals(strZAy) || !"1".equals(strZAy2) || !Integer.toString(this.CjQ).equals(strZAy3) || !Integer.toString(this.cMH).equals(strZAy4) || !"".equals(strZAy5)) {
                throw new IOException("unexpected journal header: [" + strZAy + ", " + strZAy2 + ", " + strZAy4 + ", " + strZAy5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    pc(jXf.ZAy());
                    i7++;
                } catch (EOFException unused) {
                    this.bzE = i7 - this.TH.size();
                    if (jXf.ed()) {
                        ys();
                    } else {
                        this.QgL = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.ys, true), pc.ZAy));
                    }
                    cMH.ZAy(jXf);
                    return;
                }
            }
        } catch (Throwable th) {
            cMH.ZAy(jXf);
            throw th;
        }
    }

    private void pc(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.TH.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        ed edVar = this.TH.get(strSubstring);
        if (edVar == null) {
            edVar = new ed(strSubstring);
            this.TH.put(strSubstring, edVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            edVar.f18268pc = true;
            edVar.ys = null;
            edVar.ZAy(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            edVar.ys = new C0091ZAy(edVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ys() throws IOException {
        try {
            Writer writer = this.QgL;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.HFI), pc.ZAy));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.CjQ));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.cMH));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (ed edVar : this.TH.values()) {
                    if (edVar.ys != null) {
                        bufferedWriter.write("DIRTY " + edVar.ed + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + edVar.ed + edVar.ZAy() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.ys.exists()) {
                    ZAy(this.ys, this.qQ, true);
                }
                ZAy(this.HFI, this.ys, false);
                this.qQ.delete();
                this.QgL = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.ys, true), pc.ZAy));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C0091ZAy ed(String str) throws IOException {
        return ZAy(str, -1L);
    }

    public void ed() throws IOException {
        close();
        pc.ZAy(this.f18265pc);
    }

    public static ZAy ZAy(File file, int i7, int i9, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i9 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    ZAy(file2, file3, false);
                }
            }
            ZAy zAy = new ZAy(file, i7, i9, j, executorService);
            if (zAy.ys.exists()) {
                try {
                    zAy.JXf();
                    zAy.pc();
                    return zAy;
                } catch (IOException e2) {
                    Log.w("DiskLruCache ", file + " is corrupt: " + e2.getMessage() + ", removing");
                    zAy.ed();
                }
            }
            file.mkdirs();
            ZAy zAy2 = new ZAy(file, i7, i9, j, executorService);
            zAy2.ys();
            return zAy2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public synchronized boolean JXf(String str) throws IOException {
        try {
            qQ();
            ys(str);
            ed edVar = this.TH.get(str);
            if (edVar != null && edVar.ys == null) {
                for (int i7 = 0; i7 < this.cMH; i7++) {
                    File fileZAy = edVar.ZAy(i7);
                    if (fileZAy.exists() && !fileZAy.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileZAy)));
                    }
                    this.par -= edVar.JXf[i7];
                    edVar.JXf[i7] = 0;
                }
                this.bzE++;
                this.QgL.append((CharSequence) ("REMOVE " + str + '\n'));
                this.TH.remove(str);
                if (HFI()) {
                    this.ed.submit(this.uLe);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    private void pc() throws IOException {
        ZAy(this.HFI);
        Iterator<ed> it = this.TH.values().iterator();
        while (it.hasNext()) {
            ed next = it.next();
            int i7 = 0;
            if (next.ys != null) {
                next.ys = null;
                while (i7 < this.cMH) {
                    ZAy(next.ZAy(i7));
                    ZAy(next.ed(i7));
                    i7++;
                }
                it.remove();
            } else {
                while (i7 < this.cMH) {
                    this.par += next.JXf[i7];
                    i7++;
                }
            }
        }
    }

    private static void ZAy(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void ZAy(File file, File file2, boolean z3) throws IOException {
        if (z3) {
            ZAy(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void ys(String str) {
        if (!ZAy.matcher(str).matches()) {
            throw new IllegalArgumentException(AbstractC4549a.g("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    public synchronized JXf ZAy(String str) throws IOException {
        InputStream inputStream;
        qQ();
        ys(str);
        ed edVar = this.TH.get(str);
        if (edVar == null) {
            return null;
        }
        if (!edVar.f18268pc) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.cMH];
        for (int i7 = 0; i7 < this.cMH; i7++) {
            try {
                inputStreamArr[i7] = new FileInputStream(edVar.ZAy(i7));
            } catch (FileNotFoundException unused) {
                for (int i9 = 0; i9 < this.cMH && (inputStream = inputStreamArr[i9]) != null; i9++) {
                    cMH.ZAy(inputStream);
                }
                return null;
            }
        }
        this.bzE++;
        this.QgL.append((CharSequence) ("READ " + str + '\n'));
        if (HFI()) {
            this.ed.submit(this.uLe);
        }
        return new JXf(str, edVar.HFI, inputStreamArr, edVar.JXf);
    }

    private synchronized C0091ZAy ZAy(String str, long j) throws IOException {
        qQ();
        ys(str);
        ed edVar = this.TH.get(str);
        if (j != -1 && (edVar == null || edVar.HFI != j)) {
            return null;
        }
        if (edVar != null) {
            if (edVar.ys != null) {
                return null;
            }
        } else {
            edVar = new ed(str);
            this.TH.put(str, edVar);
        }
        C0091ZAy c0091ZAy = new C0091ZAy(edVar);
        edVar.ys = c0091ZAy;
        this.QgL.write("DIRTY " + str + '\n');
        this.QgL.flush();
        return c0091ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(C0091ZAy c0091ZAy, boolean z3) throws IOException {
        ed edVar = c0091ZAy.ed;
        if (edVar.ys == c0091ZAy) {
            if (z3 && !edVar.f18268pc) {
                for (int i7 = 0; i7 < this.cMH; i7++) {
                    if (c0091ZAy.JXf[i7]) {
                        if (!edVar.ed(i7).exists()) {
                            c0091ZAy.ed();
                            return;
                        }
                    } else {
                        c0091ZAy.ed();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i7)));
                    }
                }
            }
            for (int i9 = 0; i9 < this.cMH; i9++) {
                File fileEd = edVar.ed(i9);
                if (z3) {
                    if (fileEd.exists()) {
                        File fileZAy = edVar.ZAy(i9);
                        fileEd.renameTo(fileZAy);
                        long j = edVar.JXf[i9];
                        long length = fileZAy.length();
                        edVar.JXf[i9] = length;
                        this.par = (this.par - j) + length;
                    }
                } else {
                    ZAy(fileEd);
                }
            }
            this.bzE++;
            edVar.ys = null;
            if (edVar.f18268pc | z3) {
                edVar.f18268pc = true;
                this.QgL.write("CLEAN " + edVar.ed + edVar.ZAy() + '\n');
                if (z3) {
                    long j9 = this.NJ;
                    this.NJ = 1 + j9;
                    edVar.HFI = j9;
                }
            } else {
                this.TH.remove(edVar.ed);
                this.QgL.write("REMOVE " + edVar.ed + '\n');
            }
            this.QgL.flush();
            if (this.par > this.JEb || HFI()) {
                this.ed.submit(this.uLe);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void ZAy() throws IOException {
        qQ();
        CjQ();
        this.QgL.flush();
    }
}
