package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzau;
import com.google.android.gms.internal.play_billing.zzkd;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f12764a;

    public /* synthetic */ i(j jVar) {
        this.f12764a = jVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zze.zzk("BillingClientTesting", "Billing Override Service connected.");
        this.f12764a.f12766I = zzau.zzc(iBinder);
        this.f12764a.H = 2;
        j jVar = this.f12764a;
        jVar.getClass();
        zzkd zzkdVarZzd = zzcg.zzd(26);
        Objects.requireNonNull(zzkdVarZzd, "ApiSuccess should not be null");
        jVar.f12731g.B(zzkdVarZzd);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zze.zzl("BillingClientTesting", "Billing Override Service disconnected.");
        this.f12764a.f12766I = null;
        this.f12764a.H = 0;
    }
}
