package com.applovin.impl;

import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinBidTokenCollectionListener f13491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13492c;

    public /* synthetic */ Z(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str, int i7) {
        this.f13490a = i7;
        this.f13491b = appLovinBidTokenCollectionListener;
        this.f13492c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13490a) {
            case 0:
                l2.c(this.f13491b, this.f13492c);
                break;
            default:
                l2.d(this.f13491b, this.f13492c);
                break;
        }
    }
}
