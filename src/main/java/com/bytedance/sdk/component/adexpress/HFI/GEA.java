package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends FrameLayout {
    private hjQ JXf;
    private Context ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AnimatorSet f18160pc;
    private boolean ys;

    public GEA(Context context) {
        super(context);
        this.ys = true;
        this.ZAy = context;
        this.f18160pc = new AnimatorSet();
        JXf();
        pc();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.GEA.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) GEA.this.ed.getLayoutParams();
                layoutParams.topMargin = (int) ((GEA.this.JXf.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(GEA.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((GEA.this.JXf.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(GEA.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(GEA.this.getContext(), 5.0f) + ((-GEA.this.JXf.getMeasuredHeight()) / 2.0f));
                layoutParams.rightMargin = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(GEA.this.getContext(), 5.0f) + ((-GEA.this.JXf.getMeasuredWidth()) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                GEA.this.ed.setLayoutParams(layoutParams);
            }
        });
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ed, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.GEA.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (GEA.this.ys) {
                    GEA.this.JXf.ZAy();
                }
                GEA.this.ys = !r2.ys;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(GEA.this.ed, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                GEA.this.ed.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ed, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f18160pc.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void JXf() {
        this.JXf = new hjQ(this.ZAy);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 40.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.JXf, layoutParams);
        this.ed = new ImageView(this.ZAy);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 62.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 62.0f));
        layoutParams2.gravity = 16;
        this.ed.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.ZAy, "tt_splash_hand"));
        addView(this.ed, layoutParams2);
    }

    public void ed() {
        AnimatorSet animatorSet = this.f18160pc;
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
        this.f18160pc.start();
    }
}
