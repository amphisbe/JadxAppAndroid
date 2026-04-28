package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends View {
    private int CjQ;
    private int HFI;
    private final RectF JXf;
    private int ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Paint f18161pc;
    private Paint qQ;
    private Paint ys;

    public JEb(Context context) {
        super(context);
        this.JXf = new RectF();
        ZAy();
    }

    private void ZAy() {
        Paint paint = new Paint();
        this.f18161pc = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.qQ = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.ys = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.JXf;
        int i7 = this.HFI;
        canvas.drawRoundRect(rectF, i7, i7, this.ys);
        RectF rectF2 = this.JXf;
        int i9 = this.HFI;
        canvas.drawRoundRect(rectF2, i9, i9, this.f18161pc);
        int i10 = this.ZAy;
        int i11 = this.ed;
        canvas.drawLine(i10 * 0.3f, i11 * 0.3f, i10 * 0.7f, i11 * 0.7f, this.qQ);
        int i12 = this.ZAy;
        int i13 = this.ed;
        canvas.drawLine(i12 * 0.7f, i13 * 0.3f, i12 * 0.3f, i13 * 0.7f, this.qQ);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.ZAy = i7;
        this.ed = i9;
        RectF rectF = this.JXf;
        int i12 = this.CjQ;
        rectF.set(i12, i12, i7 - i12, i9 - i12);
    }

    public void setBgColor(int i7) {
        this.ys.setStyle(Paint.Style.FILL);
        this.ys.setColor(i7);
    }

    public void setDislikeColor(int i7) {
        this.qQ.setColor(i7);
    }

    public void setDislikeWidth(int i7) {
        this.qQ.setStrokeWidth(i7);
    }

    public void setRadius(int i7) {
        this.HFI = i7;
    }

    public void setStrokeColor(int i7) {
        this.f18161pc.setStyle(Paint.Style.STROKE);
        this.f18161pc.setColor(i7);
    }

    public void setStrokeWidth(int i7) {
        this.f18161pc.setStrokeWidth(i7);
        this.CjQ = i7;
    }
}
