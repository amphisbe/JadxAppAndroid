package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class QueryPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12704a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12705a;

        public QueryPurchasesParams build() {
            if (this.f12705a != null) {
                return new QueryPurchasesParams(this);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public Builder setProductType(String str) {
            this.f12705a = str;
            return this;
        }
    }

    public /* synthetic */ QueryPurchasesParams(Builder builder) {
        this.f12704a = builder.f12705a;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final String zza() {
        return this.f12704a;
    }
}
