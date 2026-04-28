package com.aliyun.common;

import com.aliyun.aio.aio_env.AlivcEnv;
import com.aliyun.aio.keep.CalledByNative;
import com.aliyun.player.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
@CalledByNative
public class AlivcBase {
    static boolean hasLoad = false;

    public static AlivcEnv getEnvironmentManager() {
        loadSo();
        AlivcEnv alivcEnv = AlivcEnv.getInstance();
        if (!hasLoad) {
            alivcEnv.setOption("prepare", "false");
        }
        return alivcEnv;
    }

    private static void loadSo() {
        if (hasLoad) {
            return;
        }
        boolean zLoadLibrary = AlivcNativeLoader.loadLibrary("all_in_one");
        hasLoad = zLoadLibrary;
        if (!zLoadLibrary) {
            hasLoad = AlivcNativeLoader.loadLibrary(BuildConfig.PLAYER_LIB_NAME);
        }
        if (hasLoad) {
            return;
        }
        hasLoad = AlivcNativeLoader.loadLibrary("ugsv");
    }

    private static native void nativeSetIntegrationWay(String str);

    public static void setIntegrationWay(String str) {
        loadSo();
        if (hasLoad) {
            nativeSetIntegrationWay(str);
        }
    }
}
