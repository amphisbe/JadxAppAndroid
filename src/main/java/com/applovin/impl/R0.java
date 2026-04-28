package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f13446b;

    public /* synthetic */ R0(v1 v1Var, int i7) {
        this.f13445a = i7;
        this.f13446b = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13445a) {
            case 0:
                this.f13446b.O();
                break;
            case 1:
                this.f13446b.K();
                break;
            case 2:
                this.f13446b.L();
                break;
            case 3:
                this.f13446b.I();
                break;
            case 4:
                this.f13446b.J();
                break;
            case 5:
                this.f13446b.Q();
                break;
            default:
                this.f13446b.M();
                break;
        }
    }
}
