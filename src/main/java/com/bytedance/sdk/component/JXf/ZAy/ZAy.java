package com.bytedance.sdk.component.JXf.ZAy;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    long CjQ;
    long HFI;
    long JXf;
    long ZAy = SystemClock.elapsedRealtime();
    long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    long f18145pc;
    long qQ;
    long ys;

    public long CjQ() {
        return this.f18145pc;
    }

    public void GEA() {
        this.ed = SystemClock.elapsedRealtime();
    }

    public long HFI() {
        return this.HFI;
    }

    public long JEb() {
        return this.ys;
    }

    public void JXf() {
        this.ys = SystemClock.elapsedRealtime();
    }

    public long QgL() {
        return this.CjQ;
    }

    public void TH() {
        this.CjQ = SystemClock.elapsedRealtime();
    }

    public void ZAy() {
        this.JXf = SystemClock.elapsedRealtime();
    }

    public long bzE() {
        return this.ed;
    }

    public long cMH() {
        return this.qQ;
    }

    public void ed() {
        this.f18145pc = SystemClock.elapsedRealtime();
    }

    public void par() {
        this.qQ = SystemClock.elapsedRealtime();
    }

    public long pc() {
        return this.ZAy;
    }

    public long qQ() {
        return this.JXf;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.ZAy + ", asyncCallExecTs=" + this.ed + ", requestStartExecTs=" + this.JXf + ", requestConnectStartTs=" + this.f18145pc + ", requestConnectFinishTs=" + this.ys + ", reqCallServerStartTs=" + this.qQ + ", reqCallServerFinishTs=" + this.CjQ + '}';
    }

    public void ys() {
        this.HFI = SystemClock.elapsedRealtime();
    }
}
