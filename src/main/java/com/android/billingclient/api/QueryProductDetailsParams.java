package com.android.billingclient.api;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QueryProductDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.zzco f12696a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.gms.internal.play_billing.zzco f12697a;

        public QueryProductDetailsParams build() {
            if (this.f12697a != null) {
                return new QueryProductDetailsParams(this);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public Builder setProductList(List<Product> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f12697a = com.google.android.gms.internal.play_billing.zzco.zzk(list);
            return this;
        }
    }

    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12699b;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f12700a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f12701b;

            public Product build() {
                if ("first_party".equals(this.f12701b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f12700a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f12701b != null) {
                    return new Product(this);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public Builder setProductId(String str) {
                this.f12700a = str;
                return this;
            }

            public Builder setProductType(String str) {
                this.f12701b = str;
                return this;
            }
        }

        public /* synthetic */ Product(Builder builder) {
            this.f12698a = builder.f12700a;
            this.f12699b = builder.f12701b;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public final String zza() {
            return this.f12698a;
        }

        public final String zzb() {
            return this.f12699b;
        }
    }

    public /* synthetic */ QueryProductDetailsParams(Builder builder) {
        this.f12696a = builder.f12697a;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final com.google.android.gms.internal.play_billing.zzco zza() {
        return this.f12696a;
    }

    public final String zzb() {
        return ((Product) this.f12696a.get(0)).zzb();
    }
}
