package com.android.billingclient.api;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UserChoiceDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f12714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12715b;

    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12718c;

        public Product(JSONObject jSONObject) {
            this.f12716a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.f12717b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.f12718c = true == strOptString.isEmpty() ? null : strOptString;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return this.f12716a.equals(product.getId()) && this.f12717b.equals(product.getType()) && Objects.equals(this.f12718c, product.getOfferToken());
        }

        public String getId() {
            return this.f12716a;
        }

        public String getOfferToken() {
            return this.f12718c;
        }

        public String getType() {
            return this.f12717b;
        }

        public int hashCode() {
            return Objects.hash(this.f12716a, this.f12717b, this.f12718c);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{id: ");
            sb2.append(this.f12716a);
            sb2.append(", type: ");
            sb2.append(this.f12717b);
            sb2.append(", offer token: ");
            return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f12718c, "}");
        }
    }

    public UserChoiceDetails(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f12714a = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new Product(jSONObjectOptJSONObject));
                }
            }
        }
        this.f12715b = arrayList;
    }

    public String getExternalTransactionToken() {
        return this.f12714a.optString("externalTransactionToken");
    }

    public String getOriginalExternalTransactionId() {
        String strOptString = this.f12714a.optString("originalExternalTransactionId");
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }

    public List<Product> getProducts() {
        return this.f12715b;
    }
}
