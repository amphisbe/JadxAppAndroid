package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SkuDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f12709b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f12711b;

        public SkuDetailsParams build() {
            String str = this.f12710a;
            if (str == null) {
                throw new IllegalArgumentException("SKU type must be set");
            }
            if (this.f12711b == null) {
                throw new IllegalArgumentException("SKU list must be set");
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.f12708a = str;
            skuDetailsParams.f12709b = this.f12711b;
            return skuDetailsParams;
        }

        public Builder setSkusList(List<String> list) {
            this.f12711b = new ArrayList(list);
            return this;
        }

        public Builder setType(String str) {
            this.f12710a = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public String getSkuType() {
        return this.f12708a;
    }

    public List<String> getSkusList() {
        return this.f12709b;
    }
}
