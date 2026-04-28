package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbxu implements zzgdj {
    final /* synthetic */ j6.c zza;

    public zzbxu(zzbxv zzbxvVar, j6.c cVar) {
        this.zza = cVar;
        Objects.requireNonNull(zzbxvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
        zzbxv.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbxv.zzc.remove(this.zza);
    }
}
