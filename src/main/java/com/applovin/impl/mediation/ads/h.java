package com.applovin.impl.mediation.ads;

import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.t2;
import com.applovin.mediation.MaxAd;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.InterfaceC0025a f14860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxAd f14861c;

    public /* synthetic */ h(a.InterfaceC0025a interfaceC0025a, MaxAd maxAd, int i7) {
        this.f14859a = i7;
        this.f14860b = interfaceC0025a;
        this.f14861c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14859a) {
            case 0:
                ((MaxNativeAdLoaderImpl.c) this.f14860b).a(this.f14861c);
                break;
            default:
                ((MaxFullscreenAdImpl.b) this.f14860b).a((t2) this.f14861c);
                break;
        }
    }
}
