package com.bytedance.sdk.component.CjQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed implements Comparable<ed>, Runnable {
    private long HFI;
    private Runnable JXf;
    private int ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18113pc;
    private long ys;

    public ed(String str) {
        this.ZAy = 5;
        this.ed = str;
    }

    public Runnable HFI() {
        return this.JXf;
    }

    public long JXf() {
        return this.f18113pc;
    }

    public void ZAy(int i7) {
        this.ZAy = i7;
    }

    public String ed() {
        return this.ed;
    }

    public long pc() {
        return this.ys;
    }

    public long ys() {
        return this.HFI;
    }

    public void JXf(long j) {
        this.HFI = j;
    }

    public int ZAy() {
        return this.ZAy;
    }

    public void ed(long j) {
        this.ys = j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(ed edVar) {
        if (ZAy() < edVar.ZAy()) {
            return 1;
        }
        return ZAy() >= edVar.ZAy() ? -1 : 0;
    }

    public ed(int i7, String str) {
        this.ZAy = i7;
        this.ed = str;
    }

    public void ZAy(long j) {
        this.f18113pc = j;
    }

    public ed(String str, Runnable runnable) {
        this.ZAy = 5;
        this.ed = str;
        this.JXf = runnable;
    }
}
