package com.bytedance.adsdk.ed.JXf.ed;

import com.bytedance.adsdk.ed.JXf.ed.YF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements JXf {
    private final YF.ZAy CjQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.HFI HFI;
    private final YF.ed JEb;
    private final com.bytedance.adsdk.ed.JXf.ZAy.JXf JXf;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed QgL;
    private final boolean TH;
    private final String ZAy;
    private final float cMH;
    private final qQ ed;
    private final List<com.bytedance.adsdk.ed.JXf.ZAy.ed> par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.pc f17145pc;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed qQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.HFI ys;

    public HFI(String str, qQ qQVar, com.bytedance.adsdk.ed.JXf.ZAy.JXf jXf, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, com.bytedance.adsdk.ed.JXf.ZAy.HFI hfi, com.bytedance.adsdk.ed.JXf.ZAy.HFI hfi2, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, YF.ZAy zAy, YF.ed edVar2, float f5, List<com.bytedance.adsdk.ed.JXf.ZAy.ed> list, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar3, boolean z3) {
        this.ZAy = str;
        this.ed = qQVar;
        this.JXf = jXf;
        this.f17145pc = pcVar;
        this.ys = hfi;
        this.HFI = hfi2;
        this.qQ = edVar;
        this.CjQ = zAy;
        this.JEb = edVar2;
        this.cMH = f5;
        this.par = list;
        this.QgL = edVar3;
        this.TH = z3;
    }

    public YF.ZAy CjQ() {
        return this.CjQ;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.HFI HFI() {
        return this.HFI;
    }

    public YF.ed JEb() {
        return this.JEb;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.JXf JXf() {
        return this.JXf;
    }

    public float QgL() {
        return this.cMH;
    }

    public boolean TH() {
        return this.TH;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public List<com.bytedance.adsdk.ed.JXf.ZAy.ed> cMH() {
        return this.par;
    }

    public qQ ed() {
        return this.ed;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed par() {
        return this.QgL;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.pc pc() {
        return this.f17145pc;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed qQ() {
        return this.qQ;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.HFI ys() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.JEb(jEb, zAy, this);
    }
}
