package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements par, ys, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> CjQ;
    private final boolean HFI;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> JEb;
    private final Paint JXf;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> QgL;
    private com.bytedance.adsdk.ed.ZAy.ed.JXf TH;
    float ZAy;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> cMH;
    private final Path ed;
    private final com.bytedance.adsdk.ed.JEb par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.JXf.ZAy f17174pc;
    private final List<TH> qQ;
    private final String ys;

    public qQ(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.GEA gea) {
        Path path = new Path();
        this.ed = path;
        this.JXf = new com.bytedance.adsdk.ed.ZAy.ZAy(1);
        this.qQ = new ArrayList();
        this.f17174pc = zAy;
        this.ys = gea.ZAy();
        this.HFI = gea.ys();
        this.par = jEb;
        if (zAy.cMH() != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = zAy.cMH().ZAy().ZAy();
            this.QgL = ZAy;
            ZAy.ZAy(this);
            zAy.ZAy(this.QgL);
        }
        if (zAy.par() != null) {
            this.TH = new com.bytedance.adsdk.ed.ZAy.ed.JXf(this, zAy, zAy.par());
        }
        if (gea.ed() == null || gea.JXf() == null) {
            this.CjQ = null;
            this.JEb = null;
            return;
        }
        path.setFillType(gea.pc());
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy2 = gea.ed().ZAy();
        this.CjQ = ZAy2;
        ZAy2.ZAy(this);
        zAy.ZAy(ZAy2);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy3 = gea.JXf().ZAy();
        this.JEb = ZAy3;
        ZAy3.ZAy(this);
        zAy.ZAy(ZAy3);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.par.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            JXf jXf = list2.get(i7);
            if (jXf instanceof TH) {
                this.qQ.add((TH) jXf);
            }
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        if (this.HFI) {
            return;
        }
        com.bytedance.adsdk.ed.ys.ZAy("FillContent#draw");
        this.JXf.setColor((com.bytedance.adsdk.ed.HFI.ys.ZAy((int) ((((i7 / 255.0f) * this.JEb.qQ().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.ed.ZAy.ed.ed) this.CjQ).JEb() & 16777215));
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.cMH;
        if (zAy != null) {
            this.JXf.setColorFilter(zAy.qQ());
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy2 = this.QgL;
        if (zAy2 != null) {
            float fFloatValue = zAy2.qQ().floatValue();
            if (fFloatValue == 0.0f) {
                this.JXf.setMaskFilter(null);
            } else if (fFloatValue != this.ZAy) {
                this.JXf.setMaskFilter(this.f17174pc.ed(fFloatValue));
            }
            this.ZAy = fFloatValue;
        }
        com.bytedance.adsdk.ed.ZAy.ed.JXf jXf = this.TH;
        if (jXf != null) {
            jXf.ZAy(this.JXf);
        }
        this.ed.reset();
        for (int i9 = 0; i9 < this.qQ.size(); i9++) {
            this.ed.addPath(this.qQ.get(i9).pc(), matrix);
        }
        canvas.drawPath(this.ed, this.JXf);
        com.bytedance.adsdk.ed.ys.ed("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        this.ed.reset();
        for (int i7 = 0; i7 < this.qQ.size(); i7++) {
            this.ed.addPath(this.qQ.get(i7).pc(), matrix);
        }
        this.ed.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
