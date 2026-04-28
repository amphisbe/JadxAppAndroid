package com.applovin.impl;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.sdk.AppLovinAd;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdViewEventListener f13485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f13486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdView f13487d;

    public /* synthetic */ Y(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, int i7) {
        this.f13484a = i7;
        this.f13485b = appLovinAdViewEventListener;
        this.f13486c = appLovinAd;
        this.f13487d = appLovinAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13484a) {
            case 0:
                l2.e(this.f13485b, this.f13486c, this.f13487d);
                break;
            case 1:
                l2.f(this.f13485b, this.f13486c, this.f13487d);
                break;
            default:
                l2.d(this.f13485b, this.f13486c, this.f13487d);
                break;
        }
    }
}
