package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 extends l2 {
    private static int partialIsValidUtf8NonAscii(byte[] bArr, int i7, int i9) {
        while (i7 < i9) {
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i10 >= i9) {
                        return b8;
                    }
                    if (b8 >= -62) {
                        i7 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b8 < -16) {
                    if (i10 >= i9 - 1) {
                        return p2.incompleteStateFor(bArr, i10, i9);
                    }
                    int i11 = i7 + 2;
                    byte b10 = bArr[i10];
                    if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                        i7 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i9 - 2) {
                    return p2.incompleteStateFor(bArr, i10, i9);
                }
                int i12 = i7 + 2;
                byte b11 = bArr[i10];
                if (b11 <= -65) {
                    if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                        int i13 = i7 + 3;
                        if (bArr[i12] <= -65) {
                            i7 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i7 = i10;
        }
        return 0;
    }

    @Override // com.google.protobuf.l2
    public String decodeUtf8(byte[] bArr, int i7, int i9) throws InvalidProtocolBufferException {
        if ((i7 | i9 | ((bArr.length - i7) - i9)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        int i10 = i7 + i9;
        char[] cArr = new char[i9];
        int i11 = 0;
        while (i7 < i10) {
            byte b8 = bArr[i7];
            if (!k2.isOneByte(b8)) {
                break;
            }
            i7++;
            k2.handleOneByte(b8, cArr, i11);
            i11++;
        }
        int i12 = i11;
        while (i7 < i10) {
            int i13 = i7 + 1;
            byte b10 = bArr[i7];
            if (k2.isOneByte(b10)) {
                int i14 = i12 + 1;
                k2.handleOneByte(b10, cArr, i12);
                while (i13 < i10) {
                    byte b11 = bArr[i13];
                    if (!k2.isOneByte(b11)) {
                        break;
                    }
                    i13++;
                    k2.handleOneByte(b11, cArr, i14);
                    i14++;
                }
                i12 = i14;
                i7 = i13;
            } else if (k2.isTwoBytes(b10)) {
                if (i13 >= i10) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                i7 += 2;
                k2.handleTwoBytes(b10, bArr[i13], cArr, i12);
                i12++;
            } else if (k2.isThreeBytes(b10)) {
                if (i13 >= i10 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i15 = i7 + 2;
                i7 += 3;
                k2.handleThreeBytes(b10, bArr[i13], bArr[i15], cArr, i12);
                i12++;
            } else {
                if (i13 >= i10 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b12 = bArr[i13];
                int i16 = i7 + 3;
                byte b13 = bArr[i7 + 2];
                i7 += 4;
                k2.handleFourBytes(b10, b12, b13, bArr[i16], cArr, i12);
                i12 += 2;
            }
        }
        return new String(cArr, 0, i12);
    }

    @Override // com.google.protobuf.l2
    public String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException {
        return decodeUtf8Default(byteBuffer, i7, i9);
    }

    @Override // com.google.protobuf.l2
    public int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i9) {
        int i10;
        int i11;
        char cCharAt;
        int length = charSequence.length();
        int i12 = i9 + i7;
        int i13 = 0;
        while (i13 < length && (i11 = i13 + i7) < i12 && (cCharAt = charSequence.charAt(i13)) < 128) {
            bArr[i11] = (byte) cCharAt;
            i13++;
        }
        if (i13 == length) {
            return i7 + length;
        }
        int i14 = i7 + i13;
        while (i13 < length) {
            char cCharAt2 = charSequence.charAt(i13);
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
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i13 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i10)))) {
                            throw new n2(i13, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i14);
                    }
                    int i16 = i13 + 1;
                    if (i16 != charSequence.length()) {
                        char cCharAt3 = charSequence.charAt(i16);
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
                    throw new n2(i13 - 1, length);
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

    @Override // com.google.protobuf.l2
    public void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
        encodeUtf8Default(charSequence, byteBuffer);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r8[r9] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r8[r9] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r8[r7] > (-65)) goto L53;
     */
    @Override // com.google.protobuf.l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
        /*
            r6 = this;
            if (r7 == 0) goto L86
            if (r9 < r10) goto L5
            return r7
        L5:
            byte r0 = (byte) r7
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L1c
            r7 = -62
            if (r0 < r7) goto L1b
            int r7 = r9 + 1
            r9 = r8[r9]
            if (r9 <= r3) goto L18
            goto L1b
        L18:
            r9 = r7
            goto L86
        L1b:
            return r2
        L1c:
            r4 = -16
            if (r0 >= r4) goto L49
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L34
            int r7 = r9 + 1
            r9 = r8[r9]
            if (r7 < r10) goto L31
            int r7 = com.google.protobuf.p2.access$000(r0, r9)
            return r7
        L31:
            r5 = r9
            r9 = r7
            r7 = r5
        L34:
            if (r7 > r3) goto L48
            r4 = -96
            if (r0 != r1) goto L3c
            if (r7 < r4) goto L48
        L3c:
            r1 = -19
            if (r0 != r1) goto L42
            if (r7 >= r4) goto L48
        L42:
            int r7 = r9 + 1
            r9 = r8[r9]
            if (r9 <= r3) goto L18
        L48:
            return r2
        L49:
            int r1 = r7 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L5c
            int r7 = r9 + 1
            r1 = r8[r9]
            if (r7 < r10) goto L5a
            int r7 = com.google.protobuf.p2.access$000(r0, r1)
            return r7
        L5a:
            r9 = 0
            goto L62
        L5c:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r9
            r9 = r7
            r7 = r5
        L62:
            if (r9 != 0) goto L72
            int r9 = r7 + 1
            r7 = r8[r7]
            if (r9 < r10) goto L6f
            int r7 = com.google.protobuf.p2.access$100(r0, r1, r7)
            return r7
        L6f:
            r5 = r9
            r9 = r7
            r7 = r5
        L72:
            if (r1 > r3) goto L85
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r1 = r1 + r0
            int r0 = r1 >> 30
            if (r0 != 0) goto L85
            if (r9 > r3) goto L85
            int r9 = r7 + 1
            r7 = r8[r7]
            if (r7 <= r3) goto L86
        L85:
            return r2
        L86:
            int r7 = partialIsValidUtf8(r8, r9, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m2.partialIsValidUtf8(int, byte[], int, int):int");
    }

    @Override // com.google.protobuf.l2
    public int partialIsValidUtf8Direct(int i7, ByteBuffer byteBuffer, int i9, int i10) {
        return partialIsValidUtf8Default(i7, byteBuffer, i9, i10);
    }

    private static int partialIsValidUtf8(byte[] bArr, int i7, int i9) {
        while (i7 < i9 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 >= i9) {
            return 0;
        }
        return partialIsValidUtf8NonAscii(bArr, i7, i9);
    }
}
