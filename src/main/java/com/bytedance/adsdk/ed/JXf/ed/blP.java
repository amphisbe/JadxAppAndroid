package com.bytedance.adsdk.ed.JXf.ed;

import com.bytedance.adsdk.ed.ZAy.ZAy.nZD;

/* JADX INFO: loaded from: classes.dex */
public class blP implements JXf {
    private final boolean HFI;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed JXf;
    private final String ZAy;
    private final ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed f17151pc;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed ys;

    public enum ZAy {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static ZAy ZAy(int i7) {
            if (i7 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i7 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i7)));
        }
    }

    public blP(String str, ZAy zAy, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar3, boolean z3) {
        this.ZAy = str;
        this.ed = zAy;
        this.JXf = edVar;
        this.f17151pc = edVar2;
        this.ys = edVar3;
        this.HFI = z3;
    }

    public boolean HFI() {
        return this.HFI;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed JXf() {
        return this.f17151pc;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public ZAy ed() {
        return this.ed;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed pc() {
        return this.JXf;
    }

    public String toString() {
        return "Trim Path: {start: " + this.JXf + ", end: " + this.f17151pc + ", offset: " + this.ys + "}";
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed ys() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new nZD(zAy, this);
    }
}
