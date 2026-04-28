package com.bytedance.sdk.openadsdk.ZAy.JXf;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements PAGInterstitialAdLoadListener {
    private final PAGInterstitialAdLoadListener ZAy;

    public ZAy(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.ZAy = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.JXf.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.onError(i7, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.JXf.ZAy.2
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.onAdLoaded(pAGInterstitialAd);
                }
            }
        });
    }
}
