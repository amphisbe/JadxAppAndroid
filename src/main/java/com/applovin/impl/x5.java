package com.applovin.impl;

import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class x5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f16268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f16269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinAdLoadListener f16270i;

    public x5(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderAppLovinAd", kVar);
        this.f16268g = jSONObject;
        this.f16269h = jSONObject2;
        this.f16270i = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Rendering ad...");
        }
        com.applovin.impl.sdk.ad.a aVar = new com.applovin.impl.sdk.ad.a(this.f16268g, this.f16269h, this.f16225a);
        boolean zBooleanValue = JsonUtils.getBoolean(this.f16268g, "gs_load_immediately", Boolean.FALSE).booleanValue();
        boolean zBooleanValue2 = JsonUtils.getBoolean(this.f16268g, "vs_load_immediately", Boolean.TRUE).booleanValue();
        a5 a5Var = new a5(aVar, this.f16225a, this.f16270i);
        a5Var.c(zBooleanValue2);
        a5Var.b(zBooleanValue);
        this.f16225a.q0().a((w4) a5Var, r5.b.CACHING);
    }
}
