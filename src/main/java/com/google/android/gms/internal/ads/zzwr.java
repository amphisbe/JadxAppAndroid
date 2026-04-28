package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzwr implements zzzg {
    public long zza;
    public long zzb;

    @Nullable
    public zzzf zzc;

    @Nullable
    public zzwr zzd;

    public zzwr(long j, int i7) {
        zze(j, 65536);
    }

    public final int zza(long j) {
        long j9 = j - this.zza;
        int i7 = this.zzc.zzb;
        return (int) j9;
    }

    public final zzwr zzb() {
        this.zzc = null;
        zzwr zzwrVar = this.zzd;
        this.zzd = null;
        return zzwrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzg
    public final zzzf zzc() {
        zzzf zzzfVar = this.zzc;
        zzzfVar.getClass();
        return zzzfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzg
    @Nullable
    public final zzzg zzd() {
        zzwr zzwrVar = this.zzd;
        if (zzwrVar == null || zzwrVar.zzc == null) {
            return null;
        }
        return zzwrVar;
    }

    public final void zze(long j, int i7) {
        zzdd.zzf(this.zzc == null);
        this.zza = j;
        this.zzb = j + 65536;
    }
}
