package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import com.applovin.impl.N;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FileLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Integer> f17102a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17104c;

    static {
        System.loadLibrary("file_lock_pgl");
    }

    private FileLock(String str, int i7) {
        this.f17104c = str;
        this.f17103b = i7;
    }

    public static FileLock a(String str) {
        try {
            int iD = d(str);
            nLockFile(iD);
            return new FileLock(str, iD);
        } catch (Exception e2) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("lock failed, file:", str, ", pid:");
            sbK.append(Process.myPid());
            sbK.append(" caused by:");
            sbK.append(e2.getMessage());
            throw new RuntimeException(sbK.toString());
        }
    }

    public static FileLock b(String str) {
        try {
            int iD = d(str);
            if (nTryLock(iD)) {
                return new FileLock(str, iD);
            }
            return null;
        } catch (Exception e2) {
            throw new RuntimeException(N.l(e2, com.mbridge.msdk.video.bt.component.e.k("try lock failed, file:", str, " caused by:")));
        }
    }

    public static FileLock c(String str) throws Exception {
        try {
            int iD = d(str);
            if (nTryLock(iD)) {
                return new FileLock(str, iD);
            }
            new FileLock(str, iD).b();
            return null;
        } catch (Exception e2) {
            throw new RuntimeException(N.l(e2, com.mbridge.msdk.video.bt.component.e.k("try lock failed, file:", str, " caused by:")));
        }
    }

    private static int d(String str) throws Exception {
        Integer numValueOf;
        Map<String, Integer> map = f17102a;
        synchronized (map) {
            try {
                numValueOf = map.get(str);
                if (numValueOf == null) {
                    new File(str).getParentFile().mkdirs();
                    numValueOf = Integer.valueOf(nGetFD(str));
                    map.put(str, numValueOf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return numValueOf.intValue();
    }

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i7) throws Exception;

    private static native void nLockFileSegment(int i7, int i9) throws Exception;

    private static native void nRelease(int i7) throws Exception;

    private static native boolean nTryLock(int i7) throws Exception;

    private static native void nUnlockFile(int i7) throws Exception;

    public static FileLock a(String str, int i7) {
        try {
            int iD = d(str);
            nLockFileSegment(iD, i7);
            return new FileLock(str, iD);
        } catch (Exception e2) {
            throw new RuntimeException(N.l(e2, com.mbridge.msdk.video.bt.component.e.k("lock segment failed, file:", str, " caused by:")));
        }
    }

    public final void b() {
        Integer numRemove;
        Map<String, Integer> map = f17102a;
        synchronized (map) {
            numRemove = map.remove(this.f17104c);
        }
        try {
            nRelease(numRemove.intValue());
        } catch (Exception e2) {
            throw new RuntimeException("release lock failed, file:" + this.f17104c + " caused by:" + e2.getMessage());
        }
    }

    public final void a() {
        try {
            nUnlockFile(this.f17103b);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.f17104c);
        }
    }
}
