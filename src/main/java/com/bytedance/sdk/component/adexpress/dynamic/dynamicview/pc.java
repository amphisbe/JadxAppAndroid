package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class pc extends HFI {
    private int VN;
    ObjectAnimator ZAy;
    ObjectAnimator ed;
    private Runnable nZD;

    public pc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.VN = 0;
        this.nZD = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pc.1
            @Override // java.lang.Runnable
            public void run() {
                pc.this.ZAy();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt
    public void ed() {
        removeCallbacks(this.nZD);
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
        postDelayed(this.nZD, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy() {
        final View childAt = getChildAt(this.VN);
        final View childAt2 = getChildAt((this.VN + 1) % getChildCount());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(getChildAt(this.VN).getHeight() + this.CjQ)) / 2);
        this.ZAy = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.ZAy.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pc.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (childAt2.getHeight() + this.CjQ) / 2, 0.0f);
        this.ed = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        this.ed.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pc.3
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
                childAt2.setVisibility(0);
            }
        });
        this.ZAy.setDuration(500L);
        this.ed.setDuration(500L);
        this.ZAy.start();
        this.ed.start();
        int i7 = this.VN + 1;
        this.VN = i7;
        this.VN = i7 % getChildCount();
        postDelayed(this.nZD, 2000L);
    }
}
