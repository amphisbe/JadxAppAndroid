package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgby extends zzgca {
    public zzgby(j6.c cVar, Class cls, zzgcu zzgcuVar) {
        super(cVar, cls, zzgcuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Throwable th) throws Exception {
        zzgcu zzgcuVar = (zzgcu) obj;
        j6.c cVarZza = zzgcuVar.zza(th);
        zzfvp.zzd(cVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgcuVar);
        return cVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final /* synthetic */ void zzf(Object obj) {
        zzn((j6.c) obj);
    }
}
