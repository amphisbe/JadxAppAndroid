package com.ss.ttm.player;

import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public class NativeABRStrategy extends ABRStrategy {
    public NativeABRStrategy(long j) {
        setWeakNativeObj(j);
    }

    @CalledByNative
    public static boolean isNativeABRStrategy(ABRStrategy aBRStrategy) {
        return aBRStrategy instanceof NativeABRStrategy;
    }

    @Override // com.ss.ttm.player.ABRStrategy
    public int probeBitrate(int i7) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.ttm.player.ABRStrategy
    public String probeBitrate(String str) {
        throw new AndroidRuntimeException("Should not be here");
    }
}
