package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f28852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f28853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f28855d;

    public b0() {
        this.f28854c = 0;
        this.f28855d = "";
        this.f28852a = null;
    }

    public abstract int a();

    public void a(long j) {
        this.f28853b = j;
    }

    public int b() {
        return this.f28854c;
    }

    public void a(int i7) {
        this.f28854c = i7;
    }

    public b0(q qVar) {
        this.f28854c = 0;
        this.f28855d = "";
        this.f28852a = qVar;
    }

    public b0(String str) {
        super(str);
        this.f28854c = 0;
        this.f28855d = "";
        this.f28852a = null;
    }

    public b0(Throwable th) {
        super(th);
        this.f28854c = 0;
        this.f28855d = "";
        this.f28852a = null;
    }
}
