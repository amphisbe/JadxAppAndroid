package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcj {
    private static final zzhcg zza;

    static {
        if (zzhce.zzA() && zzhce.zzB()) {
            int i7 = zzgxm.zza;
        }
        zza = new zzhch();
    }

    public static /* bridge */ /* synthetic */ int zzc(byte[] bArr, int i7, int i9) {
        int i10 = i9 - i7;
        byte b8 = bArr[i7 - 1];
        if (i10 == 0) {
            if (b8 > -12) {
                return -1;
            }
            return b8;
        }
        if (i10 == 1) {
            return zzj(b8, bArr[i7]);
        }
        if (i10 == 2) {
            return zzk(b8, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    public static int zzd(String str, byte[] bArr, int i7, int i9) {
        int i10;
        int i11;
        int i12;
        char cCharAt;
        int length = str.length();
        int i13 = 0;
        while (true) {
            i10 = i7 + i9;
            if (i13 >= length || (i12 = i13 + i7) >= i10 || (cCharAt = str.charAt(i13)) >= 128) {
                break;
            }
            bArr[i12] = (byte) cCharAt;
            i13++;
        }
        if (i13 == length) {
            return i7 + length;
        }
        int i14 = i7 + i13;
        while (i13 < length) {
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 128 && i14 < i10) {
                bArr[i14] = (byte) cCharAt2;
                i14++;
            } else if (cCharAt2 < 2048 && i14 <= i10 - 2) {
                bArr[i14] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i14 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i14 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i14 > i10 - 3) {
                    if (i14 > i10 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i11 = i13 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i11)))) {
                            throw new zzhci(i13, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i14);
                    }
                    int i15 = i13 + 1;
                    if (i15 != str.length()) {
                        char cCharAt3 = str.charAt(i15);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int i16 = i14 + 3;
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i14] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i14 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i14 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i14 += 4;
                            bArr[i16] = (byte) ((codePoint & 63) | 128);
                            i13 = i15;
                        } else {
                            i13 = i15;
                        }
                    }
                    throw new zzhci(i13 - 1, length);
                }
                bArr[i14] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i14 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i14 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i14 += 3;
            }
            i13++;
        }
        return i14;
    }

    public static int zze(String str) {
        int length = str.length();
        int i7 = 0;
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char cCharAt = str.charAt(i9);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
                i9++;
            } else {
                int length2 = str.length();
                while (i9 < length2) {
                    char cCharAt2 = str.charAt(i9);
                    if (cCharAt2 < 2048) {
                        i7 += (127 - cCharAt2) >>> 31;
                    } else {
                        i7 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) < 65536) {
                                throw new zzhci(i9, length2);
                            }
                            i9++;
                        }
                    }
                    i9++;
                }
                i10 += i7;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i10) + 4294967296L));
    }

    public static int zzf(int i7, byte[] bArr, int i9, int i10) {
        return zza.zza(i7, bArr, i9, i10);
    }

    public static String zzg(ByteBuffer byteBuffer, int i7, int i9) throws zzgzw {
        zzhcg zzhcgVar = zza;
        if (byteBuffer.hasArray()) {
            return zzhcgVar.zzb(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i9);
        }
        return byteBuffer.isDirect() ? zzhcg.zzc(byteBuffer, i7, i9) : zzhcg.zzc(byteBuffer, i7, i9);
    }

    public static String zzh(byte[] bArr, int i7, int i9) throws zzgzw {
        return zza.zzb(bArr, i7, i9);
    }

    public static boolean zzi(byte[] bArr, int i7, int i9) {
        return zza.zza(0, bArr, i7, i9) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzj(int i7, int i9) {
        if (i7 > -12 || i9 > -65) {
            return -1;
        }
        return i7 ^ (i9 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzk(int i7, int i9, int i10) {
        if (i7 > -12 || i9 > -65 || i10 > -65) {
            return -1;
        }
        return (i7 ^ (i9 << 8)) ^ (i10 << 16);
    }
}
