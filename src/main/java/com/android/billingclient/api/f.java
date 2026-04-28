package com.android.billingclient.api;

import Za.J;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.play_billing.zzad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingConfigResponseListener f12757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f12758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12759c;

    public /* synthetic */ f(BillingConfigResponseListener billingConfigResponseListener, J j, int i7) {
        this.f12757a = billingConfigResponseListener;
        this.f12758b = j;
        this.f12759c = i7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzae
    public final void zza(Bundle bundle) {
        int i7 = this.f12759c;
        J j = this.f12758b;
        BillingConfigResponseListener billingConfigResponseListener = this.f12757a;
        if (bundle == null) {
            BillingResult billingResult = k.k;
            j.A(zzcg.zzb(63, 13, billingResult), i7);
            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zze.zzb(bundle, "BillingClient");
        String strZzh = com.google.android.gms.internal.play_billing.zze.zzh(bundle, "BillingClient");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(iZzb);
        builderNewBuilder.setDebugMessage(strZzh);
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "getBillingConfig() failed. Response code: " + iZzb);
            BillingResult billingResultBuild = builderNewBuilder.build();
            j.A(zzcg.zzb(23, 13, billingResultBuild), i7);
            billingConfigResponseListener.onBillingConfigResponse(billingResultBuild, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            builderNewBuilder.setResponseCode(6);
            BillingResult billingResultBuild2 = builderNewBuilder.build();
            j.A(zzcg.zzb(64, 13, billingResultBuild2), i7);
            billingConfigResponseListener.onBillingConfigResponse(billingResultBuild2, null);
            return;
        }
        try {
            billingConfigResponseListener.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e2) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e2);
            BillingResult billingResult2 = k.k;
            j.A(zzcg.zzb(65, 13, billingResult2), i7);
            billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
        }
    }
}
