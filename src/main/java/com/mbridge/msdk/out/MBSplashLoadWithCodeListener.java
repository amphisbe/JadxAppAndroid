package com.mbridge.msdk.out;

import com.mbridge.msdk.util.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MBSplashLoadWithCodeListener implements MBSplashLoadListener {
    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str, int i7) {
        onLoadFailedWithCode(mBridgeIds, a.a(5000, str), str, i7);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i7, String str, int i9);
}
