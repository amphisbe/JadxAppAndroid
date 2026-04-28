package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbta extends zzbhs {
    final /* synthetic */ zzbtd zza;

    public /* synthetic */ zzbta(zzbtd zzbtdVar, zzbtc zzbtcVar) {
        Objects.requireNonNull(zzbtdVar);
        this.zza = zzbtdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbht
    public final void zze(zzbhj zzbhjVar, String str) {
        zzbtd zzbtdVar = this.zza;
        if (zzbtdVar.zzb == null) {
            return;
        }
        zzbtdVar.zzb.onCustomClick(zzbtdVar.zzf(zzbhjVar), str);
    }
}
