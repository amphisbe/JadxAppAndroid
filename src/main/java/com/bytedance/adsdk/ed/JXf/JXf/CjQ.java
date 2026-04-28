package com.bytedance.adsdk.ed.JXf.JXf;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends ZAy {
    private final Paint CjQ;
    private final float[] JEb;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> QgL;
    private final Path cMH;
    private final ys par;
    private final RectF qQ;

    public CjQ(com.bytedance.adsdk.ed.JEb jEb, ys ysVar) {
        super(jEb, ysVar);
        this.qQ = new RectF();
        com.bytedance.adsdk.ed.ZAy.ZAy zAy = new com.bytedance.adsdk.ed.ZAy.ZAy();
        this.CjQ = zAy;
        this.JEb = new float[8];
        this.cMH = new Path();
        this.par = ysVar;
        zAy.setAlpha(0);
        zAy.setStyle(Paint.Style.FILL);
        zAy.setColor(ysVar.NJ());
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        super.ZAy(rectF, matrix, z3);
        this.qQ.set(0.0f, 0.0f, this.par.YF(), this.par.uLe());
        this.ZAy.mapRect(this.qQ);
        rectF.set(this.qQ);
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        super.ed(canvas, matrix, i7);
        int iAlpha = Color.alpha(this.par.NJ());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.f17134pc.ZAy() == null ? 100 : this.f17134pc.ZAy().qQ().intValue())) / 100.0f) * (i7 / 255.0f) * 255.0f);
        this.CjQ.setAlpha(iIntValue);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.QgL;
        if (zAy != null) {
            this.CjQ.setColorFilter(zAy.qQ());
        }
        if (iIntValue > 0) {
            float[] fArr = this.JEb;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.par.YF();
            float[] fArr2 = this.JEb;
            fArr2[3] = 0.0f;
            fArr2[4] = this.par.YF();
            this.JEb[5] = this.par.uLe();
            float[] fArr3 = this.JEb;
            fArr3[6] = 0.0f;
            fArr3[7] = this.par.uLe();
            matrix.mapPoints(this.JEb);
            this.cMH.reset();
            Path path = this.cMH;
            float[] fArr4 = this.JEb;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.cMH;
            float[] fArr5 = this.JEb;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.cMH;
            float[] fArr6 = this.JEb;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.cMH;
            float[] fArr7 = this.JEb;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.cMH;
            float[] fArr8 = this.JEb;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.cMH.close();
            canvas.drawPath(this.cMH, this.CjQ);
        }
    }
}
