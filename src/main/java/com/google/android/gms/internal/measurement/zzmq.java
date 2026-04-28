package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzmq extends zzmr {
    @Override // com.google.android.gms.internal.measurement.zzmr
    public final int zza(String str, byte[] bArr, int i7, int i9) {
        int i10;
        int i11;
        char cCharAt;
        int length = str.length();
        int i12 = i9 + i7;
        int i13 = 0;
        while (i13 < length && (i11 = i13 + i7) < i12 && (cCharAt = str.charAt(i13)) < 128) {
            bArr[i11] = (byte) cCharAt;
            i13++;
        }
        if (i13 == length) {
            return i7 + length;
        }
        int i14 = i7 + i13;
        while (i13 < length) {
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 128 && i14 < i12) {
                bArr[i14] = (byte) cCharAt2;
                i14++;
            } else if (cCharAt2 < 2048 && i14 <= i12 - 2) {
                int i15 = i14 + 1;
                bArr[i14] = (byte) ((cCharAt2 >>> 6) | 960);
                i14 += 2;
                bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i14 > i12 - 3) {
                    if (i14 > i12 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i13 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i10)))) {
                            throw new zzmt(i13, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i14);
                    }
                    int i16 = i13 + 1;
                    if (i16 != str.length()) {
                        char cCharAt3 = str.charAt(i16);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i14] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i14 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i17 = i14 + 3;
                            bArr[i14 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i14 += 4;
                            bArr[i17] = (byte) ((codePoint & 63) | 128);
                            i13 = i16;
                        } else {
                            i13 = i16;
                        }
                    }
                    throw new zzmt(i13 - 1, length);
                }
                bArr[i14] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i18 = i14 + 2;
                bArr[i14 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i14 += 3;
                bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
            }
            i13++;
        }
        return i14;
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    public final int zza(int i7, byte[] bArr, int i9, int i10) {
        while (i9 < i10 && bArr[i9] >= 0) {
            i9++;
        }
        if (i9 >= i10) {
            return 0;
        }
        while (i9 < i10) {
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i11 >= i10) {
                        return b8;
                    }
                    if (b8 >= -62) {
                        i9 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (b8 < -16) {
                    if (i11 >= i10 - 1) {
                        return zzmp.zza(bArr, i11, i10);
                    }
                    int i12 = i9 + 2;
                    byte b10 = bArr[i11];
                    if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                        i9 += 3;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (i11 >= i10 - 2) {
                    return zzmp.zza(bArr, i11, i10);
                }
                int i13 = i9 + 2;
                byte b11 = bArr[i11];
                if (b11 <= -65) {
                    if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                        int i14 = i9 + 3;
                        if (bArr[i13] <= -65) {
                            i9 += 4;
                            if (bArr[i14] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i9 = i11;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    public final String zza(byte[] bArr, int i7, int i9) throws zzkb {
        if ((i7 | i9 | ((bArr.length - i7) - i9)) >= 0) {
            int i10 = i7 + i9;
            char[] cArr = new char[i9];
            int i11 = 0;
            while (i7 < i10) {
                byte b8 = bArr[i7];
                if (b8 < 0) {
                    break;
                }
                i7++;
                zzmo.zza(b8, cArr, i11);
                i11++;
            }
            int i12 = i11;
            while (i7 < i10) {
                int i13 = i7 + 1;
                byte b10 = bArr[i7];
                if (b10 >= 0) {
                    int i14 = i12 + 1;
                    zzmo.zza(b10, cArr, i12);
                    while (i13 < i10) {
                        byte b11 = bArr[i13];
                        if (b11 < 0) {
                            break;
                        }
                        i13++;
                        zzmo.zza(b11, cArr, i14);
                        i14++;
                    }
                    i12 = i14;
                    i7 = i13;
                } else if (b10 < -32) {
                    if (i13 < i10) {
                        i7 += 2;
                        zzmo.zza(b10, bArr[i13], cArr, i12);
                        i12++;
                    } else {
                        throw zzkb.zzd();
                    }
                } else if (b10 < -16) {
                    if (i13 < i10 - 1) {
                        int i15 = i7 + 2;
                        i7 += 3;
                        zzmo.zza(b10, bArr[i13], bArr[i15], cArr, i12);
                        i12++;
                    } else {
                        throw zzkb.zzd();
                    }
                } else if (i13 < i10 - 2) {
                    byte b12 = bArr[i13];
                    int i16 = i7 + 3;
                    byte b13 = bArr[i7 + 2];
                    i7 += 4;
                    zzmo.zza(b10, b12, b13, bArr[i16], cArr, i12);
                    i12 += 2;
                } else {
                    throw zzkb.zzd();
                }
            }
            return new String(cArr, 0, i12);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i9)));
    }
}
