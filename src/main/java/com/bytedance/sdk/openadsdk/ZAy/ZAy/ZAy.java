package com.bytedance.sdk.openadsdk.ZAy.ZAy;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener ZAy;

    public ZAy(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.ZAy = pAGBannerAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                ZAy.this.ZAy.onError(i7, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy.2
            @Override // java.lang.Runnable
            public void run() {
                ZAy.this.ZAy.onAdLoaded(pAGBannerAd);
            }
        });
    }
}
