package com.android.billingclient.api;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f12707b;

    public SkuDetails(String str) throws JSONException {
        this.f12706a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f12707b = jSONObject;
        if (TextUtils.isEmpty(jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            throw new IllegalArgumentException("SKU cannot be empty.");
        }
        if (TextUtils.isEmpty(jSONObject.optString("type"))) {
            throw new IllegalArgumentException("SkuType cannot be empty.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f12706a, ((SkuDetails) obj).f12706a);
        }
        return false;
    }

    public String getDescription() {
        return this.f12707b.optString("description");
    }

    public String getFreeTrialPeriod() {
        return this.f12707b.optString("freeTrialPeriod");
    }

    public String getIconUrl() {
        return this.f12707b.optString("iconUrl");
    }

    public String getIntroductoryPrice() {
        return this.f12707b.optString("introductoryPrice");
    }

    public long getIntroductoryPriceAmountMicros() {
        return this.f12707b.optLong("introductoryPriceAmountMicros");
    }

    public int getIntroductoryPriceCycles() {
        return this.f12707b.optInt("introductoryPriceCycles");
    }

    public String getIntroductoryPricePeriod() {
        return this.f12707b.optString("introductoryPricePeriod");
    }

    public String getOriginalJson() {
        return this.f12706a;
    }

    public String getOriginalPrice() {
        JSONObject jSONObject = this.f12707b;
        return jSONObject.has("original_price") ? jSONObject.optString("original_price") : getPrice();
    }

    public long getOriginalPriceAmountMicros() {
        JSONObject jSONObject = this.f12707b;
        return jSONObject.has("original_price_micros") ? jSONObject.optLong("original_price_micros") : getPriceAmountMicros();
    }

    public String getPrice() {
        return this.f12707b.optString("price");
    }

    public long getPriceAmountMicros() {
        return this.f12707b.optLong("price_amount_micros");
    }

    public String getPriceCurrencyCode() {
        return this.f12707b.optString("price_currency_code");
    }

    public String getSku() {
        return this.f12707b.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
    }

    public String getSubscriptionPeriod() {
        return this.f12707b.optString("subscriptionPeriod");
    }

    public String getTitle() {
        return this.f12707b.optString(CampaignEx.JSON_KEY_TITLE);
    }

    public String getType() {
        return this.f12707b.optString("type");
    }

    public int hashCode() {
        return this.f12706a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f12706a));
    }

    public int zza() {
        return this.f12707b.optInt(CampaignEx.JSON_KEY_OFFER_TYPE);
    }

    public String zzb() {
        return this.f12707b.optString("offer_id");
    }

    public String zzc() {
        JSONObject jSONObject = this.f12707b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    public final String zzd() {
        return this.f12707b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    public String zze() {
        return this.f12707b.optString("serializedDocid");
    }
}
