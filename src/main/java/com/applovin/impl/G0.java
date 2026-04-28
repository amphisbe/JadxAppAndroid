package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.adview.g f13402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f13403c;

    public /* synthetic */ G0(com.applovin.impl.adview.g gVar, Runnable runnable, int i7) {
        this.f13401a = i7;
        this.f13402b = gVar;
        this.f13403c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13401a) {
            case 0:
                r1.c(this.f13402b, this.f13403c);
                break;
            case 1:
                r1.a(this.f13402b, this.f13403c);
                break;
            default:
                r1.b(this.f13402b, this.f13403c);
                break;
        }
    }
}
