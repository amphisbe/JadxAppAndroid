package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.OB;

/* JADX INFO: loaded from: classes.dex */
public class RMZ {
    private long CjQ;
    private long HFI;
    private long JEb;
    public boolean ZAy;
    private long cMH;
    public long ed;
    private int par;
    private long qQ;
    private long ys;
    private OB JXf = OB.JXf();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private OB f18540pc = OB.JXf();

    public int CjQ() {
        return this.par;
    }

    public long HFI() {
        return this.JEb;
    }

    public long JXf() {
        return this.HFI;
    }

    public void ZAy(OB ob2, OB ob3, int i7, OB ob4) {
        this.ys = ob2.ZAy(this.JXf);
        this.HFI = ob3.ZAy(ob2);
        this.qQ = i7;
        this.CjQ = ob4.ZAy(ob3);
    }

    public void ed(OB ob2) {
        this.f18540pc = ob2;
        this.JEb = ob2.ZAy(this.JXf);
    }

    public long pc() {
        return this.qQ;
    }

    public long qQ() {
        return this.cMH;
    }

    public long ys() {
        return this.CjQ;
    }

    public long ed() {
        return this.ys;
    }

    public void ZAy(OB ob2) {
        this.JXf = ob2;
    }

    public OB ZAy() {
        return this.JXf;
    }

    public void ZAy(long j) {
        this.cMH = j;
    }

    public void ZAy(int i7) {
        this.par = i7;
    }
}
