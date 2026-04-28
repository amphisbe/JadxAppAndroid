package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajp {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final long zzf;
    public final zzz zzg;
    public final int zzh;

    @Nullable
    public final long[] zzi;

    @Nullable
    public final long[] zzj;
    public final int zzk;

    @Nullable
    private final zzajq[] zzl;

    public zzajp(int i7, int i9, long j, long j9, long j10, long j11, zzz zzzVar, int i10, @Nullable zzajq[] zzajqVarArr, int i11, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = j;
        this.zzd = j9;
        this.zze = j10;
        this.zzf = j11;
        this.zzg = zzzVar;
        this.zzh = i10;
        this.zzl = zzajqVarArr;
        this.zzk = i11;
        this.zzi = jArr;
        this.zzj = jArr2;
    }

    public final zzajp zza(zzz zzzVar) {
        return new zzajp(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, zzzVar, this.zzh, this.zzl, this.zzk, this.zzi, this.zzj);
    }

    @Nullable
    public final zzajq zzb(int i7) {
        return this.zzl[i7];
    }
}
