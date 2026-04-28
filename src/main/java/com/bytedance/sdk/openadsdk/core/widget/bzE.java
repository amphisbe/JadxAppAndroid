package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends com.bytedance.sdk.openadsdk.core.ys.pc {
    private Paint ZAy;
    private RectF ed;

    public bzE(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ZAy.setColor(Color.parseColor("#99333333"));
        this.ZAy.setAntiAlias(true);
        this.ZAy.setStrokeWidth(0.0f);
        this.ed = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.ed;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.ZAy);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.pc, android.widget.ImageView, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (this.ed.right == getMeasuredWidth() && this.ed.bottom == getMeasuredHeight()) {
            return;
        }
        this.ed.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
