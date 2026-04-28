package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class AcknowledgePurchaseParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12590a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12591a;

        public AcknowledgePurchaseParams build() {
            String str = this.f12591a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            AcknowledgePurchaseParams acknowledgePurchaseParams = new AcknowledgePurchaseParams();
            acknowledgePurchaseParams.f12590a = str;
            return acknowledgePurchaseParams;
        }

        public Builder setPurchaseToken(String str) {
            this.f12591a = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public String getPurchaseToken() {
        return this.f12590a;
    }
}
