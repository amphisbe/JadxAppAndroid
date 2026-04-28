package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.kuaishou.weapon.p0.g;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeur implements zzeuc {
    private final zzgdy zza;
    private final Context zzb;

    public zzeur(zzgdy zzgdyVar, Context context) {
        this.zza = zzgdyVar;
        this.zzb = context;
    }

    public static /* synthetic */ zzeup zzc(zzeur zzeurVar) {
        boolean zIsActiveNetworkMetered;
        int i7;
        Context context = zzeurVar.zzb;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String networkOperator = telephonyManager.getNetworkOperator();
        int phoneType = telephonyManager.getPhoneType();
        com.google.android.gms.ads.internal.zzv.zzr();
        int i9 = -1;
        if (com.google.android.gms.ads.internal.util.zzs.zzB(context, g.f21391b)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                int iOrdinal = activeNetworkInfo.getDetailedState().ordinal();
                i7 = type;
                i9 = iOrdinal;
            } else {
                i7 = -1;
            }
            zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
        } else {
            zIsActiveNetworkMetered = false;
            i7 = -2;
        }
        return new zzeup(networkOperator, i7, com.google.android.gms.ads.internal.zzv.zzs().zzm(context), phoneType, zIsActiveNetworkMetered, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 39;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeuq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeur.zzc(this.zza);
            }
        });
    }
}
