package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzga {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i7, zzfz zzfzVar) throws zzhr {
        int iZzh = zzh(bArr, i7, zzfzVar);
        int i9 = zzfzVar.zza;
        if (i9 < 0) {
            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i9 > bArr.length - iZzh) {
            throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i9 == 0) {
            zzfzVar.zzc = zzgk.zzb;
            return iZzh;
        }
        zzfzVar.zzc = zzgk.zzj(bArr, iZzh, i9);
        return iZzh + i9;
    }

    public static int zzb(byte[] bArr, int i7) {
        int i9 = bArr[i7] & 255;
        int i10 = bArr[i7 + 1] & 255;
        int i11 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    public static int zzc(zzix zzixVar, byte[] bArr, int i7, int i9, int i10, zzfz zzfzVar) throws IOException {
        Object objZze = zzixVar.zze();
        int iZzl = zzl(objZze, zzixVar, bArr, i7, i9, i10, zzfzVar);
        zzixVar.zzf(objZze);
        zzfzVar.zzc = objZze;
        return iZzl;
    }

    public static int zzd(zzix zzixVar, byte[] bArr, int i7, int i9, zzfz zzfzVar) throws IOException {
        Object objZze = zzixVar.zze();
        int iZzm = zzm(objZze, zzixVar, bArr, i7, i9, zzfzVar);
        zzixVar.zzf(objZze);
        zzfzVar.zzc = objZze;
        return iZzm;
    }

    public static int zze(zzix zzixVar, int i7, byte[] bArr, int i9, int i10, zzho zzhoVar, zzfz zzfzVar) throws IOException {
        int iZzd = zzd(zzixVar, bArr, i9, i10, zzfzVar);
        zzhoVar.add(zzfzVar.zzc);
        while (iZzd < i10) {
            int iZzh = zzh(bArr, iZzd, zzfzVar);
            if (i7 != zzfzVar.zza) {
                break;
            }
            iZzd = zzd(zzixVar, bArr, iZzh, i10, zzfzVar);
            zzhoVar.add(zzfzVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i7, zzho zzhoVar, zzfz zzfzVar) throws IOException {
        zzhl zzhlVar = (zzhl) zzhoVar;
        int iZzh = zzh(bArr, i7, zzfzVar);
        int i9 = zzfzVar.zza + iZzh;
        while (iZzh < i9) {
            iZzh = zzh(bArr, iZzh, zzfzVar);
            zzhlVar.zzg(zzfzVar.zza);
        }
        if (iZzh == i9) {
            return iZzh;
        }
        throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(int i7, byte[] bArr, int i9, int i10, zzjk zzjkVar, zzfz zzfzVar) throws zzhr {
        if ((i7 >>> 3) == 0) {
            throw new zzhr("Protocol message contained an invalid tag (zero).");
        }
        int i11 = i7 & 7;
        if (i11 == 0) {
            int iZzk = zzk(bArr, i9, zzfzVar);
            zzjkVar.zzj(i7, Long.valueOf(zzfzVar.zzb));
            return iZzk;
        }
        if (i11 == 1) {
            zzjkVar.zzj(i7, Long.valueOf(zzn(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iZzh = zzh(bArr, i9, zzfzVar);
            int i12 = zzfzVar.zza;
            if (i12 < 0) {
                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i12 > bArr.length - iZzh) {
                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i12 == 0) {
                zzjkVar.zzj(i7, zzgk.zzb);
            } else {
                zzjkVar.zzj(i7, zzgk.zzj(bArr, iZzh, i12));
            }
            return iZzh + i12;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw new zzhr("Protocol message contained an invalid tag (zero).");
            }
            zzjkVar.zzj(i7, Integer.valueOf(zzb(bArr, i9)));
            return i9 + 4;
        }
        int i13 = (i7 & (-8)) | 4;
        zzjk zzjkVarZzf = zzjk.zzf();
        int i14 = zzfzVar.zze + 1;
        zzfzVar.zze = i14;
        zzo(i14);
        int i15 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iZzh2 = zzh(bArr, i9, zzfzVar);
            i15 = zzfzVar.zza;
            if (i15 == i13) {
                i9 = iZzh2;
                break;
            }
            i9 = zzg(i15, bArr, iZzh2, i10, zzjkVarZzf, zzfzVar);
        }
        zzfzVar.zze--;
        if (i9 > i10 || i15 != i13) {
            throw new zzhr("Failed to parse the message.");
        }
        zzjkVar.zzj(i7, zzjkVarZzf);
        return i9;
    }

    public static int zzh(byte[] bArr, int i7, zzfz zzfzVar) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        if (b8 < 0) {
            return zzi(b8, bArr, i9, zzfzVar);
        }
        zzfzVar.zza = b8;
        return i9;
    }

    public static int zzi(int i7, byte[] bArr, int i9, zzfz zzfzVar) {
        byte b8 = bArr[i9];
        int i10 = i9 + 1;
        int i11 = i7 & 127;
        if (b8 >= 0) {
            zzfzVar.zza = i11 | (b8 << 7);
            return i10;
        }
        int i12 = i11 | ((b8 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            zzfzVar.zza = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzfzVar.zza = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzfzVar.zza = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                zzfzVar.zza = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    public static int zzj(int i7, byte[] bArr, int i9, int i10, zzho zzhoVar, zzfz zzfzVar) {
        zzhl zzhlVar = (zzhl) zzhoVar;
        int iZzh = zzh(bArr, i9, zzfzVar);
        zzhlVar.zzg(zzfzVar.zza);
        while (iZzh < i10) {
            int iZzh2 = zzh(bArr, iZzh, zzfzVar);
            if (i7 != zzfzVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzfzVar);
            zzhlVar.zzg(zzfzVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i7, zzfz zzfzVar) {
        long j = bArr[i7];
        int i9 = i7 + 1;
        if (j >= 0) {
            zzfzVar.zzb = j;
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
        zzfzVar.zzb = j9;
        return i10;
    }

    public static int zzl(Object obj, zzix zzixVar, byte[] bArr, int i7, int i9, int i10, zzfz zzfzVar) throws IOException {
        zzip zzipVar = (zzip) zzixVar;
        int i11 = zzfzVar.zze + 1;
        zzfzVar.zze = i11;
        zzo(i11);
        int iZzc = zzipVar.zzc(obj, bArr, i7, i9, i10, zzfzVar);
        zzfzVar.zze--;
        zzfzVar.zzc = obj;
        return iZzc;
    }

    public static int zzm(Object obj, zzix zzixVar, byte[] bArr, int i7, int i9, zzfz zzfzVar) throws IOException {
        int iZzi = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            iZzi = zzi(i10, bArr, iZzi, zzfzVar);
            i10 = zzfzVar.zza;
        }
        int i11 = iZzi;
        if (i10 < 0 || i10 > i9 - i11) {
            throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = zzfzVar.zze + 1;
        zzfzVar.zze = i12;
        zzo(i12);
        int i13 = i10 + i11;
        zzixVar.zzh(obj, bArr, i11, i13, zzfzVar);
        zzfzVar.zze--;
        zzfzVar.zzc = obj;
        return i13;
    }

    public static long zzn(byte[] bArr, int i7) {
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48) | ((((long) bArr[i7 + 7]) & 255) << 56);
    }

    private static void zzo(int i7) throws zzhr {
        if (i7 >= zzb) {
            throw new zzhr("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
