package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadc {
    private final long zza;
    private final long zzb;
    private final long zzc;
    private long zzd = 0;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    public zzadc(long j, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.zza = j;
        this.zzb = j9;
        this.zze = j11;
        this.zzf = j12;
        this.zzg = j13;
        this.zzc = j14;
        this.zzh = zzf(j9, 0L, j11, j12, j13, j14);
    }

    public static long zzf(long j, long j9, long j10, long j11, long j12, long j13) {
        if (j11 + 1 >= j12 || 1 + j9 >= j10) {
            return j11;
        }
        long j14 = (long) (((j12 - j11) / (j10 - j9)) * (j - j9));
        String str = zzex.zza;
        return Math.max(j11, Math.min(((j11 + j14) - j13) - (j14 / 20), j12 - 1));
    }

    public static /* bridge */ /* synthetic */ void zzg(zzadc zzadcVar, long j, long j9) {
        zzadcVar.zze = j;
        zzadcVar.zzg = j9;
        zzadcVar.zzi();
    }

    public static /* bridge */ /* synthetic */ void zzh(zzadc zzadcVar, long j, long j9) {
        zzadcVar.zzd = j;
        zzadcVar.zzf = j9;
        zzadcVar.zzi();
    }

    private final void zzi() {
        this.zzh = zzf(this.zzb, this.zzd, this.zze, this.zzf, this.zzg, this.zzc);
    }
}
