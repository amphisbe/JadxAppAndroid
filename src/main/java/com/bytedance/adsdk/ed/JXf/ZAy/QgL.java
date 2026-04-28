package com.bytedance.adsdk.ed.JXf.ZAy;

import android.graphics.PointF;
import com.bytedance.adsdk.ed.ZAy.ed.NJ;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements com.bytedance.adsdk.ed.JXf.ed.JXf {
    private final ed CjQ;
    private final ed HFI;
    private final ed JEb;
    private final qQ JXf;
    private final ys ZAy;
    private final TH<PointF, PointF> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ed f17138pc;
    private final ed qQ;
    private final pc ys;

    public QgL() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ed CjQ() {
        return this.HFI;
    }

    public ed HFI() {
        return this.CjQ;
    }

    public ed JEb() {
        return this.qQ;
    }

    public qQ JXf() {
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return null;
    }

    public NJ cMH() {
        return new NJ(this);
    }

    public TH<PointF, PointF> ed() {
        return this.ed;
    }

    public ed pc() {
        return this.f17138pc;
    }

    public ed qQ() {
        return this.JEb;
    }

    public pc ys() {
        return this.ys;
    }

    public QgL(ys ysVar, TH<PointF, PointF> th, qQ qQVar, ed edVar, pc pcVar, ed edVar2, ed edVar3, ed edVar4, ed edVar5) {
        this.ZAy = ysVar;
        this.ed = th;
        this.JXf = qQVar;
        this.f17138pc = edVar;
        this.ys = pcVar;
        this.CjQ = edVar2;
        this.JEb = edVar3;
        this.HFI = edVar4;
        this.qQ = edVar5;
    }

    public ys ZAy() {
        return this.ZAy;
    }
}
