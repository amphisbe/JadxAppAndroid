package com.applovin.impl;

import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.vungle.ads.internal.network.TpatRequest;
import com.vungle.ads.internal.network.TpatSender;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13462e;

    public /* synthetic */ U(int i7, Object obj, Object obj2, Object obj3, boolean z3) {
        this.f13458a = i7;
        this.f13459b = z3;
        this.f13460c = obj;
        this.f13461d = obj2;
        this.f13462e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13458a) {
            case 0:
                l2.a(this.f13459b, (MaxAdListener) this.f13460c, (String) this.f13461d, (MaxError) this.f13462e);
                break;
            case 1:
                l2.a(this.f13459b, (MaxNativeAdListener) this.f13460c, (MaxNativeAdView) this.f13461d, (MaxAd) this.f13462e);
                break;
            case 2:
                l2.a(this.f13459b, (MaxAdListener) this.f13460c, (MaxAd) this.f13461d, (MaxReward) this.f13462e);
                break;
            case 3:
                l2.a(this.f13459b, (MaxNativeAdListener) this.f13460c, (String) this.f13461d, (MaxError) this.f13462e);
                break;
            case 4:
                l2.a(this.f13459b, (MaxAdExpirationListener) this.f13460c, (MaxAd) this.f13461d, (MaxAd) this.f13462e);
                break;
            case 5:
                l2.a(this.f13459b, (MaxAdListener) this.f13460c, (MaxAd) this.f13461d, (MaxError) this.f13462e);
                break;
            case 6:
                ((EventServiceImpl) this.f13460c).a((String) this.f13461d, (Map) this.f13462e, this.f13459b);
                break;
            default:
                TpatSender.m214sendTpat$lambda1((TpatSender) this.f13460c, (TpatRequest) this.f13462e, (String) this.f13461d, this.f13459b);
                break;
        }
    }

    public /* synthetic */ U(EventServiceImpl eventServiceImpl, String str, Map map, boolean z3) {
        this.f13458a = 6;
        this.f13460c = eventServiceImpl;
        this.f13461d = str;
        this.f13462e = map;
        this.f13459b = z3;
    }

    public /* synthetic */ U(TpatSender tpatSender, TpatRequest tpatRequest, String str, boolean z3) {
        this.f13458a = 7;
        this.f13460c = tpatSender;
        this.f13462e = tpatRequest;
        this.f13461d = str;
        this.f13459b = z3;
    }
}
