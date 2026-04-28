package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends ZAy {
    private final RectF CjQ;
    private final LongSparseArray<LinearGradient> HFI;
    private final com.bytedance.adsdk.ed.JXf.ed.qQ JEb;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> QgL;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> TH;
    private com.bytedance.adsdk.ed.ZAy.ed.uLe bzE;
    private final int cMH;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f17165pc;
    private final LongSparseArray<RadialGradient> qQ;
    private final boolean ys;

    public JEb(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.HFI hfi) {
        super(jEb, zAy, hfi.CjQ().ZAy(), hfi.JEb().ZAy(), hfi.QgL(), hfi.pc(), hfi.qQ(), hfi.cMH(), hfi.par());
        this.HFI = new LongSparseArray<>();
        this.qQ = new LongSparseArray<>();
        this.CjQ = new RectF();
        this.f17165pc = hfi.ZAy();
        this.JEb = hfi.ed();
        this.ys = hfi.TH();
        this.cMH = (int) (jEb.Vgq().ys() / 32.0f);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> ZAy = hfi.JXf().ZAy();
        this.par = ZAy;
        ZAy.ZAy(this);
        zAy.ZAy(ZAy);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy2 = hfi.ys().ZAy();
        this.QgL = ZAy2;
        ZAy2.ZAy(this);
        zAy.ZAy(ZAy2);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy3 = hfi.HFI().ZAy();
        this.TH = ZAy3;
        ZAy3.ZAy(this);
        zAy.ZAy(ZAy3);
    }

    private RadialGradient JXf() {
        long jPc = pc();
        RadialGradient radialGradient = this.qQ.get(jPc);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFQQ = this.QgL.qQ();
        PointF pointFQQ2 = this.TH.qQ();
        com.bytedance.adsdk.ed.JXf.ed.pc pcVarQQ = this.par.qQ();
        int[] iArrZAy = ZAy(pcVarQQ.ed());
        float[] fArrZAy = pcVarQQ.ZAy();
        RadialGradient radialGradient2 = new RadialGradient(pointFQQ.x, pointFQQ.y, (float) Math.hypot(pointFQQ2.x - r7, pointFQQ2.y - r8), iArrZAy, fArrZAy, Shader.TileMode.CLAMP);
        this.qQ.put(jPc, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient ed() {
        long jPc = pc();
        LinearGradient linearGradient = this.HFI.get(jPc);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFQQ = this.QgL.qQ();
        PointF pointFQQ2 = this.TH.qQ();
        com.bytedance.adsdk.ed.JXf.ed.pc pcVarQQ = this.par.qQ();
        LinearGradient linearGradient2 = new LinearGradient(pointFQQ.x, pointFQQ.y, pointFQQ2.x, pointFQQ2.y, ZAy(pcVarQQ.ed()), pcVarQQ.ZAy(), Shader.TileMode.CLAMP);
        this.HFI.put(jPc, linearGradient2);
        return linearGradient2;
    }

    private int pc() {
        int iRound = Math.round(this.QgL.CjQ() * this.cMH);
        int iRound2 = Math.round(this.TH.CjQ() * this.cMH);
        int iRound3 = Math.round(this.par.CjQ() * this.cMH);
        int i7 = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        if (this.ys) {
            return;
        }
        ZAy(this.CjQ, matrix, false);
        Shader shaderEd = this.JEb == com.bytedance.adsdk.ed.JXf.ed.qQ.LINEAR ? ed() : JXf();
        shaderEd.setLocalMatrix(matrix);
        this.ed.setShader(shaderEd);
        super.ZAy(canvas, matrix, i7);
    }

    private int[] ZAy(int[] iArr) {
        if (this.bzE == null) {
            return iArr;
        }
        throw null;
    }
}
