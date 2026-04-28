package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f15957b;

    public /* synthetic */ v(d dVar, int i7) {
        this.f15956a = i7;
        this.f15957b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15956a) {
            case 0:
                this.f15957b.c();
                break;
            default:
                this.f15957b.d();
                break;
        }
    }
}
