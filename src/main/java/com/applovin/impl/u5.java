package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f16077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f16078h;

    public u5(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskProcessNativeAdResponse", kVar);
        this.f16077g = jSONObject;
        this.f16078h = appLovinNativeAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArrayU = Z1.a.u(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, this.f16077g);
        if (jSONArrayU.length() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Processing ad...");
            }
            this.f16225a.q0().a(new com.applovin.impl.sdk.nativeAd.b(JsonUtils.getJSONObject(jSONArrayU, 0, new JSONObject()), this.f16077g, this.f16078h, this.f16225a));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.k(this.f16226b, "No ads were returned from the server");
        }
        a7.a("native_native", MaxAdFormat.NATIVE, this.f16077g, this.f16225a);
        this.f16078h.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
