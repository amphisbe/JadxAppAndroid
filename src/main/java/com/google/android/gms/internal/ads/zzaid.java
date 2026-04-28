package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
final class zzaid implements zzaig {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzaid(long[] jArr, long[] jArr2, long j) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j == -9223372036854775807L ? zzex.zzs(jArr2[jArr2.length - 1]) : j;
    }

    public static zzaid zzb(long j, zzahi zzahiVar, long j9) {
        int[] iArr = zzahiVar.zzd;
        int length = iArr.length;
        int i7 = length + 1;
        long[] jArr = new long[i7];
        long[] jArr2 = new long[i7];
        jArr[0] = j;
        long j10 = 0;
        jArr2[0] = 0;
        for (int i9 = 1; i9 <= length; i9++) {
            int i10 = i9 - 1;
            j += (long) (zzahiVar.zzb + iArr[i10]);
            j10 += (long) (zzahiVar.zzc + zzahiVar.zze[i10]);
            jArr[i9] = j;
            jArr2[i9] = j10;
        }
        return new zzaid(jArr, jArr2, j9);
    }

    private static Pair zzf(long j, long[] jArr, long[] jArr2) {
        int iZzd = zzex.zzd(jArr, j, true, true);
        long j9 = jArr[iZzd];
        long j10 = jArr2[iZzd];
        int i7 = iZzd + 1;
        if (i7 == jArr.length) {
            return Pair.create(Long.valueOf(j9), Long.valueOf(j10));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i7] == j9 ? 0.0d : (j - j9) / (r6 - j9)) * (jArr2[i7] - j10))) + j10));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zzc() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zzd() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zze(long j) {
        return zzex.zzs(((Long) zzf(j, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        String str = zzex.zza;
        Pair pairZzf = zzf(zzex.zzv(Math.max(0L, Math.min(j, this.zzc))), this.zzb, this.zza);
        zzaev zzaevVar = new zzaev(zzex.zzs(((Long) pairZzf.first).longValue()), ((Long) pairZzf.second).longValue());
        return new zzaes(zzaevVar, zzaevVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return true;
    }
}
