package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class n5 extends f5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f15126i;

    public n5(C1120t c1120t, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super(c1120t, str, kVar);
        this.f15126i = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.f5
    public w4 a(JSONObject jSONObject) {
        return new u5(jSONObject, this.f15126i, this.f16225a);
    }

    @Override // com.applovin.impl.f5
    public String e() {
        return AbstractC1110n0.d(this.f16225a);
    }

    @Override // com.applovin.impl.f5
    public String f() {
        return AbstractC1110n0.e(this.f16225a);
    }

    @Override // com.applovin.impl.f5
    public void a(int i7, String str) {
        super.a(i7, str);
        this.f15126i.onNativeAdLoadFailed(new AppLovinError(i7, str));
    }
}
