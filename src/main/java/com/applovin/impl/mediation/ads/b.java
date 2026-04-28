package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.s7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.t7;
import com.applovin.impl.u2;

/* JADX INFO: loaded from: classes.dex */
public class b implements t7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f14838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2 f14839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t7 f14840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s7 f14841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.InterfaceC0025a f14842e;

    public b(u2 u2Var, ViewGroup viewGroup, a.InterfaceC0025a interfaceC0025a, k kVar) {
        this.f14838a = kVar;
        this.f14839b = u2Var;
        this.f14842e = interfaceC0025a;
        this.f14841d = new s7(viewGroup, kVar);
        t7 t7Var = new t7(viewGroup, kVar, this);
        this.f14840c = t7Var;
        t7Var.a(u2Var);
        kVar.O();
        if (o.a()) {
            kVar.O().a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    public void a() {
        this.f14840c.b();
    }

    public u2 b() {
        return this.f14839b;
    }

    public void c() {
        this.f14838a.O();
        if (o.a()) {
            this.f14838a.O().a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.f14839b.n0().compareAndSet(false, true)) {
            this.f14838a.O();
            if (o.a()) {
                this.f14838a.O().a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.f14839b.getNativeAd().isExpired()) {
                o.h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.f14838a.f().a(this.f14839b);
            }
            this.f14838a.X().processRawAdImpression(this.f14839b, this.f14842e);
        }
    }

    @Override // com.applovin.impl.t7.a
    public void onLogVisibilityImpression() {
        a(this.f14841d.a(this.f14839b));
    }

    private void a(long j) {
        if (this.f14839b.p0().compareAndSet(false, true)) {
            this.f14838a.O();
            if (o.a()) {
                this.f14838a.O().a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.f14838a.X().processViewabilityAdImpressionPostback(this.f14839b, j, this.f14842e);
        }
    }
}
