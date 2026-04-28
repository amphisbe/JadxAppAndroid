package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f13417b;

    public /* synthetic */ J0(r1 r1Var, int i7) {
        this.f13416a = i7;
        this.f13417b = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13416a) {
            case 0:
                this.f13417b.k();
                break;
            default:
                this.f13417b.l();
                break;
        }
    }
}
