package com.google.android.gms.internal.ads;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacy {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_SENSE_BUFFERING, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Removed duplicated region for block: B:143:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6 A[PHI: r0 r6
  0x00c6: PHI (r0v60 int) = (r0v21 int), (r0v17 int) binds: [B:138:0x01e4, B:43:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r6v39 int) = (r6v7 int), (r6v1 int) binds: [B:138:0x01e4, B:43:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzz zza(com.google.android.gms.internal.ads.zzen r19, java.lang.String r20, @androidx.annotation.Nullable java.lang.String r21, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r22) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacy.zza(com.google.android.gms.internal.ads.zzen, java.lang.String, java.lang.String, com.google.android.gms.internal.ads.zzs):com.google.android.gms.internal.ads.zzz");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzacw zzb(com.google.android.gms.internal.ads.zzem r12) {
        /*
            r0 = 16
            int r1 = r12.zzd(r0)
            int r0 = r12.zzd(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r12.zzd(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r12.zzd(r0)
            r2 = 0
            r4 = 3
            if (r1 != r4) goto L3e
            r1 = r2
        L2c:
            int r5 = r12.zzd(r0)
            int r5 = r5 + r1
            boolean r1 = r12.zzp()
            if (r1 != 0) goto L39
            int r5 = r5 + r4
            goto L3f
        L39:
            int r5 = r5 + 1
            int r1 = r5 << 2
            goto L2c
        L3e:
            r5 = r1
        L3f:
            r1 = 10
            int r1 = r12.zzd(r1)
            boolean r6 = r12.zzp()
            if (r6 == 0) goto L54
            int r6 = r12.zzd(r4)
            if (r6 <= 0) goto L54
            r12.zzn(r0)
        L54:
            boolean r6 = r12.zzp()
            r7 = 48000(0xbb80, float:6.7262E-41)
            r9 = 44100(0xac44, float:6.1797E-41)
            r10 = 1
            if (r10 == r6) goto L63
            r11 = r9
            goto L64
        L63:
            r11 = r7
        L64:
            int r12 = r12.zzd(r3)
            if (r11 != r9) goto L74
            r6 = 13
            if (r12 != r6) goto L74
            int[] r12 = com.google.android.gms.internal.ads.zzacy.zzb
            r12 = r12[r6]
            r9 = r12
            goto La1
        L74:
            if (r11 != r7) goto L95
            r6 = 14
            if (r12 >= r6) goto L95
            int[] r2 = com.google.android.gms.internal.ads.zzacy.zzb
            r2 = r2[r12]
            int r1 = r1 % 5
            r6 = 8
            if (r1 == r10) goto L9c
            r7 = 11
            if (r1 == r0) goto L97
            if (r1 == r4) goto L9c
            if (r1 == r3) goto L8d
            goto L95
        L8d:
            if (r12 == r4) goto L93
            if (r12 == r6) goto L93
            if (r12 != r7) goto L95
        L93:
            int r2 = r2 + 1
        L95:
            r9 = r2
            goto La1
        L97:
            if (r12 == r6) goto L93
            if (r12 != r7) goto L95
            goto L93
        L9c:
            if (r12 == r4) goto L93
            if (r12 != r6) goto L95
            goto L93
        La1:
            com.google.android.gms.internal.ads.zzacw r12 = new com.google.android.gms.internal.ads.zzacw
            r6 = 2
            r10 = 0
            r4 = r12
            r7 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacy.zzb(com.google.android.gms.internal.ads.zzem):com.google.android.gms.internal.ads.zzacw");
    }

    public static void zzc(int i7, zzen zzenVar) {
        zzenVar.zzI(7);
        byte[] bArrZzN = zzenVar.zzN();
        bArrZzN[0] = -84;
        bArrZzN[1] = 64;
        bArrZzN[2] = -1;
        bArrZzN[3] = -1;
        bArrZzN[4] = (byte) ((i7 >> 16) & 255);
        bArrZzN[5] = (byte) ((i7 >> 8) & 255);
        bArrZzN[6] = (byte) (i7 & 255);
    }

    private static void zzd(zzem zzemVar, zzacv zzacvVar) throws zzaz {
        int iZzd = zzemVar.zzd(5);
        zzemVar.zzn(2);
        if (zzemVar.zzp()) {
            zzemVar.zzn(5);
        }
        if (iZzd >= 7 && iZzd <= 10) {
            zzemVar.zzm();
        }
        if (zzemVar.zzp()) {
            int iZzd2 = zzemVar.zzd(3);
            if (zzacvVar.zzb == -1 && iZzd >= 0 && iZzd <= 15 && (iZzd2 == 0 || iZzd2 == 1)) {
                zzacvVar.zzb = iZzd;
            }
            if (zzemVar.zzp()) {
                zzf(zzemVar);
            }
        }
    }

    private static void zze(zzem zzemVar, zzacv zzacvVar) throws zzaz {
        zzemVar.zzn(2);
        boolean zZzp = zzemVar.zzp();
        int iZzd = zzemVar.zzd(8);
        for (int i7 = 0; i7 < iZzd; i7++) {
            zzemVar.zzn(2);
            if (zzemVar.zzp()) {
                zzemVar.zzn(5);
            }
            if (zZzp) {
                zzemVar.zzn(24);
            } else {
                if (zzemVar.zzp()) {
                    if (!zzemVar.zzp()) {
                        zzemVar.zzn(4);
                    }
                    zzacvVar.zzc = zzemVar.zzd(6) + 1;
                }
                zzemVar.zzn(4);
            }
        }
        if (zzemVar.zzp()) {
            zzemVar.zzn(3);
            if (zzemVar.zzp()) {
                zzf(zzemVar);
            }
        }
    }

    private static void zzf(zzem zzemVar) throws zzaz {
        int iZzd = zzemVar.zzd(6);
        if (iZzd < 2 || iZzd > 42) {
            throw zzaz.zzc(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iZzd)));
        }
        zzemVar.zzn(iZzd * 8);
    }

    private static boolean zzg(zzem zzemVar) {
        if (zzemVar.zza() < 66) {
            return false;
        }
        zzemVar.zzn(66);
        return true;
    }
}
