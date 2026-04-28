package com.applovin.impl.mediation.ads;

import com.applovin.impl.s2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxAdViewImpl f14846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s2 f14847c;

    public /* synthetic */ d(MaxAdViewImpl maxAdViewImpl, s2 s2Var, int i7) {
        this.f14845a = i7;
        this.f14846b = maxAdViewImpl;
        this.f14847c = s2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14845a) {
            case 0:
                this.f14846b.b(this.f14847c);
                break;
            default:
                this.f14846b.a(this.f14847c);
                break;
        }
    }
}
