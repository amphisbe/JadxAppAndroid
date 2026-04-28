package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjt;
import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzig {
    private static volatile int zza = 100;

    public static double zza(byte[] bArr, int i7) {
        return Double.longBitsToDouble(zzd(bArr, i7));
    }

    public static float zzb(byte[] bArr, int i7) {
        return Float.intBitsToFloat(zzc(bArr, i7));
    }

    public static int zzc(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public static int zzd(byte[] bArr, int i7, zzij zzijVar) {
        int i9 = i7 + 1;
        long j = bArr[i7];
        if (j >= 0) {
            zzijVar.zzb = j;
            return i9;
        }
        int i10 = i7 + 2;
        byte b8 = bArr[i9];
        long j9 = (j & 127) | (((long) (b8 & ByteCompanionObject.MAX_VALUE)) << 7);
        int i11 = 7;
        while (b8 < 0) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            i11 += 7;
            j9 |= ((long) (b10 & ByteCompanionObject.MAX_VALUE)) << i11;
            b8 = b10;
            i10 = i12;
        }
        zzijVar.zzb = j9;
        return i10;
    }

    public static int zza(byte[] bArr, int i7, zzij zzijVar) throws zzkb {
        int iZzc = zzc(bArr, i7, zzijVar);
        int i9 = zzijVar.zza;
        if (i9 < 0) {
            throw zzkb.zzf();
        }
        if (i9 > bArr.length - iZzc) {
            throw zzkb.zzi();
        }
        if (i9 == 0) {
            zzijVar.zzc = zzik.zza;
            return iZzc;
        }
        zzijVar.zzc = zzik.zza(bArr, iZzc, i9);
        return iZzc + i9;
    }

    public static int zzb(zzlu<?> zzluVar, int i7, byte[] bArr, int i9, int i10, zzkc<?> zzkcVar, zzij zzijVar) throws IOException {
        int iZza = zza(zzluVar, bArr, i9, i10, zzijVar);
        zzkcVar.add(zzijVar.zzc);
        while (iZza < i10) {
            int iZzc = zzc(bArr, iZza, zzijVar);
            if (i7 != zzijVar.zza) {
                break;
            }
            iZza = zza(zzluVar, bArr, iZzc, i10, zzijVar);
            zzkcVar.add(zzijVar.zzc);
        }
        return iZza;
    }

    public static int zzc(byte[] bArr, int i7, zzij zzijVar) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        if (b8 < 0) {
            return zza(b8, bArr, i9, zzijVar);
        }
        zzijVar.zza = b8;
        return i9;
    }

    public static long zzd(byte[] bArr, int i7) {
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    public static int zzb(byte[] bArr, int i7, zzij zzijVar) throws zzkb {
        int iZzc = zzc(bArr, i7, zzijVar);
        int i9 = zzijVar.zza;
        if (i9 < 0) {
            throw zzkb.zzf();
        }
        if (i9 == 0) {
            zzijVar.zzc = "";
            return iZzc;
        }
        zzijVar.zzc = zzmp.zzb(bArr, iZzc, i9);
        return iZzc + i9;
    }

    public static int zza(int i7, byte[] bArr, int i9, int i10, Object obj, zzlc zzlcVar, zzmk<zzmj, zzmj> zzmkVar, zzij zzijVar) throws IOException {
        if (zzijVar.zzd.zza(zzlcVar, i7 >>> 3) == null) {
            return zza(i7, bArr, i9, i10, zzlg.zzc(obj), zzijVar);
        }
        zzjt.zzd zzdVar = (zzjt.zzd) obj;
        zzdVar.zza();
        zzjm<zzjt.zzc> zzjmVar = zzdVar.zzc;
        throw new NoSuchMethodError();
    }

    private static int zza(zzlu zzluVar, byte[] bArr, int i7, int i9, int i10, zzij zzijVar) throws IOException {
        Object objZza = zzluVar.zza();
        int iZza = zza(objZza, zzluVar, bArr, i7, i9, i10, zzijVar);
        zzluVar.zzd(objZza);
        zzijVar.zzc = objZza;
        return iZza;
    }

    public static int zza(zzlu zzluVar, int i7, byte[] bArr, int i9, int i10, zzkc<?> zzkcVar, zzij zzijVar) throws IOException {
        int i11 = (i7 & (-8)) | 4;
        int iZza = zza(zzluVar, bArr, i9, i10, i11, zzijVar);
        zzkcVar.add(zzijVar.zzc);
        while (iZza < i10) {
            int iZzc = zzc(bArr, iZza, zzijVar);
            if (i7 != zzijVar.zza) {
                break;
            }
            iZza = zza(zzluVar, bArr, iZzc, i10, i11, zzijVar);
            zzkcVar.add(zzijVar.zzc);
        }
        return iZza;
    }

    public static int zza(zzlu zzluVar, byte[] bArr, int i7, int i9, zzij zzijVar) throws IOException {
        Object objZza = zzluVar.zza();
        int iZza = zza(objZza, zzluVar, bArr, i7, i9, zzijVar);
        zzluVar.zzd(objZza);
        zzijVar.zzc = objZza;
        return iZza;
    }

    public static int zza(byte[] bArr, int i7, zzkc<?> zzkcVar, zzij zzijVar) throws IOException {
        zzjw zzjwVar = (zzjw) zzkcVar;
        int iZzc = zzc(bArr, i7, zzijVar);
        int i9 = zzijVar.zza + iZzc;
        while (iZzc < i9) {
            iZzc = zzc(bArr, iZzc, zzijVar);
            zzjwVar.zzd(zzijVar.zza);
        }
        if (iZzc == i9) {
            return iZzc;
        }
        throw zzkb.zzi();
    }

    public static int zza(int i7, byte[] bArr, int i9, int i10, zzmj zzmjVar, zzij zzijVar) throws zzkb {
        if ((i7 >>> 3) == 0) {
            throw zzkb.zzc();
        }
        int i11 = i7 & 7;
        if (i11 == 0) {
            int iZzd = zzd(bArr, i9, zzijVar);
            zzmjVar.zza(i7, Long.valueOf(zzijVar.zzb));
            return iZzd;
        }
        if (i11 == 1) {
            zzmjVar.zza(i7, Long.valueOf(zzd(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iZzc = zzc(bArr, i9, zzijVar);
            int i12 = zzijVar.zza;
            if (i12 >= 0) {
                if (i12 > bArr.length - iZzc) {
                    throw zzkb.zzi();
                }
                if (i12 == 0) {
                    zzmjVar.zza(i7, zzik.zza);
                } else {
                    zzmjVar.zza(i7, zzik.zza(bArr, iZzc, i12));
                }
                return iZzc + i12;
            }
            throw zzkb.zzf();
        }
        if (i11 != 3) {
            if (i11 == 5) {
                zzmjVar.zza(i7, Integer.valueOf(zzc(bArr, i9)));
                return i9 + 4;
            }
            throw zzkb.zzc();
        }
        zzmj zzmjVarZzd = zzmj.zzd();
        int i13 = (i7 & (-8)) | 4;
        int i14 = zzijVar.zze + 1;
        zzijVar.zze = i14;
        zza(i14);
        int i15 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iZzc2 = zzc(bArr, i9, zzijVar);
            int i16 = zzijVar.zza;
            i15 = i16;
            if (i16 == i13) {
                i9 = iZzc2;
                break;
            }
            int iZza = zza(i15, bArr, iZzc2, i10, zzmjVarZzd, zzijVar);
            i15 = i16;
            i9 = iZza;
        }
        zzijVar.zze--;
        if (i9 <= i10 && i15 == i13) {
            zzmjVar.zza(i7, zzmjVarZzd);
            return i9;
        }
        throw zzkb.zzg();
    }

    public static int zza(int i7, byte[] bArr, int i9, zzij zzijVar) {
        int i10 = i7 & 127;
        int i11 = i9 + 1;
        byte b8 = bArr[i9];
        if (b8 >= 0) {
            zzijVar.zza = i10 | (b8 << 7);
            return i11;
        }
        int i12 = i10 | ((b8 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            zzijVar.zza = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzijVar.zza = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzijVar.zza = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                zzijVar.zza = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    public static int zza(int i7, byte[] bArr, int i9, int i10, zzkc<?> zzkcVar, zzij zzijVar) {
        zzjw zzjwVar = (zzjw) zzkcVar;
        int iZzc = zzc(bArr, i9, zzijVar);
        zzjwVar.zzd(zzijVar.zza);
        while (iZzc < i10) {
            int iZzc2 = zzc(bArr, iZzc, zzijVar);
            if (i7 != zzijVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzijVar);
            zzjwVar.zzd(zzijVar.zza);
        }
        return iZzc;
    }

    public static int zza(Object obj, zzlu zzluVar, byte[] bArr, int i7, int i9, int i10, zzij zzijVar) throws IOException {
        zzlg zzlgVar = (zzlg) zzluVar;
        int i11 = zzijVar.zze + 1;
        zzijVar.zze = i11;
        zza(i11);
        int iZza = zzlgVar.zza(obj, bArr, i7, i9, i10, zzijVar);
        zzijVar.zze--;
        zzijVar.zzc = obj;
        return iZza;
    }

    public static int zza(Object obj, zzlu zzluVar, byte[] bArr, int i7, int i9, zzij zzijVar) throws IOException {
        int iZza = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            iZza = zza(i10, bArr, iZza, zzijVar);
            i10 = zzijVar.zza;
        }
        int i11 = iZza;
        if (i10 >= 0 && i10 <= i9 - i11) {
            int i12 = zzijVar.zze + 1;
            zzijVar.zze = i12;
            zza(i12);
            int i13 = i10 + i11;
            zzluVar.zza(obj, bArr, i11, i13, zzijVar);
            zzijVar.zze--;
            zzijVar.zzc = obj;
            return i13;
        }
        throw zzkb.zzi();
    }

    public static int zza(int i7, byte[] bArr, int i9, int i10, zzij zzijVar) throws zzkb {
        if ((i7 >>> 3) == 0) {
            throw zzkb.zzc();
        }
        int i11 = i7 & 7;
        if (i11 == 0) {
            return zzd(bArr, i9, zzijVar);
        }
        if (i11 == 1) {
            return i9 + 8;
        }
        if (i11 == 2) {
            return zzc(bArr, i9, zzijVar) + zzijVar.zza;
        }
        if (i11 != 3) {
            if (i11 == 5) {
                return i9 + 4;
            }
            throw zzkb.zzc();
        }
        int i12 = (i7 & (-8)) | 4;
        int i13 = 0;
        while (i9 < i10) {
            i9 = zzc(bArr, i9, zzijVar);
            i13 = zzijVar.zza;
            if (i13 == i12) {
                break;
            }
            i9 = zza(i13, bArr, i9, i10, zzijVar);
        }
        if (i9 > i10 || i13 != i12) {
            throw zzkb.zzg();
        }
        return i9;
    }

    private static void zza(int i7) throws zzkb {
        if (i7 >= zza) {
            throw zzkb.zzh();
        }
    }
}
