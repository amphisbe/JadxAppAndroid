package com.bytedance.adsdk.ed.JXf.ZAy;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements TH<PointF, PointF> {
    private final ed ZAy;
    private final ed ed;

    public JEb(ed edVar, ed edVar2) {
        this.ZAy = edVar;
        this.ed = edVar2;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public List<com.bytedance.adsdk.ed.qQ.ZAy<PointF>> JXf() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy() {
        return new com.bytedance.adsdk.ed.ZAy.ed.bzE(this.ZAy.ZAy(), this.ed.ZAy());
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public boolean ed() {
        return this.ZAy.ed() && this.ed.ed();
    }
}
