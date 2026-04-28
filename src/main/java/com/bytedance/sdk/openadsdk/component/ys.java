package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ys implements com.bytedance.sdk.openadsdk.ZAy.pc.ed {
    private final PAGAppOpenAdInteractionListener ZAy;
    private final AtomicBoolean ed = new AtomicBoolean(false);

    public ys(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.ZAy = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.pc.ed
    public void JXf() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.ed.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.ZAy) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.pc.ed
    public void ZAy() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.ZAy;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.pc.ed
    public void ed() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.ed.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.ZAy) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.ZAy;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }
}
