package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.k f13371b;

    public /* synthetic */ B(int i7, com.applovin.impl.sdk.k kVar) {
        this.f13370a = i7;
        this.f13371b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13370a) {
            case 0:
                a8.d(this.f13371b);
                break;
            default:
                e2.a(this.f13371b);
                break;
        }
    }
}
