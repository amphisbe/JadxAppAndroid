package v2;

import Za.J;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PurchasesUpdatedListener f38097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UserChoiceBillingListener f38098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f38099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f38100e = new j(this, true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f38101f = new j(this, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38102g;

    public k(Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, J j) {
        this.f38096a = context;
        this.f38097b = purchasesUpdatedListener;
        this.f38098c = userChoiceBillingListener;
        this.f38099d = j;
    }

    public final void a(boolean z3) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f38102g = z3;
        this.f38101f.a(this.f38096a, intentFilter2);
        if (!this.f38102g) {
            this.f38100e.a(this.f38096a, intentFilter);
            return;
        }
        j jVar = this.f38100e;
        Context context = this.f38096a;
        synchronized (jVar) {
            try {
                if (!jVar.f38093a) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver(jVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != jVar.f38094b ? 4 : 2);
                    } else {
                        context.registerReceiver(jVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                    }
                    jVar.f38093a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
