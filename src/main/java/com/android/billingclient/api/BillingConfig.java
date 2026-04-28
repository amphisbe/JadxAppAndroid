package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BillingConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12599a;

    public BillingConfig(String str) {
        this.f12599a = new JSONObject(str).optString("countryCode");
    }

    public String getCountryCode() {
        return this.f12599a;
    }
}
