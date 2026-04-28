package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f13435b;

    public /* synthetic */ P(f3 f3Var, int i7) {
        this.f13434a = i7;
        this.f13435b = f3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13434a) {
            case 0:
                this.f13435b.h();
                break;
            default:
                this.f13435b.d();
                break;
        }
    }
}
