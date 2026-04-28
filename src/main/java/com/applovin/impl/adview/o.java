package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f13657b;

    public /* synthetic */ o(a aVar, int i7) {
        this.f13656a = i7;
        this.f13657b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13656a) {
            case 0:
                this.f13657b.s();
                break;
            case 1:
                this.f13657b.p();
                break;
            case 2:
                this.f13657b.r();
                break;
            case 3:
                this.f13657b.q();
                break;
            case 4:
                this.f13657b.t();
                break;
            default:
                this.f13657b.o();
                break;
        }
    }
}
