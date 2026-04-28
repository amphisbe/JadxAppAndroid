package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15845b;

    public /* synthetic */ d(Object obj, int i7) {
        this.f15844a = i7;
        this.f15845b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15844a) {
            case 0:
                ((AppLovinVastMediaView.e) this.f15845b).a();
                break;
            case 1:
                ((AppLovinVastMediaView.f) this.f15845b).a();
                break;
            default:
                ((AppLovinNativeAdImpl) this.f15845b).lambda$unregisterViewsForInteraction$0();
                break;
        }
    }
}
