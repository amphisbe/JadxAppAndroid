package com.android.billingclient.api;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class BillingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12625b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12627b;

        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.f12624a = this.f12626a;
            billingResult.f12625b = this.f12627b;
            return billingResult;
        }

        public Builder setDebugMessage(String str) {
            this.f12627b = str;
            return this;
        }

        public Builder setResponseCode(int i7) {
            this.f12626a = i7;
            return this;
        }
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f12627b = "";
        return builder;
    }

    public String getDebugMessage() {
        return this.f12625b;
    }

    public int getResponseCode() {
        return this.f12624a;
    }

    public String toString() {
        return AbstractC4549a.h("Response Code: ", com.google.android.gms.internal.play_billing.zze.zzi(this.f12624a), ", Debug Message: ", this.f12625b);
    }
}
