package v2;

import Za.J;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferAvailabilityListener;
import com.android.billingclient.api.zzcg;
import com.google.android.gms.internal.play_billing.zzaj;
import com.google.android.gms.internal.play_billing.zze;

/* JADX INFO: loaded from: classes.dex */
public final class f extends zzaj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExternalOfferAvailabilityListener f38085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f38086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38087c;

    public /* synthetic */ f(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, J j, int i7) {
        this.f38085a = externalOfferAvailabilityListener;
        this.f38086b = j;
        this.f38087c = i7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzak
    public final void zza(Bundle bundle) {
        ExternalOfferAvailabilityListener externalOfferAvailabilityListener = this.f38085a;
        int i7 = this.f38087c;
        J j = this.f38086b;
        if (bundle == null) {
            BillingResult billingResult = com.android.billingclient.api.k.k;
            j.A(zzcg.zzb(92, 23, billingResult), i7);
            externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = zze.zzb(bundle, "BillingClient");
        BillingResult billingResultA = com.android.billingclient.api.k.a(iZzb, zze.zzh(bundle, "BillingClient"));
        if (iZzb != 0) {
            zze.zzl("BillingClient", "isExternalOfferAvailableAsync() failed. Response code: " + iZzb);
            j.A(zzcg.zzb(23, 23, billingResultA), i7);
        }
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResultA);
    }
}
