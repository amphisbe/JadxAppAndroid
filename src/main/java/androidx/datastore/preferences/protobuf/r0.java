package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends P {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9855c;

    public /* synthetic */ r0(int i7) {
        this.f9855c = i7;
    }

    public static int n(byte[] bArr, int i7, long j, int i9) {
        if (i9 == 0) {
            P p7 = t0.f9859a;
            if (i7 > -12) {
                return -1;
            }
            return i7;
        }
        if (i9 == 1) {
            return t0.c(i7, q0.f(bArr, j));
        }
        if (i9 == 2) {
            return t0.d(i7, q0.f(bArr, j), q0.f(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
    @Override // androidx.datastore.preferences.protobuf.P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f(byte[] r10, int r11, int r12) throws androidx.datastore.preferences.protobuf.C0748z {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.r0.f(byte[], int, int):java.lang.String");
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final int g(String str, byte[] bArr, int i7, int i9) {
        int i10;
        int i11;
        char cCharAt;
        long j;
        String str2;
        String str3;
        int i12;
        char cCharAt2;
        switch (this.f9855c) {
            case 0:
                int length = str.length();
                int i13 = i9 + i7;
                int i14 = 0;
                while (i14 < length && (i11 = i14 + i7) < i13 && (cCharAt = str.charAt(i14)) < 128) {
                    bArr[i11] = (byte) cCharAt;
                    i14++;
                }
                if (i14 == length) {
                    return i7 + length;
                }
                int i15 = i7 + i14;
                while (i14 < length) {
                    char cCharAt3 = str.charAt(i14);
                    if (cCharAt3 < 128 && i15 < i13) {
                        bArr[i15] = (byte) cCharAt3;
                        i15++;
                    } else if (cCharAt3 < 2048 && i15 <= i13 - 2) {
                        int i16 = i15 + 1;
                        bArr[i15] = (byte) ((cCharAt3 >>> 6) | 960);
                        i15 += 2;
                        bArr[i16] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i15 > i13 - 3) {
                            if (i15 > i13 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i10 = i14 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i10)))) {
                                    throw new s0(i14, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i15);
                            }
                            int i17 = i14 + 1;
                            if (i17 != str.length()) {
                                char cCharAt4 = str.charAt(i17);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i18 = i15 + 3;
                                    bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i15 += 4;
                                    bArr[i18] = (byte) ((codePoint & 63) | 128);
                                    i14 = i17;
                                } else {
                                    i14 = i17;
                                }
                            }
                            throw new s0(i14 - 1, length);
                        }
                        bArr[i15] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i19 = i15 + 2;
                        bArr[i15 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i15 += 3;
                        bArr[i19] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i14++;
                }
                return i15;
            default:
                long j9 = i7;
                long j10 = ((long) i9) + j9;
                int length2 = str.length();
                String str4 = " at index ";
                String str5 = "Failed writing ";
                if (length2 > i9 || bArr.length - i9 < i7) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i7 + i9));
                }
                int i20 = 0;
                while (true) {
                    j = 1;
                    if (i20 < length2 && (cCharAt2 = str.charAt(i20)) < 128) {
                        q0.m(bArr, j9, (byte) cCharAt2);
                        i20++;
                        j9 = 1 + j9;
                    }
                }
                if (i20 != length2) {
                    while (i20 < length2) {
                        char cCharAt5 = str.charAt(i20);
                        if (cCharAt5 < 128 && j9 < j10) {
                            q0.m(bArr, j9, (byte) cCharAt5);
                            str3 = str5;
                            j9 += j;
                            str2 = str4;
                        } else if (cCharAt5 >= 2048 || j9 > j10 - 2) {
                            str2 = str4;
                            str3 = str5;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j9 > j10 - 3) {
                                if (j9 > j10 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i12 = i20 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i12)))) {
                                        throw new s0(i20, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str3 + cCharAt5 + str2 + j9);
                                }
                                int i21 = i20 + 1;
                                if (i21 != length2) {
                                    char cCharAt6 = str.charAt(i21);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        q0.m(bArr, j9, (byte) ((codePoint2 >>> 18) | 240));
                                        q0.m(bArr, j9 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j11 = 3 + j9;
                                        q0.m(bArr, j9 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j9 += 4;
                                        q0.m(bArr, j11, (byte) ((codePoint2 & 63) | 128));
                                        i20 = i21;
                                    } else {
                                        i20 = i21;
                                    }
                                }
                                throw new s0(i20 - 1, length2);
                            }
                            q0.m(bArr, j9, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j12 = j9 + 2;
                            q0.m(bArr, j9 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j9 += 3;
                            q0.m(bArr, j12, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str2 = str4;
                            str3 = str5;
                            long j13 = j9 + j;
                            q0.m(bArr, j9, (byte) ((cCharAt5 >>> 6) | 960));
                            j9 += 2;
                            q0.m(bArr, j13, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i20++;
                        str4 = str2;
                        str5 = str3;
                        j = 1;
                    }
                }
                return (int) j9;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final int j(byte[] bArr, int i7, int i9) {
        int i10;
        int i11 = i7;
        switch (this.f9855c) {
            case 0:
                break;
            default:
                if ((i11 | i9 | (bArr.length - i9)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i9)));
                }
                long j = i11;
                int i12 = (int) (((long) i9) - j);
                long j9 = 1;
                if (i12 < 16) {
                    i10 = 0;
                } else {
                    long j10 = j;
                    i10 = 0;
                    while (true) {
                        if (i10 < i12) {
                            long j11 = j10 + 1;
                            if (q0.f(bArr, j10) >= 0) {
                                i10++;
                                j10 = j11;
                            }
                        } else {
                            i10 = i12;
                        }
                    }
                }
                int i13 = i12 - i10;
                long j12 = j + ((long) i10);
                while (true) {
                    byte bF = 0;
                    while (true) {
                        if (i13 > 0) {
                            long j13 = j12 + j9;
                            bF = q0.f(bArr, j12);
                            if (bF >= 0) {
                                i13--;
                                j12 = j13;
                            } else {
                                j12 = j13;
                            }
                        }
                    }
                    if (i13 == 0) {
                        return 0;
                    }
                    int i14 = i13 - 1;
                    if (bF < -32) {
                        if (i14 == 0) {
                            return bF;
                        }
                        i13 -= 2;
                        if (bF >= -62) {
                            long j14 = j12 + j9;
                            if (q0.f(bArr, j12) <= -65) {
                                j12 = j14;
                                j9 = 1;
                            }
                        }
                    } else if (bF < -16) {
                        if (i14 < 2) {
                            return n(bArr, bF, j12, i14);
                        }
                        i13 -= 3;
                        long j15 = j12 + j9;
                        byte bF2 = q0.f(bArr, j12);
                        if (bF2 <= -65 && ((bF != -32 || bF2 >= -96) && (bF != -19 || bF2 < -96))) {
                            j12 += 2;
                            if (q0.f(bArr, j15) <= -65) {
                                j9 = 1;
                            }
                        }
                    } else {
                        if (i14 < 3) {
                            return n(bArr, bF, j12, i14);
                        }
                        i13 -= 4;
                        long j16 = j12 + j9;
                        byte bF3 = q0.f(bArr, j12);
                        if (bF3 <= -65) {
                            if ((((bF3 + 112) + (bF << 28)) >> 30) == 0) {
                                long j17 = j12 + 2;
                                if (q0.f(bArr, j16) <= -65) {
                                    j12 += 3;
                                    if (q0.f(bArr, j17) <= -65) {
                                        j9 = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
        }
        while (i11 < i9 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i9) {
            return 0;
        }
        while (i11 < i9) {
            int i15 = i11 + 1;
            byte b8 = bArr[i11];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i15 >= i9) {
                        return b8;
                    }
                    if (b8 >= -62) {
                        i11 += 2;
                        if (bArr[i15] > -65) {
                        }
                    }
                    return -1;
                }
                if (b8 < -16) {
                    if (i15 >= i9 - 1) {
                        return t0.a(bArr, i15, i9);
                    }
                    int i16 = i11 + 2;
                    byte b10 = bArr[i15];
                    if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                        i11 += 3;
                        if (bArr[i16] > -65) {
                        }
                    }
                    return -1;
                }
                if (i15 >= i9 - 2) {
                    return t0.a(bArr, i15, i9);
                }
                int i17 = i11 + 2;
                byte b11 = bArr[i15];
                if (b11 <= -65) {
                    if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                        int i18 = i11 + 3;
                        if (bArr[i17] <= -65) {
                            i11 += 4;
                            if (bArr[i18] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i11 = i15;
        }
        return 0;
    }
}
