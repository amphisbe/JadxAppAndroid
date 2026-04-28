package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ExternalOfferReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12636a;

    public ExternalOfferReportingDetails(String str) {
        this.f12636a = new JSONObject(str).optString("externalTransactionToken");
    }

    public String getExternalTransactionToken() {
        return this.f12636a;
    }
}
