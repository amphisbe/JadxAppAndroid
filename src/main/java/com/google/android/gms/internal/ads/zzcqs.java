package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcqs {
    private final zzcyv zza;

    @Nullable
    private final zzdbb zzb;

    public zzcqs(zzcyv zzcyvVar, @Nullable zzdbb zzdbbVar) {
        this.zza = zzcyvVar;
        this.zzb = zzdbbVar;
    }

    public final zzcyv zza() {
        return this.zza;
    }

    @Nullable
    public final zzdbb zzb() {
        return this.zzb;
    }

    public final zzddv zzc() {
        zzdbb zzdbbVar = this.zzb;
        return zzdbbVar != null ? new zzddv(zzdbbVar, zzcaf.zzg) : new zzddv(new zzcqr(this), zzcaf.zzg);
    }
}
