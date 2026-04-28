package com.bytedance.adsdk.ed.JXf.ed;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class par implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> JXf;
    private final String ZAy;
    private final com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed f17155pc;
    private final boolean ys;

    public par(String str, com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> th, com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> th2, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, boolean z3) {
        this.ZAy = str;
        this.ed = th;
        this.JXf = th2;
        this.f17155pc = edVar;
        this.ys = z3;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed ed() {
        return this.f17155pc;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> pc() {
        return this.ed;
    }

    public String toString() {
        return "RectangleShape{position=" + this.ed + ", size=" + this.JXf + '}';
    }

    public boolean ys() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.GEA(jEb, zAy, this);
    }
}
