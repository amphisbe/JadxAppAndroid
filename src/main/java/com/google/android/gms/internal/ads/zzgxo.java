package com.google.android.gms.internal.ads;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxo {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i7, zzgxn zzgxnVar) throws zzgzw {
        int iZzh = zzh(bArr, i7, zzgxnVar);
        int i9 = zzgxnVar.zza;
        if (i9 < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i9 > bArr.length - iZzh) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i9 == 0) {
            zzgxnVar.zzc = zzgxz.zzb;
            return iZzh;
        }
        zzgxnVar.zzc = zzgxz.zzv(bArr, iZzh, i9);
        return iZzh + i9;
    }

    public static int zzb(byte[] bArr, int i7) {
        int i9 = bArr[i7] & 255;
        int i10 = bArr[i7 + 1] & 255;
        int i11 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    public static int zzc(zzhbl zzhblVar, byte[] bArr, int i7, int i9, int i10, zzgxn zzgxnVar) throws IOException {
        Object objZze = zzhblVar.zze();
        int iZzl = zzl(objZze, zzhblVar, bArr, i7, i9, i10, zzgxnVar);
        zzhblVar.zzf(objZze);
        zzgxnVar.zzc = objZze;
        return iZzl;
    }

    public static int zzd(zzhbl zzhblVar, byte[] bArr, int i7, int i9, zzgxn zzgxnVar) throws IOException {
        Object objZze = zzhblVar.zze();
        int iZzm = zzm(objZze, zzhblVar, bArr, i7, i9, zzgxnVar);
        zzhblVar.zzf(objZze);
        zzgxnVar.zzc = objZze;
        return iZzm;
    }

    public static int zze(zzhbl zzhblVar, int i7, byte[] bArr, int i9, int i10, zzgzt zzgztVar, zzgxn zzgxnVar) throws IOException {
        int iZzd = zzd(zzhblVar, bArr, i9, i10, zzgxnVar);
        zzgztVar.add(zzgxnVar.zzc);
        while (iZzd < i10) {
            int iZzh = zzh(bArr, iZzd, zzgxnVar);
            if (i7 != zzgxnVar.zza) {
                break;
            }
            iZzd = zzd(zzhblVar, bArr, iZzh, i10, zzgxnVar);
            zzgztVar.add(zzgxnVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i7, zzgzt zzgztVar, zzgxn zzgxnVar) throws IOException {
        zzgzi zzgziVar = (zzgzi) zzgztVar;
        int iZzh = zzh(bArr, i7, zzgxnVar);
        int i9 = zzgxnVar.zza + iZzh;
        while (iZzh < i9) {
            iZzh = zzh(bArr, iZzh, zzgxnVar);
            zzgziVar.zzi(zzgxnVar.zza);
        }
        if (iZzh == i9) {
            return iZzh;
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(int i7, byte[] bArr, int i9, int i10, zzhby zzhbyVar, zzgxn zzgxnVar) throws zzgzw {
        if ((i7 >>> 3) == 0) {
            throw new zzgzw("Protocol message contained an invalid tag (zero).");
        }
        int i11 = i7 & 7;
        if (i11 == 0) {
            int iZzk = zzk(bArr, i9, zzgxnVar);
            zzhbyVar.zzj(i7, Long.valueOf(zzgxnVar.zzb));
            return iZzk;
        }
        if (i11 == 1) {
            zzhbyVar.zzj(i7, Long.valueOf(zzn(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iZzh = zzh(bArr, i9, zzgxnVar);
            int i12 = zzgxnVar.zza;
            if (i12 < 0) {
                throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i12 > bArr.length - iZzh) {
                throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i12 == 0) {
                zzhbyVar.zzj(i7, zzgxz.zzb);
            } else {
                zzhbyVar.zzj(i7, zzgxz.zzv(bArr, iZzh, i12));
            }
            return iZzh + i12;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw new zzgzw("Protocol message contained an invalid tag (zero).");
            }
            zzhbyVar.zzj(i7, Integer.valueOf(zzb(bArr, i9)));
            return i9 + 4;
        }
        int i13 = (i7 & (-8)) | 4;
        zzhby zzhbyVarZzf = zzhby.zzf();
        int i14 = zzgxnVar.zze + 1;
        zzgxnVar.zze = i14;
        zzo(i14);
        int i15 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iZzh2 = zzh(bArr, i9, zzgxnVar);
            i15 = zzgxnVar.zza;
            if (i15 == i13) {
                i9 = iZzh2;
                break;
            }
            i9 = zzg(i15, bArr, iZzh2, i10, zzhbyVarZzf, zzgxnVar);
        }
        zzgxnVar.zze--;
        if (i9 > i10 || i15 != i13) {
            throw new zzgzw("Failed to parse the message.");
        }
        zzhbyVar.zzj(i7, zzhbyVarZzf);
        return i9;
    }

    public static int zzh(byte[] bArr, int i7, zzgxn zzgxnVar) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        if (b8 < 0) {
            return zzi(b8, bArr, i9, zzgxnVar);
        }
        zzgxnVar.zza = b8;
        return i9;
    }

    public static int zzi(int i7, byte[] bArr, int i9, zzgxn zzgxnVar) {
        byte b8 = bArr[i9];
        int i10 = i9 + 1;
        int i11 = i7 & 127;
        if (b8 >= 0) {
            zzgxnVar.zza = i11 | (b8 << 7);
            return i10;
        }
        int i12 = i11 | ((b8 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            zzgxnVar.zza = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzgxnVar.zza = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzgxnVar.zza = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                zzgxnVar.zza = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    public static int zzj(int i7, byte[] bArr, int i9, int i10, zzgzt zzgztVar, zzgxn zzgxnVar) {
        zzgzi zzgziVar = (zzgzi) zzgztVar;
        int iZzh = zzh(bArr, i9, zzgxnVar);
        zzgziVar.zzi(zzgxnVar.zza);
        while (iZzh < i10) {
            int iZzh2 = zzh(bArr, iZzh, zzgxnVar);
            if (i7 != zzgxnVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzgxnVar);
            zzgziVar.zzi(zzgxnVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i7, zzgxn zzgxnVar) {
        long j = bArr[i7];
        int i9 = i7 + 1;
        if (j >= 0) {
            zzgxnVar.zzb = j;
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
        zzgxnVar.zzb = j9;
        return i10;
    }

    public static int zzl(Object obj, zzhbl zzhblVar, byte[] bArr, int i7, int i9, int i10, zzgxn zzgxnVar) throws IOException {
        zzhav zzhavVar = (zzhav) zzhblVar;
        int i11 = zzgxnVar.zze + 1;
        zzgxnVar.zze = i11;
        zzo(i11);
        int iZzc = zzhavVar.zzc(obj, bArr, i7, i9, i10, zzgxnVar);
        zzgxnVar.zze--;
        zzgxnVar.zzc = obj;
        return iZzc;
    }

    public static int zzm(Object obj, zzhbl zzhblVar, byte[] bArr, int i7, int i9, zzgxn zzgxnVar) throws IOException {
        int iZzi = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            iZzi = zzi(i10, bArr, iZzi, zzgxnVar);
            i10 = zzgxnVar.zza;
        }
        int i11 = iZzi;
        if (i10 < 0 || i10 > i9 - i11) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = zzgxnVar.zze + 1;
        zzgxnVar.zze = i12;
        zzo(i12);
        int i13 = i10 + i11;
        zzhblVar.zzi(obj, bArr, i11, i13, zzgxnVar);
        zzgxnVar.zze--;
        zzgxnVar.zzc = obj;
        return i13;
    }

    public static long zzn(byte[] bArr, int i7) {
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48) | ((((long) bArr[i7 + 7]) & 255) << 56);
    }

    private static void zzo(int i7) throws zzgzw {
        if (i7 >= zzb) {
            throw new zzgzw("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
