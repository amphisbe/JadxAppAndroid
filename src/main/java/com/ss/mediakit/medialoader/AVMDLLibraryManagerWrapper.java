package com.ss.mediakit.medialoader;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLLibraryManagerWrapper {
    public static final int LOADBASELIB = 4;
    public static final int LOADP2PLIB = 1;
    public static final int LOADSSL = 32;
    public static final int LOADTTNETLIB = 2;
    public static final int LOADV1LIB = 8;
    public static final int LOADV2LIB = 16;
    public static final int LOADVCN = 64;

    public static void setBoringSSLDependency(boolean z3) {
        AVMDLLibraryManager.setBoringSSLDependency(z3);
    }

    public static void setEnableV2(boolean z3) {
        AVMDLLibraryManager.setEnableV2(z3);
    }

    public static void setLibraryLoadLevel(int i7) {
        AVMDLLibraryManager.setLibraryLoadLevel(i7);
    }

    public static void setLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        AVMDLLibraryManager.setLibraryLoader(iAVMDLLibraryLoader);
    }

    public static void setNeedBase(boolean z3) {
        AVMDLLibraryManager.setNeedBase(z3);
    }

    public static void setNeedP2pLib(boolean z3) {
        AVMDLLibraryManager.setNeedP2PLib(z3);
    }

    public static void setNeedTTnetLib(boolean z3) {
        AVMDLLibraryManager.setNeedTTnetLib(z3);
    }

    public static void setUseShadowVersion(boolean z3) {
        AVMDLLibraryManager.setUseShadowVersion(z3);
    }

    public static void setVcnDependency(boolean z3) {
        AVMDLLibraryManager.setVcnDependency(z3);
    }
}
