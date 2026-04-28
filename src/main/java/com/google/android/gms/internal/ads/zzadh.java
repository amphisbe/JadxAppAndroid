package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadh {
    public static void zza(long j, zzen zzenVar, zzafb[] zzafbVarArr) {
        int iZzg;
        while (true) {
            if (zzenVar.zza() <= 1) {
                return;
            }
            int iZzc = zzc(zzenVar);
            int iZzc2 = zzc(zzenVar);
            int iZzc3 = zzenVar.zzc() + iZzc2;
            if (iZzc2 == -1 || iZzc2 > zzenVar.zza()) {
                zzea.zzf("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iZzc3 = zzenVar.zzd();
            } else if (iZzc == 4 && iZzc2 >= 8) {
                int iZzm = zzenVar.zzm();
                int iZzq = zzenVar.zzq();
                if (iZzq == 49) {
                    iZzg = zzenVar.zzg();
                    iZzq = 49;
                } else {
                    iZzg = 0;
                }
                int iZzm2 = zzenVar.zzm();
                if (iZzq == 47) {
                    zzenVar.zzM(1);
                    iZzq = 47;
                }
                boolean z3 = iZzm == 181 && (iZzq == 49 || iZzq == 47) && iZzm2 == 3;
                if (iZzq == 49) {
                    z3 &= iZzg == 1195456820;
                }
                if (z3) {
                    zzb(j, zzenVar, zzafbVarArr);
                }
            }
            zzenVar.zzL(iZzc3);
        }
    }

    public static void zzb(long j, zzen zzenVar, zzafb[] zzafbVarArr) {
        int iZzm = zzenVar.zzm();
        if ((iZzm & 64) != 0) {
            int i7 = iZzm & 31;
            zzenVar.zzM(1);
            int iZzc = zzenVar.zzc();
            for (zzafb zzafbVar : zzafbVarArr) {
                int i9 = i7 * 3;
                zzenVar.zzL(iZzc);
                zzafbVar.zzr(zzenVar, i9);
                zzdd.zzf(j != -9223372036854775807L);
                zzafbVar.zzt(j, 1, i9, 0, null);
            }
        }
    }

    private static int zzc(zzen zzenVar) {
        int i7 = 0;
        while (zzenVar.zza() != 0) {
            int iZzm = zzenVar.zzm();
            i7 += iZzm;
            if (iZzm != 255) {
                return i7;
            }
        }
        return -1;
    }
}
