package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends ZAy<PointF, PointF> {
    private final ZAy<Float, Float> CjQ;
    private final PointF HFI;
    private final ZAy<Float, Float> JEb;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected com.bytedance.adsdk.ed.qQ.ed<Float> f17182pc;
    private final PointF qQ;
    protected com.bytedance.adsdk.ed.qQ.ed<Float> ys;

    public bzE(ZAy<Float, Float> zAy, ZAy<Float, Float> zAy2) {
        super(Collections.emptyList());
        this.HFI = new PointF();
        this.qQ = new PointF();
        this.CjQ = zAy;
        this.JEb = zAy2;
        ZAy(CjQ());
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: JEb, reason: merged with bridge method [inline-methods] */
    public PointF qQ() {
        return ZAy(null, 0.0f);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public PointF ZAy(com.bytedance.adsdk.ed.qQ.ZAy<PointF> zAy, float f5) {
        if (this.f17182pc != null && this.CjQ.JXf() != null) {
            this.CjQ.ys();
            throw null;
        }
        if (this.ys != null && this.JEb.JXf() != null) {
            this.JEb.ys();
            throw null;
        }
        this.qQ.set(this.HFI.x, 0.0f);
        PointF pointF = this.qQ;
        pointF.set(pointF.x, this.HFI.y);
        return this.qQ;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    public void ZAy(float f5) {
        this.CjQ.ZAy(f5);
        this.JEb.ZAy(f5);
        this.HFI.set(this.CjQ.qQ().floatValue(), this.JEb.qQ().floatValue());
        for (int i7 = 0; i7 < this.ZAy.size(); i7++) {
            this.ZAy.get(i7).ZAy();
        }
    }
}
