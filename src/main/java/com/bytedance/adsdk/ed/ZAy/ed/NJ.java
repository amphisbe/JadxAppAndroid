package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class NJ {
    private ZAy<com.bytedance.adsdk.ed.qQ.JXf, com.bytedance.adsdk.ed.qQ.JXf> CjQ;
    private ZAy<PointF, PointF> HFI;
    private ZAy<Float, Float> JEb;
    private final Matrix JXf;
    private pc QgL;
    private ZAy<?, Float> TH;
    private final Matrix ZAy = new Matrix();
    private ZAy<?, Float> bzE;
    private ZAy<Integer, Integer> cMH;
    private final Matrix ed;
    private pc par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Matrix f17177pc;
    private ZAy<?, PointF> qQ;
    private final float[] ys;

    public NJ(com.bytedance.adsdk.ed.JXf.ZAy.QgL qgL) {
        this.HFI = qgL.ZAy() == null ? null : qgL.ZAy().ZAy();
        this.qQ = qgL.ed() == null ? null : qgL.ed().ZAy();
        this.CjQ = qgL.JXf() == null ? null : qgL.JXf().ZAy();
        this.JEb = qgL.pc() == null ? null : qgL.pc().ZAy();
        pc pcVar = qgL.CjQ() == null ? null : (pc) qgL.CjQ().ZAy();
        this.par = pcVar;
        if (pcVar != null) {
            this.ed = new Matrix();
            this.JXf = new Matrix();
            this.f17177pc = new Matrix();
            this.ys = new float[9];
        } else {
            this.ed = null;
            this.JXf = null;
            this.f17177pc = null;
            this.ys = null;
        }
        this.QgL = qgL.JEb() == null ? null : (pc) qgL.JEb().ZAy();
        if (qgL.ys() != null) {
            this.cMH = qgL.ys().ZAy();
        }
        if (qgL.HFI() != null) {
            this.TH = qgL.HFI().ZAy();
        } else {
            this.TH = null;
        }
        if (qgL.qQ() != null) {
            this.bzE = qgL.qQ().ZAy();
        } else {
            this.bzE = null;
        }
    }

    private void ys() {
        for (int i7 = 0; i7 < 9; i7++) {
            this.ys[i7] = 0.0f;
        }
    }

    public ZAy<?, Float> JXf() {
        return this.bzE;
    }

    public void ZAy(com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        zAy.ZAy(this.cMH);
        zAy.ZAy(this.TH);
        zAy.ZAy(this.bzE);
        zAy.ZAy(this.HFI);
        zAy.ZAy(this.qQ);
        zAy.ZAy(this.CjQ);
        zAy.ZAy(this.JEb);
        zAy.ZAy(this.par);
        zAy.ZAy(this.QgL);
    }

    public ZAy<?, Float> ed() {
        return this.TH;
    }

    public Matrix pc() {
        PointF pointFQQ;
        PointF pointFQQ2;
        this.ZAy.reset();
        ZAy<?, PointF> zAy = this.qQ;
        if (zAy != null && (pointFQQ2 = zAy.qQ()) != null) {
            float f5 = pointFQQ2.x;
            if (f5 != 0.0f || pointFQQ2.y != 0.0f) {
                this.ZAy.preTranslate(f5, pointFQQ2.y);
            }
        }
        ZAy<Float, Float> zAy2 = this.JEb;
        if (zAy2 != null) {
            float fFloatValue = zAy2 instanceof uLe ? zAy2.qQ().floatValue() : ((pc) zAy2).JEb();
            if (fFloatValue != 0.0f) {
                this.ZAy.preRotate(fFloatValue);
            }
        }
        if (this.par != null) {
            float fCos = this.QgL == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.JEb()) + 90.0f));
            float fSin = this.QgL == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.JEb()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.JEb()));
            ys();
            float[] fArr = this.ys;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f10 = -fSin;
            fArr[3] = f10;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.ed.setValues(fArr);
            ys();
            float[] fArr2 = this.ys;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.JXf.setValues(fArr2);
            ys();
            float[] fArr3 = this.ys;
            fArr3[0] = fCos;
            fArr3[1] = f10;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f17177pc.setValues(fArr3);
            this.JXf.preConcat(this.ed);
            this.f17177pc.preConcat(this.JXf);
            this.ZAy.preConcat(this.f17177pc);
        }
        ZAy<com.bytedance.adsdk.ed.qQ.JXf, com.bytedance.adsdk.ed.qQ.JXf> zAy3 = this.CjQ;
        if (zAy3 != null) {
            com.bytedance.adsdk.ed.qQ.JXf jXfQQ = zAy3.qQ();
            if (jXfQQ.ZAy() != 1.0f || jXfQQ.ed() != 1.0f) {
                this.ZAy.preScale(jXfQQ.ZAy(), jXfQQ.ed());
            }
        }
        ZAy<PointF, PointF> zAy4 = this.HFI;
        if (zAy4 != null && (((pointFQQ = zAy4.qQ()) != null && pointFQQ.x != 0.0f) || pointFQQ.y != 0.0f)) {
            this.ZAy.preTranslate(-pointFQQ.x, -pointFQQ.y);
        }
        return this.ZAy;
    }

    public Matrix ed(float f5) {
        ZAy<?, PointF> zAy = this.qQ;
        PointF pointFQQ = zAy == null ? null : zAy.qQ();
        ZAy<com.bytedance.adsdk.ed.qQ.JXf, com.bytedance.adsdk.ed.qQ.JXf> zAy2 = this.CjQ;
        com.bytedance.adsdk.ed.qQ.JXf jXfQQ = zAy2 == null ? null : zAy2.qQ();
        this.ZAy.reset();
        if (pointFQQ != null) {
            this.ZAy.preTranslate(pointFQQ.x * f5, pointFQQ.y * f5);
        }
        if (jXfQQ != null) {
            double d9 = f5;
            this.ZAy.preScale((float) Math.pow(jXfQQ.ZAy(), d9), (float) Math.pow(jXfQQ.ed(), d9));
        }
        ZAy<Float, Float> zAy3 = this.JEb;
        if (zAy3 != null) {
            float fFloatValue = zAy3.qQ().floatValue();
            ZAy<PointF, PointF> zAy4 = this.HFI;
            PointF pointFQQ2 = zAy4 != null ? zAy4.qQ() : null;
            this.ZAy.preRotate(fFloatValue * f5, pointFQQ2 == null ? 0.0f : pointFQQ2.x, pointFQQ2 != null ? pointFQQ2.y : 0.0f);
        }
        return this.ZAy;
    }

    public void ZAy(ZAy.InterfaceC0052ZAy interfaceC0052ZAy) {
        ZAy<Integer, Integer> zAy = this.cMH;
        if (zAy != null) {
            zAy.ZAy(interfaceC0052ZAy);
        }
        ZAy<?, Float> zAy2 = this.TH;
        if (zAy2 != null) {
            zAy2.ZAy(interfaceC0052ZAy);
        }
        ZAy<?, Float> zAy3 = this.bzE;
        if (zAy3 != null) {
            zAy3.ZAy(interfaceC0052ZAy);
        }
        ZAy<PointF, PointF> zAy4 = this.HFI;
        if (zAy4 != null) {
            zAy4.ZAy(interfaceC0052ZAy);
        }
        ZAy<?, PointF> zAy5 = this.qQ;
        if (zAy5 != null) {
            zAy5.ZAy(interfaceC0052ZAy);
        }
        ZAy<com.bytedance.adsdk.ed.qQ.JXf, com.bytedance.adsdk.ed.qQ.JXf> zAy6 = this.CjQ;
        if (zAy6 != null) {
            zAy6.ZAy(interfaceC0052ZAy);
        }
        ZAy<Float, Float> zAy7 = this.JEb;
        if (zAy7 != null) {
            zAy7.ZAy(interfaceC0052ZAy);
        }
        pc pcVar = this.par;
        if (pcVar != null) {
            pcVar.ZAy(interfaceC0052ZAy);
        }
        pc pcVar2 = this.QgL;
        if (pcVar2 != null) {
            pcVar2.ZAy(interfaceC0052ZAy);
        }
    }

    public void ZAy(float f5) {
        ZAy<Integer, Integer> zAy = this.cMH;
        if (zAy != null) {
            zAy.ZAy(f5);
        }
        ZAy<?, Float> zAy2 = this.TH;
        if (zAy2 != null) {
            zAy2.ZAy(f5);
        }
        ZAy<?, Float> zAy3 = this.bzE;
        if (zAy3 != null) {
            zAy3.ZAy(f5);
        }
        ZAy<PointF, PointF> zAy4 = this.HFI;
        if (zAy4 != null) {
            zAy4.ZAy(f5);
        }
        ZAy<?, PointF> zAy5 = this.qQ;
        if (zAy5 != null) {
            zAy5.ZAy(f5);
        }
        ZAy<com.bytedance.adsdk.ed.qQ.JXf, com.bytedance.adsdk.ed.qQ.JXf> zAy6 = this.CjQ;
        if (zAy6 != null) {
            zAy6.ZAy(f5);
        }
        ZAy<Float, Float> zAy7 = this.JEb;
        if (zAy7 != null) {
            zAy7.ZAy(f5);
        }
        pc pcVar = this.par;
        if (pcVar != null) {
            pcVar.ZAy(f5);
        }
        pc pcVar2 = this.QgL;
        if (pcVar2 != null) {
            pcVar2.ZAy(f5);
        }
    }

    public ZAy<?, Integer> ZAy() {
        return this.cMH;
    }
}
