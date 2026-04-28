package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f13407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13408c;

    public /* synthetic */ H0(r1 r1Var, String str, int i7) {
        this.f13406a = i7;
        this.f13407b = r1Var;
        this.f13408c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13406a) {
            case 0:
                this.f13407b.c(this.f13408c);
                break;
            default:
                this.f13407b.b(this.f13408c);
                break;
        }
    }
}
