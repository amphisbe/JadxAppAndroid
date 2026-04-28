package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ss.ttm.player.MediaFormat;

/* JADX INFO: loaded from: classes.dex */
public class ed extends FrameLayout {
    private int CjQ;
    private View HFI;
    private int JEb;
    private boolean JXf;
    private AnimatorSet ZAy;
    private Context cMH;
    private ObjectAnimator ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private View f18172pc;
    private ImageView qQ;
    private View ys;

    public ed(Context context, int i7, int i9) {
        super(context);
        this.JXf = false;
        this.ZAy = new AnimatorSet();
        this.CjQ = i7;
        this.JEb = i9;
        this.cMH = context;
        JXf();
        pc();
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f18172pc, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f18172pc, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.ys, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.ys, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.HFI, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.HFI, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.qQ, MediaFormat.KEY_ROTATION, 0.0f, -20.0f, 0.0f);
        this.ed = objectAnimatorOfFloat7;
        objectAnimatorOfFloat7.setDuration(1000L);
        this.ZAy.setDuration(1500L);
        this.ZAy.setInterpolator(new AccelerateDecelerateInterpolator());
        this.ZAy.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        this.ZAy.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.ed.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ed.this.JXf = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ed.this.JXf) {
                    return;
                }
                ed.this.ed.start();
                ed.this.ZAy.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void JXf() {
        View view = new View(this.cMH);
        this.f18172pc = view;
        view.setBackground(ZAy("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((double) this.CjQ) * 0.45d), (int) (((double) this.JEb) * 0.45d));
        layoutParams.gravity = 17;
        this.f18172pc.setLayoutParams(layoutParams);
        addView(this.f18172pc);
        View view2 = new View(this.cMH);
        this.ys = view2;
        view2.setBackground(ZAy("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) this.CjQ) * 0.25d), (int) (((double) this.JEb) * 0.25d));
        layoutParams2.gravity = 17;
        this.ys.setLayoutParams(layoutParams2);
        addView(this.ys);
        View view3 = new View(this.cMH);
        this.HFI = view3;
        view3.setBackground(ZAy("#807BBEFF", "#FF7BBEFF"));
        int i7 = this.CjQ;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) i7) * 0.25d), (int) (((double) i7) * 0.25d));
        layoutParams3.gravity = 17;
        this.HFI.setLayoutParams(layoutParams3);
        addView(this.HFI);
        ImageView imageView = new ImageView(this.cMH);
        this.qQ = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_blue_hand"));
        this.qQ.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (((double) this.CjQ) * 0.62d), (int) (((double) this.JEb) * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.qQ.setLayoutParams(layoutParams4);
        addView(this.qQ);
    }

    public void ed() {
        this.JXf = true;
        ObjectAnimator objectAnimator = this.ed;
        if (objectAnimator == null || this.ZAy == null) {
            return;
        }
        objectAnimator.cancel();
        this.ZAy.cancel();
    }

    private GradientDrawable ZAy(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void ZAy() {
        this.JXf = false;
        ObjectAnimator objectAnimator = this.ed;
        if (objectAnimator == null || this.ZAy == null) {
            return;
        }
        objectAnimator.start();
        this.ZAy.start();
    }
}
