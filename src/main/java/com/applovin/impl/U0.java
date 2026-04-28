package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w3 f13464b;

    public /* synthetic */ U0(w3 w3Var, int i7) {
        this.f13463a = i7;
        this.f13464b = w3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13463a) {
            case 0:
                this.f13464b.f();
                break;
            default:
                this.f13464b.g();
                break;
        }
    }
}
