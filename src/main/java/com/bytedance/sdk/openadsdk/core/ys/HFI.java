package com.bytedance.sdk.openadsdk.core.ys;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends FrameLayout {
    private boolean CjQ;
    private boolean HFI;
    private Drawable JXf;
    private int ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Drawable f18612pc;
    private ValueAnimator qQ;
    private Drawable ys;

    public HFI(Context context) {
        super(context);
        this.ZAy = 100;
    }

    private void ZAy() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.qQ = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.qQ.setRepeatCount(-1);
        this.qQ.setInterpolator(new LinearInterpolator());
        this.qQ.setRepeatMode(1);
        this.qQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ys.HFI.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                HFI.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.qQ.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.HFI = true;
        if (this.ys != null) {
            ZAy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.HFI = false;
        ValueAnimator valueAnimator = this.qQ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.qQ.removeAllUpdateListeners();
            this.qQ = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 0) {
            ValueAnimator valueAnimator = this.qQ;
            if (valueAnimator == null || this.CjQ) {
                return;
            }
            this.CjQ = true;
            valueAnimator.pause();
            return;
        }
        if (this.CjQ) {
            this.CjQ = false;
            ValueAnimator valueAnimator2 = this.qQ;
            if (valueAnimator2 != null) {
                valueAnimator2.resume();
            } else {
                ZAy();
            }
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.ys = drawable;
        setProgressDrawable(drawable);
        if (this.HFI && this.qQ == null) {
            ZAy();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(JEb.ZAy(this, layoutParams));
    }

    public void setMax(int i7) {
        this.ZAy = i7;
    }

    @Override // android.view.View
    public void setPadding(int i7, int i9, int i10, int i11) {
        super.setPaddingRelative(i7, i9, i10, i11);
    }

    public void setProgress(int i7) {
        this.ed = i7;
        Drawable drawable = this.JXf;
        if (drawable != null) {
            drawable.setLevel((int) ((i7 * 10000.0f) / this.ZAy));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.f18612pc = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.f18612pc;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i7 = 0; i7 < numberOfLayers; i7++) {
                Drawable drawable3 = ((LayerDrawable) this.f18612pc).getDrawable(i7);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.JXf = drawable3;
                }
            }
        }
        Drawable drawable4 = this.f18612pc;
        if (drawable4 instanceof RotateDrawable) {
            this.JXf = drawable4;
        }
    }

    public HFI(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ZAy = 100;
    }
}
