package com.android.billingclient.api;

import D2.F;
import Za.J;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzki;
import com.google.android.gms.internal.play_billing.zzkl;
import com.google.android.gms.internal.play_billing.zzku;
import com.google.android.gms.internal.play_billing.zzli;
import com.google.android.gms.internal.play_billing.zzlk;
import com.google.android.gms.internal.play_billing.zzlu;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingClientStateListener f12753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f12754b;

    public /* synthetic */ d(a aVar, BillingClientStateListener billingClientStateListener) {
        this.f12754b = aVar;
        this.f12753a = billingClientStateListener;
    }

    public final void a(BillingResult billingResult) {
        synchronized (this.f12754b.f12725a) {
            try {
                if (this.f12754b.f12726b == 3) {
                    return;
                }
                this.f12753a.onBillingSetupFinished(billingResult);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z3;
        com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Billing service died.");
        try {
            a aVar = this.f12754b;
            synchronized (aVar.f12725a) {
                z3 = true;
                if (aVar.f12726b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                J j = this.f12754b.f12731g;
                zzjx zzjxVarZzc = zzjz.zzc();
                zzjxVarZzc.zzn(6);
                zzke zzkeVarZzc = zzki.zzc();
                zzkeVarZzc.zzo(122);
                zzjxVarZzc.zza(zzkeVarZzc);
                j.z((zzjz) zzjxVarZzc.zzf());
            } else {
                J j9 = this.f12754b.f12731g;
                zzkl zzklVarZzB = zzkl.zzB();
                j9.getClass();
                try {
                    zzli zzliVarZzc = zzlk.zzc();
                    zzliVarZzc.zzo((zzku) j9.f8936b);
                    zzliVarZzc.zzn(zzklVarZzB);
                    ((F) j9.f8937c).t((zzlk) zzliVarZzc.zzf());
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to log.", th);
                }
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th2);
        }
        synchronized (this.f12754b.f12725a) {
            if (this.f12754b.f12726b != 3 && this.f12754b.f12726b != 0) {
                this.f12754b.j(0);
                this.f12754b.k();
                this.f12753a.onBillingServiceDisconnected();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Billing service connected.");
        synchronized (this.f12754b.f12725a) {
            try {
                if (this.f12754b.f12726b == 3) {
                    return;
                }
                this.f12754b.f12732h = com.google.android.gms.internal.play_billing.zzam.zzu(iBinder);
                a aVar = this.f12754b;
                if (a.a(new Callable() { // from class: com.android.billingclient.api.zzay
                    /* JADX WARN: Removed duplicated region for block: B:162:0x01e5  */
                    /* JADX WARN: Removed duplicated region for block: B:163:0x01ea  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instruction units count: 638
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.zzay.call():java.lang.Object");
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzaz
                    @Override // java.lang.Runnable
                    public final void run() {
                        d dVar = this.zza;
                        a aVar2 = dVar.f12754b;
                        aVar2.j(0);
                        BillingResult billingResult = k.f12787n;
                        aVar2.C(24, 6, billingResult);
                        dVar.a(billingResult);
                    }
                }, aVar.w(), aVar.e()) == null) {
                    a aVar2 = this.f12754b;
                    BillingResult billingResultB = aVar2.b();
                    aVar2.C(25, 6, billingResultB);
                    a(billingResultB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z3;
        com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Billing service disconnected.");
        try {
            a aVar = this.f12754b;
            synchronized (aVar.f12725a) {
                z3 = true;
                if (aVar.f12726b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                J j = this.f12754b.f12731g;
                zzjx zzjxVarZzc = zzjz.zzc();
                zzjxVarZzc.zzn(6);
                zzke zzkeVarZzc = zzki.zzc();
                zzkeVarZzc.zzo(121);
                zzjxVarZzc.zza(zzkeVarZzc);
                j.z((zzjz) zzjxVarZzc.zzf());
            } else {
                J j9 = this.f12754b.f12731g;
                zzlu zzluVarZzB = zzlu.zzB();
                j9.getClass();
                if (zzluVarZzB != null) {
                    try {
                        zzli zzliVarZzc = zzlk.zzc();
                        zzliVarZzc.zzo((zzku) j9.f8936b);
                        zzliVarZzc.zzq(zzluVarZzB);
                        ((F) j9.f8937c).t((zzlk) zzliVarZzc.zzf());
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to log.", th);
                    }
                }
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th2);
        }
        synchronized (this.f12754b.f12725a) {
            try {
                if (this.f12754b.f12726b == 3) {
                    return;
                }
                this.f12754b.j(0);
                this.f12753a.onBillingServiceDisconnected();
            } finally {
            }
        }
    }
}
