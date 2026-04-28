package com.ss.ttm.player;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public abstract class LoadControl extends NativeObject {
    @CalledByNative
    public abstract int onCodecStackSelected(int i7);

    @CalledByNative
    public abstract int onFilterStackSelected(int i7);

    @CalledByNative
    public abstract int onTrackSelected(int i7);

    @CalledByNative
    public abstract boolean shouldStartPlayback(long j, float f5, boolean z3);
}
