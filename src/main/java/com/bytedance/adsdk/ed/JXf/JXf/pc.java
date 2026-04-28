package com.bytedance.adsdk.ed.JXf.JXf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    private final Paint CjQ;
    private final Rect JEb;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Bitmap, Bitmap> QgL;
    private final Rect cMH;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> par;
    protected final com.bytedance.adsdk.ed.cMH qQ;

    public pc(com.bytedance.adsdk.ed.JEb jEb, ys ysVar) {
        super(jEb, ysVar);
        this.CjQ = new com.bytedance.adsdk.ed.ZAy.ZAy(3);
        this.JEb = new Rect();
        this.cMH = new Rect();
        this.qQ = jEb.HFI(ysVar.qQ());
    }

    private Bitmap QgL() {
        Bitmap bitmapQQ;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Bitmap, Bitmap> zAy = this.QgL;
        if (zAy != null && (bitmapQQ = zAy.qQ()) != null) {
            return bitmapQQ;
        }
        Bitmap bitmapYs = this.ed.ys(this.JXf.qQ());
        if (bitmapYs != null) {
            return bitmapYs;
        }
        com.bytedance.adsdk.ed.cMH cmh = this.qQ;
        if (cmh != null) {
            return cmh.par();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        super.ZAy(rectF, matrix, z3);
        if (this.qQ != null) {
            float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
            rectF.set(0.0f, 0.0f, this.qQ.ZAy() * fZAy, this.qQ.ed() * fZAy);
            this.ZAy.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        super.ed(canvas, matrix, i7);
        Bitmap bitmapQgL = QgL();
        if (bitmapQgL == null || bitmapQgL.isRecycled() || this.qQ == null) {
            return;
        }
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
        this.CjQ.setAlpha(i7);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.par;
        if (zAy != null) {
            this.CjQ.setColorFilter(zAy.qQ());
        }
        canvas.save();
        canvas.concat(matrix);
        this.JEb.set(0, 0, bitmapQgL.getWidth(), bitmapQgL.getHeight());
        if (this.ed.ys()) {
            this.cMH.set(0, 0, (int) (this.qQ.ZAy() * fZAy), (int) (this.qQ.ed() * fZAy));
        } else {
            this.cMH.set(0, 0, (int) (bitmapQgL.getWidth() * fZAy), (int) (bitmapQgL.getHeight() * fZAy));
        }
        canvas.drawBitmap(bitmapQgL, this.JEb, this.cMH, this.CjQ);
        canvas.restore();
    }
}
