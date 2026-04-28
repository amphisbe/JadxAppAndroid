package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoz implements zzaeu {
    private final zzaow zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzaoz(zzaow zzaowVar, int i7, long j, long j9) {
        this.zza = zzaowVar;
        this.zzb = i7;
        this.zzc = j;
        long j10 = (j9 - j) / ((long) zzaowVar.zzd);
        this.zzd = j10;
        this.zze = zzb(j10);
    }

    private final long zzb(long j) {
        return zzex.zzu(j * ((long) this.zzb), 1000000L, this.zza.zzc, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        long j9 = this.zzb;
        zzaow zzaowVar = this.zza;
        long j10 = (((long) zzaowVar.zzc) * j) / (j9 * 1000000);
        String str = zzex.zza;
        long j11 = this.zzd - 1;
        long jMax = Math.max(0L, Math.min(j10, j11));
        long j12 = zzaowVar.zzd;
        long jZzb = zzb(jMax);
        long j13 = this.zzc;
        zzaev zzaevVar = new zzaev(jZzb, (jMax * j12) + j13);
        if (jZzb >= j || jMax == j11) {
            return new zzaes(zzaevVar, zzaevVar);
        }
        long j14 = jMax + 1;
        return new zzaes(zzaevVar, new zzaev(zzb(j14), (j12 * j14) + j13));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return true;
    }
}
