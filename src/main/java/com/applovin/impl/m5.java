package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m5 extends f5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinAdLoadListener f14706i;

    public m5(C1120t c1120t, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        this(c1120t, appLovinAdLoadListener, "TaskFetchNextAd", kVar);
    }

    @Override // com.applovin.impl.f5
    public w4 a(JSONObject jSONObject) {
        return new s5(jSONObject, this.f13932g, this.f14706i, this.f16225a);
    }

    @Override // com.applovin.impl.f5
    public String e() {
        return AbstractC1110n0.a(this.f16225a);
    }

    @Override // com.applovin.impl.f5
    public String f() {
        return AbstractC1110n0.b(this.f16225a);
    }

    public m5(C1120t c1120t, AppLovinAdLoadListener appLovinAdLoadListener, String str, com.applovin.impl.sdk.k kVar) {
        super(c1120t, str, kVar);
        this.f14706i = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.f5
    public void a(int i7, String str) {
        super.a(i7, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.f14706i;
        if (!(appLovinAdLoadListener instanceof g2)) {
            appLovinAdLoadListener.failedToReceiveAd(i7);
        } else {
            ((g2) this.f14706i).failedToReceiveAdV2(new AppLovinError(i7, str));
        }
    }
}
