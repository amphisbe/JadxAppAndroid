package com.bytedance.sdk.openadsdk.component.JXf;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ed implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener ZAy;

    public ed(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.ZAy = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.ZAy != null) {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.JXf.ed.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = ed.this.ZAy;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy != null) {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.JXf.ed.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = ed.this.ZAy;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i7, str);
                    }
                }
            });
        }
    }
}
