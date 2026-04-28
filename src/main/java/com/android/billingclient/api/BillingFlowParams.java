package com.android.billingclient.api;

import android.text.TextUtils;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.internal.play_billing.zzbe;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public class BillingFlowParams {
    public static final String EXTRA_PARAM_KEY_ACCOUNT_ID = "accountId";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SubscriptionUpdateParams f12603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.zzco f12604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f12605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12606g;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f12609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList f12610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12611e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SubscriptionUpdateParams.Builder f12612f;

        public BillingFlowParams build() {
            ArrayList arrayList = this.f12610d;
            boolean z3 = true;
            boolean z7 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            ArrayList arrayList2 = this.f12609c;
            boolean z10 = (arrayList2 == null || arrayList2.isEmpty()) ? false : true;
            if (!z7 && !z10) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z7 && z10) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            if (!z7) {
                this.f12609c.forEach(new Consumer() { // from class: com.android.billingclient.api.zzce
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (((BillingFlowParams.ProductDetailsParams) obj) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                });
            } else {
                if (this.f12610d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f12610d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f12610d.get(0);
                    String type = skuDetails.getType();
                    ArrayList arrayList3 = this.f12610d;
                    int size = arrayList3.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList3.get(i7);
                        if (!type.equals("play_pass_subs") && !skuDetails2.getType().equals("play_pass_subs") && !type.equals(skuDetails2.getType())) {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String strZzd = skuDetails.zzd();
                    ArrayList arrayList4 = this.f12610d;
                    int size2 = arrayList4.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList4.get(i9);
                        if (!type.equals("play_pass_subs") && !skuDetails3.getType().equals("play_pass_subs") && !strZzd.equals(skuDetails3.zzd())) {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
            }
            BillingFlowParams billingFlowParams = new BillingFlowParams();
            if ((!z7 || ((SkuDetails) this.f12610d.get(0)).zzd().isEmpty()) && (!z10 || ((ProductDetailsParams) this.f12609c.get(0)).zza().zza().isEmpty())) {
                z3 = false;
            }
            billingFlowParams.f12600a = z3;
            billingFlowParams.f12601b = this.f12607a;
            billingFlowParams.f12602c = this.f12608b;
            billingFlowParams.f12603d = this.f12612f.build();
            ArrayList arrayList5 = this.f12610d;
            billingFlowParams.f12605f = arrayList5 != null ? new ArrayList(arrayList5) : new ArrayList();
            billingFlowParams.f12606g = this.f12611e;
            ArrayList arrayList6 = this.f12609c;
            billingFlowParams.f12604e = arrayList6 != null ? com.google.android.gms.internal.play_billing.zzco.zzk(arrayList6) : com.google.android.gms.internal.play_billing.zzco.zzl();
            return billingFlowParams;
        }

        public Builder setIsOfferPersonalized(boolean z3) {
            this.f12611e = z3;
            return this;
        }

        public Builder setObfuscatedAccountId(String str) {
            this.f12607a = str;
            return this;
        }

        public Builder setObfuscatedProfileId(String str) {
            this.f12608b = str;
            return this;
        }

        public Builder setProductDetailsParamsList(List<ProductDetailsParams> list) {
            this.f12609c = new ArrayList(list);
            return this;
        }

        @Deprecated
        public Builder setSkuDetails(SkuDetails skuDetails) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(skuDetails);
            this.f12610d = arrayList;
            return this;
        }

        public Builder setSubscriptionUpdateParams(SubscriptionUpdateParams subscriptionUpdateParams) {
            SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
            builderNewBuilder.zzb(subscriptionUpdateParams.f12617a);
            builderNewBuilder.setSubscriptionReplacementMode(subscriptionUpdateParams.f12619c);
            builderNewBuilder.setOriginalExternalTransactionId(subscriptionUpdateParams.f12618b);
            this.f12612f = builderNewBuilder;
            return this;
        }
    }

    public static final class ProductDetailsParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ProductDetails f12613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12614b;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public ProductDetails f12615a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f12616b;

            public ProductDetailsParams build() {
                zzbe.zzc(this.f12615a, "ProductDetails is required for constructing ProductDetailsParams.");
                if (this.f12615a.getSubscriptionOfferDetails() != null) {
                    zzbe.zzc(this.f12616b, "offerToken is required for constructing ProductDetailsParams for subscriptions.");
                }
                return new ProductDetailsParams(this);
            }

            public Builder setOfferToken(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f12616b = str;
                return this;
            }

            public Builder setProductDetails(ProductDetails productDetails) {
                this.f12615a = productDetails;
                if (productDetails.getOneTimePurchaseOfferDetails() != null) {
                    productDetails.getOneTimePurchaseOfferDetails().getClass();
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    if (oneTimePurchaseOfferDetails.zzb() != null) {
                        this.f12616b = oneTimePurchaseOfferDetails.zzb();
                    }
                }
                return this;
            }
        }

        public /* synthetic */ ProductDetailsParams(Builder builder) {
            this.f12613a = builder.f12615a;
            this.f12614b = builder.f12616b;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public final ProductDetails zza() {
            return this.f12613a;
        }

        public final String zzb() {
            return this.f12614b;
        }
    }

    public static class SubscriptionUpdateParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12619c;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f12620a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f12621b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f12622c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f12623d;

            public SubscriptionUpdateParams build() {
                boolean z3 = true;
                if (TextUtils.isEmpty(this.f12620a) && TextUtils.isEmpty(null)) {
                    z3 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f12621b);
                if (z3 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f12622c && !z3 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                SubscriptionUpdateParams subscriptionUpdateParams = new SubscriptionUpdateParams();
                subscriptionUpdateParams.f12617a = this.f12620a;
                subscriptionUpdateParams.f12619c = this.f12623d;
                subscriptionUpdateParams.f12618b = this.f12621b;
                return subscriptionUpdateParams;
            }

            public Builder setOldPurchaseToken(String str) {
                this.f12620a = str;
                return this;
            }

            public Builder setOriginalExternalTransactionId(String str) {
                this.f12621b = str;
                return this;
            }

            public Builder setSubscriptionReplacementMode(int i7) {
                this.f12623d = i7;
                return this;
            }

            @Deprecated
            public final Builder zzb(String str) {
                this.f12620a = str;
                return this;
            }
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
            public static final int CHARGE_FULL_PRICE = 5;
            public static final int CHARGE_PRORATED_PRICE = 2;
            public static final int DEFERRED = 6;
            public static final int UNKNOWN_REPLACEMENT_MODE = 0;
            public static final int WITHOUT_PRORATION = 3;
            public static final int WITH_TIME_PRORATION = 1;
        }

        public static Builder newBuilder() {
            Builder builder = new Builder();
            builder.f12623d = 0;
            return builder;
        }
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
        builderNewBuilder.f12622c = true;
        builder.f12612f = builderNewBuilder;
        return builder;
    }

    public final int zza() {
        return this.f12603d.f12619c;
    }

    public final String zzc() {
        return this.f12601b;
    }

    public final String zzd() {
        return this.f12602c;
    }

    public final String zze() {
        return this.f12603d.f12617a;
    }

    public final String zzf() {
        return this.f12603d.f12618b;
    }

    public final ArrayList zzg() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f12605f);
        return arrayList;
    }

    public final List zzh() {
        return this.f12604e;
    }

    public final boolean zzp() {
        return this.f12606g;
    }
}
