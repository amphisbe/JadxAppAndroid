package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdRewardListener f13472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f13473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f13474d;

    public /* synthetic */ W(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map, int i7) {
        this.f13471a = i7;
        this.f13472b = appLovinAdRewardListener;
        this.f13473c = appLovinAd;
        this.f13474d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13471a) {
            case 0:
                l2.e(this.f13472b, this.f13473c, this.f13474d);
                break;
            case 1:
                l2.d(this.f13472b, this.f13473c, this.f13474d);
                break;
            default:
                l2.f(this.f13472b, this.f13473c, this.f13474d);
                break;
        }
    }
}
