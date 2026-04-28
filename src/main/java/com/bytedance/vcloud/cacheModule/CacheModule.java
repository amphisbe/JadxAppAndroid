package com.bytedance.vcloud.cacheModule;

import com.applovin.impl.N;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public class CacheModule {
    private static final String TAG = "CacheModule";

    static {
        CacheModuleLoader.loadLibrary();
    }

    private static native String _generateProxyUrl(String str, String str2);

    private static native String _generateProxyUrl(String str, String str2, String str3);

    private static native String _generateProxyUrl(String str, String str2, String str3, String str4);

    private static native long _getLongValue(int i7);

    private static native String _getNativeErrorMsg(int i7);

    private static native void _setNeedCacheModuleInfo(boolean z3);

    private static native void _setProxyUrlGenerator(long j);

    @CalledByNative
    private static void cacheModuleInfoCallback(int i7, String str) {
        CacheInfoHelper.getInstance().onInfo(i7, str);
    }

    public static String generateM3u8ProxyUrl(String str, String str2, String str3, String str4) {
        if (!CacheModuleLoader.inited) {
            return "";
        }
        try {
            return _generateProxyUrl(str, str2, str3, str4);
        } catch (UnsatisfiedLinkError e2) {
            N.y(e2, new StringBuilder("api-native not match: "), TAG);
            try {
                return _generateProxyUrl(str2, str3, str4);
            } catch (UnsatisfiedLinkError e10) {
                N.y(e10, new StringBuilder("api-native not match: "), TAG);
                try {
                    return _generateProxyUrl(str2, str3);
                } catch (UnsatisfiedLinkError unused) {
                    N.y(e10, new StringBuilder("api-native not match: "), TAG);
                    return "";
                }
            }
        }
    }

    public static long getHlsProxyProtocol() {
        if (!CacheModuleLoader.inited) {
            return -1L;
        }
        try {
            return _getLongValue(1000);
        } catch (UnsatisfiedLinkError e2) {
            N.y(e2, new StringBuilder("api-native not match: "), TAG);
            return -1L;
        }
    }

    @CalledByNative
    private static long getMdlProtocolHandle() {
        return AVMDLDataLoader.getInstance().getLongValue(AVMDLDataLoader.KeyIsGetMdlProtocolHandle);
    }

    public static String getNativeErrorMsg(int i7) {
        return CacheModuleLoader.inited ? _getNativeErrorMsg(i7) : AbstractC3879d.k(i7, "UnknownError:");
    }

    public static void setCacheModuleInfoListener(CacheModuleInfoListener cacheModuleInfoListener) {
        CacheInfoHelper.getInstance().setCacheModuleInfoListener(cacheModuleInfoListener);
        _setNeedCacheModuleInfo(cacheModuleInfoListener != null);
    }

    public static void setProxyUrlGenerator(long j) {
        if (CacheModuleLoader.inited) {
            try {
                _setProxyUrlGenerator(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }
}
