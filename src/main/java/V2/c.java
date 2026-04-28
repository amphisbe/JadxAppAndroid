package v2;

import Za.J;
import android.os.Bundle;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetails;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.zzcg;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzx;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends zzx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AlternativeBillingOnlyReportingDetailsListener f38076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f38077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38078c;

    public /* synthetic */ c(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, J j, int i7) {
        this.f38076a = alternativeBillingOnlyReportingDetailsListener;
        this.f38077b = j;
        this.f38078c = i7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzy
    public final void zza(Bundle bundle) {
        int i7 = this.f38078c;
        J j = this.f38077b;
        AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener = this.f38076a;
        if (bundle == null) {
            BillingResult billingResult = com.android.billingclient.api.k.k;
            j.A(zzcg.zzb(71, 15, billingResult), i7);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
            return;
        }
        int iZzb = zze.zzb(bundle, "BillingClient");
        BillingResult billingResultA = com.android.billingclient.api.k.a(iZzb, zze.zzh(bundle, "BillingClient"));
        if (iZzb != 0) {
            zze.zzl("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iZzb);
            j.A(zzcg.zzb(23, 15, billingResultA), i7);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
            return;
        }
        try {
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e2) {
            zze.zzm("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e2);
            BillingResult billingResult2 = com.android.billingclient.api.k.k;
            j.A(zzcg.zzb(72, 15, billingResult2), i7);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
        }
    }
}
