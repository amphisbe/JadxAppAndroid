package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener ZAy;

    public qQ(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.ZAy = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.ZAy != null) {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.qQ.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = qQ.this.ZAy;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public void onError(final int i7, final String str) {
        if (this.ZAy != null) {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.qQ.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = qQ.this.ZAy;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i7, str);
                    }
                }
            });
        }
    }
}
