package com.bytedance.adsdk.ed.JXf.ed;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed JXf;
    private final String ZAy;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.QgL f17147pc;
    private final boolean ys;

    public QgL(String str, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, com.bytedance.adsdk.ed.JXf.ZAy.QgL qgL, boolean z3) {
        this.ZAy = str;
        this.ed = edVar;
        this.JXf = edVar2;
        this.f17147pc = qgL;
        this.ys = z3;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed ed() {
        return this.ed;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.QgL pc() {
        return this.f17147pc;
    }

    public boolean ys() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.NJ(jEb, zAy, this);
    }
}
