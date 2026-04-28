package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevy implements zzeuc {
    public zzevy(zzbzg zzbzgVar, zzgdy zzgdyVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 47;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        final j6.c cVarZzh = zzgdn.zzh(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgd)).booleanValue()) {
            cVarZzh = zzgdn.zzh(null);
        }
        final j6.c cVarZzh2 = zzgdn.zzh(null);
        return zzgdn.zzc(cVarZzh, cVarZzh2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzevx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzevz((String) cVarZzh.get(), (String) cVarZzh2.get());
            }
        }, zzcaf.zza);
    }
}
