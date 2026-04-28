package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class GEA {
    private com.bytedance.sdk.openadsdk.core.widget.qQ HFI;
    private final Context JXf;
    com.bytedance.sdk.openadsdk.core.widget.CjQ ZAy;
    private final hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f18429pc;
    private AnimatorSet qQ;
    private final ZAy ys;

    public GEA(ZAy zAy) {
        this.JXf = zAy.bE;
        this.ed = zAy.ed;
        this.f18429pc = zAy.Al;
        this.ys = zAy;
    }

    public void JXf() {
        AnimatorSet animatorSet = this.qQ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void ZAy() {
        try {
            if (Ztl.JXf(this.ed)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.qQ qQVar = new com.bytedance.sdk.openadsdk.core.widget.qQ(this.JXf);
            this.HFI = qQVar;
            this.ZAy = qQVar.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.ys.CjQ downloadButton = this.HFI.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.ys.Ztl.ys());
            }
            this.HFI.ZAy(this.ed, this.f18429pc);
        } catch (Throwable unused) {
        }
    }

    public void ed() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.GEA.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.CjQ cjQ = GEA.this.ZAy;
                if (cjQ != null) {
                    cjQ.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.GEA.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.CjQ cjQ = GEA.this.ZAy;
                if (cjQ != null) {
                    cjQ.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.qQ = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.qQ.start();
    }

    public View pc() {
        return this.HFI;
    }
}
