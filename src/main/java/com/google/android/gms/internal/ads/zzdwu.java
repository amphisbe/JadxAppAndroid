package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdwu {
    private final zzgdy zza;
    private final zzgdy zzb;
    private final zzdye zzc;
    private final zzhgl zzd;

    public zzdwu(zzgdy zzgdyVar, zzgdy zzgdyVar2, zzdye zzdyeVar, zzhgl zzhglVar) {
        this.zza = zzgdyVar;
        this.zzb = zzgdyVar2;
        this.zzc = zzdyeVar;
        this.zzd = zzhglVar;
    }

    public static /* synthetic */ zzdyy zza(zzdwu zzdwuVar, zzbvq zzbvqVar) {
        return (zzdyy) zzdwuVar.zzc.zza(zzbvqVar).get(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfS)).intValue(), TimeUnit.SECONDS);
    }

    public static /* synthetic */ j6.c zzb(zzdwu zzdwuVar, final zzbvq zzbvqVar, int i7, zzdyx zzdyxVar) {
        Bundle bundle;
        if (zzbvqVar != null && (bundle = zzbvqVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzgdn.zzn(((zzeab) zzdwuVar.zzd.zzb()).zzc(zzbvqVar, i7), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdwq
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzgdn.zzh(new zzdyy((InputStream) obj, zzbvqVar));
            }
        }, zzdwuVar.zzb);
    }

    public final j6.c zzc(final zzbvq zzbvqVar) {
        String str = zzbvqVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzr();
        j6.c cVarZzg = com.google.android.gms.ads.internal.util.zzs.zzD(str) ? zzgdn.zzg(new zzdyx(1)) : zzgdn.zzf(this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzdwu.zza(this.zza, zzbvqVar);
            }
        }), ExecutionException.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdws
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return zzgdn.zzg(cause);
            }
        }, this.zzb);
        final int callingUid = Binder.getCallingUid();
        return zzgdn.zzf(cVarZzg, zzdyx.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdwt
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzdwu.zzb(this.zza, zzbvqVar, callingUid, (zzdyx) obj);
            }
        }, this.zzb);
    }
}
