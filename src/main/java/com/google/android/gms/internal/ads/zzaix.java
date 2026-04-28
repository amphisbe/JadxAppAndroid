package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaix {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        String str = zzex.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static int zza(int i7) {
        return (i7 >> 24) & 255;
    }

    @Nullable
    public static zzav zzb(zzfc zzfcVar) {
        zzfa zzfaVar;
        zzfd zzfdVarZzb = zzfcVar.zzb(1751411826);
        zzfd zzfdVarZzb2 = zzfcVar.zzb(1801812339);
        zzfd zzfdVarZzb3 = zzfcVar.zzb(1768715124);
        if (zzfdVarZzb != null && zzfdVarZzb2 != null && zzfdVarZzb3 != null && zzi(zzfdVarZzb.zza) == 1835299937) {
            zzen zzenVar = zzfdVarZzb2.zza;
            zzenVar.zzL(12);
            int iZzg = zzenVar.zzg();
            String[] strArr = new String[iZzg];
            for (int i7 = 0; i7 < iZzg; i7++) {
                int iZzg2 = zzenVar.zzg();
                zzenVar.zzM(4);
                strArr[i7] = zzenVar.zzB(iZzg2 - 8, StandardCharsets.UTF_8);
            }
            zzen zzenVar2 = zzfdVarZzb3.zza;
            zzenVar2.zzL(8);
            ArrayList arrayList = new ArrayList();
            while (zzenVar2.zza() > 8) {
                int iZzg3 = zzenVar2.zzg() + zzenVar2.zzc();
                int iZzg4 = zzenVar2.zzg() - 1;
                if (iZzg4 < 0 || iZzg4 >= iZzg) {
                    N.r(iZzg4, "Skipped metadata with unknown key index: ", "BoxParsers");
                } else {
                    String str = strArr[iZzg4];
                    while (true) {
                        int iZzc = zzenVar2.zzc();
                        if (iZzc >= iZzg3) {
                            zzfaVar = null;
                            break;
                        }
                        int iZzg5 = zzenVar2.zzg();
                        if (zzenVar2.zzg() == 1684108385) {
                            int iZzg6 = zzenVar2.zzg();
                            int iZzg7 = zzenVar2.zzg();
                            int i9 = iZzg5 - 16;
                            byte[] bArr = new byte[i9];
                            zzenVar2.zzH(bArr, 0, i9);
                            zzfaVar = new zzfa(str, bArr, iZzg7, iZzg6);
                            break;
                        }
                        zzenVar2.zzL(iZzc + iZzg5);
                    }
                    if (zzfaVar != null) {
                        arrayList.add(zzfaVar);
                    }
                }
                zzenVar2.zzL(iZzg3);
            }
            if (!arrayList.isEmpty()) {
                return new zzav(arrayList);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzav zzc(com.google.android.gms.internal.ads.zzfd r14) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzc(com.google.android.gms.internal.ads.zzfd):com.google.android.gms.internal.ads.zzav");
    }

    public static zzfh zzd(zzen zzenVar) {
        long jZzt;
        long jZzt2;
        zzenVar.zzL(8);
        if (zza(zzenVar.zzg()) == 0) {
            jZzt = zzenVar.zzu();
            jZzt2 = zzenVar.zzu();
        } else {
            jZzt = zzenVar.zzt();
            jZzt2 = zzenVar.zzt();
        }
        return new zzfh(jZzt, jZzt2, zzenVar.zzu());
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzajs zze(com.google.android.gms.internal.ads.zzajp r41, com.google.android.gms.internal.ads.zzfc r42, com.google.android.gms.internal.ads.zzaej r43) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 1779
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zze(com.google.android.gms.internal.ads.zzajp, com.google.android.gms.internal.ads.zzfc, com.google.android.gms.internal.ads.zzaej):com.google.android.gms.internal.ads.zzajs");
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x024e, code lost:
    
        r55 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011e, code lost:
    
        r7 = 10;
        r37 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0e51  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0e56  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0f0c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019f A[PHI: r7 r8 r15
  0x019f: PHI (r7v6 int) = (r7v5 int), (r7v7 int) binds: [B:69:0x0180, B:79:0x0192] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r8v6 int) = (r8v5 int), (r8v7 int) binds: [B:69:0x0180, B:79:0x0192] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:69:0x0180, B:79:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List zzf(com.google.android.gms.internal.ads.zzfc r77, com.google.android.gms.internal.ads.zzaej r78, long r79, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r81, boolean r82, boolean r83, com.google.android.gms.internal.ads.zzfve r84) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 3862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzf(com.google.android.gms.internal.ads.zzfc, com.google.android.gms.internal.ads.zzaej, long, com.google.android.gms.internal.ads.zzs, boolean, boolean, com.google.android.gms.internal.ads.zzfve):java.util.List");
    }

    public static void zzg(zzen zzenVar) {
        int iZzc = zzenVar.zzc();
        zzenVar.zzM(4);
        if (zzenVar.zzg() != 1751411826) {
            iZzc += 4;
        }
        zzenVar.zzL(iZzc);
    }

    private static int zzh(zzen zzenVar) {
        int iZzm = zzenVar.zzm();
        int i7 = iZzm & 127;
        while ((iZzm & 128) == 128) {
            iZzm = zzenVar.zzm();
            i7 = (i7 << 7) | (iZzm & 127);
        }
        return i7;
    }

    private static int zzi(zzen zzenVar) {
        zzenVar.zzL(16);
        return zzenVar.zzg();
    }

    @Nullable
    private static Pair zzj(zzen zzenVar, int i7, int i9) throws zzaz {
        Integer num;
        zzajq zzajqVar;
        Pair pairCreate;
        int i10;
        int i11;
        byte[] bArr;
        int iZzc = zzenVar.zzc();
        while (iZzc - i7 < i9) {
            zzenVar.zzL(iZzc);
            int iZzg = zzenVar.zzg();
            zzadz.zzc(iZzg > 0, "childAtomSize must be positive");
            if (zzenVar.zzg() == 1936289382) {
                int i12 = iZzc + 8;
                int i13 = 0;
                int i14 = -1;
                String strZzB = null;
                Integer numValueOf = null;
                while (i12 - iZzc < iZzg) {
                    zzenVar.zzL(i12);
                    int iZzg2 = zzenVar.zzg();
                    int iZzg3 = zzenVar.zzg();
                    if (iZzg3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzenVar.zzg());
                    } else if (iZzg3 == 1935894637) {
                        zzenVar.zzM(4);
                        strZzB = zzenVar.zzB(4, StandardCharsets.UTF_8);
                    } else if (iZzg3 == 1935894633) {
                        i14 = i12;
                        i13 = iZzg2;
                    }
                    i12 += iZzg2;
                }
                if (C.CENC_TYPE_cenc.equals(strZzB) || C.CENC_TYPE_cbc1.equals(strZzB) || C.CENC_TYPE_cens.equals(strZzB) || C.CENC_TYPE_cbcs.equals(strZzB)) {
                    zzadz.zzc(numValueOf != null, "frma atom is mandatory");
                    zzadz.zzc(i14 != -1, "schi atom is mandatory");
                    int i15 = i14 + 8;
                    while (true) {
                        if (i15 - i14 >= i13) {
                            num = numValueOf;
                            zzajqVar = null;
                            break;
                        }
                        zzenVar.zzL(i15);
                        int iZzg4 = zzenVar.zzg();
                        if (zzenVar.zzg() == 1952804451) {
                            int iZza = zza(zzenVar.zzg());
                            zzenVar.zzM(1);
                            if (iZza == 0) {
                                zzenVar.zzM(1);
                                i10 = 0;
                                i11 = 0;
                            } else {
                                int iZzm = zzenVar.zzm();
                                int i16 = (iZzm & 240) >> 4;
                                i10 = iZzm & 15;
                                i11 = i16;
                            }
                            boolean z3 = zzenVar.zzm() == 1;
                            int iZzm2 = zzenVar.zzm();
                            byte[] bArr2 = new byte[16];
                            zzenVar.zzH(bArr2, 0, 16);
                            if (z3 && iZzm2 == 0) {
                                int iZzm3 = zzenVar.zzm();
                                byte[] bArr3 = new byte[iZzm3];
                                zzenVar.zzH(bArr3, 0, iZzm3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            zzajqVar = new zzajq(z3, strZzB, iZzm2, bArr2, i11, i10, bArr);
                        } else {
                            i15 += iZzg4;
                        }
                    }
                    zzadz.zzc(zzajqVar != null, "tenc atom is mandatory");
                    String str = zzex.zza;
                    pairCreate = Pair.create(num, zzajqVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzc += iZzg;
        }
        return null;
    }

    private static zzk zzk(zzen zzenVar) {
        zzi zziVar = new zzi();
        byte[] bArrZzN = zzenVar.zzN();
        zzem zzemVar = new zzem(bArrZzN, bArrZzN.length);
        zzemVar.zzl(zzenVar.zzc() * 8);
        zzemVar.zzo(1);
        int iZzd = zzemVar.zzd(8);
        for (int i7 = 0; i7 < iZzd; i7++) {
            zzemVar.zzo(1);
            int iZzd2 = zzemVar.zzd(8);
            for (int i9 = 0; i9 < iZzd2; i9++) {
                zzemVar.zzn(6);
                boolean zZzp = zzemVar.zzp();
                zzemVar.zzm();
                zzemVar.zzo(11);
                zzemVar.zzn(4);
                int iZzd3 = zzemVar.zzd(4) + 8;
                zziVar.zzf(iZzd3);
                zziVar.zza(iZzd3);
                zzemVar.zzo(1);
                if (zZzp) {
                    int iZzd4 = zzemVar.zzd(8);
                    int iZzd5 = zzemVar.zzd(8);
                    zzemVar.zzo(1);
                    boolean zZzp2 = zzemVar.zzp();
                    zziVar.zzc(zzk.zza(iZzd4));
                    zziVar.zzb(true != zZzp2 ? 2 : 1);
                    zziVar.zzd(zzk.zzb(iZzd5));
                }
            }
        }
        return zziVar.zzg();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzk zzl(com.google.android.gms.internal.ads.zzen r15) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzl(com.google.android.gms.internal.ads.zzen):com.google.android.gms.internal.ads.zzk");
    }

    @Nullable
    private static zzav zzm(zzen zzenVar) {
        short sZzE = zzenVar.zzE();
        zzenVar.zzM(2);
        String strZzB = zzenVar.zzB(sZzE, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzB.lastIndexOf(43), strZzB.lastIndexOf(45));
        try {
            return new zzav(-9223372036854775807L, new zzfg(Float.parseFloat(strZzB.substring(0, iMax)), Float.parseFloat(strZzB.substring(iMax, strZzB.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzail zzn(zzen zzenVar, int i7) {
        zzenVar.zzL(i7 + 8);
        zzenVar.zzM(4);
        return new zzail(zzenVar.zzu(), zzenVar.zzu());
    }

    private static zzain zzo(zzen zzenVar, int i7) {
        zzenVar.zzL(i7 + 12);
        zzenVar.zzM(1);
        zzh(zzenVar);
        zzenVar.zzM(2);
        int iZzm = zzenVar.zzm();
        if ((iZzm & 128) != 0) {
            zzenVar.zzM(2);
        }
        if ((iZzm & 64) != 0) {
            zzenVar.zzM(zzenVar.zzm());
        }
        if ((iZzm & 32) != 0) {
            zzenVar.zzM(2);
        }
        zzenVar.zzM(1);
        zzh(zzenVar);
        String strZzd = zzay.zzd(zzenVar.zzm());
        if (MimeTypes.AUDIO_MPEG.equals(strZzd) || MimeTypes.AUDIO_DTS.equals(strZzd) || MimeTypes.AUDIO_DTS_HD.equals(strZzd)) {
            return new zzain(strZzd, null, -1L, -1L);
        }
        zzenVar.zzM(4);
        long jZzu = zzenVar.zzu();
        long jZzu2 = zzenVar.zzu();
        zzenVar.zzM(1);
        int iZzh = zzh(zzenVar);
        byte[] bArr = new byte[iZzh];
        zzenVar.zzH(bArr, 0, iZzh);
        return new zzain(strZzd, bArr, jZzu2 <= 0 ? -1L : jZzu2, jZzu > 0 ? jZzu : -1L);
    }

    private static ByteBuffer zzp() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zzq(com.google.android.gms.internal.ads.zzen r28, int r29, int r30, int r31, int r32, @androidx.annotation.Nullable java.lang.String r33, boolean r34, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r35, com.google.android.gms.internal.ads.zzais r36, int r37) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 1463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaix.zzq(com.google.android.gms.internal.ads.zzen, int, int, int, int, java.lang.String, boolean, com.google.android.gms.internal.ads.zzs, com.google.android.gms.internal.ads.zzais, int):void");
    }
}
