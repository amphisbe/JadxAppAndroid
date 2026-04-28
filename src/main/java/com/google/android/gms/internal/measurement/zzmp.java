package com.google.android.gms.internal.measurement;

import Z1.a;

/* JADX INFO: loaded from: classes3.dex */
final class zzmp {
    private static final zzmr zza;

    static {
        if (zzml.zzc()) {
            zzml.zzd();
        }
        zza = new zzmq();
    }

    public static /* synthetic */ int zza(byte[] bArr, int i7, int i9) {
        byte b8 = bArr[i7 - 1];
        int i10 = i9 - i7;
        if (i10 == 0) {
            if (b8 > -12) {
                return -1;
            }
            return b8;
        }
        if (i10 == 1) {
            byte b10 = bArr[i7];
            if (b8 > -12 || b10 > -65) {
                return -1;
            }
            return (b10 << 8) ^ b8;
        }
        if (i10 != 2) {
            throw new AssertionError();
        }
        byte b11 = bArr[i7];
        byte b12 = bArr[i7 + 1];
        if (b8 > -12 || b11 > -65 || b12 > -65) {
            return -1;
        }
        return (b12 << 16) ^ ((b11 << 8) ^ b8);
    }

    public static String zzb(byte[] bArr, int i7, int i9) throws zzkb {
        return zza.zza(bArr, i7, i9);
    }

    public static boolean zzc(byte[] bArr, int i7, int i9) {
        return zza.zza(0, bArr, i7, i9) == 0;
    }

    public static int zza(String str, byte[] bArr, int i7, int i9) {
        return zza.zza(str, bArr, i7, i9);
    }

    public static int zza(String str) {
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
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) < 65536) {
                                throw new zzmt(i9, length2);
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
        throw new IllegalArgumentException(a.f(((long) i10) + 4294967296L, "UTF-8 length does not fit in int: "));
    }
}
