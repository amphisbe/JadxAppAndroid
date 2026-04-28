package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzav;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzbs {
    public final /* synthetic */ j zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzbs(j jVar, int i7) {
        this.zza = jVar;
        this.zzb = i7;
    }

    public final Object zza(com.google.android.gms.internal.play_billing.zzr zzrVar) {
        String str;
        j jVar = this.zza;
        int i7 = this.zzb;
        jVar.getClass();
        try {
            if (jVar.f12766I == null) {
                throw null;
            }
            zzav zzavVar = jVar.f12766I;
            String packageName = jVar.f12765G.getPackageName();
            switch (i7) {
                case 2:
                    str = "LAUNCH_BILLING_FLOW";
                    break;
                case 3:
                    str = "ACKNOWLEDGE_PURCHASE";
                    break;
                case 4:
                    str = "CONSUME_ASYNC";
                    break;
                case 5:
                    str = "IS_FEATURE_SUPPORTED";
                    break;
                case 6:
                    str = "START_CONNECTION";
                    break;
                case 7:
                    str = "QUERY_PRODUCT_DETAILS_ASYNC";
                    break;
                default:
                    str = "QUERY_SKU_DETAILS_ASYNC";
                    break;
            }
            zzavVar.zza(packageName, str, new v2.h(zzrVar));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e2) {
            jVar.M(107, 28, k.f12775G);
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
            zzrVar.zzb(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
