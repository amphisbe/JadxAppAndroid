package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzaij implements zzaig {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzaij(long j, int i7, long j9, int i9, long j10, @Nullable long[] jArr) {
        this.zza = j;
        this.zzb = i7;
        this.zzc = j9;
        this.zzd = i9;
        this.zze = j10;
        this.zzg = jArr;
        this.zzf = j10 != -1 ? j + j10 : -1L;
    }

    @Nullable
    public static zzaij zzb(zzaii zzaiiVar, long j) {
        long jZza = zzaiiVar.zza();
        if (jZza == -9223372036854775807L) {
            return null;
        }
        zzaen zzaenVar = zzaiiVar.zza;
        return new zzaij(j, zzaenVar.zzc, jZza, zzaenVar.zzf, zzaiiVar.zzc, zzaiiVar.zzf);
    }

    private final long zzf(int i7) {
        return (this.zzc * ((long) i7)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zze(long j) {
        if (!zzh()) {
            return 0L;
        }
        long j9 = j - this.zza;
        if (j9 <= this.zzb) {
            return 0L;
        }
        long[] jArr = this.zzg;
        zzdd.zzb(jArr);
        double d9 = (j9 * 256.0d) / this.zze;
        int iZzd = zzex.zzd(jArr, (long) d9, true, true);
        long jZzf = zzf(iZzd);
        long j10 = jArr[iZzd];
        int i7 = iZzd + 1;
        long jZzf2 = zzf(i7);
        return Math.round((j10 == (iZzd == 99 ? 256L : jArr[i7]) ? 0.0d : (d9 - j10) / (r0 - j10)) * (jZzf2 - jZzf)) + jZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        if (!zzh()) {
            zzaev zzaevVar = new zzaev(0L, this.zza + ((long) this.zzb));
            return new zzaes(zzaevVar, zzaevVar);
        }
        long j9 = this.zzc;
        String str = zzex.zza;
        long jMax = Math.max(0L, Math.min(j, j9));
        double d9 = (jMax * 100.0d) / j9;
        double d10 = 0.0d;
        if (d9 > 0.0d) {
            if (d9 >= 100.0d) {
                d10 = 256.0d;
            } else {
                int i7 = (int) d9;
                long[] jArr = this.zzg;
                zzdd.zzb(jArr);
                double d11 = jArr[i7];
                d10 = (((i7 == 99 ? 256.0d : jArr[i7 + 1]) - d11) * (d9 - ((double) i7))) + d11;
            }
        }
        long j10 = this.zze;
        zzaev zzaevVar2 = new zzaev(jMax, this.zza + Math.max(this.zzb, Math.min(Math.round((d10 / 256.0d) * j10), j10 - 1)));
        return new zzaes(zzaevVar2, zzaevVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return this.zzg != null;
    }
}
