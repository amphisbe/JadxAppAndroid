package com.bytedance.adsdk.ed.JXf.ed;

import Z1.a;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class GEA implements JXf {
    private final boolean HFI;
    private final String JXf;
    private final boolean ZAy;
    private final Path.FillType ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.ZAy f17144pc;
    private final com.bytedance.adsdk.ed.JXf.ZAy.pc ys;

    public GEA(String str, boolean z3, Path.FillType fillType, com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAy, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, boolean z7) {
        this.JXf = str;
        this.ZAy = z3;
        this.ed = fillType;
        this.f17144pc = zAy;
        this.ys = pcVar;
        this.HFI = z7;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.pc JXf() {
        return this.ys;
    }

    public String ZAy() {
        return this.JXf;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ZAy ed() {
        return this.f17144pc;
    }

    public Path.FillType pc() {
        return this.ed;
    }

    public String toString() {
        return a.o(new StringBuilder("ShapeFill{color=, fillEnabled="), this.ZAy, '}');
    }

    public boolean ys() {
        return this.HFI;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.qQ(jEb, zAy, this);
    }
}
