package v2;

import Za.J;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.android.billingclient.api.UserChoiceDetails;
import com.android.billingclient.api.zzc;
import com.android.billingclient.api.zzcg;
import com.google.android.gms.internal.play_billing.zzco;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzgw;
import com.google.android.gms.internal.play_billing.zzjz;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f38095c;

    public j(k kVar, boolean z3) {
        this.f38095c = kVar;
        this.f38094b = z3;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f38093a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f38094b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f38093a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context) {
        if (!this.f38093a) {
            zze.zzl("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f38093a = false;
        }
    }

    public final void c(Bundle bundle, BillingResult billingResult, int i7) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            k kVar = this.f38095c;
            if (byteArray != null) {
                kVar.f38099d.z(zzjz.zzC(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzgw.zza()));
            } else {
                kVar.f38099d.z(zzcg.zzb(23, i7, billingResult));
            }
        } catch (Throwable unused) {
            zze.zzl("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        k kVar = this.f38095c;
        if (extras == null) {
            zze.zzl("BillingBroadcastManager", "Bundle is null.");
            J j = kVar.f38099d;
            BillingResult billingResult = com.android.billingclient.api.k.k;
            j.z(zzcg.zzb(11, 1, billingResult));
            PurchasesUpdatedListener purchasesUpdatedListener = kVar.f38097b;
            if (purchasesUpdatedListener != null) {
                purchasesUpdatedListener.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        BillingResult billingResultZzf = zze.zzf(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        int i7 = true == Objects.equals(extras.getString("INTENT_SOURCE"), "LAUNCH_BILLING_FLOW") ? 2 : 1;
        if (action.equals("com.android.vending.billing.PURCHASES_UPDATED") || action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
            List<Purchase> listZzj = zze.zzj(extras);
            if (billingResultZzf.getResponseCode() == 0) {
                kVar.f38099d.B(zzcg.zzd(i7));
            } else {
                c(extras, billingResultZzf, i7);
            }
            kVar.f38097b.onPurchasesUpdated(billingResultZzf, listZzj);
            return;
        }
        if (action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
            if (billingResultZzf.getResponseCode() != 0) {
                c(extras, billingResultZzf, i7);
                kVar.f38097b.onPurchasesUpdated(billingResultZzf, zzco.zzl());
                return;
            }
            kVar.getClass();
            PurchasesUpdatedListener purchasesUpdatedListener2 = kVar.f38097b;
            UserChoiceBillingListener userChoiceBillingListener = kVar.f38098c;
            J j9 = kVar.f38099d;
            if (userChoiceBillingListener == null) {
                zze.zzl("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                BillingResult billingResult2 = com.android.billingclient.api.k.k;
                j9.z(zzcg.zzb(77, i7, billingResult2));
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult2, zzco.zzl());
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                zze.zzl("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                BillingResult billingResult3 = com.android.billingclient.api.k.k;
                j9.z(zzcg.zzb(16, i7, billingResult3));
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult3, zzco.zzl());
                return;
            }
            try {
                if (userChoiceBillingListener != null) {
                    userChoiceBillingListener.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                    j9.B(zzcg.zzd(i7));
                    return;
                }
                JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("products");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    throw null;
                }
                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new zzc(jSONObjectOptJSONObject));
                    }
                }
                throw null;
            } catch (JSONException unused) {
                zze.zzl("BillingBroadcastManager", "Error when parsing invalid user choice data: [" + string + "]");
                BillingResult billingResult4 = com.android.billingclient.api.k.k;
                j9.z(zzcg.zzb(17, i7, billingResult4));
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult4, zzco.zzl());
            }
        }
    }
}
