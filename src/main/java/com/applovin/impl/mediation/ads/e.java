package com.applovin.impl.mediation.ads;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxFullscreenAdImpl f14849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14850c;

    public /* synthetic */ e(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, int i7) {
        this.f14848a = i7;
        this.f14849b = maxFullscreenAdImpl;
        this.f14850c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14848a) {
            case 0:
                this.f14849b.c(this.f14850c);
                break;
            case 1:
                this.f14849b.a(this.f14850c);
                break;
            default:
                this.f14849b.b(this.f14850c);
                break;
        }
    }
}
