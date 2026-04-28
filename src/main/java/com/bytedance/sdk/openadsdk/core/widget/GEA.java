package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends com.bytedance.sdk.openadsdk.core.ys.CjQ {
    private int JXf;
    private Paint ZAy;
    private RectF ed;

    public GEA(Context context) {
        this(context, null);
    }

    private void ZAy() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ZAy.setColor(Color.parseColor("#99333333"));
        this.ZAy.setAntiAlias(true);
        this.ZAy.setStrokeWidth(0.0f);
        this.ed = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.ed;
        float f5 = rectF.bottom;
        canvas.drawRoundRect(rectF, f5 / 2.0f, f5 / 2.0f, this.ZAy);
        canvas.translate((this.ed.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.CjQ, android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.ed.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int iMeasureText = (int) getPaint().measureText("00");
        this.JXf = iMeasureText;
        if (measuredWidth < iMeasureText) {
            measuredWidth = iMeasureText;
        }
        int i10 = ((measuredHeight / 2) * 2) + measuredWidth;
        setMeasuredDimension(i10, measuredHeight);
        this.ed.set(0.0f, 0.0f, i10, measuredHeight);
    }

    public GEA(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GEA(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.JXf = 0;
        ZAy();
    }
}
