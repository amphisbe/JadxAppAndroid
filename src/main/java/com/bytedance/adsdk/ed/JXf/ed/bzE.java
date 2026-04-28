package com.bytedance.adsdk.ed.JXf.ed;

import Z1.a;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bzE {
    private boolean JXf;
    private final List<com.bytedance.adsdk.ed.JXf.ZAy> ZAy;
    private PointF ed;

    public bzE(PointF pointF, boolean z3, List<com.bytedance.adsdk.ed.JXf.ZAy> list) {
        this.ed = pointF;
        this.JXf = z3;
        this.ZAy = new ArrayList(list);
    }

    public List<com.bytedance.adsdk.ed.JXf.ZAy> JXf() {
        return this.ZAy;
    }

    public void ZAy(float f5, float f10) {
        if (this.ed == null) {
            this.ed = new PointF();
        }
        this.ed.set(f5, f10);
    }

    public boolean ed() {
        return this.JXf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.ZAy.size());
        sb2.append("closed=");
        return a.o(sb2, this.JXf, '}');
    }

    public PointF ZAy() {
        return this.ed;
    }

    public bzE() {
        this.ZAy = new ArrayList();
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    public void ZAy(bzE bze, bzE bze2, float f5) {
        if (this.ed == null) {
            this.ed = new PointF();
        }
        this.JXf = bze.ed() || bze2.ed();
        if (bze.JXf().size() != bze2.JXf().size()) {
            bze.JXf().size();
            bze2.JXf().size();
        }
        int iMin = Math.min(bze.JXf().size(), bze2.JXf().size());
        if (this.ZAy.size() < iMin) {
            for (int size = this.ZAy.size(); size < iMin; size++) {
                this.ZAy.add(new com.bytedance.adsdk.ed.JXf.ZAy());
            }
        } else if (this.ZAy.size() > iMin) {
            for (int size2 = this.ZAy.size() - 1; size2 >= iMin; size2--) {
                List<com.bytedance.adsdk.ed.JXf.ZAy> list = this.ZAy;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFZAy = bze.ZAy();
        PointF pointFZAy2 = bze2.ZAy();
        ZAy(com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFZAy.x, pointFZAy2.x, f5), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFZAy.y, pointFZAy2.y, f5));
        for (int size3 = this.ZAy.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.ed.JXf.ZAy zAy = bze.JXf().get(size3);
            com.bytedance.adsdk.ed.JXf.ZAy zAy2 = bze2.JXf().get(size3);
            PointF pointFZAy3 = zAy.ZAy();
            PointF pointFEd = zAy.ed();
            PointF pointFJXf = zAy.JXf();
            PointF pointFZAy4 = zAy2.ZAy();
            PointF pointFEd2 = zAy2.ed();
            PointF pointFJXf2 = zAy2.JXf();
            this.ZAy.get(size3).ZAy(com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFZAy3.x, pointFZAy4.x, f5), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFZAy3.y, pointFZAy4.y, f5));
            this.ZAy.get(size3).ed(com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFEd.x, pointFEd2.x, f5), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFEd.y, pointFEd2.y, f5));
            this.ZAy.get(size3).JXf(com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFJXf.x, pointFJXf2.x, f5), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointFJXf.y, pointFJXf2.y, f5));
        }
    }
}
