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
public class NJ extends FrameLayout {
    private TextView HFI;
    private hjQ JXf;
    private Context ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AnimatorSet f18163pc;
    private boolean ys;

    public NJ(Context context) {
        super(context);
        this.ys = true;
        this.ZAy = context;
        this.f18163pc = new AnimatorSet();
        JXf();
        pc();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.NJ.1
            @Override // java.lang.Runnable
            public void run() {
                int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.ZAy, 50.0f);
                int iZAy2 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.ZAy, 50.0f);
                if (NJ.this.JXf.getMeasuredHeight() > 0) {
                    iZAy = NJ.this.JXf.getMeasuredHeight();
                }
                if (NJ.this.JXf.getMeasuredWidth() > 0) {
                    iZAy2 = NJ.this.JXf.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) NJ.this.ed.getLayoutParams();
                layoutParams.topMargin = ((int) ((iZAy / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.ZAy, 40.0f));
                layoutParams.leftMargin = ((int) ((iZAy2 / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.ZAy, 20.0f));
                layoutParams.bottomMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.getContext(), 5.0f) + ((-iZAy) / 2.0f));
                layoutParams.rightMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(NJ.this.getContext(), 5.0f) + ((-iZAy2) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                NJ.this.ed.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.HFI.setVisibility(0);
        this.HFI.setText(str);
    }

    public void setGuideTextColor(int i7) {
        this.HFI.setTextColor(i7);
    }

    private void JXf() {
        this.JXf = new hjQ(this.ZAy);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 50.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 40.0f);
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 20.0f);
        layoutParams.leftMargin = iZAy;
        layoutParams.setMarginStart(iZAy);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.JXf, layoutParams);
        this.ed = new ImageView(this.ZAy);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 78.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 78.0f));
        this.ed.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_hand"));
        addView(this.ed, layoutParams2);
        TextView textView = new TextView(this.ZAy);
        this.HFI = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 10.0f);
        addView(this.HFI, layoutParams3);
        this.HFI.setVisibility(8);
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ed, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.NJ.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (NJ.this.ys) {
                    NJ.this.JXf.ZAy();
                }
                NJ.this.ys = !r2.ys;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(NJ.this.ed, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                NJ.this.ed.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ed, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f18163pc.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void ed() {
        AnimatorSet animatorSet = this.f18163pc;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        hjQ hjq = this.JXf;
        if (hjq != null) {
            hjq.ed();
        }
        ImageView imageView = this.ed;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void ZAy() {
        this.f18163pc.start();
    }
}
