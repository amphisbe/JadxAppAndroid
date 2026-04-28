package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzafp implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzafp(int i7, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.zza = i7;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = i14;
    }

    public static zzafp zzd(zzen zzenVar) {
        int iZzi = zzenVar.zzi();
        zzenVar.zzM(12);
        int iZzi2 = zzenVar.zzi();
        int iZzi3 = zzenVar.zzi();
        int iZzi4 = zzenVar.zzi();
        zzenVar.zzM(4);
        int iZzi5 = zzenVar.zzi();
        int iZzi6 = zzenVar.zzi();
        zzenVar.zzM(4);
        return new zzafp(iZzi, iZzi2, iZzi3, iZzi4, iZzi5, iZzi6, zzenVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1752331379;
    }

    public final int zzb() {
        int i7 = this.zza;
        if (i7 == 1935960438) {
            return 2;
        }
        if (i7 == 1935963489) {
            return 1;
        }
        if (i7 == 1937012852) {
            return 3;
        }
        zzea.zzf("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i7))));
        return -1;
    }

    public final long zzc() {
        return zzex.zzu(this.zzd, ((long) this.zzb) * 1000000, this.zzc, RoundingMode.DOWN);
    }
}
