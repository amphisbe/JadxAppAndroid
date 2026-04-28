package com.applovin.impl.sdk;

import android.view.InputEvent;
import com.applovin.impl.sdk.c;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15945d;

    public /* synthetic */ s(int i7, Object obj, Object obj2, Object obj3) {
        this.f15942a = i7;
        this.f15943b = obj;
        this.f15944c = obj2;
        this.f15945d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15942a) {
            case 0:
                ((AppLovinAdServiceImpl) this.f15943b).a((AppLovinAdLoadListener) this.f15944c, (AppLovinAd) this.f15945d);
                break;
            case 1:
                ((AppLovinAdServiceImpl) this.f15943b).a((AppLovinError) this.f15945d, (AppLovinAdLoadListener) this.f15944c);
                break;
            case 2:
                ((c) this.f15943b).a((com.applovin.impl.sdk.ad.b) this.f15944c, (c.b) this.f15945d);
                break;
            case 3:
                ((n) this.f15943b).a((Long) this.f15944c, this.f15945d);
                break;
            default:
                ((r) this.f15943b).a((List) this.f15944c, (InputEvent) this.f15945d);
                break;
        }
    }

    public /* synthetic */ s(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f15942a = 1;
        this.f15943b = appLovinAdServiceImpl;
        this.f15945d = appLovinError;
        this.f15944c = appLovinAdLoadListener;
    }
}
