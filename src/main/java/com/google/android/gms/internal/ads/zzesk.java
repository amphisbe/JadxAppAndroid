package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesk implements zzeuc {

    @Nullable
    private static String zza;
    private final zzgdy zzb;
    private final Context zzc;

    public zzesk(zzgdy zzgdyVar, Context context) {
        this.zzb = zzgdyVar;
        this.zzc = context;
    }

    public static /* synthetic */ zzesl zzc(zzesk zzeskVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue()) {
            return new zzesl(null);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfI)).booleanValue()) {
            return new zzesl(com.google.android.gms.ads.internal.zzv.zzC().zzf(zzeskVar.zzc));
        }
        if (zza == null) {
            zza = com.google.android.gms.ads.internal.zzv.zzC().zzf(zzeskVar.zzc);
        }
        return new zzesl(zza);
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 27;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzesj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzesk.zzc(this.zza);
            }
        });
    }
}
