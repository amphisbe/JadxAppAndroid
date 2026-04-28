package com.bytedance.adsdk.ed.JXf.ed;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.HFI JXf;
    private final String ZAy;
    private final com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f17154pc;
    private final boolean ys;

    public ed(String str, com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> th, com.bytedance.adsdk.ed.JXf.ZAy.HFI hfi, boolean z3, boolean z7) {
        this.ZAy = str;
        this.ed = th;
        this.JXf = hfi;
        this.f17154pc = z3;
        this.ys = z7;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.HFI JXf() {
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.HFI(jEb, zAy, this);
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> ed() {
        return this.ed;
    }

    public boolean pc() {
        return this.f17154pc;
    }

    public boolean ys() {
        return this.ys;
    }

    public String ZAy() {
        return this.ZAy;
    }
}
