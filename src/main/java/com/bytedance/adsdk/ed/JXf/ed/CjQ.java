package com.bytedance.adsdk.ed.JXf.ed;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private final com.bytedance.adsdk.ed.JXf.ZAy.pc JXf;
    private final ZAy ZAy;
    private final com.bytedance.adsdk.ed.JXf.ZAy.CjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f17142pc;

    public enum ZAy {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public CjQ(ZAy zAy, com.bytedance.adsdk.ed.JXf.ZAy.CjQ cjQ, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, boolean z3) {
        this.ZAy = zAy;
        this.ed = cjQ;
        this.JXf = pcVar;
        this.f17142pc = z3;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.pc JXf() {
        return this.JXf;
    }

    public ZAy ZAy() {
        return this.ZAy;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.CjQ ed() {
        return this.ed;
    }

    public boolean pc() {
        return this.f17142pc;
    }
}
