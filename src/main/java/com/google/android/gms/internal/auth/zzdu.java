package com.google.android.gms.internal.auth;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzdu {
    public static int zza(byte[] bArr, int i7, zzdt zzdtVar) throws zzfb {
        int iZzh = zzh(bArr, i7, zzdtVar);
        int i9 = zzdtVar.zza;
        if (i9 < 0) {
            throw zzfb.zzc();
        }
        if (i9 > bArr.length - iZzh) {
            throw zzfb.zzf();
        }
        if (i9 == 0) {
            zzdtVar.zzc = zzef.zzb;
            return iZzh;
        }
        zzdtVar.zzc = zzef.zzk(bArr, iZzh, i9);
        return iZzh + i9;
    }

    public static int zzb(byte[] bArr, int i7) {
        int i9 = bArr[i7] & 255;
        int i10 = bArr[i7 + 1] & 255;
        int i11 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    public static int zzc(zzgi zzgiVar, byte[] bArr, int i7, int i9, int i10, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzl = zzl(objZzd, zzgiVar, bArr, i7, i9, i10, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzl;
    }

    public static int zzd(zzgi zzgiVar, byte[] bArr, int i7, int i9, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzm = zzm(objZzd, zzgiVar, bArr, i7, i9, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzm;
    }

    public static int zze(zzgi zzgiVar, int i7, byte[] bArr, int i9, int i10, zzez zzezVar, zzdt zzdtVar) throws IOException {
        int iZzd = zzd(zzgiVar, bArr, i9, i10, zzdtVar);
        zzezVar.add(zzdtVar.zzc);
        while (iZzd < i10) {
            int iZzh = zzh(bArr, iZzd, zzdtVar);
            if (i7 != zzdtVar.zza) {
                break;
            }
            iZzd = zzd(zzgiVar, bArr, iZzh, i10, zzdtVar);
            zzezVar.add(zzdtVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i7, zzez zzezVar, zzdt zzdtVar) throws IOException {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i7, zzdtVar);
        int i9 = zzdtVar.zza + iZzh;
        while (iZzh < i9) {
            iZzh = zzh(bArr, iZzh, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        if (iZzh == i9) {
            return iZzh;
        }
        throw zzfb.zzf();
    }

    public static int zzg(int i7, byte[] bArr, int i9, int i10, zzha zzhaVar, zzdt zzdtVar) throws zzfb {
        if ((i7 >>> 3) == 0) {
            throw zzfb.zza();
        }
        int i11 = i7 & 7;
        if (i11 == 0) {
            int iZzk = zzk(bArr, i9, zzdtVar);
            zzhaVar.zzh(i7, Long.valueOf(zzdtVar.zzb));
            return iZzk;
        }
        if (i11 == 1) {
            zzhaVar.zzh(i7, Long.valueOf(zzn(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iZzh = zzh(bArr, i9, zzdtVar);
            int i12 = zzdtVar.zza;
            if (i12 < 0) {
                throw zzfb.zzc();
            }
            if (i12 > bArr.length - iZzh) {
                throw zzfb.zzf();
            }
            if (i12 == 0) {
                zzhaVar.zzh(i7, zzef.zzb);
            } else {
                zzhaVar.zzh(i7, zzef.zzk(bArr, iZzh, i12));
            }
            return iZzh + i12;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw zzfb.zza();
            }
            zzhaVar.zzh(i7, Integer.valueOf(zzb(bArr, i9)));
            return i9 + 4;
        }
        int i13 = (i7 & (-8)) | 4;
        zzha zzhaVarZzd = zzha.zzd();
        int i14 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iZzh2 = zzh(bArr, i9, zzdtVar);
            int i15 = zzdtVar.zza;
            i14 = i15;
            if (i15 == i13) {
                i9 = iZzh2;
                break;
            }
            int iZzg = zzg(i14, bArr, iZzh2, i10, zzhaVarZzd, zzdtVar);
            i14 = i15;
            i9 = iZzg;
        }
        if (i9 > i10 || i14 != i13) {
            throw zzfb.zzd();
        }
        zzhaVar.zzh(i7, zzhaVarZzd);
        return i9;
    }

    public static int zzh(byte[] bArr, int i7, zzdt zzdtVar) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        if (b8 < 0) {
            return zzi(b8, bArr, i9, zzdtVar);
        }
        zzdtVar.zza = b8;
        return i9;
    }

    public static int zzi(int i7, byte[] bArr, int i9, zzdt zzdtVar) {
        byte b8 = bArr[i9];
        int i10 = i9 + 1;
        int i11 = i7 & 127;
        if (b8 >= 0) {
            zzdtVar.zza = i11 | (b8 << 7);
            return i10;
        }
        int i12 = i11 | ((b8 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            zzdtVar.zza = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzdtVar.zza = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzdtVar.zza = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                zzdtVar.zza = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    public static int zzj(int i7, byte[] bArr, int i9, int i10, zzez zzezVar, zzdt zzdtVar) {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i9, zzdtVar);
        zzewVar.zze(zzdtVar.zza);
        while (iZzh < i10) {
            int iZzh2 = zzh(bArr, iZzh, zzdtVar);
            if (i7 != zzdtVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i7, zzdt zzdtVar) {
        long j = bArr[i7];
        int i9 = i7 + 1;
        if (j >= 0) {
            zzdtVar.zzb = j;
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
        zzdtVar.zzb = j9;
        return i10;
    }

    public static int zzl(Object obj, zzgi zzgiVar, byte[] bArr, int i7, int i9, int i10, zzdt zzdtVar) throws IOException {
        int iZzb = ((zzga) zzgiVar).zzb(obj, bArr, i7, i9, i10, zzdtVar);
        zzdtVar.zzc = obj;
        return iZzb;
    }

    public static int zzm(Object obj, zzgi zzgiVar, byte[] bArr, int i7, int i9, zzdt zzdtVar) throws IOException {
        int iZzi = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            iZzi = zzi(i10, bArr, iZzi, zzdtVar);
            i10 = zzdtVar.zza;
        }
        int i11 = iZzi;
        if (i10 < 0 || i10 > i9 - i11) {
            throw zzfb.zzf();
        }
        int i12 = i10 + i11;
        zzgiVar.zzg(obj, bArr, i11, i12, zzdtVar);
        zzdtVar.zzc = obj;
        return i12;
    }

    public static long zzn(byte[] bArr, int i7) {
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48) | ((((long) bArr[i7 + 7]) & 255) << 56);
    }
}
