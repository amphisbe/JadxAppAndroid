package com.ss.mediakit.medialoader;

import android.util.Log;
import com.bytedance.boringssl.so.BoringsslLoaderWrapper;
import com.ss.mediakit.vcnlib.VcnlibloadWrapper;

/* JADX INFO: loaded from: classes3.dex */
class AVMDLLibraryManager {
    private static final String BaseLibName = "avmdlbase";
    private static final String CryptoName = "ttcrypto";
    public static final int MediaLoadBase = 4;
    public static final int MediaLoadBoringssl = 32;
    public static final int MediaLoadP2P = 1;
    public static final int MediaLoadTTNet = 2;
    public static final int MediaLoadV1 = 8;
    public static final int MediaLoadV2 = 16;
    public static final int MediaLoadVcn = 64;
    private static final String P2PLibName = "avmdlp2p";
    private static final String SSLName = "ttboringssl";
    private static final String ShadowVerName = "avmdls";
    private static final String TTNetLibName = "avmdlttnet";
    private static final String V1LibName = "avmdl";
    private static final String V2LibName = "avmdlv2";
    private static final String VcnName = "vcn";
    private static boolean dependBoringSSl = true;
    private static boolean dependVcn = true;
    private static boolean enableV2 = false;
    private static IAVMDLLibraryLoader libraryLoader = null;
    private static int loadLevel = 0;
    private static boolean needBase = true;
    private static boolean needP2PLib = false;
    private static boolean needTTnetLib = false;
    private static boolean useShadowVersion = false;

    public static synchronized boolean loadLibraries() {
        boolean zTryLoadLibray;
        try {
            tryLoadSSL();
            tryLoadVcn();
            if (needBase) {
                tryLoadLibray(4);
            }
            zTryLoadLibray = false;
            if (enableV2) {
                boolean zTryLoadLibray2 = tryLoadLibray(16);
                if (zTryLoadLibray2 || !useShadowVersion) {
                    zTryLoadLibray = zTryLoadLibray2;
                } else {
                    useShadowVersion = false;
                    zTryLoadLibray = tryLoadLibray(16);
                }
            }
            if (!zTryLoadLibray) {
                zTryLoadLibray = tryLoadLibray(8);
                if (needP2PLib) {
                    tryLoadLibray(1);
                }
                if (needTTnetLib) {
                    tryLoadLibray(2);
                }
            }
        } finally {
        }
        return zTryLoadLibray;
    }

    public static synchronized void setBoringSSLDependency(boolean z3) {
        dependBoringSSl = z3;
    }

    public static synchronized void setEnableV2(boolean z3) {
        enableV2 = z3;
    }

    public static synchronized void setLibraryLoadLevel(int i7) {
        loadLevel = i7;
    }

    public static synchronized void setLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        libraryLoader = iAVMDLLibraryLoader;
    }

    public static synchronized void setNeedBase(boolean z3) {
        needBase = z3;
    }

    public static synchronized void setNeedP2PLib(boolean z3) {
        needP2PLib = z3;
    }

    public static synchronized void setNeedTTnetLib(boolean z3) {
        needTTnetLib = z3;
    }

    public static synchronized void setUseShadowVersion(boolean z3) {
        useShadowVersion = z3;
    }

    public static synchronized void setVcnDependency(boolean z3) {
        dependVcn = z3;
    }

    private static boolean shouldLoadLib(int i7) {
        return libraryLoader != null && i7 > 0 && (loadLevel & i7) == i7;
    }

    private static boolean tryLoadLibray(int i7) {
        String str;
        boolean zLoadLibrary = false;
        boolean z3 = true;
        if (i7 == 1) {
            str = P2PLibName;
        } else if (i7 == 2) {
            str = TTNetLibName;
        } else if (i7 == 4) {
            str = BaseLibName;
        } else if (i7 == 8) {
            str = V1LibName;
        } else {
            if (i7 != 16) {
                return false;
            }
            str = useShadowVersion ? ShadowVerName : V2LibName;
        }
        if (shouldLoadLib(i7)) {
            zLoadLibrary = libraryLoader.loadLibrary(str);
            Log.e("ttmn", "tryLoadLibray " + str + " result: " + zLoadLibrary);
        }
        if (zLoadLibrary) {
            z3 = zLoadLibrary;
        } else {
            try {
                System.loadLibrary(str);
            } catch (Throwable th) {
                Log.e("ttmn", "Can't load " + str + ", cause: " + th);
                z3 = zLoadLibrary;
            }
        }
        Log.e("ttmn", "load lib " + str + " result : " + z3);
        return z3;
    }

    private static boolean tryLoadSSL() {
        boolean zLoadLibrary;
        if (shouldLoadLib(32)) {
            zLoadLibrary = libraryLoader.loadLibrary(CryptoName);
            if (zLoadLibrary) {
                zLoadLibrary = libraryLoader.loadLibrary(SSLName);
            }
        } else {
            zLoadLibrary = false;
        }
        if (zLoadLibrary) {
            return zLoadLibrary;
        }
        try {
            if (!dependBoringSSl) {
                return zLoadLibrary;
            }
            if (!BoringsslLoaderWrapper.loadBoringssl()) {
                Log.e("ttmn", "load boringssl fail!");
            }
            return true;
        } catch (Exception e2) {
            Log.e("ttmn", "load ssl failed: " + e2);
            return zLoadLibrary;
        }
    }

    private static boolean tryLoadVcn() {
        if (!dependVcn) {
            return true;
        }
        boolean zLoadLibrary = shouldLoadLib(64) ? libraryLoader.loadLibrary("vcn") : false;
        if (!zLoadLibrary && (zLoadLibrary = VcnlibloadWrapper.tryLoadVcnlib())) {
            zLoadLibrary = VcnlibloadWrapper.tryLoadVcnverifylib();
        }
        if (!zLoadLibrary) {
            Log.e("ttmn", "Can't load vcn ");
        }
        return zLoadLibrary;
    }
}
