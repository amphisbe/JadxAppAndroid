package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class gp extends HFI {
    private int VN;
    ObjectAnimator ZAy;
    ObjectAnimator ed;
    private Runnable lw;
    private boolean nZD;

    public gp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.VN = 0;
        this.nZD = false;
        this.lw = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gp.1
            @Override // java.lang.Runnable
            public void run() {
                gp.this.ZAy();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt
    public void ed() {
        removeCallbacks(this.lw);
        ObjectAnimator objectAnimator = this.ZAy;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.ZAy.cancel();
        }
        ObjectAnimator objectAnimator2 = this.ed;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.ed.cancel();
        }
        super.ed();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.CjQ - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i7 != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.lw, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy() {
        final View childAt;
        final View childAt2 = getChildAt(this.VN);
        int i7 = this.VN;
        if (i7 == 0) {
            this.nZD = false;
        }
        boolean z3 = i7 + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.VN + 1)).getChildCount() <= 0;
        if (this.TH.cMH().ys().ZAy() || !z3) {
            View childAt3 = z3 ? getChildAt((this.VN + 2) % getChildCount()) : getChildAt((this.VN + 1) % getChildCount());
            this.ZAy = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(getChildAt(this.VN).getHeight() + this.CjQ)) / 2);
            if (z3) {
                this.VN++;
            }
            childAt = childAt3;
        } else {
            this.nZD = true;
            childAt = getChildAt(this.VN - 1);
            this.ZAy = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (getChildAt(this.VN).getHeight() + this.CjQ) / 2);
        }
        this.ZAy.setInterpolator(new LinearInterpolator());
        this.ZAy.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.nZD) {
            this.ed = ObjectAnimator.ofFloat(childAt, "translationY", (-(childAt.getHeight() + this.CjQ)) / 2, 0.0f);
        } else {
            this.ed = ObjectAnimator.ofFloat(childAt, "translationY", (childAt.getHeight() + this.CjQ) / 2, 0.0f);
        }
        this.ed.setInterpolator(new LinearInterpolator());
        this.ed.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gp.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.ZAy.setDuration(500L);
        this.ed.setDuration(500L);
        this.ZAy.start();
        this.ed.start();
        if (this.nZD) {
            this.VN--;
        } else {
            int i9 = this.VN + 1;
            this.VN = i9;
            this.VN = i9 % getChildCount();
        }
        postDelayed(this.lw, 3000L);
    }
}
