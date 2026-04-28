package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class QueryPurchaseHistoryParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12702a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12703a;

        public QueryPurchaseHistoryParams build() {
            if (this.f12703a != null) {
                return new QueryPurchaseHistoryParams(this);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public Builder setProductType(String str) {
            this.f12703a = str;
            return this;
        }
    }

    public /* synthetic */ QueryPurchaseHistoryParams(Builder builder) {
        this.f12702a = builder.f12703a;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final String zza() {
        return this.f12702a;
    }
}
