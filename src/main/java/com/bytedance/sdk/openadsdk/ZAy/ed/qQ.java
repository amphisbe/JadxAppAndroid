package com.bytedance.sdk.openadsdk.ZAy.ed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements HFI {
    private final PAGNativeAdInteractionListener ZAy;

    public qQ(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.ZAy = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.HFI
    public boolean ed() {
        return this.ZAy != null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.qQ.1
            @Override // java.lang.Runnable
            public void run() {
                if (qQ.this.ZAy != null) {
                    qQ.this.ZAy.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.HFI
    public void ZAy(PAGNativeAd pAGNativeAd) {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.qQ.2
            @Override // java.lang.Runnable
            public void run() {
                if (qQ.this.ZAy != null) {
                    qQ.this.ZAy.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.HFI
    public void ZAy() {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.qQ.3
            @Override // java.lang.Runnable
            public void run() {
                if (qQ.this.ZAy != null) {
                    qQ.this.ZAy.onAdDismissed();
                }
            }
        });
    }
}
