package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzaas {
    private long zza;
    private long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private final boolean[] zzg = new boolean[15];
    private int zzh;

    public final long zza() {
        long j = this.zze;
        if (j == 0) {
            return 0L;
        }
        return this.zzf / j;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final void zzc(long j) {
        long j9 = this.zzd;
        if (j9 == 0) {
            this.zza = j;
        } else if (j9 == 1) {
            long j10 = j - this.zza;
            this.zzb = j10;
            this.zzf = j10;
            this.zze = 1L;
        } else {
            long j11 = j - this.zzc;
            int i7 = (int) (j9 % 15);
            if (Math.abs(j11 - this.zzb) <= 1000000) {
                this.zze++;
                this.zzf += j11;
                boolean[] zArr = this.zzg;
                if (zArr[i7]) {
                    zArr[i7] = false;
                    this.zzh--;
                }
            } else {
                boolean[] zArr2 = this.zzg;
                if (!zArr2[i7]) {
                    zArr2[i7] = true;
                    this.zzh++;
                }
            }
        }
        this.zzd++;
        this.zzc = j;
    }

    public final void zzd() {
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzh = 0;
        Arrays.fill(this.zzg, false);
    }

    public final boolean zze() {
        long j = this.zzd;
        if (j == 0) {
            return false;
        }
        return this.zzg[(int) ((j - 1) % 15)];
    }

    public final boolean zzf() {
        return this.zzd > 15 && this.zzh == 0;
    }
}
