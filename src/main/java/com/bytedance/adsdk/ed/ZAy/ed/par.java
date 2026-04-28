package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.PointF;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class par extends qQ<PointF> {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final PointF f17184pc;

    public par(List<com.bytedance.adsdk.ed.qQ.ZAy<PointF>> list) {
        super(list);
        this.f17184pc = new PointF();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public PointF ZAy(com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy, float f5) {
        return ZAy(zAy, f5, f5, f5);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public PointF ZAy(com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy, float f5, float f10, float f11) {
        PointF pointF;
        PointF pointF2 = zAy.ZAy;
        if (pointF2 == null || (pointF = zAy.ed) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.JXf != null) {
            zAy.qQ.getClass();
            pc();
            CjQ();
            throw null;
        }
        PointF pointF5 = this.f17184pc;
        float f12 = pointF3.x;
        float fE = AbstractC3879d.e(pointF4.x, f12, f10, f12);
        float f13 = pointF3.y;
        pointF5.set(fE, AbstractC3879d.e(pointF4.y, f13, f11, f13));
        return this.f17184pc;
    }
}
