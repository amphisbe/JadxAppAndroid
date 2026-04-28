package com.ss.ttvideoengine;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.ss.ttvideoengine.model.VideoCacheInfo;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class VideoCacheManager {
    public static final int CLEAN_IFNECESSARY = 2;
    public static final int CLEAR_CACHE = 1;
    public static final int INIT_CACHE = 0;
    public static final int KEY_NUMBER = 4;
    public static final int KEY_NUMBER_ENCRYPTED = 5;
    private static String TAG = "VideoCacheManager";
    private static volatile File dir;
    private final LinkedHashMap<String, File> cache;
    private volatile float cleanFactor;
    private ClearTask clearTask;
    private volatile boolean isInited;
    private final LinkedHashMap<String, VideoCacheInfo> keyCache;
    private final ReentrantReadWriteLock lock;
    private volatile long maxSize;
    private final ProtectKeyManager protectKeyManager;
    private final ReentrantReadWriteLock.ReadLock readLock;
    private final ReentrantReadWriteLock.WriteLock writeLock;

    public static class ClearTask {
        private Handler mHandler;
        private HandlerThread mHandlerThread;

        public ClearTask() {
            try {
                HandlerThread handlerThread = new HandlerThread("clearCacheThread");
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.ttvideoengine.VideoCacheManager.ClearTask.1
                    @Override // android.os.Handler
                    public void handleMessage(@NonNull Message message) {
                        try {
                            VideoCacheManager videoCacheManager = (VideoCacheManager) message.obj;
                            int i7 = message.what;
                            if (i7 == 0) {
                                videoCacheManager.init();
                            } else if (i7 == 1) {
                                videoCacheManager.clear();
                            } else if (i7 == 2) {
                                videoCacheManager.cleanIfNecessary();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
            } catch (Throwable unused) {
                this.mHandlerThread.quit();
                this.mHandlerThread = null;
                this.mHandler = null;
            }
        }

        public void postMessage(VideoCacheManager videoCacheManager, int i7) {
            if (this.mHandler == null || this.mHandlerThread == null) {
                return;
            }
            Message message = new Message();
            message.what = i7;
            message.obj = videoCacheManager;
            this.mHandler.sendMessage(message);
        }
    }

    public static final class ProtectKeyManager {
        private final Map<String, Integer> protectKeys;

        private ProtectKeyManager() {
            this.protectKeys = new HashMap();
        }

        public synchronized void addProtectKey(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Integer num = this.protectKeys.get(str);
                    if (num == null) {
                        this.protectKeys.put(str, 1);
                    } else {
                        this.protectKeys.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized boolean containsKey(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.protectKeys.containsKey(str);
        }

        public synchronized void removeProtectKey(String str) {
            Integer num;
            try {
                if (!TextUtils.isEmpty(str) && (num = this.protectKeys.get(str)) != null) {
                    if (num.intValue() == 1) {
                        this.protectKeys.remove(str);
                    } else {
                        this.protectKeys.put(str, Integer.valueOf(num.intValue() - 1));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class VideoCacheManagerSingletonHolder {
        private static final VideoCacheManager instance = new VideoCacheManager();

        private VideoCacheManagerSingletonHolder() {
        }
    }

    public static boolean checkCacheFileIntegrity(String str, String str2, long j) throws Throwable {
        File file = new File(str);
        if (!file.exists() || !file.isFile() || file.length() < j) {
            return false;
        }
        int i7 = j < ((long) 10240) ? (int) j : 10240;
        FileInputStream fileInputStream = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[i7];
                    boolean z3 = false;
                    while (!z3) {
                        int i9 = fileInputStream2.read(bArr, 0, j < ((long) i7) ? (int) j : i7);
                        messageDigest.update(bArr, 0, i9);
                        long j9 = i9;
                        if (j <= j9) {
                            z3 = true;
                        } else {
                            j -= j9;
                        }
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder("");
                    for (byte b8 : bArrDigest) {
                        String hexString = Integer.toHexString(b8 & 255);
                        if (hexString.length() < 2) {
                            sb2.append(0);
                        }
                        sb2.append(hexString);
                    }
                    String string = sb2.toString();
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th) {
                        TTVideoEngineLog.d(th);
                    }
                    if (string != null) {
                        return string.equals(str2);
                    }
                    return false;
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    TTVideoEngineLog.d(e);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            TTVideoEngineLog.d(th2);
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            TTVideoEngineLog.d(th4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    private String[] extractKeys(File file) {
        String name = file.getName();
        if (name == null) {
            return null;
        }
        return extractKeys(name);
    }

    public static VideoCacheManager getInstance() {
        return VideoCacheManagerSingletonHolder.instance;
    }

    private String getKey(File file) {
        return file.getName();
    }

    public static void setDir(File file) {
        if (file != null) {
            dir = file;
        }
    }

    private void trimSize(long j) {
        HashSet<File> hashSet = new HashSet();
        TTVideoEngineLog.d(TAG, "start trim");
        this.writeLock.lock();
        try {
            Iterator<Map.Entry<String, File>> it = this.cache.entrySet().iterator();
            long length = 0;
            while (it.hasNext()) {
                length += it.next().getValue().length();
            }
            TTVideoEngineLog.d(TAG, "current file size: " + length + ", maxsize: " + j);
            if (length <= j) {
                return;
            }
            long j9 = (long) (j * this.cleanFactor);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (Map.Entry<String, File> entry : this.cache.entrySet()) {
                File value = entry.getValue();
                if (value == null || !value.exists()) {
                    hashSet2.add(entry.getKey());
                } else if (!this.protectKeyManager.containsKey(getKey(value))) {
                    long length2 = value.length();
                    File file = new File(value.getAbsolutePath() + "-tmp");
                    if (value.renameTo(file)) {
                        hashSet.add(file);
                        length -= length2;
                        hashSet2.add(entry.getKey());
                        String[] strArrExtractKeys = extractKeys(value);
                        if (isValidKeys(strArrExtractKeys)) {
                            hashSet3.add(strArrExtractKeys[0] + "_" + strArrExtractKeys[1]);
                        }
                    }
                }
                if (length <= j9) {
                    break;
                }
            }
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                this.cache.remove((String) it2.next());
            }
            Iterator it3 = hashSet3.iterator();
            while (it3.hasNext()) {
                this.keyCache.remove((String) it3.next());
            }
        } finally {
            try {
            } finally {
            }
        }
        for (File file2 : hashSet) {
            try {
                TTVideoEngineLog.d(TAG, "delete file name:" + file2.getName());
                file2.delete();
            } catch (Throwable th) {
                TTVideoEngineLog.d(th);
            }
        }
        TTVideoEngineLog.d(TAG, "end trim");
    }

    public void addCacheInfo(String str, String str2) {
        if (this.writeLock.tryLock()) {
            try {
                String[] strArrExtractKeys = extractKeys(str);
                if (isValidKeys(strArrExtractKeys)) {
                    String str3 = strArrExtractKeys[0] + "_" + strArrExtractKeys[1];
                    String str4 = strArrExtractKeys[0] + "_" + strArrExtractKeys[1] + "_" + strArrExtractKeys[2] + "_" + strArrExtractKeys[3];
                    VideoCacheInfo videoCacheInfo = new VideoCacheInfo(str2, str4, str4, strArrExtractKeys.length == 5 ? strArrExtractKeys[4] : null);
                    if (!this.keyCache.containsKey(str3)) {
                        this.keyCache.put(str3, videoCacheInfo);
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public void addProtectKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.video.bt.component.e.A("start add protect key:", str, TAG);
        this.protectKeyManager.addProtectKey(str);
        com.mbridge.msdk.video.bt.component.e.s("end add protect key:", str, TAG);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        com.ss.ttvideoengine.utils.TTVideoEngineLog.e(com.ss.ttvideoengine.VideoCacheManager.TAG, "read data err:" + r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean checkMD5(java.lang.String r12, java.lang.String r13, long r14) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.checkMD5(java.lang.String, java.lang.String, long):boolean");
    }

    public void cleanIfNecessary() {
        TTVideoEngineLog.d(TAG, "start clean file maxSize: " + this.maxSize);
        trimSize(this.maxSize);
        TTVideoEngineLog.d(TAG, "end clean file maxSize: " + this.maxSize);
    }

    public void clear() {
        TTVideoEngineLog.d(TAG, "start clear all cache");
        trimSize(0L);
        TTVideoEngineLog.d(TAG, "end clear all cache");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.model.VideoCacheInfo getCacheInfo(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r7.readLock
            boolean r1 = r1.tryLock()
            if (r1 == 0) goto L63
            java.util.LinkedHashMap<java.lang.String, com.ss.ttvideoengine.model.VideoCacheInfo> r1 = r7.keyCache     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r8 = r1.get(r8)     // Catch: java.lang.Throwable -> L4e
            com.ss.ttvideoengine.model.VideoCacheInfo r8 = (com.ss.ttvideoengine.model.VideoCacheInfo) r8     // Catch: java.lang.Throwable -> L4e
            if (r8 == 0) goto L47
            java.lang.String r1 = r8.spadeaKey     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = com.ss.ttvideoengine.utils.TTHelper.customBase64Decode(r1)     // Catch: java.lang.Throwable -> L3d
            r8.spadeaKey = r1     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = r8.fileName     // Catch: java.lang.Throwable -> L3d
            java.lang.String[] r1 = r7.extractKeys(r1)     // Catch: java.lang.Throwable -> L3d
            boolean r2 = r7.isValidKeys(r1)     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L3f
            java.lang.String r2 = r8.filePath     // Catch: java.lang.Throwable -> L3d
            r3 = 2
            r3 = r1[r3]     // Catch: java.lang.Throwable -> L3d
            r4 = 3
            r1 = r1[r4]     // Catch: java.lang.Throwable -> L3d
            long r4 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L3d
            boolean r1 = r7.checkMD5(r2, r3, r4)     // Catch: java.lang.Throwable -> L3d
            if (r1 != 0) goto L47
            goto L3f
        L3d:
            r0 = move-exception
            goto L52
        L3f:
            java.lang.String r1 = com.ss.ttvideoengine.VideoCacheManager.TAG     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = "get info err"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r1, r2)     // Catch: java.lang.Throwable -> L3d
            goto L48
        L47:
            r0 = r8
        L48:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r8 = r7.readLock
            r8.unlock()
            goto L63
        L4e:
            r8 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L52:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r0)     // Catch: java.lang.Throwable -> L5c
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r7.readLock
            r0.unlock()
            r0 = r8
            goto L63
        L5c:
            r8 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r7.readLock
            r0.unlock()
            throw r8
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.getCacheInfo(java.lang.String):com.ss.ttvideoengine.model.VideoCacheInfo");
    }

    public void init() {
        String strCustomBase64Encode;
        TTVideoEngineLog.i(TAG, "start init videocachemanager");
        this.writeLock.lock();
        try {
            if (!this.isInited && isValidDir(dir)) {
                File[] fileArrListFiles = dir.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    final HashMap map = new HashMap(fileArrListFiles.length);
                    ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            arrayList.add(file);
                            map.put(file, Long.valueOf(file.lastModified()));
                        }
                    }
                    Collections.sort(arrayList, new Comparator<File>() { // from class: com.ss.ttvideoengine.VideoCacheManager.1
                        @Override // java.util.Comparator
                        public int compare(File file2, File file3) {
                            return Long.valueOf(TTHelper.safelyUnbox((Long) map.get(file2))).compareTo(Long.valueOf(TTHelper.safelyUnbox((Long) map.get(file3))));
                        }
                    });
                    for (File file2 : arrayList) {
                        TTVideoEngineLog.i(TAG, "add file:" + file2.getName());
                        this.cache.put(getKey(file2), file2);
                        String[] strArrExtractKeys = extractKeys(file2);
                        if (isValidKeys(strArrExtractKeys)) {
                            String str = strArrExtractKeys[0] + "_" + strArrExtractKeys[1];
                            String str2 = strArrExtractKeys[0] + "_" + strArrExtractKeys[1] + "_" + strArrExtractKeys[2] + "_" + strArrExtractKeys[3];
                            String str3 = strArrExtractKeys.length == 5 ? strArrExtractKeys[4] : null;
                            String canonicalPath = file2.getCanonicalPath();
                            if (str3 != null && str3.length() > 0 && (strCustomBase64Encode = TTHelper.customBase64Encode(str3)) != null && !strCustomBase64Encode.equals(str3)) {
                                canonicalPath = canonicalPath.replace(str3, strCustomBase64Encode);
                                file2.renameTo(new File(canonicalPath));
                                str3 = strCustomBase64Encode;
                            }
                            this.keyCache.put(str, new VideoCacheInfo(canonicalPath, str2, str2, str3));
                        }
                    }
                }
                this.isInited = true;
            }
        } finally {
            try {
            } finally {
            }
        }
        TTVideoEngineLog.d(TAG, "end init videocachemanager");
    }

    public boolean isCacheInfoExist(String str) {
        boolean zContainsKey = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.readLock.tryLock()) {
            try {
                zContainsKey = this.keyCache.containsKey(str);
            } finally {
                try {
                } finally {
                }
            }
        }
        return zContainsKey;
    }

    public boolean isValidDir(File file) {
        return file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite();
    }

    public boolean isValidKeys(String[] strArr) {
        if (strArr == null || !(strArr.length == 4 || strArr.length == 5)) {
            return false;
        }
        for (String str : strArr) {
            if (str == null) {
                return false;
            }
        }
        return true;
    }

    public void removeProtectKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.video.bt.component.e.A("start remove protect key:", str, TAG);
        this.protectKeyManager.removeProtectKey(str);
        com.mbridge.msdk.video.bt.component.e.s("end remove protect key:", str, TAG);
    }

    public void setMaxSize(long j) {
        this.maxSize = j;
    }

    public void start() {
        this.clearTask.postMessage(this, 0);
    }

    private VideoCacheManager() {
        this.cache = new LinkedHashMap<>(0, 0.75f, true);
        this.keyCache = new LinkedHashMap<>(0, 0.75f, true);
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
        this.maxSize = 209715200L;
        this.cleanFactor = 0.3f;
        this.isInited = false;
        this.protectKeyManager = new ProtectKeyManager();
        this.clearTask = new ClearTask();
    }

    private String[] extractKeys(String str) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\.")) == null || strArrSplit.length <= 0) {
            return null;
        }
        return strArrSplit[0].split("_");
    }
}
