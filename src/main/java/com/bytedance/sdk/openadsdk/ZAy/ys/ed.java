package com.bytedance.sdk.openadsdk.ZAy.ys;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ed implements PAGRewardedAdLoadListener {
    private final PAGRewardedAdLoadListener ZAy;

    public ed(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.ZAy = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ys.ed.1
            @Override // java.lang.Runnable
            public void run() {
                if (ed.this.ZAy != null) {
                    ed.this.ZAy.onError(i7, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ys.ed.2
            @Override // java.lang.Runnable
            public void run() {
                if (ed.this.ZAy != null) {
                    ed.this.ZAy.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }
}
