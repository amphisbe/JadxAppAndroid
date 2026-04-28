package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class nZD extends FrameLayout {
    private AnimatorSet CjQ;
    private AnimatorSet HFI;
    private AnimatorSet JEb;
    private ImageView JXf;
    private Context ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ImageView f18175pc;
    private AnimatorSet qQ;
    private TextView ys;

    public nZD(Context context) {
        super(context);
        this.HFI = new AnimatorSet();
        this.qQ = new AnimatorSet();
        this.CjQ = new AnimatorSet();
        this.JEb = new AnimatorSet();
        this.ZAy = context;
        JXf();
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
    }

    public void setGuideText(String str) {
        this.ys.setText(str);
    }

    private void JXf() {
        ImageView imageView = new ImageView(this.ZAy);
        this.f18175pc = imageView;
        imageView.setBackgroundResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 30.0f);
        addView(this.f18175pc, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.ZAy);
        this.JXf = imageView2;
        imageView2.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 50.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 30.0f);
        addView(this.JXf, layoutParams2);
        ImageView imageView3 = new ImageView(this.ZAy);
        this.ed = imageView3;
        imageView3.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 30.0f);
        addView(this.ed, layoutParams3);
        TextView textView = new TextView(this.ZAy);
        this.ys = textView;
        textView.setTextColor(-1);
        this.ys.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.ys, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.nZD.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) nZD.this.ed.getLayoutParams();
                layoutParams5.topMargin = (int) ((nZD.this.JXf.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(nZD.this.getContext(), 7.0f));
                int iZAy = (-nZD.this.JXf.getMeasuredWidth()) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(nZD.this.ZAy, 30.0f));
                layoutParams5.leftMargin = iZAy;
                layoutParams5.setMarginStart(iZAy);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                nZD.this.ed.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) nZD.this.f18175pc.getLayoutParams();
                layoutParams6.topMargin = (int) ((nZD.this.JXf.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(nZD.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((nZD.this.JXf.getMeasuredWidth() / 2.0f) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(nZD.this.ZAy, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                nZD.this.f18175pc.setLayoutParams(layoutParams6);
            }
        });
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ed, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.JXf, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.JXf, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f18175pc, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        this.CjQ.setDuration(300L);
        this.CjQ.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.ed, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 90.0f));
        objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 90.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.nZD.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nZD.this.f18175pc.getLayoutParams();
                layoutParams.width = num.intValue();
                nZD.this.f18175pc.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.JXf, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 90.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.JEb.setDuration(1500L);
        this.JEb.playTogether(objectAnimatorOfFloat5, valueAnimatorOfInt, objectAnimatorOfFloat6);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.ed, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f18175pc, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        this.qQ.setDuration(50L);
        this.qQ.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
        this.HFI.playSequentially(this.CjQ, this.JEb, this.qQ);
    }

    public void ZAy() {
        pc();
        this.HFI.start();
        this.HFI.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.HFI.nZD.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                nZD.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.nZD.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        nZD.this.HFI.start();
                    }
                }, 200L);
            }
        });
    }

    public void ed() {
        try {
            AnimatorSet animatorSet = this.HFI;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.CjQ;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.JEb;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.qQ;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
