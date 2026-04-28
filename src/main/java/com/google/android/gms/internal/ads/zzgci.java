package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgci extends zzgck {
    public zzgci(j6.c cVar, zzgcu zzgcuVar) {
        super(cVar, zzgcuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgck
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Object obj2) throws Exception {
        zzgcu zzgcuVar = (zzgcu) obj;
        j6.c cVarZza = zzgcuVar.zza(obj2);
        zzfvp.zzd(cVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgcuVar);
        return cVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgck
    public final /* synthetic */ void zzf(Object obj) {
        zzn((j6.c) obj);
    }
}
