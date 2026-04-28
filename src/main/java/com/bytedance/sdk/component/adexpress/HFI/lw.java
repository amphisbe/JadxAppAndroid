package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class lw extends RelativeLayout {
    private AnimatorSet CjQ;
    private AnimatorSet HFI;
    private AnimatorSet JEb;
    private ImageView JXf;
    private ImageView ZAy;
    private String cMH;
    private ImageView ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TextView f18174pc;
    private AnimatorSet qQ;
    private TextView ys;

    public lw(Context context) {
        super(context);
        this.HFI = new AnimatorSet();
        this.qQ = new AnimatorSet();
        this.CjQ = new AnimatorSet();
        this.JEb = new AnimatorSet();
        this.par = 100;
        ZAy(context);
    }

    public void JXf() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ZAy, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ZAy, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.ZAy, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), -this.par));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.par));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.lw.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (lw.this.JXf != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) lw.this.JXf.getLayoutParams();
                    layoutParams.height = num.intValue();
                    lw.this.JXf.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.ed, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.ed, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.ed, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.ed, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.ed, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), -this.par));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.qQ.setDuration(50L);
        this.JEb.setDuration(1500L);
        this.CjQ.setDuration(50L);
        this.qQ.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.CjQ.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.JEb.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.HFI.playSequentially(this.CjQ, this.JEb, this.qQ);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.HFI;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ed();
    }

    public void setGuideText(String str) {
        TextView textView = this.f18174pc;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.ys != null) {
            if (TextUtils.isEmpty(str)) {
                this.ys.setText("");
            } else {
                this.ys.setText(str);
            }
        }
    }

    public void ZAy(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.pc.ZAy();
        }
        if ("5".equals(this.cMH)) {
            addView(com.bytedance.sdk.component.adexpress.JXf.ZAy.HFI(context));
            this.par = (int) (((double) this.par) * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.JXf.ZAy.ys(context));
        }
        this.ZAy = (ImageView) findViewById(2097610734);
        this.ed = (ImageView) findViewById(2097610735);
        this.f18174pc = (TextView) findViewById(2097610730);
        this.JXf = (ImageView) findViewById(2097610733);
        this.ys = (TextView) findViewById(2097610731);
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
            AnimatorSet animatorSet3 = this.qQ;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.JEb;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public lw(Context context, String str) {
        super(context);
        this.HFI = new AnimatorSet();
        this.qQ = new AnimatorSet();
        this.CjQ = new AnimatorSet();
        this.JEb = new AnimatorSet();
        this.par = 100;
        setClipChildren(false);
        this.cMH = str;
        ZAy(context);
    }

    public void ZAy() {
        JXf();
        this.HFI.start();
        this.HFI.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.HFI.lw.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                lw.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.lw.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        lw.this.HFI.start();
                    }
                }, 200L);
            }
        });
    }
}
