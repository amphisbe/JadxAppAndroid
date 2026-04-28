package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemh implements zzeuc {
    private final zzgdy zza;
    private final zzfcw zzb;
    private final int zzc;

    public zzemh(zzgdy zzgdyVar, zzfcw zzfcwVar, zzfdl zzfdlVar, int i7) {
        this.zza = zzgdyVar;
        this.zzb = zzfcwVar;
        this.zzc = i7;
    }

    public static /* synthetic */ zzemi zzc(zzemh zzemhVar) {
        List listAsList;
        String strZza = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhl)).booleanValue()) {
            zzfcw zzfcwVar = zzemhVar.zzb;
            if (zzemhVar.zzc != 2) {
                String strZzc = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzfcwVar.zzd);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhn)).booleanValue()) {
                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzho)).split(","));
                } else {
                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhm)).split(","));
                }
                if (listAsList.contains(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(strZzc))) {
                    strZza = zzfdl.zza();
                }
            }
        }
        return new zzemi(strZza);
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 5;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzemg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzemh.zzc(this.zza);
            }
        });
    }
}
