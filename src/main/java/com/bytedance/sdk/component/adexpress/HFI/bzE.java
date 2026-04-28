package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends FrameLayout {
    private TextView HFI;
    private pc JXf;
    private Context ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AnimatorSet f18170pc;
    private boolean ys;

    public bzE(Context context) {
        super(context);
        this.ys = true;
        this.ZAy = context;
        this.f18170pc = new AnimatorSet();
        JXf();
        pc();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.bzE.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bzE.this.ed.getLayoutParams();
                layoutParams.topMargin = ((int) ((bzE.this.JXf.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.ZAy, 20.0f));
                layoutParams.leftMargin = ((int) ((bzE.this.JXf.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.ZAy, 20.0f));
                layoutParams.bottomMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.getContext(), 5.0f) + ((-bzE.this.JXf.getMeasuredHeight()) / 2.0f));
                layoutParams.rightMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(bzE.this.getContext(), 5.0f) + ((-bzE.this.JXf.getMeasuredWidth()) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                bzE.this.ed.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.HFI.setText(str);
    }

    public void setGuideTextColor(int i7) {
        this.HFI.setTextColor(i7);
    }

    private void JXf() {
        this.JXf = new pc(this.ZAy);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 20.0f);
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 20.0f);
        layoutParams.leftMargin = iZAy;
        layoutParams.setMarginStart(iZAy);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.JXf, layoutParams);
        this.JXf.ZAy();
        this.ed = new ImageView(this.ZAy);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f));
        this.ed.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_hand"));
        addView(this.ed, layoutParams2);
        TextView textView = new TextView(this.ZAy);
        this.HFI = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 10.0f);
        addView(this.HFI, layoutParams3);
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ed, "scaleX", 1.0f, 0.8f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.bzE.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (bzE.this.ys) {
                    bzE.this.JXf.ZAy();
                    bzE.this.JXf.setAlpha(1.0f);
                } else {
                    bzE.this.JXf.ed();
                    bzE.this.JXf.setAlpha(0.0f);
                }
                bzE.this.ys = !r2.ys;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bzE.this.ed, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                bzE.this.ed.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ed, "scaleY", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f18170pc.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void ed() {
        AnimatorSet animatorSet = this.f18170pc;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.ed();
        }
    }

    public void ZAy() {
        this.f18170pc.start();
    }
}
