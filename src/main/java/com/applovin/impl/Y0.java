package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1133z0 f13489b;

    public /* synthetic */ Y0(C1133z0 c1133z0, int i7) {
        this.f13488a = i7;
        this.f13489b = c1133z0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13488a) {
            case 0:
                this.f13489b.j();
                break;
            case 1:
                this.f13489b.i();
                break;
            default:
                this.f13489b.e();
                break;
        }
    }
}
