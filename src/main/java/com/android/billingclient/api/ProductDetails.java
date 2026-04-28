package com.android.billingclient.api;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ProductDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f12645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12652i;
    public final ArrayList j;
    public final ArrayList k;

    public static final class InstallmentPlanDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12654b;

        public InstallmentPlanDetails(JSONObject jSONObject) {
            this.f12653a = jSONObject.getInt("commitmentPaymentsCount");
            this.f12654b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.f12653a;
        }

        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.f12654b;
        }
    }

    public static final class OneTimePurchaseOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f12659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final zzcs f12660f;

        public OneTimePurchaseOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f12655a = jSONObject.optString("formattedPrice");
            this.f12656b = jSONObject.optLong("priceAmountMicros");
            this.f12657c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            zzcs zzcsVar = null;
            this.f12658d = true == strOptString.isEmpty() ? null : strOptString;
            jSONObject.optString("offerId").getClass();
            jSONObject.optString("purchaseOptionId").getClass();
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i7));
                }
            }
            com.google.android.gms.internal.play_billing.zzco.zzk(arrayList);
            if (jSONObject.has("fullPriceMicros")) {
                jSONObject.optLong("fullPriceMicros");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.getInt("percentageDiscount");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getLong("startTimeMillis");
                jSONObjectOptJSONObject2.getLong("endTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            if (jSONObjectOptJSONObject3 != null) {
                jSONObjectOptJSONObject3.getInt("maximumQuantity");
                jSONObjectOptJSONObject3.getInt("remainingQuantity");
            }
            this.f12659e = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            if (jSONObjectOptJSONObject5 != null) {
                jSONObjectOptJSONObject5.getString("rentalPeriod");
                jSONObjectOptJSONObject5.optString("rentalExpirationPeriod").getClass();
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            if (jSONObjectOptJSONObject6 != null) {
                zzcsVar = new zzcs();
                jSONObjectOptJSONObject6.getString("type");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray("balanceThresholds");
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i9)));
                    }
                }
                new PricingPhases(jSONObjectOptJSONObject6.getJSONArray("pricingPhases"));
            }
            this.f12660f = zzcsVar;
        }

        public String getFormattedPrice() {
            return this.f12655a;
        }

        public long getPriceAmountMicros() {
            return this.f12656b;
        }

        public String getPriceCurrencyCode() {
            return this.f12657c;
        }

        public final zzcs zza() {
            return this.f12660f;
        }

        public final String zzb() {
            return this.f12658d;
        }
    }

    public static final class PricingPhase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12665e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f12666f;

        public PricingPhase(JSONObject jSONObject) {
            this.f12664d = jSONObject.optString("billingPeriod");
            this.f12663c = jSONObject.optString("priceCurrencyCode");
            this.f12661a = jSONObject.optString("formattedPrice");
            this.f12662b = jSONObject.optLong("priceAmountMicros");
            this.f12666f = jSONObject.optInt("recurrenceMode");
            this.f12665e = jSONObject.optInt("billingCycleCount");
        }

        public int getBillingCycleCount() {
            return this.f12665e;
        }

        public String getBillingPeriod() {
            return this.f12664d;
        }

        public String getFormattedPrice() {
            return this.f12661a;
        }

        public long getPriceAmountMicros() {
            return this.f12662b;
        }

        public String getPriceCurrencyCode() {
            return this.f12663c;
        }

        public int getRecurrenceMode() {
            return this.f12666f;
        }
    }

    public static class PricingPhases {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f12667a;

        public PricingPhases(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new PricingPhase(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f12667a = arrayList;
        }

        public List<PricingPhase> getPricingPhaseList() {
            return this.f12667a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    public static final class SubscriptionOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final PricingPhases f12671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f12672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final InstallmentPlanDetails f12673f;

        public SubscriptionOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f12668a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f12669b = true == strOptString.isEmpty() ? null : strOptString;
            this.f12670c = jSONObject.getString("offerIdToken");
            this.f12671d = new PricingPhases(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f12673f = jSONObjectOptJSONObject != null ? new InstallmentPlanDetails(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                jSONObjectOptJSONObject2.optString(CampaignEx.JSON_KEY_TITLE);
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new PricingPhase(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i7));
                }
            }
            this.f12672e = arrayList;
        }

        public String getBasePlanId() {
            return this.f12668a;
        }

        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.f12673f;
        }

        public String getOfferId() {
            return this.f12669b;
        }

        public List<String> getOfferTags() {
            return this.f12672e;
        }

        public String getOfferToken() {
            return this.f12670c;
        }

        public PricingPhases getPricingPhases() {
            return this.f12671d;
        }
    }

    public ProductDetails(String str) {
        this.f12644a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f12645b = jSONObject;
        String strOptString = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f12646c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f12647d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f12648e = jSONObject.optString(CampaignEx.JSON_KEY_TITLE);
        this.f12649f = jSONObject.optString("name");
        this.f12650g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f12651h = jSONObject.optString("skuDetailsToken");
        this.f12652i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                arrayList.add(new SubscriptionOfferDetails(jSONArrayOptJSONArray.getJSONObject(i7)));
            }
            this.j = arrayList;
        } else {
            this.j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f12645b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f12645b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                arrayList2.add(new OneTimePurchaseOfferDetails(jSONArrayOptJSONArray2.getJSONObject(i9)));
            }
            this.k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.k = null;
        } else {
            arrayList2.add(new OneTimePurchaseOfferDetails(jSONObjectOptJSONObject));
            this.k = arrayList2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDetails) {
            return TextUtils.equals(this.f12644a, ((ProductDetails) obj).f12644a);
        }
        return false;
    }

    public String getDescription() {
        return this.f12650g;
    }

    public String getName() {
        return this.f12649f;
    }

    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        ArrayList arrayList = this.k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (OneTimePurchaseOfferDetails) arrayList.get(0);
    }

    public String getProductId() {
        return this.f12646c;
    }

    public String getProductType() {
        return this.f12647d;
    }

    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.j;
    }

    public String getTitle() {
        return this.f12648e;
    }

    public int hashCode() {
        return this.f12644a.hashCode();
    }

    public String toString() {
        String string = this.f12645b.toString();
        String strValueOf = String.valueOf(this.j);
        StringBuilder sb2 = new StringBuilder("ProductDetails{jsonString='");
        AbstractC3879d.w(sb2, this.f12644a, "', parsedJson=", string, ", productId='");
        sb2.append(this.f12646c);
        sb2.append("', productType='");
        sb2.append(this.f12647d);
        sb2.append("', title='");
        sb2.append(this.f12648e);
        sb2.append("', productDetailsToken='");
        return com.mbridge.msdk.video.bt.component.e.j(sb2, this.f12651h, "', subscriptionOfferDetails=", strValueOf, "}");
    }

    public final String zza() {
        return this.f12645b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    public String zzc() {
        return this.f12652i;
    }
}
