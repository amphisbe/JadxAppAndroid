package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CjQ implements par, ys, ZAy.InterfaceC0052ZAy {
    private final Paint CjQ;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> GEA;
    private final RectF JEb;
    private final boolean JXf;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> NJ;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> QgL;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> TH;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> VN;
    private final com.bytedance.adsdk.ed.JEb YF;
    float ZAy;
    private final int blP;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> bzE;
    private final List<TH> cMH;
    private final String ed;
    private com.bytedance.adsdk.ed.ZAy.ed.JXf nZD;
    private final com.bytedance.adsdk.ed.JXf.ed.qQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.JXf.ZAy f17162pc;
    private final Path qQ;
    private com.bytedance.adsdk.ed.ZAy.ed.uLe uLe;
    private final LongSparseArray<LinearGradient> ys = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> HFI = new LongSparseArray<>();

    public CjQ(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.ys ysVar) {
        Path path = new Path();
        this.qQ = path;
        this.CjQ = new com.bytedance.adsdk.ed.ZAy.ZAy(1);
        this.JEb = new RectF();
        this.cMH = new ArrayList();
        this.ZAy = 0.0f;
        this.f17162pc = zAy;
        this.ed = ysVar.ZAy();
        this.JXf = ysVar.CjQ();
        this.YF = jEb;
        this.par = ysVar.ed();
        path.setFillType(ysVar.JXf());
        this.blP = (int) (qQVar.ys() / 32.0f);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> ZAy = ysVar.pc().ZAy();
        this.QgL = ZAy;
        ZAy.ZAy(this);
        zAy.ZAy(ZAy);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy2 = ysVar.ys().ZAy();
        this.TH = ZAy2;
        ZAy2.ZAy(this);
        zAy.ZAy(ZAy2);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy3 = ysVar.HFI().ZAy();
        this.bzE = ZAy3;
        ZAy3.ZAy(this);
        zAy.ZAy(ZAy3);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy4 = ysVar.qQ().ZAy();
        this.GEA = ZAy4;
        ZAy4.ZAy(this);
        zAy.ZAy(ZAy4);
        if (zAy.cMH() != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy5 = zAy.cMH().ZAy().ZAy();
            this.VN = ZAy5;
            ZAy5.ZAy(this);
            zAy.ZAy(this.VN);
        }
        if (zAy.par() != null) {
            this.nZD = new com.bytedance.adsdk.ed.ZAy.ed.JXf(this, zAy, zAy.par());
        }
    }

    private RadialGradient JXf() {
        long jPc = pc();
        RadialGradient radialGradient = this.HFI.get(jPc);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFQQ = this.bzE.qQ();
        PointF pointFQQ2 = this.GEA.qQ();
        com.bytedance.adsdk.ed.JXf.ed.pc pcVarQQ = this.QgL.qQ();
        int[] iArrZAy = ZAy(pcVarQQ.ed());
        float[] fArrZAy = pcVarQQ.ZAy();
        float f5 = pointFQQ.x;
        float f10 = pointFQQ.y;
        float fHypot = (float) Math.hypot(pointFQQ2.x - f5, pointFQQ2.y - f10);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f5, f10, fHypot, iArrZAy, fArrZAy, Shader.TileMode.CLAMP);
        this.HFI.put(jPc, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient ed() {
        long jPc = pc();
        LinearGradient linearGradient = this.ys.get(jPc);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFQQ = this.bzE.qQ();
        PointF pointFQQ2 = this.GEA.qQ();
        com.bytedance.adsdk.ed.JXf.ed.pc pcVarQQ = this.QgL.qQ();
        LinearGradient linearGradient2 = new LinearGradient(pointFQQ.x, pointFQQ.y, pointFQQ2.x, pointFQQ2.y, ZAy(pcVarQQ.ed()), pcVarQQ.ZAy(), Shader.TileMode.CLAMP);
        this.ys.put(jPc, linearGradient2);
        return linearGradient2;
    }

    private int pc() {
        int iRound = Math.round(this.bzE.CjQ() * this.blP);
        int iRound2 = Math.round(this.GEA.CjQ() * this.blP);
        int iRound3 = Math.round(this.QgL.CjQ() * this.blP);
        int i7 = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.YF.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            JXf jXf = list2.get(i7);
            if (jXf instanceof TH) {
                this.cMH.add((TH) jXf);
            }
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        Shader shaderJXf;
        if (this.JXf) {
            return;
        }
        com.bytedance.adsdk.ed.ys.ZAy("GradientFillContent#draw");
        this.qQ.reset();
        for (int i9 = 0; i9 < this.cMH.size(); i9++) {
            this.qQ.addPath(this.cMH.get(i9).pc(), matrix);
        }
        this.qQ.computeBounds(this.JEb, false);
        if (this.par == com.bytedance.adsdk.ed.JXf.ed.qQ.LINEAR) {
            shaderJXf = ed();
        } else {
            shaderJXf = JXf();
        }
        shaderJXf.setLocalMatrix(matrix);
        this.CjQ.setShader(shaderJXf);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.NJ;
        if (zAy != null) {
            this.CjQ.setColorFilter(zAy.qQ());
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy2 = this.VN;
        if (zAy2 != null) {
            float fFloatValue = zAy2.qQ().floatValue();
            if (fFloatValue == 0.0f) {
                this.CjQ.setMaskFilter(null);
            } else if (fFloatValue != this.ZAy) {
                this.CjQ.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.ZAy = fFloatValue;
        }
        com.bytedance.adsdk.ed.ZAy.ed.JXf jXf = this.nZD;
        if (jXf != null) {
            jXf.ZAy(this.CjQ);
        }
        this.CjQ.setAlpha(com.bytedance.adsdk.ed.HFI.ys.ZAy((int) ((((i7 / 255.0f) * this.TH.qQ().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.qQ, this.CjQ);
        com.bytedance.adsdk.ed.ys.ed("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        this.qQ.reset();
        for (int i7 = 0; i7 < this.cMH.size(); i7++) {
            this.qQ.addPath(this.cMH.get(i7).pc(), matrix);
        }
        this.qQ.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] ZAy(int[] iArr) {
        if (this.uLe == null) {
            return iArr;
        }
        throw null;
    }
}
