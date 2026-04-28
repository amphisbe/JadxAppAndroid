package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AlternativeBillingOnlyReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12592a;

    public AlternativeBillingOnlyReportingDetails(String str) {
        this.f12592a = new JSONObject(str).optString("externalTransactionToken");
    }

    public String getExternalTransactionToken() {
        return this.f12592a;
    }
}
