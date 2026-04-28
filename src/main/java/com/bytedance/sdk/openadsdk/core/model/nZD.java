package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes.dex */
public class nZD {
    private long ZAy = 10000;
    private long ed = 10000;
    private long JXf = 10;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18557pc = 20;
    private String ys = "";

    public long JXf() {
        return this.JXf;
    }

    public long ZAy() {
        return this.ZAy;
    }

    public long ed() {
        return this.ed;
    }

    public long pc() {
        return this.f18557pc;
    }

    public String ys() {
        return this.ys;
    }

    public void JXf(long j) {
        if (j <= 0) {
            this.JXf = 10L;
        } else {
            this.JXf = j;
        }
    }

    public void ZAy(long j) {
        if (j <= 0) {
            this.ZAy = 10L;
        } else {
            this.ZAy = j;
        }
    }

    public void ed(long j) {
        if (j < 0) {
            this.ed = 20L;
        } else {
            this.ed = j;
        }
    }

    public void pc(long j) {
        if (j < 0) {
            this.f18557pc = 20L;
        } else {
            this.f18557pc = j;
        }
    }

    public void ZAy(String str) {
        this.ys = str;
    }
}
