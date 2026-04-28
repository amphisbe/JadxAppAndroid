package com.bytedance.adsdk.ed.JXf.ed;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class ys implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed CjQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.HFI HFI;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed JEb;
    private final com.bytedance.adsdk.ed.JXf.ZAy.JXf JXf;
    private final qQ ZAy;
    private final boolean cMH;
    private final Path.FillType ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.pc f17157pc;
    private final String qQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.HFI ys;

    public ys(String str, qQ qQVar, Path.FillType fillType, com.bytedance.adsdk.ed.JXf.ZAy.JXf jXf, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, com.bytedance.adsdk.ed.JXf.ZAy.HFI hfi, com.bytedance.adsdk.ed.JXf.ZAy.HFI hfi2, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, boolean z3) {
        this.ZAy = qQVar;
        this.ed = fillType;
        this.JXf = jXf;
        this.f17157pc = pcVar;
        this.ys = hfi;
        this.HFI = hfi2;
        this.qQ = str;
        this.CjQ = edVar;
        this.JEb = edVar2;
        this.cMH = z3;
    }

    public boolean CjQ() {
        return this.cMH;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.HFI HFI() {
        return this.ys;
    }

    public Path.FillType JXf() {
        return this.ed;
    }

    public String ZAy() {
        return this.qQ;
    }

    public qQ ed() {
        return this.ZAy;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.JXf pc() {
        return this.JXf;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.HFI qQ() {
        return this.HFI;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.pc ys() {
        return this.f17157pc;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.CjQ(jEb, qQVar, zAy, this);
    }
}
