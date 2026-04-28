package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class par extends View {
    private float JXf;
    private final Paint ZAy;
    private float ed;

    public par(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f5 = this.JXf;
        if (f5 > 0.0f) {
            float f10 = this.ed;
            canvas.drawLine(0.0f, f10, f5, f10, this.ZAy);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        float f5 = i9;
        this.ed = (1.0f * f5) / 2.0f;
        this.ZAy.setStrokeWidth(f5);
    }

    public void setProgress(float f5) {
        this.JXf = getWidth() * f5;
        invalidate();
    }
}
