package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbin extends zzbhs {
    final /* synthetic */ zzbiq zza;

    public /* synthetic */ zzbin(zzbiq zzbiqVar, zzbip zzbipVar) {
        Objects.requireNonNull(zzbiqVar);
        this.zza = zzbiqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbht
    public final void zze(zzbhj zzbhjVar, String str) {
        zzbiq zzbiqVar = this.zza;
        if (zzbiqVar.zzb == null) {
            return;
        }
        zzbiqVar.zzb.zzb(zzbiqVar.zzf(zzbhjVar), str);
    }
}
