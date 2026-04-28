package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxd extends zzbl {
    private static final Object zzb = new Object();
    private final long zzc;
    private final long zzd;
    private final boolean zze;

    @Nullable
    private final zzap zzf;

    @Nullable
    private final zzaj zzg;

    static {
        zzad zzadVar = new zzad();
        zzadVar.zza("SinglePeriodTimeline");
        zzadVar.zzb(Uri.EMPTY);
        zzadVar.zzc();
    }

    public zzxd(long j, long j9, long j10, long j11, long j12, long j13, long j14, boolean z3, boolean z7, boolean z10, @Nullable Object obj, zzap zzapVar, @Nullable zzaj zzajVar) {
        this.zzc = j11;
        this.zzd = j12;
        this.zze = z3;
        zzapVar.getClass();
        this.zzf = zzapVar;
        this.zzg = zzajVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zza(Object obj) {
        return zzb.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbj zzd(int i7, zzbj zzbjVar, boolean z3) {
        zzdd.zza(i7, 0, 1);
        zzbjVar.zzi(null, z3 ? zzb : null, 0, this.zzc, 0L, zzb.zza, false);
        return zzbjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbk zze(int i7, zzbk zzbkVar, long j) {
        zzdd.zza(i7, 0, 1);
        Object obj = zzbk.zza;
        zzap zzapVar = this.zzf;
        long j9 = this.zzd;
        zzbkVar.zza(obj, zzapVar, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.zze, false, this.zzg, 0L, j9, 0, 0, 0L);
        return zzbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final Object zzf(int i7) {
        zzdd.zza(i7, 0, 1);
        return zzb;
    }
}
