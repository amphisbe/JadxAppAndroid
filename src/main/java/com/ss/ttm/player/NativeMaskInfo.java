package com.ss.ttm.player;

import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public class NativeMaskInfo extends MaskInfo {
    @CalledByNative
    private static boolean isNativeMaskInfo(MaskInfo maskInfo) {
        return maskInfo instanceof NativeMaskInfo;
    }

    @Override // com.ss.ttm.player.MaskInfo
    public void onMaskInfoCallback(int i7, int i9, String str) {
        throw new AndroidRuntimeException("Should not be here");
    }
}
