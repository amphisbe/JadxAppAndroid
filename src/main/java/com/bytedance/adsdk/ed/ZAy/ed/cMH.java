package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends qQ<PointF> {
    private final PathMeasure HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final PointF f17183pc;
    private JEb qQ;
    private final float[] ys;

    public cMH(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<PointF>> list) {
        super(list);
        this.f17183pc = new PointF();
        this.ys = new float[2];
        this.HFI = new PathMeasure();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public PointF ZAy(com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy, float f5) {
        JEb jEb = (JEb) zAy;
        Path pathEd = jEb.ed();
        if (pathEd == null) {
            return zAy.ZAy;
        }
        if (this.JXf != null) {
            jEb.qQ.getClass();
            pc();
            CjQ();
            throw null;
        }
        if (this.qQ != jEb) {
            this.HFI.setPath(pathEd, false);
            this.qQ = jEb;
        }
        PathMeasure pathMeasure = this.HFI;
        pathMeasure.getPosTan(pathMeasure.getLength() * f5, this.ys, null);
        PointF pointF = this.f17183pc;
        float[] fArr = this.ys;
        pointF.set(fArr[0], fArr[1]);
        return this.f17183pc;
    }
}
