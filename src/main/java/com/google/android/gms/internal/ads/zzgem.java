package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgem extends zzgdv {
    final /* synthetic */ zzgeo zza;
    private final zzgct zzb;

    public zzgem(zzgeo zzgeoVar, zzgct zzgctVar) {
        Objects.requireNonNull(zzgeoVar);
        this.zza = zzgeoVar;
        this.zzb = zzgctVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzgct zzgctVar = this.zzb;
        j6.c cVarZza = zzgctVar.zza();
        zzfvp.zzd(cVarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgctVar);
        return cVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final void zzd(Throwable th) {
        this.zza.zzd(th);
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final /* synthetic */ void zze(Object obj) {
        this.zza.zzn((j6.c) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zzg() {
        return this.zza.isDone();
    }
}
