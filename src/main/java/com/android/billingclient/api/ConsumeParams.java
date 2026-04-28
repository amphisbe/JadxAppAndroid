package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class ConsumeParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12628a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12629a;

        public ConsumeParams build() {
            String str = this.f12629a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            ConsumeParams consumeParams = new ConsumeParams();
            consumeParams.f12628a = str;
            return consumeParams;
        }

        public Builder setPurchaseToken(String str) {
            this.f12629a = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public String getPurchaseToken() {
        return this.f12628a;
    }
}
