package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class uLe extends View {
    private int HFI;
    private RectF JXf;
    private Context ZAy;
    private Paint ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18178pc;
    private boolean qQ;
    private ValueAnimator ys;

    public uLe(Context context) {
        super(context);
        this.HFI = 1500;
        this.ZAy = context;
        Paint paint = new Paint();
        this.ed = paint;
        paint.setAntiAlias(true);
        this.ed.setStyle(Paint.Style.STROKE);
        this.ed.setStrokeWidth(10.0f);
        this.ed.setColor(Color.parseColor("#80FFFFFF"));
        this.JXf = new RectF();
    }

    public void JXf() {
        this.qQ = true;
        invalidate();
    }

    public void ed() {
        ValueAnimator valueAnimator = this.ys;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.qQ) {
            return;
        }
        canvas.drawArc(this.JXf, 270.0f, this.f18178pc, false, this.ed);
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i9);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.JXf.set(5.0f, 5.0f, i7 - 5, i9 - 5);
    }

    public void setDuration(int i7) {
        this.HFI = i7;
    }

    public void ZAy() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.ys = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.HFI);
        this.ys.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.uLe.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                uLe.this.f18178pc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uLe.this.requestLayout();
            }
        });
        this.ys.start();
    }
}
