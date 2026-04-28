package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class hjQ extends View {
    private static int JXf = 50;
    private Paint ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ObjectAnimator f18173pc;

    public hjQ(Context context) {
        this(context, null);
    }

    private void JXf() {
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setAntiAlias(true);
        this.ZAy.setColor(Color.parseColor("#FFFFFFFF"));
        this.ZAy.setStyle(Paint.Style.STROKE);
        this.ZAy.setStrokeWidth(18.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        this.f18173pc = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(200L);
    }

    public void ed() {
        clearAnimation();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.ZAy.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.ed, this.ZAy);
    }

    public hjQ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public hjQ(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ed = 10;
        JXf();
    }

    public void ZAy() {
        int iMin = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        JXf = iMin;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(10, iMin);
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        valueAnimatorOfInt.setDuration(800L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.hjQ.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                hjQ.this.ed = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hjQ.this.invalidate();
            }
        });
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.hjQ.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                hjQ.this.f18173pc.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                hjQ.this.setVisibility(0);
                hjQ.this.setAlpha(1.0f);
            }
        });
        valueAnimatorOfInt.start();
    }
}
