package com.android.billingclient.api;

import A0.o;
import android.os.Bundle;
import java.util.ArrayList;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static o a(Bundle bundle, String str) {
        BillingResult billingResult = k.k;
        if (bundle == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", str.concat(" got null owned items list"));
            return new o(54, 16, billingResult);
        }
        int iZzb = com.google.android.gms.internal.play_billing.zze.zzb(bundle, "BillingClient");
        BillingResult billingResultI = AbstractC3879d.i(iZzb, com.google.android.gms.internal.play_billing.zze.zzh(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", str + " failed. Response code: " + iZzb);
            return new o(23, 16, billingResultI);
        }
        if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Bundle returned from " + str + " doesn't contain required fields.");
            return new o(55, 16, billingResult);
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        if (stringArrayList == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Bundle returned from " + str + " contains null SKUs list.");
            return new o(56, 16, billingResult);
        }
        if (stringArrayList2 == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Bundle returned from " + str + " contains null purchases list.");
            return new o(57, 16, billingResult);
        }
        if (stringArrayList3 != null) {
            return new o(1, 16, k.f12785l);
        }
        com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Bundle returned from " + str + " contains null signatures list.");
        return new o(58, 16, billingResult);
    }
}
