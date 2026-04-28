package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbtb extends zzbhv {
    final /* synthetic */ zzbtd zza;

    public /* synthetic */ zzbtb(zzbtd zzbtdVar, zzbtc zzbtcVar) {
        Objects.requireNonNull(zzbtdVar);
        this.zza = zzbtdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhw
    public final void zze(zzbhj zzbhjVar) {
        zzbtd zzbtdVar = this.zza;
        zzbtdVar.zza.onCustomFormatAdLoaded(zzbtdVar.zzf(zzbhjVar));
    }
}
