package com.bytedance.adsdk.ed.JXf.JXf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends pc {
    private Path CjQ;
    private int JEb;
    private int cMH;

    public cMH(com.bytedance.adsdk.ed.JEb jEb, ys ysVar, Context context) {
        super(jEb, ysVar);
        this.CjQ = null;
        this.JEb = -1;
        this.cMH = -1;
        if (((pc) this).qQ != null) {
            float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
            this.JEb = (int) (((pc) this).qQ.ZAy() * fZAy);
            this.cMH = (int) (((pc) this).qQ.ed() * fZAy);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.JEb, this.cMH);
            Path path = new Path();
            this.CjQ = path;
            float f5 = fZAy * 40.0f;
            path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        }
    }

    private static void ZAy(View view, int i7, int i9) {
        view.layout(0, 0, i7, i9);
        view.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.pc, com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        View viewZAy = this.ed.ZAy();
        if (this.JEb <= 0 || viewZAy == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        ZAy(i7);
        float fHFI = HFI();
        ZAy(viewZAy, this.JEb, this.cMH);
        viewZAy.setAlpha(fHFI);
        canvas.clipPath(this.CjQ);
        viewZAy.draw(canvas);
        canvas.restore();
    }
}
