package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends com.bytedance.adsdk.ed.qQ.ZAy<PointF> {
    private Path cMH;
    private final com.bytedance.adsdk.ed.qQ.ZAy<PointF> par;

    public JEb(com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy) {
        super(qQVar, zAy.ZAy, zAy.ed, zAy.JXf, zAy.f17196pc, zAy.ys, zAy.HFI, zAy.qQ);
        this.par = zAy;
        ZAy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ZAy() {
        T t10;
        T t11;
        T t12 = this.ed;
        boolean z3 = (t12 == 0 || (t11 = this.ZAy) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.ZAy;
        if (t13 == 0 || (t10 = this.ed) == 0 || z3) {
            return;
        }
        com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy = this.par;
        this.cMH = com.bytedance.adsdk.ed.HFI.HFI.ZAy((PointF) t13, (PointF) t10, zAy.CjQ, zAy.JEb);
    }

    public Path ed() {
        return this.cMH;
    }
}
