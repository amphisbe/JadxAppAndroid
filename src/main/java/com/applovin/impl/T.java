package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdDisplayListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdDisplayListener f13453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f13454c;

    public /* synthetic */ T(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd, int i7) {
        this.f13452a = i7;
        this.f13453b = appLovinAdDisplayListener;
        this.f13454c = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13452a) {
            case 0:
                l2.d(this.f13453b, this.f13454c);
                break;
            default:
                l2.c(this.f13453b, this.f13454c);
                break;
        }
    }
}
