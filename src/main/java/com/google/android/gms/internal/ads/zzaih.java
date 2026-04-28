package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzaih implements zzaig {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzaih(long[] jArr, long[] jArr2, long j, long j9, long j10, int i7) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j10;
        this.zze = i7;
    }

    @Nullable
    public static zzaih zzb(long j, long j9, zzaen zzaenVar, zzen zzenVar) {
        long jMax;
        int iZzm;
        zzenVar.zzM(6);
        int iZzg = zzenVar.zzg();
        long j10 = zzaenVar.zzc;
        long j11 = iZzg;
        if (zzenVar.zzg() <= 0) {
            return null;
        }
        long jZzt = zzex.zzt((((long) r4) * ((long) zzaenVar.zzg)) - 1, zzaenVar.zzd);
        int iZzq = zzenVar.zzq();
        int iZzq2 = zzenVar.zzq();
        int iZzq3 = zzenVar.zzq();
        zzenVar.zzM(2);
        long j12 = j9 + ((long) zzaenVar.zzc);
        long[] jArr = new long[iZzq];
        long[] jArr2 = new long[iZzq];
        for (int i7 = 0; i7 < iZzq; i7++) {
            jArr[i7] = (((long) i7) * jZzt) / ((long) iZzq);
            jArr2[i7] = j12;
            if (iZzq3 == 1) {
                iZzm = zzenVar.zzm();
            } else if (iZzq3 == 2) {
                iZzm = zzenVar.zzq();
            } else if (iZzq3 == 3) {
                iZzm = zzenVar.zzo();
            } else {
                if (iZzq3 != 4) {
                    return null;
                }
                iZzm = zzenVar.zzp();
            }
            j12 += ((long) iZzm) * ((long) iZzq2);
        }
        long j13 = j9 + j10;
        long j14 = j11 + j13;
        if (j != -1 && j != j14) {
            StringBuilder sbR = AbstractC3879d.r(j, "VBRI data size mismatch: ", ", ");
            sbR.append(j14);
            zzea.zzf("VbriSeeker", sbR.toString());
        }
        if (j14 != j12) {
            StringBuilder sbR2 = AbstractC3879d.r(j14, "VBRI bytes and ToC mismatch (using max): ", ", ");
            sbR2.append(j12);
            sbR2.append("\nSeeking will be inaccurate.");
            zzea.zzf("VbriSeeker", sbR2.toString());
            jMax = Math.max(j14, j12);
        } else {
            jMax = j14;
        }
        return new zzaih(jArr, jArr2, jZzt, j13, jMax, zzaenVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final long zze(long j) {
        return this.zza[zzex.zzd(this.zzb, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        long[] jArr = this.zza;
        int iZzd = zzex.zzd(jArr, j, true, true);
        long j9 = jArr[iZzd];
        long[] jArr2 = this.zzb;
        zzaev zzaevVar = new zzaev(j9, jArr2[iZzd]);
        if (zzaevVar.zzb >= j || iZzd == jArr.length - 1) {
            return new zzaes(zzaevVar, zzaevVar);
        }
        int i7 = iZzd + 1;
        return new zzaes(zzaevVar, new zzaev(jArr[i7], jArr2[i7]));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return true;
    }
}
