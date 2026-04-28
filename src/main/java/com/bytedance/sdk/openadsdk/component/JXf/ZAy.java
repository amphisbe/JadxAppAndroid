package com.bytedance.sdk.openadsdk.component.JXf;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bytedance.sdk.openadsdk.ZAy.JXf.ed {
    private final PAGInterstitialAdInteractionListener ZAy;
    private final AtomicBoolean ed = new AtomicBoolean(false);
    private final AtomicBoolean JXf = new AtomicBoolean(false);

    public ZAy(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.ZAy = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.JXf.ed
    public void ZAy() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.ed.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.ZAy) != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.JXf.ed
    public void ed() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.JXf.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.ZAy) != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.ZAy;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }
}
