package com.ss.ttm.player;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("UTILS")
class AVClassLoad {
    @CalledByNative
    public static Object getClassLoader() {
        return AVClassLoad.class.getClassLoader();
    }
}
