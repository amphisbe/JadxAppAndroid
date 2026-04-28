package com.google.android.gms.internal.ads;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrq implements zzra {
    public zzrq(zzrp zzrpVar) {
    }

    public static int zza(int i7, int i9, int i10) {
        return zzgbt.zzb(((((long) i7) * ((long) i9)) * ((long) i10)) / 1000000);
    }

    public static final int zzb(int i7, int i9, int i10, int i11, int i12, int i13) {
        int i14 = 250000;
        if (i10 == 0) {
            int iZza = zza(250000, i12, i11);
            int iZza2 = zza(750000, i12, i11);
            String str = zzex.zza;
            return Math.max(iZza, Math.min(i7 * 4, iZza2));
        }
        if (i10 == 1) {
            return zzgbt.zzb((((long) zzc(i9)) * 50000000) / 1000000);
        }
        if (i9 == 5) {
            i14 = 500000;
        } else if (i9 == 8) {
            i14 = TTVideoEngineInterface.PLAYER_TIME_BASE;
            i9 = 8;
        }
        return zzgbt.zzb((((long) i14) * ((long) (i13 != -1 ? zzgbm.zzb(i13, 8, RoundingMode.CEILING) : zzc(i9)))) / 1000000);
    }

    private static int zzc(int i7) {
        int iZza = zzadz.zza(i7);
        zzdd.zzf(iZza != -2147483647);
        return iZza;
    }
}
