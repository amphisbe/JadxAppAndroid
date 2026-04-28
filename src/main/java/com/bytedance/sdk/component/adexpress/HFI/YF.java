package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class YF extends View {
    private float CjQ;
    private long HFI;
    private Animator.AnimatorListener JEb;
    private ValueAnimator JXf;
    private float ZAy;
    private int cMH;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ValueAnimator f18167pc;
    private float qQ;
    private Paint ys;

    public YF(Context context, int i7) {
        super(context);
        this.HFI = 300L;
        this.qQ = 0.0f;
        this.cMH = i7;
        ZAy();
    }

    public void JXf() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.CjQ, 0.0f);
        this.f18167pc = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.HFI);
        this.f18167pc.setInterpolator(new LinearInterpolator());
        this.f18167pc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.YF.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                YF.this.qQ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                YF.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.JEb;
        if (animatorListener != null) {
            this.f18167pc.addListener(animatorListener);
        }
        this.f18167pc.start();
    }

    public void ed() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.CjQ);
        this.JXf = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.HFI);
        this.JXf.setInterpolator(new LinearInterpolator());
        this.JXf.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.YF.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                YF.this.qQ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                YF.this.invalidate();
            }
        });
        this.JXf.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.ZAy, this.ed, this.qQ, this.ys);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.ZAy = i7 / 2.0f;
        this.ed = i9 / 2.0f;
        this.CjQ = (float) (Math.hypot(i7, i9) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.JEb = animatorListener;
    }

    public void ZAy() {
        Paint paint = new Paint(1);
        this.ys = paint;
        paint.setStyle(Paint.Style.FILL);
        this.ys.setColor(this.cMH);
    }
}
