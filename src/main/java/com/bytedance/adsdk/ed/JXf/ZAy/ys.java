package com.bytedance.adsdk.ed.JXf.ZAy;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys implements TH<PointF, PointF> {
    private final List<com.bytedance.adsdk.ed.qQ.ZAy<PointF>> ZAy;

    public ys(List<com.bytedance.adsdk.ed.qQ.ZAy<PointF>> list) {
        this.ZAy = list;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public List<com.bytedance.adsdk.ed.qQ.ZAy<PointF>> JXf() {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy() {
        return this.ZAy.get(0).ys() ? new com.bytedance.adsdk.ed.ZAy.ed.par(this.ZAy) : new com.bytedance.adsdk.ed.ZAy.ed.cMH(this.ZAy);
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public boolean ed() {
        return this.ZAy.size() == 1 && this.ZAy.get(0).ys();
    }
}
