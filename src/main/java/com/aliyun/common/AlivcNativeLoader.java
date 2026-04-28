package com.aliyun.common;

import android.text.TextUtils;
import android.util.Log;
import com.aliyun.aio.keep.API;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlivcNativeLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f12474a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f12475b = "AlivcNativeLoader";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f12476c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f12477d = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static LoadLibraryCallback f12478e = null;

    @API
    public interface LoadLibraryCallback {
        void loadResult(String str, boolean z3, LoaderMessage loaderMessage);
    }

    @API
    public static class LoaderMessage {
        public String fileMd5;
        public int type = 0;
        public String loadPath = "system";

        public String toString() {
            StringBuilder sb2 = new StringBuilder("type:");
            sb2.append(this.type == 0 ? "system" : "custom");
            sb2.append(" loadPath:");
            sb2.append(this.loadPath);
            sb2.append(" fileMd5:");
            sb2.append(this.fileMd5);
            return sb2.toString();
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static boolean f12479a = false;

        public static void a(String str) {
            if (f12479a) {
                Log.e(AlivcNativeLoader.f12475b, str);
            }
        }

        public static void b(String str) {
            if (f12479a) {
                Log.i(AlivcNativeLoader.f12475b, str);
            }
        }

        public static void a(String str, Throwable th) {
            if (f12479a) {
                Log.e(AlivcNativeLoader.f12475b, str, th);
            }
        }
    }

    private static void b() {
        b("alivcffmpeg");
        b("all_in_one");
    }

    private static boolean c(String str) {
        boolean z3;
        try {
            System.loadLibrary(str);
            z3 = true;
        } catch (Throwable th) {
            a.a("failed to System.loadLibrary lib" + str + ".so", th);
            z3 = false;
        }
        if (z3) {
            synchronized (f12477d) {
                try {
                    List<String> list = f12476c;
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            a(str);
        } else {
            a(str, new LoaderMessage());
        }
        return z3;
    }

    @API
    public static String getNativePath() {
        return f12474a;
    }

    @API
    public static boolean loadLibrary(String str) {
        synchronized (f12477d) {
            try {
                if (f12476c.contains(str)) {
                    return true;
                }
                if (!TextUtils.isEmpty(f12474a) && new File(f12474a).exists()) {
                    boolean zB = b(str);
                    if (!zB) {
                        a.a("load " + str + " from custom error, try to load from system");
                        zB = c(str);
                        if (!zB) {
                            a.a("load " + str + " from system error");
                        }
                    }
                    return zB;
                }
                return c(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @API
    public static boolean setNativePath(String str) {
        if (!new File(str).exists()) {
            return false;
        }
        f12474a = str;
        b();
        a.f12479a = true;
        return true;
    }

    public static String a(File file) {
        int i7;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                try {
                    int i9 = fileInputStream.read(bArr);
                    if (i9 <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i9);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b8 : bArrDigest) {
                String hexString = Integer.toHexString(b8 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            String string = sb2.toString();
            fileInputStream.close();
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static boolean b(String str) {
        boolean z3;
        String strJ = e.j(new StringBuilder(), f12474a, "/lib", str, ".so");
        try {
            System.load(strJ);
            z3 = true;
        } catch (Throwable th) {
            a.a("failed to System.load lib" + str + ".so", th);
            z3 = false;
        }
        if (z3) {
            synchronized (f12477d) {
                try {
                    List<String> list = f12476c;
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            a(str);
        } else {
            LoaderMessage loaderMessage = new LoaderMessage();
            loaderMessage.type = 1;
            loaderMessage.loadPath = strJ;
            loaderMessage.fileMd5 = a(new File(strJ));
            a(str, loaderMessage);
        }
        return z3;
    }

    @API
    public static boolean setNativePath(String str, LoadLibraryCallback loadLibraryCallback) {
        if (!new File(str).exists()) {
            return false;
        }
        f12474a = str;
        b();
        f12478e = loadLibraryCallback;
        a.f12479a = true;
        return true;
    }

    private static void a(String str) {
        LoaderMessage loaderMessage = new LoaderMessage();
        a.b("onLoadSuccess soName:" + str + " message: " + loaderMessage);
        LoadLibraryCallback loadLibraryCallback = f12478e;
        if (loadLibraryCallback != null) {
            loadLibraryCallback.loadResult(str, true, loaderMessage);
        }
    }

    private static void a(String str, LoaderMessage loaderMessage) {
        a.a("onLoadFailed soName:" + str + " message: " + loaderMessage);
        LoadLibraryCallback loadLibraryCallback = f12478e;
        if (loadLibraryCallback != null) {
            loadLibraryCallback.loadResult(str, false, loaderMessage);
        }
    }
}
