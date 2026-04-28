package com.ss.ttm.player;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public abstract class ABRStrategy extends NativeObject {
    @CalledByNative
    public abstract int probeBitrate(int i7);

    @CalledByNative
    public abstract String probeBitrate(String str);
}
