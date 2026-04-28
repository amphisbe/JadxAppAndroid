package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1090d0 f13422b;

    public /* synthetic */ L(C1090d0 c1090d0, int i7) {
        this.f13421a = i7;
        this.f13422b = c1090d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13421a) {
            case 0:
                this.f13422b.a();
                break;
            default:
                this.f13422b.c();
                break;
        }
    }
}
