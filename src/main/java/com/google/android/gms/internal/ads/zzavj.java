package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzavj implements zzfpj {
    final /* synthetic */ zzfoi zza;

    public zzavj(zzfoi zzfoiVar) {
        this.zza = zzfoiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfpj
    public final void zza(int i7, long j) {
        this.zza.zzd(i7, System.currentTimeMillis() - j);
    }

    @Override // com.google.android.gms.internal.ads.zzfpj
    public final void zzb(int i7, long j, String str) {
        this.zza.zze(i7, System.currentTimeMillis() - j, str);
    }
}
