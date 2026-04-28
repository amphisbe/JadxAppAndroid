package com.applovin.impl.mediation.ads;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxAdViewImpl f14844b;

    public /* synthetic */ c(MaxAdViewImpl maxAdViewImpl, int i7) {
        this.f14843a = i7;
        this.f14844b = maxAdViewImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14843a) {
            case 0:
                this.f14844b.g();
                break;
            default:
                this.f14844b.c();
                break;
        }
    }
}
