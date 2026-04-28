package com.applovin.impl;

import com.applovin.impl.C1127w0;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinPostbackListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13451d;

    public /* synthetic */ S0(Object obj, int i7, int i9, Object obj2) {
        this.f13448a = i9;
        this.f13450c = obj;
        this.f13451d = obj2;
        this.f13449b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13448a) {
            case 0:
                ((C1127w0) this.f13450c).b((C1127w0.c) this.f13451d, this.f13449b);
                break;
            case 1:
                l2.b((AppLovinAdRewardListener) this.f13450c, (AppLovinAd) this.f13451d, this.f13449b);
                break;
            default:
                l2.b((AppLovinPostbackListener) this.f13450c, (String) this.f13451d, this.f13449b);
                break;
        }
    }
}
