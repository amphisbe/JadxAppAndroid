package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzaii {
    public final zzaen zza;
    public final long zzb;
    public final long zzc;
    public final int zzd;
    public final int zze;

    @Nullable
    public final long[] zzf;

    private zzaii(zzaen zzaenVar, long j, long j9, @Nullable long[] jArr, int i7, int i9) {
        this.zza = new zzaen(zzaenVar);
        this.zzb = j;
        this.zzc = j9;
        this.zzf = jArr;
        this.zzd = i7;
        this.zze = i9;
    }

    public static zzaii zzb(zzaen zzaenVar, zzen zzenVar) {
        long[] jArr;
        int i7;
        int i9;
        int iZzg = zzenVar.zzg();
        int iZzp = (iZzg & 1) != 0 ? zzenVar.zzp() : -1;
        long jZzu = (iZzg & 2) != 0 ? zzenVar.zzu() : -1L;
        if ((iZzg & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i10 = 0; i10 < 100; i10++) {
                jArr2[i10] = zzenVar.zzm();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZzg & 8) != 0) {
            zzenVar.zzM(4);
        }
        if (zzenVar.zza() >= 24) {
            zzenVar.zzM(21);
            int iZzo = zzenVar.zzo();
            i9 = iZzo & 4095;
            i7 = iZzo >> 12;
        } else {
            i7 = -1;
            i9 = -1;
        }
        return new zzaii(zzaenVar, iZzp, jZzu, jArr, i7, i9);
    }

    public final long zza() {
        long j = this.zzb;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        return zzex.zzt((j * ((long) r4.zzg)) - 1, this.zza.zzd);
    }
}
