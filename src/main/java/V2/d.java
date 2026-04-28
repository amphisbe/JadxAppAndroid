package v2;

import Za.J;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferReportingDetails;
import com.android.billingclient.api.ExternalOfferReportingDetailsListener;
import com.android.billingclient.api.zzcg;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzz;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends zzz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExternalOfferReportingDetailsListener f38079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f38080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38081c;

    public /* synthetic */ d(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, J j, int i7) {
        this.f38079a = externalOfferReportingDetailsListener;
        this.f38080b = j;
        this.f38081c = i7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzaa
    public final void zza(Bundle bundle) {
        int i7 = this.f38081c;
        J j = this.f38080b;
        ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener = this.f38079a;
        if (bundle == null) {
            BillingResult billingResult = com.android.billingclient.api.k.k;
            j.A(zzcg.zzb(95, 24, billingResult), i7);
            externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
            return;
        }
        int iZzb = zze.zzb(bundle, "BillingClient");
        BillingResult billingResultA = com.android.billingclient.api.k.a(iZzb, zze.zzh(bundle, "BillingClient"));
        if (iZzb != 0) {
            zze.zzl("BillingClient", "createExternalOfferReportingDetailsAsync() failed. Response code: " + iZzb);
            j.A(zzcg.zzb(23, 24, billingResultA), i7);
            externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResultA, null);
            return;
        }
        try {
            externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResultA, new ExternalOfferReportingDetails(bundle.getString("CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS")));
        } catch (JSONException e2) {
            zze.zzm("BillingClient", "Error when parsing invalid external offer reporting details. \n Exception: ", e2);
            BillingResult billingResult2 = com.android.billingclient.api.k.k;
            j.A(zzcg.zzb(104, 24, billingResult2), i7);
            externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult2, null);
        }
    }
}
