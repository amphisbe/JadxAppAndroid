package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.ed.JXf.ed.blP;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements TH, par, ZAy.InterfaceC0052ZAy {
    private boolean CjQ;
    private final com.bytedance.adsdk.ed.JXf.ed.ed HFI;
    private final com.bytedance.adsdk.ed.JEb JXf;
    private final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, PointF> f17164pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, PointF> ys;
    private final Path ZAy = new Path();
    private final ed qQ = new ed();

    public HFI(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.ed edVar) {
        this.ed = edVar.ZAy();
        this.JXf = jEb;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy = edVar.JXf().ZAy();
        this.f17164pc = ZAy;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy2 = edVar.ed().ZAy();
        this.ys = ZAy2;
        this.HFI = edVar;
        zAy.ZAy(ZAy);
        zAy.ZAy(ZAy2);
        ZAy.ZAy(this);
        ZAy2.ZAy(this);
    }

    private void ed() {
        this.CjQ = false;
        this.JXf.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        ed();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        if (this.CjQ) {
            return this.ZAy;
        }
        this.ZAy.reset();
        if (this.HFI.ys()) {
            this.CjQ = true;
            return this.ZAy;
        }
        PointF pointFQQ = this.f17164pc.qQ();
        float f5 = pointFQQ.x / 2.0f;
        float f10 = pointFQQ.y / 2.0f;
        float f11 = f5 * 0.55228f;
        float f12 = 0.55228f * f10;
        this.ZAy.reset();
        if (this.HFI.pc()) {
            float f13 = -f10;
            this.ZAy.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f5;
            float f16 = 0.0f - f12;
            this.ZAy.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            this.ZAy.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            this.ZAy.cubicTo(f18, f10, f5, f17, f5, 0.0f);
            this.ZAy.cubicTo(f5, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            this.ZAy.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            this.ZAy.cubicTo(f20, f19, f5, f21, f5, 0.0f);
            float f22 = f12 + 0.0f;
            this.ZAy.cubicTo(f5, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f5;
            this.ZAy.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            this.ZAy.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointFQQ2 = this.ys.qQ();
        this.ZAy.offset(pointFQQ2.x, pointFQQ2.y);
        this.ZAy.close();
        this.qQ.ZAy(this.ZAy);
        this.CjQ = true;
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            JXf jXf = list.get(i7);
            if (jXf instanceof nZD) {
                nZD nzd = (nZD) jXf;
                if (nzd.ed() == blP.ZAy.SIMULTANEOUSLY) {
                    this.qQ.ZAy(nzd);
                    nzd.ZAy(this);
                }
            }
        }
    }
}
