package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerg implements zzeuc {
    private final Context zza;
    private final zzgdy zzb;

    public zzerg(zzgdy zzgdyVar, Context context) {
        this.zzb = zzgdyVar;
        this.zza = context;
    }

    public static /* synthetic */ zzerh zzc(zzerg zzergVar) {
        com.google.android.gms.ads.internal.zzv.zzr();
        return new zzerh(com.google.android.gms.ads.internal.util.zzs.zzt(zzergVar.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 57;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzerf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzerg.zzc(this.zza);
            }
        });
    }
}
