package com.bytedance.sdk.openadsdk.ZAy.ed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ys implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener ZAy;

    public ys(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.ZAy = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ys.1
            @Override // java.lang.Runnable
            public void run() {
                if (ys.this.ZAy != null) {
                    ys.this.ZAy.onError(i7, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ys.2
            @Override // java.lang.Runnable
            public void run() {
                if (ys.this.ZAy != null) {
                    ys.this.ZAy.onAdLoaded(pAGNativeAd);
                }
            }
        });
    }
}
