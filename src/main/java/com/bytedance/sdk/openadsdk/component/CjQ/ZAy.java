package com.bytedance.sdk.openadsdk.component.CjQ;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy {
    private boolean JXf;
    private float ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18396pc;

    public long JXf() {
        return this.ed;
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    public float ed() {
        return this.ZAy;
    }

    public long ZAy() {
        return this.f18396pc;
    }

    public void ed(long j) {
        this.ed = j;
    }

    public void ZAy(long j) {
        this.f18396pc = j;
    }

    public void ZAy(float f5) {
        StringBuilder sb2 = new StringBuilder("setTotalTime() called with: time = [");
        sb2.append(f5);
        sb2.append("]");
        this.ZAy = f5;
    }
}
