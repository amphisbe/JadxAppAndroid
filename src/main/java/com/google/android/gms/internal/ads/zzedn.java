package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedn implements zzedm {
    public final zzedm zza;
    private final zzfve zzb;

    public zzedn(zzedm zzedmVar, zzfve zzfveVar) {
        this.zza = zzedmVar;
        this.zzb = zzfveVar;
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final j6.c zza(zzfcn zzfcnVar, zzfca zzfcaVar) {
        return zzgdn.zzm(this.zza.zza(zzfcnVar, zzfcaVar), this.zzb, zzcaf.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final boolean zzb(zzfcn zzfcnVar, zzfca zzfcaVar) {
        return this.zza.zzb(zzfcnVar, zzfcaVar);
    }
}
