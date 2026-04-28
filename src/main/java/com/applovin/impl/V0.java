package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y3 f13470b;

    public /* synthetic */ V0(y3 y3Var, int i7) {
        this.f13469a = i7;
        this.f13470b = y3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13469a) {
            case 0:
                this.f13470b.m();
                break;
            case 1:
                this.f13470b.q();
                break;
            case 2:
                this.f13470b.t();
                break;
            case 3:
                this.f13470b.k();
                break;
            case 4:
                this.f13470b.l();
                break;
            case 5:
                this.f13470b.r();
                break;
            case 6:
                this.f13470b.p();
                break;
            case 7:
                this.f13470b.u();
                break;
            case 8:
                this.f13470b.s();
                break;
            case 9:
                this.f13470b.n();
                break;
            default:
                this.f13470b.o();
                break;
        }
    }
}
