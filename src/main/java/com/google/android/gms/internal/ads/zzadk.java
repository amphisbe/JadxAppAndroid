package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzadk implements zzaeu {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;

    public zzadk(long j, long j9, int i7, int i9, boolean z3) {
        long jZzc;
        this.zza = j;
        this.zzb = j9;
        this.zzc = i9 == -1 ? 1 : i9;
        this.zze = i7;
        if (j == -1) {
            this.zzd = -1L;
            jZzc = -9223372036854775807L;
        } else {
            this.zzd = j - j9;
            jZzc = zzc(j, j9, i7);
        }
        this.zzf = jZzc;
    }

    private static long zzc(long j, long j9, int i7) {
        return (Math.max(0L, j - j9) * 8000000) / ((long) i7);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzf;
    }

    public final long zzb(long j) {
        return zzc(j, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        long j9 = this.zzd;
        if (j9 == -1) {
            zzaev zzaevVar = new zzaev(0L, this.zzb);
            return new zzaes(zzaevVar, zzaevVar);
        }
        long j10 = ((long) this.zze) * j;
        long j11 = this.zzc;
        long jMin = ((j10 / 8000000) / j11) * j11;
        if (j9 != -1) {
            jMin = Math.min(jMin, j9 - j11);
        }
        long jMax = this.zzb + Math.max(jMin, 0L);
        long jZzb = zzb(jMax);
        zzaev zzaevVar2 = new zzaev(jZzb, jMax);
        if (j9 != -1 && jZzb < j) {
            long j12 = jMax + j11;
            if (j12 < this.zza) {
                return new zzaes(zzaevVar2, new zzaev(zzb(j12), j12));
            }
        }
        return new zzaes(zzaevVar2, zzaevVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return this.zzd != -1;
    }
}
