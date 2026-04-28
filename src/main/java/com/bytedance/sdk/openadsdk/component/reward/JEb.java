package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements com.bytedance.sdk.openadsdk.ZAy.ys.ZAy {
    private final AtomicBoolean JXf;
    private final PAGRewardedAdInteractionListener ZAy;
    private final PAGRewardedAdInteractionCallback ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicBoolean f18418pc;
    private final AtomicBoolean ys;

    public JEb(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.JXf = new AtomicBoolean(false);
        this.f18418pc = new AtomicBoolean(false);
        this.ys = new AtomicBoolean(false);
        this.ZAy = pAGRewardedAdInteractionListener;
        this.ed = null;
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ys.ZAy
    public void ZAy() {
        if (this.JXf.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ZAy;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdShowed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ed;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdShowed();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ys.ZAy
    public void ed() {
        if (this.f18418pc.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ZAy;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdDismissed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ed;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdDismissed();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ZAy;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ed;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ys.ZAy
    public void ZAy(boolean z3, int i7, String str, int i9, String str2) {
        if (this.ys.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ZAy;
            if (pAGRewardedAdInteractionListener != null) {
                if (z3) {
                    pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i7, str));
                    return;
                } else {
                    pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i9, str2);
                    return;
                }
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ed;
            if (pAGRewardedAdInteractionCallback != null) {
                if (z3) {
                    pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i7, str));
                } else {
                    pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i9, str2));
                }
            }
        }
    }

    public JEb(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.JXf = new AtomicBoolean(false);
        this.f18418pc = new AtomicBoolean(false);
        this.ys = new AtomicBoolean(false);
        this.ed = pAGRewardedAdInteractionCallback;
        this.ZAy = null;
    }
}
