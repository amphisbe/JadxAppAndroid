package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class GEA implements TH, par, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> CjQ;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, PointF> HFI;
    private final String JXf;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f17163pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, PointF> qQ;
    private final com.bytedance.adsdk.ed.JEb ys;
    private final Path ZAy = new Path();
    private final RectF ed = new RectF();
    private final ed JEb = new ed();
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> cMH = null;

    public GEA(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.par parVar) {
        this.JXf = parVar.ZAy();
        this.f17163pc = parVar.ys();
        this.ys = jEb;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy = parVar.pc().ZAy();
        this.HFI = ZAy;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy2 = parVar.JXf().ZAy();
        this.qQ = ZAy2;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy3 = parVar.ed().ZAy();
        this.CjQ = ZAy3;
        zAy.ZAy(ZAy);
        zAy.ZAy(ZAy2);
        zAy.ZAy(ZAy3);
        ZAy.ZAy(this);
        ZAy2.ZAy(this);
        ZAy3.ZAy(this);
    }

    private void ed() {
        this.par = false;
        this.ys.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        ed();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy;
        if (this.par) {
            return this.ZAy;
        }
        this.ZAy.reset();
        if (this.f17163pc) {
            this.par = true;
            return this.ZAy;
        }
        PointF pointFQQ = this.qQ.qQ();
        float f5 = pointFQQ.x / 2.0f;
        float f10 = pointFQQ.y / 2.0f;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy2 = this.CjQ;
        float fJEb = zAy2 == null ? 0.0f : ((com.bytedance.adsdk.ed.ZAy.ed.pc) zAy2).JEb();
        if (fJEb == 0.0f && (zAy = this.cMH) != null) {
            fJEb = Math.min(zAy.qQ().floatValue(), Math.min(f5, f10));
        }
        float fMin = Math.min(f5, f10);
        if (fJEb > fMin) {
            fJEb = fMin;
        }
        PointF pointFQQ2 = this.HFI.qQ();
        this.ZAy.moveTo(pointFQQ2.x + f5, (pointFQQ2.y - f10) + fJEb);
        this.ZAy.lineTo(pointFQQ2.x + f5, (pointFQQ2.y + f10) - fJEb);
        if (fJEb > 0.0f) {
            RectF rectF = this.ed;
            float f11 = pointFQQ2.x;
            float f12 = fJEb * 2.0f;
            float f13 = pointFQQ2.y;
            rectF.set((f11 + f5) - f12, (f13 + f10) - f12, f11 + f5, f13 + f10);
            this.ZAy.arcTo(this.ed, 0.0f, 90.0f, false);
        }
        this.ZAy.lineTo((pointFQQ2.x - f5) + fJEb, pointFQQ2.y + f10);
        if (fJEb > 0.0f) {
            RectF rectF2 = this.ed;
            float f14 = pointFQQ2.x;
            float f15 = pointFQQ2.y;
            float f16 = fJEb * 2.0f;
            rectF2.set(f14 - f5, (f15 + f10) - f16, (f14 - f5) + f16, f15 + f10);
            this.ZAy.arcTo(this.ed, 90.0f, 90.0f, false);
        }
        this.ZAy.lineTo(pointFQQ2.x - f5, (pointFQQ2.y - f10) + fJEb);
        if (fJEb > 0.0f) {
            RectF rectF3 = this.ed;
            float f17 = pointFQQ2.x;
            float f18 = pointFQQ2.y;
            float f19 = fJEb * 2.0f;
            rectF3.set(f17 - f5, f18 - f10, (f17 - f5) + f19, (f18 - f10) + f19);
            this.ZAy.arcTo(this.ed, 180.0f, 90.0f, false);
        }
        this.ZAy.lineTo((pointFQQ2.x + f5) - fJEb, pointFQQ2.y - f10);
        if (fJEb > 0.0f) {
            RectF rectF4 = this.ed;
            float f20 = pointFQQ2.x;
            float f21 = fJEb * 2.0f;
            float f22 = pointFQQ2.y;
            rectF4.set((f20 + f5) - f21, f22 - f10, f20 + f5, (f22 - f10) + f21);
            this.ZAy.arcTo(this.ed, 270.0f, 90.0f, false);
        }
        this.ZAy.close();
        this.JEb.ZAy(this.ZAy);
        this.par = true;
        return this.ZAy;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r5, java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            com.bytedance.adsdk.ed.ZAy.ZAy.JXf r0 = (com.bytedance.adsdk.ed.ZAy.ZAy.JXf) r0
            boolean r1 = r0 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.nZD
            if (r1 == 0) goto L25
            r1 = r0
            com.bytedance.adsdk.ed.ZAy.ZAy.nZD r1 = (com.bytedance.adsdk.ed.ZAy.ZAy.nZD) r1
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r2 = r1.ed()
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r3 = com.bytedance.adsdk.ed.JXf.ed.blP.ZAy.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            com.bytedance.adsdk.ed.ZAy.ZAy.ed r0 = r4.JEb
            r0.ZAy(r1)
            r1.ZAy(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.uLe
            if (r1 == 0) goto L31
            com.bytedance.adsdk.ed.ZAy.ZAy.uLe r0 = (com.bytedance.adsdk.ed.ZAy.ZAy.uLe) r0
            com.bytedance.adsdk.ed.ZAy.ed.ZAy r0 = r0.ed()
            r4.cMH = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ZAy.ZAy.GEA.ZAy(java.util.List, java.util.List):void");
    }
}
