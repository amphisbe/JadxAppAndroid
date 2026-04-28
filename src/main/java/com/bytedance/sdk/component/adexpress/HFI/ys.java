package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class ys extends FrameLayout {
    private ImageView ZAy;
    private AnimatorSet ed;

    public ys(Context context) {
        super(context);
        JXf();
        pc();
    }

    private void JXf() {
        ImageView imageView = new ImageView(getContext());
        this.ZAy = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_white_hand"));
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iZAy, iZAy);
        layoutParams.gravity = 17;
        addView(this.ZAy, layoutParams);
    }

    private void pc() {
        this.ed = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ZAy, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ZAy, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.ed.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void ZAy() {
        AnimatorSet animatorSet = this.ed;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void ed() {
        AnimatorSet animatorSet = this.ed;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
