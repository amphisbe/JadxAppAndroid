package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13412d;

    public /* synthetic */ I(int i7, Object obj, Object obj2, boolean z3) {
        this.f13409a = i7;
        this.f13410b = z3;
        this.f13411c = obj;
        this.f13412d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13409a) {
            case 0:
                ((C1088c0) this.f13411c).a(this.f13410b, (Runnable) this.f13412d);
                break;
            case 1:
                l2.a(this.f13410b, (MaxAdRevenueListener) this.f13411c, (MaxAd) this.f13412d);
                break;
            default:
                l2.a(this.f13410b, (MaxAdRequestListener) this.f13411c, (String) this.f13412d);
                break;
        }
    }

    public /* synthetic */ I(C1088c0 c1088c0, boolean z3, Runnable runnable) {
        this.f13409a = 0;
        this.f13411c = c1088c0;
        this.f13410b = z3;
        this.f13412d = runnable;
    }
}
