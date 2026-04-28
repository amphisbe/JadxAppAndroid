package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class blP extends Drawable {
    private int JXf;
    private Paint ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private RectF f18209pc;

    public blP(int i7, int i9) {
        this.JXf = i7;
        this.ed = i9;
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setColor(0);
        this.ZAy.setAntiAlias(true);
        this.ZAy.setShadowLayer(i9, 0.0f, 0.0f, -16777216);
        this.ZAy.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.f18209pc;
        int i7 = this.JXf;
        canvas.drawRoundRect(rectF, i7, i7, this.ZAy);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.ZAy.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i7, int i9, int i10, int i11) {
        super.setBounds(i7, i9, i10, i11);
        int i12 = this.ed;
        this.f18209pc = new RectF(i7 + i12, i9 + i12, i10 - i12, i11 - i12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ZAy.setColorFilter(colorFilter);
    }
}
