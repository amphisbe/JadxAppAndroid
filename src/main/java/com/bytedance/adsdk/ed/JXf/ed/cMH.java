package com.bytedance.adsdk.ed.JXf.ed;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class cMH implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed CjQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed HFI;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed JEb;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed JXf;
    private final String ZAy;
    private final boolean cMH;
    private final ZAy ed;
    private final boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> f17152pc;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed qQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed ys;

    public enum ZAy {
        STAR(1),
        POLYGON(2);

        private final int JXf;

        ZAy(int i7) {
            this.JXf = i7;
        }

        public static ZAy ZAy(int i7) {
            for (ZAy zAy : values()) {
                if (zAy.JXf == i7) {
                    return zAy;
                }
            }
            return null;
        }
    }

    public cMH(String str, ZAy zAy, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> th, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar3, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar4, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar5, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar6, boolean z3, boolean z7) {
        this.ZAy = str;
        this.ed = zAy;
        this.JXf = edVar;
        this.f17152pc = th;
        this.ys = edVar2;
        this.HFI = edVar3;
        this.qQ = edVar4;
        this.CjQ = edVar5;
        this.JEb = edVar6;
        this.cMH = z3;
        this.par = z7;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed CjQ() {
        return this.CjQ;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed HFI() {
        return this.HFI;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed JEb() {
        return this.JEb;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public boolean cMH() {
        return this.cMH;
    }

    public ZAy ed() {
        return this.ed;
    }

    public boolean par() {
        return this.par;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> pc() {
        return this.f17152pc;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed qQ() {
        return this.qQ;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed ys() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.bzE(jEb, zAy, this);
    }
}
