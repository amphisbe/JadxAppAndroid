package com.android.billingclient.api;

import Za.J;
import a0.ResultReceiverC0691d;
import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.google.android.gms.internal.play_billing.zzbe;
import com.google.android.gms.internal.play_billing.zzev;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkb;
import com.google.android.gms.internal.play_billing.zzkd;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzki;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import com.google.android.gms.internal.play_billing.zzky;
import com.google.android.gms.internal.play_billing.zzlb;
import com.google.android.gms.internal.play_billing.zzlv;
import com.google.android.gms.internal.play_billing.zzlx;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import m.AbstractC3879d;
import org.json.JSONException;
import v2.CallableC4514b;
import v2.ThreadFactoryC4513a;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class a extends BillingClient {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f12719A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final PendingPurchasesParams f12720B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f12721C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ExecutorService f12722D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public volatile zzev f12723E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Long f12724F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f12726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f12728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile v2.k f12729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f12730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J f12731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.zzan f12732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile d f12733i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f12742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12744v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12745w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12746x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12747y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f12748z;

    public a(Context context) {
        this.f12725a = new Object();
        this.f12726b = 0;
        this.f12728d = new Handler(Looper.getMainLooper());
        this.f12734l = 0;
        long jNextLong = new Random().nextLong();
        this.f12724F = Long.valueOf(jNextLong);
        String strD = d();
        this.f12727c = strD;
        this.f12730f = context.getApplicationContext();
        zzks zzksVarZzc = zzku.zzc();
        zzksVarZzc.zzo(strD);
        zzksVarZzc.zzn(this.f12730f.getPackageName());
        zzksVarZzc.zzm(jNextLong);
        this.f12731g = new J(this.f12730f, (zzku) zzksVarZzc.zzf());
        this.f12730f.getPackageName();
    }

    public static Future a(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzaf
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e2) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Async task throws exception!", e2);
            return null;
        }
    }

    public static String d() {
        try {
            return (String) AbstractC4550a.class.getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "7.1.1";
        }
    }

    public final void A(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 16, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    public final void B(int i7, int i9, Exception exc) {
        zzjz zzjzVar;
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "showInAppMessages error.", exc);
        J j = this.f12731g;
        String strZza = zzcg.zza(exc);
        try {
            zzke zzkeVarZzc = zzki.zzc();
            zzkeVarZzc.zzn(i7);
            zzkeVarZzc.zzo(i9);
            if (strZza != null) {
                zzkeVarZzc.zza(strZza);
            }
            zzjx zzjxVarZzc = zzjz.zzc();
            zzjxVarZzc.zza(zzkeVarZzc);
            zzjxVarZzc.zzn(30);
            zzjzVar = (zzjz) zzjxVarZzc.zzf();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to create logging payload", th);
            zzjzVar = null;
        }
        j.z(zzjzVar);
    }

    public final void C(int i7, int i9, BillingResult billingResult) {
        try {
            f(zzcg.zzb(i7, i9, billingResult));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(int i7, int i9, BillingResult billingResult, String str) {
        try {
            f(zzcg.zzc(i7, i9, billingResult, str));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th);
        }
    }

    public final void E(int i7) {
        try {
            g(zzcg.zzd(i7));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th);
        }
    }

    public final void F(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return;
        }
        this.f12728d.post(new Runnable() { // from class: com.android.billingclient.api.zzp
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingResult billingResult2 = billingResult;
                if (aVar.f12729e.f38097b != null) {
                    aVar.f12729e.f38097b.onPurchasesUpdated(billingResult2, null);
                } else {
                    com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "No valid listener is set in BroadcastManager");
                }
            }
        });
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 3, billingResult);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
            return;
        }
        if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Please provide a valid purchase token.");
            BillingResult billingResult2 = k.j;
            C(26, 3, billingResult2);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult2);
            return;
        }
        if (!this.f12737o) {
            BillingResult billingResult3 = k.f12777b;
            C(27, 3, billingResult3);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult3);
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                AcknowledgePurchaseParams acknowledgePurchaseParams2 = acknowledgePurchaseParams;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.q(acknowledgePurchaseResponseListener2, k.f12786m, 119, null);
                    } else {
                        String packageName = aVar.f12730f.getPackageName();
                        String purchaseToken = acknowledgePurchaseParams2.getPurchaseToken();
                        String str = aVar.f12727c;
                        long jLongValue = aVar.f12724F.longValue();
                        Bundle bundle = new Bundle();
                        com.google.android.gms.internal.play_billing.zze.zzc(bundle, str, jLongValue);
                        Bundle bundleZzd = zzanVar.zzd(9, packageName, purchaseToken, bundle);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(k.a(com.google.android.gms.internal.play_billing.zze.zzb(bundleZzd, "BillingClient"), com.google.android.gms.internal.play_billing.zze.zzh(bundleZzd, "BillingClient")));
                    }
                } catch (DeadObjectException e2) {
                    aVar.q(acknowledgePurchaseResponseListener2, k.f12786m, 28, e2);
                } catch (Exception e10) {
                    aVar.q(acknowledgePurchaseResponseListener2, k.k, 28, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzu
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                aVar.getClass();
                BillingResult billingResult4 = k.f12787n;
                aVar.C(24, 3, billingResult4);
                acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult4);
            }
        }, w(), e()) == null) {
            BillingResult billingResultB = b();
            C(25, 3, billingResultB);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultB);
        }
    }

    public final BillingResult b() {
        BillingResult billingResult;
        int i7 = 0;
        int[] iArr = {0, 3};
        synchronized (this.f12725a) {
            while (true) {
                if (i7 >= 2) {
                    billingResult = k.k;
                    break;
                }
                if (this.f12726b == iArr[i7]) {
                    billingResult = k.f12786m;
                    break;
                }
                i7++;
            }
        }
        return billingResult;
    }

    public final void c() {
        if (TextUtils.isEmpty(null)) {
            this.f12730f.getPackageName();
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 4, billingResult);
            consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzag
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                int iZza;
                String strZzh;
                a aVar = this.zza;
                ConsumeParams consumeParams2 = consumeParams;
                ConsumeResponseListener consumeResponseListener2 = consumeResponseListener;
                aVar.getClass();
                String purchaseToken = consumeParams2.getPurchaseToken();
                try {
                    com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Consuming purchase with token: " + purchaseToken);
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.s(consumeResponseListener2, purchaseToken, k.f12786m, 119, "Service has been reset to null.", null);
                        return null;
                    }
                    if (aVar.f12737o) {
                        String packageName = aVar.f12730f.getPackageName();
                        boolean z3 = aVar.f12737o;
                        String str = aVar.f12727c;
                        long jLongValue = aVar.f12724F.longValue();
                        Bundle bundle = new Bundle();
                        if (z3) {
                            com.google.android.gms.internal.play_billing.zze.zzc(bundle, str, jLongValue);
                        }
                        Bundle bundleZze = zzanVar.zze(9, packageName, purchaseToken, bundle);
                        iZza = bundleZze.getInt("RESPONSE_CODE");
                        strZzh = com.google.android.gms.internal.play_billing.zze.zzh(bundleZze, "BillingClient");
                    } else {
                        iZza = zzanVar.zza(3, aVar.f12730f.getPackageName(), purchaseToken);
                        strZzh = "";
                    }
                    BillingResult billingResultA = k.a(iZza, strZzh);
                    if (iZza == 0) {
                        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Successfully consumed purchase.");
                        consumeResponseListener2.onConsumeResponse(billingResultA, purchaseToken);
                        return null;
                    }
                    aVar.s(consumeResponseListener2, purchaseToken, billingResultA, 23, "Error consuming purchase with token. Response code: " + iZza, null);
                    return null;
                } catch (DeadObjectException e2) {
                    aVar.s(consumeResponseListener2, purchaseToken, k.f12786m, 29, "Error consuming purchase!", e2);
                    return null;
                } catch (Exception e10) {
                    aVar.s(consumeResponseListener2, purchaseToken, k.k, 29, "Error consuming purchase!", e10);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzah
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ConsumeResponseListener consumeResponseListener2 = consumeResponseListener;
                ConsumeParams consumeParams2 = consumeParams;
                aVar.getClass();
                BillingResult billingResult2 = k.f12787n;
                aVar.C(24, 4, billingResult2);
                consumeResponseListener2.onConsumeResponse(billingResult2, consumeParams2.getPurchaseToken());
            }
        }, w(), e()) == null) {
            BillingResult billingResultB = b();
            C(25, 4, billingResultB);
            consumeResponseListener.onConsumeResponse(billingResultB, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (!isReady()) {
            t(alternativeBillingOnlyReportingDetailsListener, k.f12786m, 2, null);
            return;
        }
        if (!this.f12747y) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support alternative billing only.");
            t(alternativeBillingOnlyReportingDetailsListener, k.f12773E, 66, null);
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener2 = alternativeBillingOnlyReportingDetailsListener;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.t(alternativeBillingOnlyReportingDetailsListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzm(21, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new v2.c(alternativeBillingOnlyReportingDetailsListener2, aVar.f12731g, aVar.f12734l));
                    }
                } catch (DeadObjectException e2) {
                    aVar.t(alternativeBillingOnlyReportingDetailsListener2, k.f12786m, 70, e2);
                } catch (Exception e10) {
                    aVar.t(alternativeBillingOnlyReportingDetailsListener2, k.k, 70, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzy
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener2 = alternativeBillingOnlyReportingDetailsListener;
                aVar.getClass();
                aVar.t(alternativeBillingOnlyReportingDetailsListener2, k.f12787n, 24, null);
            }
        }, w(), e()) == null) {
            t(alternativeBillingOnlyReportingDetailsListener, b(), 25, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (!isReady()) {
            u(externalOfferReportingDetailsListener, k.f12786m, 2, null);
            return;
        }
        if (!this.f12748z) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support external offer.");
            u(externalOfferReportingDetailsListener, k.f12797x, 103, null);
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzaa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener2 = externalOfferReportingDetailsListener;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.u(externalOfferReportingDetailsListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzn(22, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new v2.d(externalOfferReportingDetailsListener2, aVar.f12731g, aVar.f12734l));
                    }
                } catch (DeadObjectException e2) {
                    aVar.u(externalOfferReportingDetailsListener2, k.f12786m, 94, e2);
                } catch (Exception e10) {
                    aVar.u(externalOfferReportingDetailsListener2, k.k, 94, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener2 = externalOfferReportingDetailsListener;
                aVar.getClass();
                aVar.u(externalOfferReportingDetailsListener2, k.f12787n, 24, null);
            }
        }, w(), e()) == null) {
            u(externalOfferReportingDetailsListener, b(), 25, null);
        }
    }

    public final synchronized ExecutorService e() {
        try {
            if (this.f12722D == null) {
                this.f12722D = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zze.zza, new ThreadFactoryC4513a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12722D;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.billingclient.api.BillingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void endConnection() {
        /*
            r5 = this;
            r0 = 12
            r5.E(r0)
            java.lang.Object r0 = r5.f12725a
            monitor-enter(r0)
            v2.k r1 = r5.f12729e     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L23
            v2.k r1 = r5.f12729e     // Catch: java.lang.Throwable -> L1b
            v2.j r2 = r1.f38100e     // Catch: java.lang.Throwable -> L1b
            android.content.Context r3 = r1.f38096a     // Catch: java.lang.Throwable -> L1b
            r2.b(r3)     // Catch: java.lang.Throwable -> L1b
            v2.j r1 = r1.f38101f     // Catch: java.lang.Throwable -> L1b
            r1.b(r3)     // Catch: java.lang.Throwable -> L1b
            goto L23
        L1b:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while shutting down broadcast manager while ending connection!"
            com.google.android.gms.internal.play_billing.zze.zzm(r2, r3, r1)     // Catch: java.lang.Throwable -> L4c
        L23:
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unbinding from service."
            com.google.android.gms.internal.play_billing.zze.zzk(r1, r2)     // Catch: java.lang.Throwable -> L2e
            r5.k()     // Catch: java.lang.Throwable -> L2e
            goto L36
        L2e:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while unbinding from the service while ending connection!"
            com.google.android.gms.internal.play_billing.zze.zzm(r2, r3, r1)     // Catch: java.lang.Throwable -> L4c
        L36:
            r1 = 3
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L50
            java.util.concurrent.ExecutorService r2 = r5.f12722D     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L44
            r2.shutdownNow()     // Catch: java.lang.Throwable -> L46
            r2 = 0
            r5.f12722D = r2     // Catch: java.lang.Throwable -> L46
            r5.f12723E = r2     // Catch: java.lang.Throwable -> L46
        L44:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L50
            goto L48
        L46:
            r2 = move-exception
            goto L4e
        L48:
            r5.j(r1)     // Catch: java.lang.Throwable -> L4c
            goto L59
        L4c:
            r1 = move-exception
            goto L60
        L4e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            throw r2     // Catch: java.lang.Throwable -> L50
        L50:
            r2 = move-exception
            java.lang.String r3 = "BillingClient"
            java.lang.String r4 = "There was an exception while shutting down the executor service while ending connection!"
            com.google.android.gms.internal.play_billing.zze.zzm(r3, r4, r2)     // Catch: java.lang.Throwable -> L5b
            goto L48
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
            return
        L5b:
            r2 = move-exception
            r5.j(r1)     // Catch: java.lang.Throwable -> L4c
            throw r2     // Catch: java.lang.Throwable -> L4c
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.a.endConnection():void");
    }

    public final void f(zzjz zzjzVar) {
        try {
            this.f12731g.A(zzjzVar, this.f12734l);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th);
        }
    }

    public final void g(zzkd zzkdVar) {
        try {
            J j = this.f12731g;
            int i7 = this.f12734l;
            j.getClass();
            try {
                zzks zzksVar = (zzks) ((zzku) j.f8936b).zzn();
                zzksVar.zza(i7);
                j.f8936b = (zzku) zzksVar.zzf();
                j.B(zzkdVar);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (!isReady()) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Service disconnected.");
            BillingResult billingResult = k.f12786m;
            C(2, 13, billingResult);
            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            return;
        }
        if (!this.f12744v) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support get billing config.");
            BillingResult billingResult2 = k.f12769A;
            C(32, 13, billingResult2);
            billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
            return;
        }
        if (a(new Callable() { // from class: com.android.billingclient.api.zzv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.z(billingConfigResponseListener2, k.f12786m, 119, null);
                    } else {
                        String packageName = aVar.f12730f.getPackageName();
                        String str = aVar.f12727c;
                        long jLongValue = aVar.f12724F.longValue();
                        Bundle bundle = new Bundle();
                        com.google.android.gms.internal.play_billing.zze.zzc(bundle, str, jLongValue);
                        zzanVar.zzp(18, packageName, bundle, new f(billingConfigResponseListener2, aVar.f12731g, aVar.f12734l));
                    }
                } catch (DeadObjectException e2) {
                    aVar.z(billingConfigResponseListener2, k.f12786m, 62, e2);
                } catch (Exception e10) {
                    aVar.z(billingConfigResponseListener2, k.k, 62, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzw
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                aVar.getClass();
                BillingResult billingResult3 = k.f12787n;
                aVar.C(24, 13, billingResult3);
                billingConfigResponseListener2.onBillingConfigResponse(billingResult3, null);
            }
        }, w(), e()) == null) {
            BillingResult billingResultB = b();
            C(25, 13, billingResultB);
            billingConfigResponseListener.onBillingConfigResponse(billingResultB, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i7;
        synchronized (this.f12725a) {
            i7 = this.f12726b;
        }
        return i7;
    }

    public final void h(String str, final PurchaseHistoryResponseListener purchaseHistoryResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 11, billingResult);
            purchaseHistoryResponseListener.onPurchaseHistoryResponse(billingResult, null);
        } else if (a(new CallableC4514b(this, str, purchaseHistoryResponseListener, 1), 30000L, new Runnable() { // from class: com.android.billingclient.api.zzal
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                PurchaseHistoryResponseListener purchaseHistoryResponseListener2 = purchaseHistoryResponseListener;
                aVar.getClass();
                BillingResult billingResult2 = k.f12787n;
                aVar.C(24, 11, billingResult2);
                purchaseHistoryResponseListener2.onPurchaseHistoryResponse(billingResult2, null);
            }
        }, w(), e()) == null) {
            BillingResult billingResultB = b();
            C(25, 11, billingResultB);
            purchaseHistoryResponseListener.onPurchaseHistoryResponse(billingResultB, null);
        }
    }

    public final void i(String str, final PurchasesResponseListener purchasesResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 9, billingResult);
            purchasesResponseListener.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzco.zzl());
        } else {
            if (TextUtils.isEmpty(str)) {
                com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Please provide a valid product type.");
                BillingResult billingResult2 = k.f12783h;
                C(50, 9, billingResult2);
                purchasesResponseListener.onQueryPurchasesResponse(billingResult2, com.google.android.gms.internal.play_billing.zzco.zzl());
                return;
            }
            if (a(new CallableC4514b(this, str, purchasesResponseListener, 0), 30000L, new Runnable() { // from class: com.android.billingclient.api.zzac
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.zza;
                    PurchasesResponseListener purchasesResponseListener2 = purchasesResponseListener;
                    aVar.getClass();
                    BillingResult billingResult3 = k.f12787n;
                    aVar.C(24, 9, billingResult3);
                    purchasesResponseListener2.onQueryPurchasesResponse(billingResult3, com.google.android.gms.internal.play_billing.zzco.zzl());
                }
            }, w(), e()) == null) {
                BillingResult billingResultB = b();
                C(25, 9, billingResultB);
                purchasesResponseListener.onQueryPurchasesResponse(billingResultB, com.google.android.gms.internal.play_billing.zzco.zzl());
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (!isReady()) {
            r(alternativeBillingOnlyAvailabilityListener, k.f12786m, 2, null);
            return;
        }
        if (!this.f12747y) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support alternative billing only.");
            r(alternativeBillingOnlyAvailabilityListener, k.f12773E, 66, null);
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzad
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener2 = alternativeBillingOnlyAvailabilityListener;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.r(alternativeBillingOnlyAvailabilityListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzr(21, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new v2.e(alternativeBillingOnlyAvailabilityListener2, aVar.f12731g, aVar.f12734l));
                    }
                } catch (DeadObjectException e2) {
                    aVar.r(alternativeBillingOnlyAvailabilityListener2, k.f12786m, 69, e2);
                } catch (Exception e10) {
                    aVar.r(alternativeBillingOnlyAvailabilityListener2, k.k, 69, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener2 = alternativeBillingOnlyAvailabilityListener;
                aVar.getClass();
                aVar.r(alternativeBillingOnlyAvailabilityListener2, k.f12787n, 24, null);
            }
        }, w(), e()) == null) {
            r(alternativeBillingOnlyAvailabilityListener, b(), 25, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (!isReady()) {
            v(externalOfferAvailabilityListener, k.f12786m, 2, null);
            return;
        }
        if (!this.f12748z) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support external offer.");
            v(externalOfferAvailabilityListener, k.f12797x, 103, null);
        } else if (a(new Callable() { // from class: com.android.billingclient.api.zzap
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                ExternalOfferAvailabilityListener externalOfferAvailabilityListener2 = externalOfferAvailabilityListener;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.v(externalOfferAvailabilityListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzs(22, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new v2.f(externalOfferAvailabilityListener2, aVar.f12731g, aVar.f12734l));
                    }
                } catch (DeadObjectException e2) {
                    aVar.v(externalOfferAvailabilityListener2, k.f12786m, 91, e2);
                } catch (Exception e10) {
                    aVar.v(externalOfferAvailabilityListener2, k.k, 91, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzaq
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ExternalOfferAvailabilityListener externalOfferAvailabilityListener2 = externalOfferAvailabilityListener;
                aVar.getClass();
                aVar.v(externalOfferAvailabilityListener2, k.f12787n, 24, null);
            }
        }, w(), e()) == null) {
            v(externalOfferAvailabilityListener, b(), 25, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    @Override // com.android.billingclient.api.BillingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.billingclient.api.BillingResult isFeatureSupported(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.a.isFeatureSupported(java.lang.String):com.android.billingclient.api.BillingResult");
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        boolean z3;
        synchronized (this.f12725a) {
            try {
                z3 = false;
                if (this.f12726b == 2 && this.f12732h != null && this.f12733i != null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    public final void j(int i7) {
        synchronized (this.f12725a) {
            try {
                if (this.f12726b == 3) {
                    return;
                }
                int i9 = this.f12726b;
                com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Setting clientState from " + (i9 != 0 ? i9 != 1 ? i9 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i7 != 0 ? i7 != 1 ? i7 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.f12726b = i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.f12725a) {
            if (this.f12733i != null) {
                try {
                    this.f12730f.unbindService(this.f12733i);
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "There was an exception while unbinding service!", th);
                        this.f12732h = null;
                        this.f12733i = null;
                    } finally {
                        this.f12732h = null;
                        this.f12733i = null;
                    }
                }
            }
        }
    }

    public final v2.g l(BillingResult billingResult, int i7, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", str, exc);
        D(i7, 7, billingResult, zzcg.zza(exc));
        return new v2.g(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    @Override // com.android.billingclient.api.BillingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.android.billingclient.api.BillingResult launchBillingFlow(android.app.Activity r32, final com.android.billingclient.api.BillingFlowParams r33) {
        /*
            Method dump skipped, instruction units count: 1913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.a.launchBillingFlow(android.app.Activity, com.android.billingclient.api.BillingFlowParams):com.android.billingclient.api.BillingResult");
    }

    public final androidx.viewpager.widget.b m(BillingResult billingResult, int i7, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", str, exc);
        D(i7, 11, billingResult, zzcg.zza(exc));
        return new androidx.viewpager.widget.b(billingResult, (Serializable) null, 21);
    }

    public final zzcv n(BillingResult billingResult, int i7, String str, Exception exc) {
        D(i7, 9, billingResult, zzcg.zza(exc));
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", str, exc);
        return new zzcv(billingResult, null);
    }

    public final v2.g o(BillingResult billingResult, int i7, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", str, exc);
        D(i7, 8, billingResult, zzcg.zza(exc));
        return new v2.g(billingResult.getResponseCode(), billingResult.getDebugMessage(), null);
    }

    public final void p(int i7, int i9, BillingResult billingResult) {
        zzkd zzkdVar = null;
        zzjz zzjzVar = null;
        if (billingResult.getResponseCode() == 0) {
            int i10 = zzcg.zza;
            try {
                zzkb zzkbVarZzc = zzkd.zzc();
                zzkbVarZzc.zzn(5);
                zzky zzkyVarZzc = zzlb.zzc();
                zzkyVarZzc.zza(i9);
                zzkbVarZzc.zza((zzlb) zzkyVarZzc.zzf());
                zzkdVar = (zzkd) zzkbVarZzc.zzf();
            } catch (Exception e2) {
                com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to create logging payload", e2);
            }
            g(zzkdVar);
            return;
        }
        int i11 = zzcg.zza;
        try {
            zzjx zzjxVarZzc = zzjz.zzc();
            zzke zzkeVarZzc = zzki.zzc();
            zzkeVarZzc.zzn(billingResult.getResponseCode());
            zzkeVarZzc.zzm(billingResult.getDebugMessage());
            zzkeVarZzc.zzo(i7);
            zzjxVarZzc.zza(zzkeVarZzc);
            zzjxVarZzc.zzn(5);
            zzky zzkyVarZzc2 = zzlb.zzc();
            zzkyVarZzc2.zza(i9);
            zzjxVarZzc.zzm((zzlb) zzkyVarZzc2.zzf());
            zzjzVar = (zzjz) zzjxVarZzc.zzf();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.zze.zzm("BillingLogger", "Unable to create logging payload", e10);
        }
        f(zzjzVar);
    }

    public final void q(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, int i7, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "Error in acknowledge purchase!", exc);
        D(i7, 3, billingResult, zzcg.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 7, billingResult);
            productDetailsResponseListener.onProductDetailsResponse(billingResult, new ArrayList());
        } else {
            if (!this.f12743u) {
                com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Querying product details is not supported.");
                BillingResult billingResult2 = k.f12795v;
                C(20, 7, billingResult2);
                productDetailsResponseListener.onProductDetailsResponse(billingResult2, new ArrayList());
                return;
            }
            if (a(new Callable() { // from class: com.android.billingclient.api.zzam
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    v2.g gVar;
                    com.google.android.gms.internal.play_billing.zzan zzanVar;
                    a aVar = this.zza;
                    QueryProductDetailsParams queryProductDetailsParams2 = queryProductDetailsParams;
                    aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    String strZzb = queryProductDetailsParams2.zzb();
                    com.google.android.gms.internal.play_billing.zzco zzcoVarZza = queryProductDetailsParams2.zza();
                    int size = zzcoVarZza.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size) {
                            gVar = new v2.g(0, "", arrayList);
                            break;
                        }
                        int i9 = i7 + 20;
                        ArrayList arrayList2 = new ArrayList(zzcoVarZza.subList(i7, i9 > size ? size : i9));
                        ArrayList<String> arrayList3 = new ArrayList<>();
                        int size2 = arrayList2.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            arrayList3.add(((QueryProductDetailsParams.Product) arrayList2.get(i10)).zza());
                        }
                        Bundle bundle = new Bundle();
                        bundle.putStringArrayList("ITEM_ID_LIST", arrayList3);
                        bundle.putString("playBillingLibraryVersion", aVar.f12727c);
                        try {
                            synchronized (aVar.f12725a) {
                                zzanVar = aVar.f12732h;
                            }
                            if (zzanVar == null) {
                                gVar = aVar.l(k.f12786m, 119, "Service has been reset to null.", null);
                                break;
                            }
                            int i11 = true != aVar.f12746x ? 17 : 20;
                            String packageName = aVar.f12730f.getPackageName();
                            boolean z3 = aVar.f12745w && aVar.f12720B.f12641a;
                            String str = aVar.f12727c;
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            long jLongValue = aVar.f12724F.longValue();
                            Bundle bundle2 = new Bundle();
                            com.google.android.gms.internal.play_billing.zze.zzc(bundle2, str, jLongValue);
                            bundle2.putBoolean("enablePendingPurchases", true);
                            bundle2.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
                            if (z3) {
                                bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
                            }
                            ArrayList<String> arrayList4 = new ArrayList<>();
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            int size3 = arrayList2.size();
                            int i12 = 0;
                            boolean z7 = false;
                            boolean z10 = false;
                            while (i12 < size3) {
                                QueryProductDetailsParams.Product product = (QueryProductDetailsParams.Product) arrayList2.get(i12);
                                arrayList4.add(null);
                                z7 |= !TextUtils.isEmpty(null);
                                String strZzb2 = product.zzb();
                                com.google.android.gms.internal.play_billing.zzco zzcoVar = zzcoVarZza;
                                if (strZzb2.equals("first_party")) {
                                    zzbe.zzc(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                                    arrayList5.add(null);
                                    z10 = true;
                                }
                                i12++;
                                zzcoVarZza = zzcoVar;
                            }
                            com.google.android.gms.internal.play_billing.zzco zzcoVar2 = zzcoVarZza;
                            if (z7) {
                                bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                            }
                            if (!arrayList5.isEmpty()) {
                                bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                            }
                            if (z10 && !TextUtils.isEmpty(null)) {
                                bundle2.putString("accountName", null);
                            }
                            Bundle bundleZzl = zzanVar.zzl(i11, packageName, strZzb, bundle, bundle2);
                            if (bundleZzl == null) {
                                gVar = aVar.l(k.f12771C, 44, "queryProductDetailsAsync got empty product details response.", null);
                                break;
                            }
                            if (bundleZzl.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleZzl.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    gVar = aVar.l(k.f12771C, 46, "queryProductDetailsAsync got null response list", null);
                                    break;
                                }
                                for (int i13 = 0; i13 < stringArrayList.size(); i13++) {
                                    try {
                                        ProductDetails productDetails = new ProductDetails(stringArrayList.get(i13));
                                        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Got product details: ".concat(productDetails.toString()));
                                        arrayList.add(productDetails);
                                    } catch (JSONException e2) {
                                        gVar = aVar.l(k.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e2);
                                    }
                                }
                                i7 = i9;
                                zzcoVarZza = zzcoVar2;
                            } else {
                                int iZzb = com.google.android.gms.internal.play_billing.zze.zzb(bundleZzl, "BillingClient");
                                String strZzh = com.google.android.gms.internal.play_billing.zze.zzh(bundleZzl, "BillingClient");
                                gVar = iZzb != 0 ? aVar.l(k.a(iZzb, strZzh), 23, AbstractC3879d.k(iZzb, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : aVar.l(k.a(6, strZzh), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                            }
                        } catch (DeadObjectException e10) {
                            gVar = aVar.l(k.f12786m, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e10);
                        } catch (Exception e11) {
                            gVar = aVar.l(k.k, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e11);
                        }
                    }
                    productDetailsResponseListener.onProductDetailsResponse(k.a(gVar.f38089b, gVar.f38090c), gVar.f38088a);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzan
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.zza;
                    ProductDetailsResponseListener productDetailsResponseListener2 = productDetailsResponseListener;
                    aVar.getClass();
                    BillingResult billingResult3 = k.f12787n;
                    aVar.C(24, 7, billingResult3);
                    productDetailsResponseListener2.onProductDetailsResponse(billingResult3, new ArrayList());
                }
            }, w(), e()) == null) {
                BillingResult billingResultB = b();
                C(25, 7, billingResultB);
                productDetailsResponseListener.onProductDetailsResponse(billingResultB, new ArrayList());
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchaseHistoryAsync(QueryPurchaseHistoryParams queryPurchaseHistoryParams, PurchaseHistoryResponseListener purchaseHistoryResponseListener) {
        h(queryPurchaseHistoryParams.zza(), purchaseHistoryResponseListener);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, PurchasesResponseListener purchasesResponseListener) {
        i(queryPurchasesParams.zza(), purchasesResponseListener);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void querySkuDetailsAsync(SkuDetailsParams skuDetailsParams, final SkuDetailsResponseListener skuDetailsResponseListener) {
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 8, billingResult);
            skuDetailsResponseListener.onSkuDetailsResponse(billingResult, null);
            return;
        }
        final String skuType = skuDetailsParams.getSkuType();
        final List<String> skusList = skuDetailsParams.getSkusList();
        if (TextUtils.isEmpty(skuType)) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Please fix the input params. SKU type can't be empty.");
            BillingResult billingResult2 = k.f12782g;
            C(49, 8, billingResult2);
            skuDetailsResponseListener.onSkuDetailsResponse(billingResult2, null);
            return;
        }
        if (skusList == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Please fix the input params. The list of SKUs can't be empty.");
            BillingResult billingResult3 = k.f12781f;
            C(48, 8, billingResult3);
            skuDetailsResponseListener.onSkuDetailsResponse(billingResult3, null);
            return;
        }
        final String str = null;
        if (a(new Callable(skuType, skusList, str, skuDetailsResponseListener) { // from class: com.android.billingclient.api.zzz
            public final /* synthetic */ String zzb;
            public final /* synthetic */ List zzc;
            public final /* synthetic */ SkuDetailsResponseListener zzd;

            {
                this.zzd = skuDetailsResponseListener;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                v2.g gVar;
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                int i7;
                Bundle bundleZzk;
                a aVar = this.zza;
                String str2 = this.zzb;
                List list = this.zzc;
                aVar.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        gVar = new v2.g(0, "", arrayList);
                        break;
                    }
                    int i10 = i9 + 20;
                    ArrayList<String> arrayList2 = new ArrayList<>(list.subList(i9, i10 > size ? size : i10));
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList2);
                    bundle.putString("playBillingLibraryVersion", aVar.f12727c);
                    try {
                        synchronized (aVar.f12725a) {
                            zzanVar = aVar.f12732h;
                        }
                        if (zzanVar == null) {
                            gVar = aVar.o(k.f12786m, 119, "Service has been reset to null.", null);
                            break;
                        }
                        if (aVar.f12738p) {
                            String packageName = aVar.f12730f.getPackageName();
                            int i11 = aVar.f12734l;
                            aVar.f12720B.getClass();
                            boolean z3 = aVar.f12745w && aVar.f12720B.f12641a;
                            String str3 = aVar.f12727c;
                            i7 = i10;
                            long jLongValue = aVar.f12724F.longValue();
                            Bundle bundle2 = new Bundle();
                            if (i11 >= 9) {
                                com.google.android.gms.internal.play_billing.zze.zzc(bundle2, str3, jLongValue);
                            }
                            if (i11 >= 9) {
                                bundle2.putBoolean("enablePendingPurchases", true);
                            }
                            if (z3) {
                                bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
                            }
                            bundleZzk = zzanVar.zzl(10, packageName, str2, bundle, bundle2);
                        } else {
                            i7 = i10;
                            bundleZzk = zzanVar.zzk(3, aVar.f12730f.getPackageName(), str2, bundle);
                        }
                        if (bundleZzk == null) {
                            gVar = aVar.o(k.f12771C, 44, "querySkuDetailsAsync got null sku details list", null);
                            break;
                        }
                        if (bundleZzk.containsKey("DETAILS_LIST")) {
                            ArrayList<String> stringArrayList = bundleZzk.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList == null) {
                                gVar = aVar.o(k.f12771C, 46, "querySkuDetailsAsync got null response list", null);
                                break;
                            }
                            for (int i12 = 0; i12 < stringArrayList.size(); i12++) {
                                try {
                                    SkuDetails skuDetails = new SkuDetails(stringArrayList.get(i12));
                                    com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Got sku details: ".concat(skuDetails.toString()));
                                    arrayList.add(skuDetails);
                                } catch (JSONException e2) {
                                    gVar = aVar.o(k.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode SkuDetails.", e2);
                                }
                            }
                            i9 = i7;
                        } else {
                            int iZzb = com.google.android.gms.internal.play_billing.zze.zzb(bundleZzk, "BillingClient");
                            String strZzh = com.google.android.gms.internal.play_billing.zze.zzh(bundleZzk, "BillingClient");
                            gVar = iZzb != 0 ? aVar.o(k.a(iZzb, strZzh), 23, AbstractC3879d.k(iZzb, "getSkuDetails() failed. Response code: "), null) : aVar.o(k.a(6, strZzh), 45, "getSkuDetails() returned a bundle with neither an error nor a detail list.", null);
                        }
                    } catch (DeadObjectException e10) {
                        gVar = aVar.o(k.f12786m, 43, "querySkuDetailsAsync got a remote exception (try to reconnect).", e10);
                    } catch (Exception e11) {
                        gVar = aVar.o(k.k, 43, "querySkuDetailsAsync got a remote exception (try to reconnect).", e11);
                    }
                }
                this.zzd.onSkuDetailsResponse(k.a(gVar.f38089b, gVar.f38090c), gVar.f38088a);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzab
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                SkuDetailsResponseListener skuDetailsResponseListener2 = skuDetailsResponseListener;
                aVar.getClass();
                BillingResult billingResult4 = k.f12787n;
                aVar.C(24, 8, billingResult4);
                skuDetailsResponseListener2.onSkuDetailsResponse(billingResult4, null);
            }
        }, w(), e()) == null) {
            BillingResult billingResultB = b();
            C(25, 8, billingResultB);
            skuDetailsResponseListener.onSkuDetailsResponse(billingResultB, null);
        }
    }

    public final void r(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 14, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    public final void s(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, int i7, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", str2, exc);
        D(i7, 4, billingResult, zzcg.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 16, billingResult);
            return billingResult;
        }
        if (!this.f12747y) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            BillingResult billingResult2 = k.f12773E;
            C(66, 16, billingResult2);
            return billingResult2;
        }
        Handler handler = this.f12728d;
        final b bVar = new b(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (a(new Callable() { // from class: com.android.billingclient.api.zzr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener2 = alternativeBillingOnlyInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = bVar;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.A(alternativeBillingOnlyInformationDialogListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzo(21, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new e(new WeakReference(activity2), resultReceiver));
                    }
                } catch (DeadObjectException e2) {
                    aVar.A(alternativeBillingOnlyInformationDialogListener2, k.f12786m, 74, e2);
                } catch (Exception e10) {
                    aVar.A(alternativeBillingOnlyInformationDialogListener2, k.k, 74, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzs
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener2 = alternativeBillingOnlyInformationDialogListener;
                aVar.getClass();
                aVar.A(alternativeBillingOnlyInformationDialogListener2, k.f12787n, 24, null);
            }
        }, handler, e()) != null) {
            return k.f12785l;
        }
        BillingResult billingResultB = b();
        C(25, 16, billingResultB);
        return billingResultB;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!isReady()) {
            BillingResult billingResult = k.f12786m;
            C(2, 25, billingResult);
            return billingResult;
        }
        if (!this.f12748z) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current Play Store version doesn't support external offer.");
            BillingResult billingResult2 = k.f12797x;
            C(103, 25, billingResult2);
            return billingResult2;
        }
        Handler handler = this.f12728d;
        final c cVar = new c(this, handler, externalOfferInformationDialogListener);
        if (a(new Callable() { // from class: com.android.billingclient.api.zzai
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                ExternalOfferInformationDialogListener externalOfferInformationDialogListener2 = externalOfferInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = cVar;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.y(externalOfferInformationDialogListener2, k.f12786m, 119, null);
                    } else {
                        zzanVar.zzq(22, aVar.f12730f.getPackageName(), com.google.android.gms.internal.play_billing.zze.zze(aVar.f12727c, aVar.f12724F.longValue()), new g(new WeakReference(activity2), resultReceiver));
                    }
                } catch (DeadObjectException e2) {
                    aVar.y(externalOfferInformationDialogListener2, k.f12786m, 98, e2);
                } catch (Exception e10) {
                    aVar.y(externalOfferInformationDialogListener2, k.k, 98, e10);
                }
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzak
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ExternalOfferInformationDialogListener externalOfferInformationDialogListener2 = externalOfferInformationDialogListener;
                aVar.getClass();
                aVar.y(externalOfferInformationDialogListener2, k.f12787n, 24, null);
            }
        }, handler, e()) != null) {
            return k.f12785l;
        }
        BillingResult billingResultB = b();
        C(25, 25, billingResultB);
        return billingResultB;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!isReady()) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Service disconnected.");
            return k.f12786m;
        }
        if (!this.f12739q) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Current client doesn't support showing in-app messages.");
            return k.f12796w;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        bundle.putBinder("KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.f12727c);
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.f12637a);
        Handler handler = this.f12728d;
        final ResultReceiverC0691d resultReceiverC0691d = new ResultReceiverC0691d(handler, inAppMessageResponseListener);
        a(new Callable() { // from class: com.android.billingclient.api.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzan zzanVar;
                a aVar = this.zza;
                Bundle bundle2 = bundle;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = resultReceiverC0691d;
                aVar.getClass();
                try {
                    synchronized (aVar.f12725a) {
                        zzanVar = aVar.f12732h;
                    }
                    if (zzanVar == null) {
                        aVar.B(-1, 119, null);
                    } else {
                        zzanVar.zzt(12, aVar.f12730f.getPackageName(), bundle2, new h(new WeakReference(activity2), resultReceiver));
                    }
                } catch (DeadObjectException e2) {
                    aVar.B(-1, 118, e2);
                } catch (Exception e10) {
                    aVar.B(6, 118, e10);
                }
                return null;
            }
        }, 5000L, null, handler, e());
        return k.f12785l;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        BillingResult billingResultX;
        synchronized (this.f12725a) {
            try {
                if (isReady()) {
                    billingResultX = x();
                } else if (this.f12726b == 1) {
                    com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Client is already in the process of connecting to billing service.");
                    billingResultX = k.f12780e;
                    C(37, 6, billingResultX);
                } else if (this.f12726b == 3) {
                    com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    billingResultX = k.f12786m;
                    C(38, 6, billingResultX);
                } else {
                    j(1);
                    k();
                    com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Starting in-app billing setup.");
                    this.f12733i = new d(this, billingClientStateListener);
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> listQueryIntentServices = this.f12730f.getPackageManager().queryIntentServices(intent, 0);
                    int i7 = 41;
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        j(0);
                        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Billing service unavailable on device.");
                        billingResultX = k.f12778c;
                        C(i7, 6, billingResultX);
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        i7 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.f12727c);
                                synchronized (this.f12725a) {
                                    try {
                                        if (this.f12726b == 2) {
                                            billingResultX = x();
                                        } else if (this.f12726b != 1) {
                                            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                            billingResultX = k.f12786m;
                                            C(117, 6, billingResultX);
                                        } else {
                                            d dVar = this.f12733i;
                                            if (this.f12730f.bindService(intent2, dVar, 1)) {
                                                com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Service was bonded successfully.");
                                                billingResultX = null;
                                            } else {
                                                com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Connection to Billing service is blocked.");
                                                i7 = 39;
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "The device doesn't have valid Play Store.");
                        }
                        j(0);
                        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Billing service unavailable on device.");
                        billingResultX = k.f12778c;
                        C(i7, 6, billingResultX);
                    }
                }
            } finally {
            }
        }
        if (billingResultX != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultX);
        }
    }

    public final void t(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 15, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final void u(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 24, billingResult, zzcg.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    public final void v(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 23, billingResult, zzcg.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public final Handler w() {
        return Looper.myLooper() == null ? this.f12728d : new Handler(Looper.myLooper());
    }

    public final BillingResult x() {
        com.google.android.gms.internal.play_billing.zze.zzk("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzkb zzkbVarZzc = zzkd.zzc();
        zzkbVarZzc.zzn(6);
        zzlv zzlvVarZzc = zzlx.zzc();
        zzlvVarZzc.zza(true);
        zzkbVarZzc.zzm(zzlvVarZzc);
        g((zzkd) zzkbVarZzc.zzf());
        return k.f12785l;
    }

    public final void y(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, int i7, Exception exc) {
        D(i7, 25, billingResult, zzcg.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    public final void z(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, int i7, Exception exc) {
        com.google.android.gms.internal.play_billing.zze.zzm("BillingClient", "getBillingConfig got an exception.", exc);
        D(i7, 13, billingResult, zzcg.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchaseHistoryAsync(String str, PurchaseHistoryResponseListener purchaseHistoryResponseListener) {
        h(str, purchaseHistoryResponseListener);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(String str, PurchasesResponseListener purchasesResponseListener) {
        i(str, purchasesResponseListener);
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context) {
        this.f12725a = new Object();
        this.f12726b = 0;
        this.f12728d = new Handler(Looper.getMainLooper());
        this.f12734l = 0;
        long jNextLong = new Random().nextLong();
        this.f12724F = Long.valueOf(jNextLong);
        this.f12727c = d();
        this.f12730f = context.getApplicationContext();
        zzks zzksVarZzc = zzku.zzc();
        zzksVarZzc.zzo(d());
        zzksVarZzc.zzn(this.f12730f.getPackageName());
        zzksVarZzc.zzm(jNextLong);
        this.f12731g = new J(this.f12730f, (zzku) zzksVarZzc.zzf());
        com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f12729e = new v2.k(this.f12730f, null, null, this.f12731g);
        this.f12720B = pendingPurchasesParams;
        this.f12730f.getPackageName();
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener) {
        String strD = d();
        this.f12725a = new Object();
        this.f12726b = 0;
        this.f12728d = new Handler(Looper.getMainLooper());
        this.f12734l = 0;
        long jNextLong = new Random().nextLong();
        this.f12724F = Long.valueOf(jNextLong);
        this.f12727c = strD;
        this.f12730f = context.getApplicationContext();
        zzks zzksVarZzc = zzku.zzc();
        zzksVarZzc.zzo(strD);
        zzksVarZzc.zzn(this.f12730f.getPackageName());
        zzksVarZzc.zzm(jNextLong);
        this.f12731g = new J(this.f12730f, (zzku) zzksVarZzc.zzf());
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f12729e = new v2.k(this.f12730f, purchasesUpdatedListener, null, this.f12731g);
        this.f12720B = pendingPurchasesParams;
        this.f12721C = false;
        this.f12730f.getPackageName();
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener) {
        String strD = d();
        this.f12725a = new Object();
        this.f12726b = 0;
        this.f12728d = new Handler(Looper.getMainLooper());
        this.f12734l = 0;
        long jNextLong = new Random().nextLong();
        this.f12724F = Long.valueOf(jNextLong);
        this.f12727c = strD;
        this.f12730f = context.getApplicationContext();
        zzks zzksVarZzc = zzku.zzc();
        zzksVarZzc.zzo(strD);
        zzksVarZzc.zzn(this.f12730f.getPackageName());
        zzksVarZzc.zzm(jNextLong);
        this.f12731g = new J(this.f12730f, (zzku) zzksVarZzc.zzf());
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zze.zzl("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f12729e = new v2.k(this.f12730f, purchasesUpdatedListener, userChoiceBillingListener, this.f12731g);
        this.f12720B = pendingPurchasesParams;
        this.f12721C = userChoiceBillingListener != null;
    }
}
