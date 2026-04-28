package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l2 {
    public final String decodeUtf8(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException {
        if (byteBuffer.hasArray()) {
            return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i9);
        }
        return byteBuffer.isDirect() ? decodeUtf8Direct(byteBuffer, i7, i9) : decodeUtf8Default(byteBuffer, i7, i9);
    }

    public abstract String decodeUtf8(byte[] bArr, int i7, int i9) throws InvalidProtocolBufferException;

    public final String decodeUtf8Default(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException {
        if ((i7 | i9 | ((byteBuffer.limit() - i7) - i9)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        int i10 = i7 + i9;
        char[] cArr = new char[i9];
        int i11 = 0;
        while (i7 < i10) {
            byte b8 = byteBuffer.get(i7);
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
            byte b10 = byteBuffer.get(i7);
            if (k2.isOneByte(b10)) {
                int i14 = i12 + 1;
                k2.handleOneByte(b10, cArr, i12);
                while (i13 < i10) {
                    byte b11 = byteBuffer.get(i13);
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
                k2.handleTwoBytes(b10, byteBuffer.get(i13), cArr, i12);
                i12++;
            } else if (k2.isThreeBytes(b10)) {
                if (i13 >= i10 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i15 = i7 + 2;
                i7 += 3;
                k2.handleThreeBytes(b10, byteBuffer.get(i13), byteBuffer.get(i15), cArr, i12);
                i12++;
            } else {
                if (i13 >= i10 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b12 = byteBuffer.get(i13);
                int i16 = i7 + 3;
                byte b13 = byteBuffer.get(i7 + 2);
                i7 += 4;
                k2.handleFourBytes(b10, b12, b13, byteBuffer.get(i16), cArr, i12);
                i12 += 2;
            }
        }
        return new String(cArr, 0, i12);
    }

    public abstract String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException;

    public abstract int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i9);

    public final void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            C0.position(byteBuffer, p2.encode(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
        } else if (byteBuffer.isDirect()) {
            encodeUtf8Direct(charSequence, byteBuffer);
        } else {
            encodeUtf8Default(charSequence, byteBuffer);
        }
    }

    public final void encodeUtf8Default(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i7 = 0;
        while (i7 < length) {
            try {
                char cCharAt = charSequence.charAt(i7);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i7, (byte) cCharAt);
                i7++;
            } catch (IndexOutOfBoundsException unused) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (Math.max(i7, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
            }
        }
        if (i7 == length) {
            C0.position(byteBuffer, iPosition + i7);
            return;
        }
        iPosition += i7;
        while (i7 < length) {
            char cCharAt2 = charSequence.charAt(i7);
            if (cCharAt2 < 128) {
                byteBuffer.put(iPosition, (byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                int i9 = iPosition + 1;
                try {
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                    byteBuffer.put(i9, (byte) ((cCharAt2 & '?') | 128));
                    iPosition = i9;
                } catch (IndexOutOfBoundsException unused2) {
                    iPosition = i9;
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (Math.max(i7, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                }
            } else {
                if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                    int i10 = i7 + 1;
                    if (i10 != length) {
                        try {
                            char cCharAt3 = charSequence.charAt(i10);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                int i11 = iPosition + 1;
                                try {
                                    byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                    int i12 = iPosition + 2;
                                    try {
                                        byteBuffer.put(i11, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i12, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i7 = i10;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        i7 = i10;
                                        iPosition = i12;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (Math.max(i7, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                                    }
                                } catch (IndexOutOfBoundsException unused4) {
                                    iPosition = i11;
                                    i7 = i10;
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (Math.max(i7, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                                }
                            } else {
                                i7 = i10;
                            }
                        } catch (IndexOutOfBoundsException unused5) {
                        }
                    }
                    throw new n2(i7, length);
                }
                int i13 = iPosition + 1;
                byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                iPosition += 2;
                byteBuffer.put(i13, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
            }
            i7++;
            iPosition++;
        }
        C0.position(byteBuffer, iPosition);
    }

    public abstract void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer);

    public final boolean isValidUtf8(byte[] bArr, int i7, int i9) {
        return partialIsValidUtf8(0, bArr, i7, i9) == 0;
    }

    public final int partialIsValidUtf8(int i7, ByteBuffer byteBuffer, int i9, int i10) {
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? partialIsValidUtf8Direct(i7, byteBuffer, i9, i10) : partialIsValidUtf8Default(i7, byteBuffer, i9, i10);
        }
        int iArrayOffset = byteBuffer.arrayOffset();
        return partialIsValidUtf8(i7, byteBuffer.array(), i9 + iArrayOffset, iArrayOffset + i10);
    }

    public abstract int partialIsValidUtf8(int i7, byte[] bArr, int i9, int i10);

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r8.get(r9) > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        if (r8.get(r9) > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        if (r8.get(r7) > (-65)) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int partialIsValidUtf8Default(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
        /*
            r6 = this;
            if (r7 == 0) goto L92
            if (r9 < r10) goto L5
            return r7
        L5:
            byte r0 = (byte) r7
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L1e
            r7 = -62
            if (r0 < r7) goto L1d
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r9 <= r3) goto L1a
            goto L1d
        L1a:
            r9 = r7
            goto L92
        L1d:
            return r2
        L1e:
            r4 = -16
            if (r0 >= r4) goto L4f
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L38
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r7 < r10) goto L35
            int r7 = com.google.protobuf.p2.access$000(r0, r9)
            return r7
        L35:
            r5 = r9
            r9 = r7
            r7 = r5
        L38:
            if (r7 > r3) goto L4e
            r4 = -96
            if (r0 != r1) goto L40
            if (r7 < r4) goto L4e
        L40:
            r1 = -19
            if (r0 != r1) goto L46
            if (r7 >= r4) goto L4e
        L46:
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r9 <= r3) goto L1a
        L4e:
            return r2
        L4f:
            int r1 = r7 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L64
            int r7 = r9 + 1
            byte r1 = r8.get(r9)
            if (r7 < r10) goto L62
            int r7 = com.google.protobuf.p2.access$000(r0, r1)
            return r7
        L62:
            r9 = 0
            goto L6a
        L64:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r9
            r9 = r7
            r7 = r5
        L6a:
            if (r9 != 0) goto L7c
            int r9 = r7 + 1
            byte r7 = r8.get(r7)
            if (r9 < r10) goto L79
            int r7 = com.google.protobuf.p2.access$100(r0, r1, r7)
            return r7
        L79:
            r5 = r9
            r9 = r7
            r7 = r5
        L7c:
            if (r1 > r3) goto L91
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r1 = r1 + r0
            int r0 = r1 >> 30
            if (r0 != 0) goto L91
            if (r9 > r3) goto L91
            int r9 = r7 + 1
            byte r7 = r8.get(r7)
            if (r7 <= r3) goto L92
        L91:
            return r2
        L92:
            int r7 = partialIsValidUtf8(r8, r9, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.l2.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
    }

    public abstract int partialIsValidUtf8Direct(int i7, ByteBuffer byteBuffer, int i9, int i10);

    public final boolean isValidUtf8(ByteBuffer byteBuffer, int i7, int i9) {
        return partialIsValidUtf8(0, byteBuffer, i7, i9) == 0;
    }

    private static int partialIsValidUtf8(ByteBuffer byteBuffer, int i7, int i9) {
        int iEstimateConsecutiveAscii = p2.estimateConsecutiveAscii(byteBuffer, i7, i9) + i7;
        while (iEstimateConsecutiveAscii < i9) {
            int i10 = iEstimateConsecutiveAscii + 1;
            byte b8 = byteBuffer.get(iEstimateConsecutiveAscii);
            if (b8 >= 0) {
                iEstimateConsecutiveAscii = i10;
            } else if (b8 < -32) {
                if (i10 >= i9) {
                    return b8;
                }
                if (b8 < -62 || byteBuffer.get(i10) > -65) {
                    return -1;
                }
                iEstimateConsecutiveAscii += 2;
            } else {
                if (b8 >= -16) {
                    if (i10 >= i9 - 2) {
                        return p2.incompleteStateFor(byteBuffer, b8, i10, i9 - i10);
                    }
                    int i11 = iEstimateConsecutiveAscii + 2;
                    byte b10 = byteBuffer.get(i10);
                    if (b10 <= -65) {
                        if ((((b10 + 112) + (b8 << 28)) >> 30) == 0) {
                            int i12 = iEstimateConsecutiveAscii + 3;
                            if (byteBuffer.get(i11) <= -65) {
                                iEstimateConsecutiveAscii += 4;
                                if (byteBuffer.get(i12) > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                if (i10 >= i9 - 1) {
                    return p2.incompleteStateFor(byteBuffer, b8, i10, i9 - i10);
                }
                int i13 = iEstimateConsecutiveAscii + 2;
                byte b11 = byteBuffer.get(i10);
                if (b11 > -65 || ((b8 == -32 && b11 < -96) || ((b8 == -19 && b11 >= -96) || byteBuffer.get(i13) > -65))) {
                    return -1;
                }
                iEstimateConsecutiveAscii += 3;
            }
        }
        return 0;
    }
}
