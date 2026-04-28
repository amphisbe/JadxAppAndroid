package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s3 f13428b;

    public /* synthetic */ M0(s3 s3Var, int i7) {
        this.f13427a = i7;
        this.f13428b = s3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13427a) {
            case 0:
                this.f13428b.b();
                break;
            case 1:
                this.f13428b.d();
                break;
            default:
                this.f13428b.c();
                break;
        }
    }
}
