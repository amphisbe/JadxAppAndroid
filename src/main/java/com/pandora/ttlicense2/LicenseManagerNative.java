package com.pandora.ttlicense2;

import com.pandora.ttlicense2.utils.L;
import com.ss.ttvideoengine.InfoWrapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
class LicenseManagerNative {
    static {
        System.loadLibrary("ttlicense2");
    }

    private LicenseManagerNative() {
    }

    public static synchronized String addLicense(LicenseFile licenseFile) {
        String strNativeAddLicense;
        long jNanoTime = System.nanoTime();
        strNativeAddLicense = nativeAddLicense(licenseFile.getContent(), licenseFile.getSignature());
        L.v("LicenseManagerNative", "addLicense", Long.valueOf(System.nanoTime() - jNanoTime));
        return strNativeAddLicense;
    }

    public static synchronized int checkFeatureAuth(String str, String str2) {
        return nativeCheckFeatureAuth(str, str2);
    }

    public static synchronized int checkSDKAuth(String str) {
        return nativeCheckSDKAuth(str);
    }

    public static synchronized int getIntValue(int i7, int i9) {
        return nativeGetIntValue(i7, i9);
    }

    public static synchronized License getLicense(String str) {
        return nativeGetLicenseInfo(str);
    }

    public static synchronized String getSDKEdition(String str) {
        return nativeGetSDKEdition(str);
    }

    public static synchronized void init(String str) {
        nativeInit(str);
    }

    private static native String nativeAddLicense(String str, String str2);

    private static native int nativeCheckFeatureAuth(String str, String str2);

    private static native int nativeCheckSDKAuth(String str);

    private static native int nativeGetIntValue(int i7, int i9);

    private static native License nativeGetLicenseInfo(String str);

    private static native String nativeGetSDKEdition(String str);

    private static native int nativeInit(String str);

    private static native int nativeSetIntValue(int i7, int i9);

    public static native void openLog(boolean z3);

    public static synchronized void setAuthParams() {
        try {
            try {
                Method method = InfoWrapper.class.getMethod("getExpiredDegradeEnabled", null);
                method.setAccessible(true);
                nativeSetIntValue(0, ((Integer) method.invoke(null, null)).intValue());
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e10) {
                e10.printStackTrace();
            }
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
        }
    }

    public static synchronized int setIntValue(int i7, int i9) {
        return nativeSetIntValue(i7, i9);
    }
}
