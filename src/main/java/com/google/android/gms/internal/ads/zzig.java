package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzig {
    private final long zza;
    private final long zzb;
    private long zzc = -9223372036854775807L;
    private long zzd = -9223372036854775807L;
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = -9223372036854775807L;
    private long zze = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private long zzm = -9223372036854775807L;
    private long zzn = -9223372036854775807L;

    public /* synthetic */ zzig(float f5, float f10, long j, float f11, long j9, long j10, float f12, zzif zzifVar) {
        this.zza = j9;
        this.zzb = j10;
    }

    private static long zzf(long j, long j9, float f5) {
        return (long) ((j9 * 9.999871E-4f) + (j * 0.999f));
    }

    private final void zzg() {
        long j;
        long j9 = this.zzc;
        if (j9 != -9223372036854775807L) {
            j = this.zzd;
            if (j == -9223372036854775807L) {
                long j10 = this.zzf;
                if (j10 != -9223372036854775807L && j9 < j10) {
                    j9 = j10;
                }
                j = this.zzg;
                if (j == -9223372036854775807L || j9 <= j) {
                    j = j9;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.zze == j) {
            return;
        }
        this.zze = j;
        this.zzh = j;
        this.zzm = -9223372036854775807L;
        this.zzn = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
    }

    public final float zza(long j, long j9) {
        long j10;
        if (this.zzc == -9223372036854775807L) {
            return 1.0f;
        }
        long j11 = j - j9;
        long j12 = this.zzm;
        if (j12 == -9223372036854775807L) {
            this.zzm = j11;
            this.zzn = 0L;
        } else {
            long jMax = Math.max(j11, zzf(j12, j11, 0.999f));
            this.zzm = jMax;
            this.zzn = zzf(this.zzn, Math.abs(j11 - jMax), 0.999f);
        }
        if (this.zzl != -9223372036854775807L && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j13 = (this.zzn * 3) + this.zzm;
        if (this.zzh > j13) {
            float fZzs = zzex.zzs(1000L);
            long[] jArr = {j13, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * fZzs)) + ((long) ((this.zzi - 1.0f) * fZzs)))};
            j10 = jArr[0];
            for (int i7 = 1; i7 < 3; i7++) {
                long j14 = jArr[i7];
                if (j14 > j10) {
                    j10 = j14;
                }
            }
            this.zzh = j10;
        } else {
            long jMax2 = j - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f));
            long j15 = this.zzh;
            String str = zzex.zza;
            long jMax3 = Math.max(j15, Math.min(jMax2, j13));
            this.zzh = jMax3;
            long j16 = this.zzg;
            if (j16 == -9223372036854775807L || jMax3 <= j16) {
                j10 = jMax3;
            } else {
                this.zzh = j16;
                j10 = j16;
            }
        }
        long j17 = j - j10;
        if (Math.abs(j17) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float fMax = Math.max(this.zzj, Math.min((j17 * 1.0E-7f) + 1.0f, this.zzi));
        this.zzk = fMax;
        return fMax;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j = this.zzh;
        if (j == -9223372036854775807L) {
            return;
        }
        long j9 = j + this.zzb;
        this.zzh = j9;
        long j10 = this.zzg;
        if (j10 != -9223372036854775807L && j9 > j10) {
            this.zzh = j10;
        }
        this.zzl = -9223372036854775807L;
    }

    public final void zzd(zzaj zzajVar) {
        long j = zzajVar.zza;
        this.zzc = zzex.zzs(-9223372036854775807L);
        this.zzf = zzex.zzs(-9223372036854775807L);
        this.zzg = zzex.zzs(-9223372036854775807L);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j) {
        this.zzd = j;
        zzg();
    }
}
