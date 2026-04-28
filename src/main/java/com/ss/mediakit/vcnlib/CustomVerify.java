package com.ss.mediakit.vcnlib;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class CustomVerify {
    public static final int CUSTOM_VERFIY_STATUS_IS_EXCEPTION = -99996;
    public static final int CUSTOM_VERFIY_STATUS_IS_GET_METHOD_EXCEPTION = -99995;
    private static Method getVerifyStatusMethod = null;
    private static boolean hasInited = false;
    private static Method verifyMethod;
    private static Class<?> verifyResultClass;

    static {
        boolean z3;
        Exception e2;
        try {
            verifyMethod = Class.forName("com.ttnet.org.chromium.net.X509Util").getMethod("verifyServerCertificates", byte[][].class, String.class, String.class);
            Class<?> cls = Class.forName("com.ttnet.org.chromium.net.AndroidCertVerifyResult");
            verifyResultClass = cls;
            getVerifyStatusMethod = cls.getMethod("getStatus", null);
            try {
                Log.e("custom_verify", "find ttnet verify suc");
                z3 = true;
            } catch (Exception e10) {
                e2 = e10;
                z3 = true;
                Log.e("custom_verify", "found verify class or method exception:" + e2.getMessage());
                Log.e("custom_verify", "find ttnet verify fail");
            }
        } catch (Exception e11) {
            z3 = false;
            e2 = e11;
        }
        if (!z3) {
            try {
                verifyMethod = X509Util.class.getMethod("verifyServerCertificates", byte[][].class, String.class, String.class);
                verifyResultClass = AndroidCertVerifyResult.class;
                getVerifyStatusMethod = AndroidCertVerifyResult.class.getMethod("getStatus", null);
                Log.e("custom_verify", "find default verify suc");
            } catch (Exception e12) {
                Log.e("custom_verify", "found verify class or method exception:" + e12.getMessage());
                Log.e("custom_verify", "find default verify fail");
            }
        }
        hasInited = true;
        if (verifyMethod == null || verifyResultClass == null) {
            return;
        }
        Log.e("custom_verify", "get verify method or verify result class suc");
    }

    private static final native void _init();

    public static int doVerify(byte[][] bArr, String str, String str2) {
        if (verifyMethod == null || verifyResultClass == null || getVerifyStatusMethod == null) {
            Log.e("custom_verify", "verify method is null ecception");
            return CUSTOM_VERFIY_STATUS_IS_GET_METHOD_EXCEPTION;
        }
        try {
            Log.e("custom_verify", "host: " + str2 + "  authType: " + str);
            Object objInvoke = verifyMethod.invoke(null, bArr, str, str2);
            Log.e("custom_verify", "get status end");
            int iIntValue = ((Integer) getVerifyStatusMethod.invoke(objInvoke, null)).intValue();
            Log.e("custom_verify", "verify result status: " + iIntValue);
            return iIntValue;
        } catch (Throwable th) {
            th.printStackTrace();
            Log.e("custom_verify", "verify exception stacktrace:" + th.getMessage());
            return CUSTOM_VERFIY_STATUS_IS_EXCEPTION;
        }
    }

    public static void init() {
        Log.e("custom_verify", "start init native");
        _init();
        Log.e("custom_verify", "end init native");
    }
}
