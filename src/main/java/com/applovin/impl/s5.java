package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.gms.ads.AdError;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s5 extends w4 implements g2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f15467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1120t f15468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinAdLoadListener f15469i;
    private final boolean j;

    public s5(JSONObject jSONObject, C1120t c1120t, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        this(jSONObject, c1120t, false, appLovinAdLoadListener, kVar);
    }

    private void a(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", AdError.UNDEFINED_DOMAIN);
        if ("applovin".equalsIgnoreCase(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Starting task for AppLovin ad...");
            }
            this.f16225a.q0().a(new x5(jSONObject, this.f15467g, this, this.f16225a));
            return;
        }
        if ("vast".equalsIgnoreCase(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Starting task for VAST ad...");
            }
            this.f16225a.q0().a(v5.a(jSONObject, this.f15467g, this, this.f16225a));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Unable to process ad of unknown type: " + string);
        }
        failedToReceiveAdV2(new AppLovinError(AppLovinErrorCodes.INVALID_RESPONSE, Z1.a.l("Unknown ad type: ", string)));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f15469i;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
        if (this.j || !(appLovinAd instanceof com.applovin.impl.sdk.ad.b)) {
            return;
        }
        this.f16225a.g().a(y1.f16338n, (com.applovin.impl.sdk.ad.b) appLovinAd);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i7) {
        failedToReceiveAdV2(new AppLovinError(i7, ""));
    }

    @Override // com.applovin.impl.g2
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f15469i;
        if (appLovinAdLoadListener == null) {
            return;
        }
        if (appLovinAdLoadListener instanceof g2) {
            ((g2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
        if (this.j) {
            return;
        }
        this.f16225a.g().a(y1.f16340o, this.f15468h, appLovinError);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArrayU = Z1.a.u(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, this.f15467g);
        if (jSONArrayU.length() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Processing ad...");
            }
            a(JsonUtils.getJSONObject(jSONArrayU, 0, new JSONObject()));
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.k(this.f16226b, "No ads were returned from the server");
            }
            a7.a(this.f15468h.e(), this.f15468h.d(), this.f15467g, this.f16225a);
            failedToReceiveAdV2(AppLovinError.NO_FILL);
        }
    }

    public s5(JSONObject jSONObject, C1120t c1120t, boolean z3, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskProcessAdResponse", kVar);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c1120t == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        this.f15467g = jSONObject;
        this.f15468h = c1120t;
        this.f15469i = appLovinAdLoadListener;
        this.j = z3;
    }
}
