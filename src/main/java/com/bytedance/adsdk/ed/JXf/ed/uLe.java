package com.bytedance.adsdk.ed.JXf.ed;

import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class uLe implements JXf {
    private final com.bytedance.adsdk.ed.JXf.ZAy.CjQ JXf;
    private final String ZAy;
    private final int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f17156pc;

    public uLe(String str, int i7, com.bytedance.adsdk.ed.JXf.ZAy.CjQ cjQ, boolean z3) {
        this.ZAy = str;
        this.ed = i7;
        this.JXf = cjQ;
        this.f17156pc = z3;
    }

    public boolean JXf() {
        return this.f17156pc;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.CjQ ed() {
        return this.JXf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.ZAy);
        sb2.append(", index=");
        return e.h(sb2, this.ed, '}');
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.YF(jEb, zAy, this);
    }
}
