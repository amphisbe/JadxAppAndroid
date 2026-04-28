package com.bytedance.sdk.openadsdk.component.ys;

import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private String HFI;
    private hjQ JXf;
    private int ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.model.ZAy f18460pc;
    private boolean qQ;
    private int ys;

    public ed(int i7, int i9, hjQ hjq, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = hjq;
        this.f18460pc = zAy;
    }

    public String HFI() {
        return this.HFI;
    }

    public int JXf() {
        return this.ed;
    }

    public com.bytedance.sdk.openadsdk.core.model.ZAy ZAy() {
        return this.f18460pc;
    }

    public int ed() {
        return this.ZAy;
    }

    public hjQ pc() {
        return this.JXf;
    }

    public int ys() {
        return this.ys;
    }

    public void ZAy(boolean z3) {
        this.qQ = z3;
    }

    public ed(int i7, int i9, int i10, String str) {
        this.ZAy = i7;
        this.ed = i9;
        this.ys = i10;
        this.HFI = str;
    }
}
