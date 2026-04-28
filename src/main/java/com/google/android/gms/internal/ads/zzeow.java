package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeow implements zzeuc {
    private final zzgdy zza;

    public zzeow(zzgdy zzgdyVar) {
        this.zza = zzgdyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 55;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zza.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzeov
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzeox(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zza());
            }
        });
    }
}
