package com.applovin.impl.mediation.ads;

import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxFullscreenAdImpl.b f14852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxAd f14853c;

    public /* synthetic */ f(MaxFullscreenAdImpl.b bVar, MaxAd maxAd, int i7) {
        this.f14851a = i7;
        this.f14852b = bVar;
        this.f14853c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14851a) {
            case 0:
                this.f14852b.a(this.f14853c);
                break;
            default:
                this.f14852b.b(this.f14853c);
                break;
        }
    }
}
