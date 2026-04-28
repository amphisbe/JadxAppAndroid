package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxNativeAdListener f13368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaxAd f13369d;

    public /* synthetic */ A0(boolean z3, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd, int i7) {
        this.f13366a = i7;
        this.f13367b = z3;
        this.f13368c = maxNativeAdListener;
        this.f13369d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13366a) {
            case 0:
                l2.a(this.f13367b, this.f13368c, this.f13369d);
                break;
            default:
                l2.b(this.f13367b, this.f13368c, this.f13369d);
                break;
        }
    }
}
