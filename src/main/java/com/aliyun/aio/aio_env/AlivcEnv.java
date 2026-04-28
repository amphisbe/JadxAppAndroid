package com.aliyun.aio.aio_env;

import com.aliyun.aio.keep.API;

/* JADX INFO: loaded from: classes.dex */
@API
public class AlivcEnv {
    private static final String KEY_PREPARED = "prepare";
    private static AlivcEnv sInstance = new AlivcEnv();
    private boolean hasPrepared = true;

    @API
    public enum GlobalEnv {
        ENV_GLOBAL_DEFAULT,
        ENV_CN,
        ENV_SEA,
        ENV_GLOBAL_OVERSEA
    }

    public static AlivcEnv getInstance() {
        return sInstance;
    }

    private static native int nativeGetEnv();

    private static native int nativeSetEnv(int i7);

    private static native boolean nativeSetOption(String str, String str2);

    public GlobalEnv getGlobalEnvironment() {
        if (!this.hasPrepared) {
            return GlobalEnv.ENV_GLOBAL_DEFAULT;
        }
        int iNativeGetEnv = nativeGetEnv();
        if (iNativeGetEnv < 0 || iNativeGetEnv >= GlobalEnv.values().length) {
            throw new IllegalArgumentException("Invalid ordinal for GlobalEnv enum");
        }
        return GlobalEnv.values()[iNativeGetEnv];
    }

    public int setGlobalEnvironment(GlobalEnv globalEnv) {
        if (this.hasPrepared) {
            return nativeSetEnv(globalEnv.ordinal());
        }
        return -1;
    }

    public boolean setOption(String str, String str2) {
        if (KEY_PREPARED.equalsIgnoreCase(str)) {
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equalsIgnoreCase("false")) {
                this.hasPrepared = false;
            }
            return false;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return nativeSetOption(str, str2);
    }
}
