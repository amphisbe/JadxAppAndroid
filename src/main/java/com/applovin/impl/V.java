package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxAdListener f13467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaxAd f13468d;

    public /* synthetic */ V(boolean z3, MaxAdListener maxAdListener, MaxAd maxAd, int i7) {
        this.f13465a = i7;
        this.f13466b = z3;
        this.f13467c = maxAdListener;
        this.f13468d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13465a) {
            case 0:
                l2.c(this.f13466b, this.f13467c, this.f13468d);
                break;
            case 1:
                l2.a(this.f13466b, this.f13467c, this.f13468d);
                break;
            case 2:
                l2.d(this.f13466b, this.f13467c, this.f13468d);
                break;
            case 3:
                l2.b(this.f13466b, this.f13467c, this.f13468d);
                break;
            case 4:
                l2.e(this.f13466b, this.f13467c, this.f13468d);
                break;
            default:
                l2.f(this.f13466b, this.f13467c, this.f13468d);
                break;
        }
    }
}
