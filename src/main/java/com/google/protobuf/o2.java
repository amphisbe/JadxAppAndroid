package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class o2 extends l2 {
    public static boolean isAvailable() {
        return j2.hasUnsafeArrayOperations() && j2.hasUnsafeByteBufferOperations();
    }

    private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j, int i7) {
        int i9 = 0;
        if (i7 < 16) {
            return 0;
        }
        int i10 = 8 - (((int) j) & 7);
        while (i9 < i10) {
            long j9 = 1 + j;
            if (j2.getByte(bArr, j) < 0) {
                return i9;
            }
            i9++;
            j = j9;
        }
        while (true) {
            int i11 = i9 + 8;
            if (i11 > i7 || (j2.getLong((Object) bArr, j2.BYTE_ARRAY_BASE_OFFSET + j) & (-9187201950435737472L)) != 0) {
                break;
            }
            j += 8;
            i9 = i11;
        }
        while (i9 < i7) {
            long j10 = j + 1;
            if (j2.getByte(bArr, j) < 0) {
                return i9;
            }
            i9++;
            j = j10;
        }
        return i7;
    }

    private static int unsafeIncompleteStateFor(byte[] bArr, int i7, long j, int i9) {
        if (i9 == 0) {
            return p2.incompleteStateFor(i7);
        }
        if (i9 == 1) {
            return p2.incompleteStateFor(i7, j2.getByte(bArr, j));
        }
        if (i9 == 2) {
            return p2.incompleteStateFor(i7, j2.getByte(bArr, j), j2.getByte(bArr, j + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.protobuf.l2
    public String decodeUtf8(byte[] bArr, int i7, int i9) throws InvalidProtocolBufferException {
        Charset charset = Internal.UTF_8;
        String str = new String(bArr, i7, i9, charset);
        if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i7, i9 + i7))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        return str;
    }

    @Override // com.google.protobuf.l2
    public String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException {
        if ((i7 | i9 | ((byteBuffer.limit() - i7) - i9)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        long jAddressOffset = j2.addressOffset(byteBuffer) + ((long) i7);
        long j = ((long) i9) + jAddressOffset;
        char[] cArr = new char[i9];
        int i10 = 0;
        while (jAddressOffset < j) {
            byte b8 = j2.getByte(jAddressOffset);
            if (!k2.isOneByte(b8)) {
                break;
            }
            jAddressOffset++;
            k2.handleOneByte(b8, cArr, i10);
            i10++;
        }
        int i11 = i10;
        while (jAddressOffset < j) {
            long j9 = jAddressOffset + 1;
            byte b10 = j2.getByte(jAddressOffset);
            if (k2.isOneByte(b10)) {
                int i12 = i11 + 1;
                k2.handleOneByte(b10, cArr, i11);
                while (j9 < j) {
                    byte b11 = j2.getByte(j9);
                    if (!k2.isOneByte(b11)) {
                        break;
                    }
                    j9++;
                    k2.handleOneByte(b11, cArr, i12);
                    i12++;
                }
                i11 = i12;
                jAddressOffset = j9;
            } else if (k2.isTwoBytes(b10)) {
                if (j9 >= j) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                jAddressOffset += 2;
                k2.handleTwoBytes(b10, j2.getByte(j9), cArr, i11);
                i11++;
            } else if (k2.isThreeBytes(b10)) {
                if (j9 >= j - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                long j10 = 2 + jAddressOffset;
                jAddressOffset += 3;
                k2.handleThreeBytes(b10, j2.getByte(j9), j2.getByte(j10), cArr, i11);
                i11++;
            } else {
                if (j9 >= j - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b12 = j2.getByte(j9);
                long j11 = 3 + jAddressOffset;
                byte b13 = j2.getByte(2 + jAddressOffset);
                jAddressOffset += 4;
                k2.handleFourBytes(b10, b12, b13, j2.getByte(j11), cArr, i11);
                i11 += 2;
            }
        }
        return new String(cArr, 0, i11);
    }

    @Override // com.google.protobuf.l2
    public int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i9) {
        long j;
        String str;
        String str2;
        int i10;
        long j9;
        long j10;
        char cCharAt;
        long j11 = i7;
        long j12 = ((long) i9) + j11;
        int length = charSequence.length();
        String str3 = " at index ";
        String str4 = "Failed writing ";
        if (length > i9 || bArr.length - i9 < i7) {
            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i7 + i9));
        }
        int i11 = 0;
        while (true) {
            j = 1;
            if (i11 >= length || (cCharAt = charSequence.charAt(i11)) >= 128) {
                break;
            }
            j2.putByte(bArr, j11, (byte) cCharAt);
            i11++;
            j11 = 1 + j11;
        }
        if (i11 == length) {
            return (int) j11;
        }
        while (i11 < length) {
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 >= 128 || j11 >= j12) {
                if (cCharAt2 >= 2048 || j11 > j12 - 2) {
                    str = str3;
                    str2 = str4;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j11 > j12 - 3) {
                        if (j11 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i11 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i10)))) {
                                throw new n2(i11, length);
                            }
                            throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j11);
                        }
                        int i12 = i11 + 1;
                        if (i12 != length) {
                            char cCharAt3 = charSequence.charAt(i12);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                j9 = 1;
                                j2.putByte(bArr, j11, (byte) ((codePoint >>> 18) | 240));
                                j10 = j12;
                                j2.putByte(bArr, j11 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j13 = j11 + 3;
                                j2.putByte(bArr, j11 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j11 += 4;
                                j2.putByte(bArr, j13, (byte) ((codePoint & 63) | 128));
                                i11 = i12;
                            } else {
                                i11 = i12;
                            }
                        }
                        throw new n2(i11 - 1, length);
                    }
                    j2.putByte(bArr, j11, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j14 = j11 + 2;
                    j2.putByte(bArr, j11 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j11 += 3;
                    j2.putByte(bArr, j14, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    str = str3;
                    str2 = str4;
                    long j15 = j11 + j;
                    j2.putByte(bArr, j11, (byte) ((cCharAt2 >>> 6) | 960));
                    j11 += 2;
                    j2.putByte(bArr, j15, (byte) ((cCharAt2 & '?') | 128));
                }
                j10 = j12;
                j9 = 1;
            } else {
                j2.putByte(bArr, j11, (byte) cCharAt2);
                j10 = j12;
                str2 = str4;
                j9 = j;
                j11 += j;
                str = str3;
            }
            i11++;
            str3 = str;
            str4 = str2;
            j = j9;
            j12 = j10;
        }
        return (int) j11;
    }

    @Override // com.google.protobuf.l2
    public void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
        long j;
        char c5;
        long j9;
        int i7;
        int i9;
        char c8;
        char cCharAt;
        long jAddressOffset = j2.addressOffset(byteBuffer);
        long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
        long jLimit = ((long) byteBuffer.limit()) + jAddressOffset;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
        }
        int i10 = 0;
        while (true) {
            j = 1;
            c5 = 128;
            if (i10 >= length || (cCharAt = charSequence.charAt(i10)) >= 128) {
                break;
            }
            j2.putByte(jPosition, (byte) cCharAt);
            i10++;
            jPosition = 1 + jPosition;
        }
        if (i10 == length) {
            C0.position(byteBuffer, (int) (jPosition - jAddressOffset));
            return;
        }
        while (i10 < length) {
            char cCharAt2 = charSequence.charAt(i10);
            if (cCharAt2 >= c5 || jPosition >= jLimit) {
                if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                    j9 = jAddressOffset;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                        if (jPosition > jLimit - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i7 = i10 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i7)))) {
                                throw new n2(i10, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                        }
                        i9 = i10 + 1;
                        if (i9 != length) {
                            char cCharAt3 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                j2.putByte(jPosition, (byte) ((codePoint >>> 18) | 240));
                                c8 = 128;
                                j2.putByte(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j10 = jPosition + 3;
                                j2.putByte(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                jPosition += 4;
                                j2.putByte(j10, (byte) ((codePoint & 63) | 128));
                            } else {
                                i10 = i9;
                            }
                        }
                        throw new n2(i10 - 1, length);
                    }
                    long j11 = jPosition + j;
                    j2.putByte(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j12 = jPosition + 2;
                    j2.putByte(j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    jPosition += 3;
                    j2.putByte(j12, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j9 = jAddressOffset;
                    long j13 = jPosition + j;
                    j2.putByte(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                    jPosition += 2;
                    j2.putByte(j13, (byte) ((cCharAt2 & '?') | 128));
                }
                i9 = i10;
                c8 = 128;
            } else {
                j2.putByte(jPosition, (byte) cCharAt2);
                j9 = jAddressOffset;
                i9 = i10;
                c8 = c5;
                jPosition += j;
            }
            c5 = c8;
            jAddressOffset = j9;
            j = 1;
            i10 = i9 + 1;
        }
        C0.position(byteBuffer, (int) (jPosition - jAddressOffset));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
    
        if (com.google.protobuf.j2.getByte(r12, r0) > (-65)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
    
        if (com.google.protobuf.j2.getByte(r12, r0) > (-65)) goto L59;
     */
    @Override // com.google.protobuf.l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int partialIsValidUtf8(int r11, byte[] r12, int r13, int r14) {
        /*
            r10 = this;
            r0 = r13 | r14
            int r1 = r12.length
            int r1 = r1 - r14
            r0 = r0 | r1
            if (r0 < 0) goto La8
            long r0 = (long) r13
            long r13 = (long) r14
            if (r11 == 0) goto La1
            int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r2 < 0) goto L10
            return r11
        L10:
            byte r2 = (byte) r11
            r3 = -32
            r4 = -1
            r5 = -65
            r6 = 1
            if (r2 >= r3) goto L2a
            r11 = -62
            if (r2 < r11) goto L29
            long r6 = r6 + r0
            byte r11 = com.google.protobuf.j2.getByte(r12, r0)
            if (r11 <= r5) goto L26
            goto L29
        L26:
            r0 = r6
            goto La1
        L29:
            return r4
        L2a:
            r8 = -16
            if (r2 >= r8) goto L5e
            int r11 = r11 >> 8
            int r11 = ~r11
            byte r11 = (byte) r11
            if (r11 != 0) goto L44
            long r8 = r0 + r6
            byte r11 = com.google.protobuf.j2.getByte(r12, r0)
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 < 0) goto L43
            int r11 = com.google.protobuf.p2.access$000(r2, r11)
            return r11
        L43:
            r0 = r8
        L44:
            if (r11 > r5) goto L5d
            r8 = -96
            if (r2 != r3) goto L4c
            if (r11 < r8) goto L5d
        L4c:
            r3 = -19
            if (r2 != r3) goto L52
            if (r11 >= r8) goto L5d
        L52:
            long r2 = r0 + r6
            byte r11 = com.google.protobuf.j2.getByte(r12, r0)
            if (r11 <= r5) goto L5b
            goto L5d
        L5b:
            r0 = r2
            goto La1
        L5d:
            return r4
        L5e:
            int r3 = r11 >> 8
            int r3 = ~r3
            byte r3 = (byte) r3
            if (r3 != 0) goto L76
            long r8 = r0 + r6
            byte r3 = com.google.protobuf.j2.getByte(r12, r0)
            int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r11 < 0) goto L73
            int r11 = com.google.protobuf.p2.access$000(r2, r3)
            return r11
        L73:
            r11 = 0
            r0 = r8
            goto L79
        L76:
            int r11 = r11 >> 16
            byte r11 = (byte) r11
        L79:
            if (r11 != 0) goto L8b
            long r8 = r0 + r6
            byte r11 = com.google.protobuf.j2.getByte(r12, r0)
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 < 0) goto L8a
            int r11 = com.google.protobuf.p2.access$100(r2, r3, r11)
            return r11
        L8a:
            r0 = r8
        L8b:
            if (r3 > r5) goto La0
            int r2 = r2 << 28
            int r3 = r3 + 112
            int r3 = r3 + r2
            int r2 = r3 >> 30
            if (r2 != 0) goto La0
            if (r11 > r5) goto La0
            long r2 = r0 + r6
            byte r11 = com.google.protobuf.j2.getByte(r12, r0)
            if (r11 <= r5) goto L5b
        La0:
            return r4
        La1:
            long r13 = r13 - r0
            int r11 = (int) r13
            int r11 = partialIsValidUtf8(r12, r0, r11)
            return r11
        La8:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            int r12 = r12.length
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
            java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o2.partialIsValidUtf8(int, byte[], int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (com.google.protobuf.j2.getByte(r0) > (-65)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
    
        if (com.google.protobuf.j2.getByte(r0) > (-65)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
    
        if (com.google.protobuf.j2.getByte(r0) > (-65)) goto L57;
     */
    @Override // com.google.protobuf.l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int partialIsValidUtf8Direct(int r10, java.nio.ByteBuffer r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o2.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
    }

    private static int unsafeEstimateConsecutiveAscii(long j, int i7) {
        if (i7 < 16) {
            return 0;
        }
        int i9 = (int) ((-j) & 7);
        int i10 = i9;
        while (i10 > 0) {
            long j9 = 1 + j;
            if (j2.getByte(j) < 0) {
                return i9 - i10;
            }
            i10--;
            j = j9;
        }
        int i11 = i7 - i9;
        while (i11 >= 8 && (j2.getLong(j) & (-9187201950435737472L)) == 0) {
            j += 8;
            i11 -= 8;
        }
        return i7 - i11;
    }

    private static int unsafeIncompleteStateFor(long j, int i7, int i9) {
        if (i9 == 0) {
            return p2.incompleteStateFor(i7);
        }
        if (i9 == 1) {
            return p2.incompleteStateFor(i7, j2.getByte(j));
        }
        if (i9 == 2) {
            return p2.incompleteStateFor(i7, j2.getByte(j), j2.getByte(j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int partialIsValidUtf8(byte[] r10, long r11, int r13) {
        /*
            int r0 = unsafeEstimateConsecutiveAscii(r10, r11, r13)
            int r13 = r13 - r0
            long r0 = (long) r0
            long r11 = r11 + r0
        L7:
            r0 = 0
            r1 = r0
        L9:
            r2 = 1
            if (r13 <= 0) goto L1a
            long r4 = r11 + r2
            byte r1 = com.google.protobuf.j2.getByte(r10, r11)
            if (r1 < 0) goto L19
            int r13 = r13 + (-1)
            r11 = r4
            goto L9
        L19:
            r11 = r4
        L1a:
            if (r13 != 0) goto L1d
            return r0
        L1d:
            int r0 = r13 + (-1)
            r4 = -32
            r5 = -1
            r6 = -65
            if (r1 >= r4) goto L3a
            if (r0 != 0) goto L29
            return r1
        L29:
            int r13 = r13 + (-2)
            r0 = -62
            if (r1 < r0) goto L39
            long r2 = r2 + r11
            byte r11 = com.google.protobuf.j2.getByte(r10, r11)
            if (r11 <= r6) goto L37
            goto L39
        L37:
            r11 = r2
            goto L7
        L39:
            return r5
        L3a:
            r7 = -16
            r8 = 2
            if (r1 >= r7) goto L65
            r7 = 2
            if (r0 >= r7) goto L48
            int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
            return r10
        L48:
            int r13 = r13 + (-3)
            long r2 = r2 + r11
            byte r0 = com.google.protobuf.j2.getByte(r10, r11)
            if (r0 > r6) goto L64
            r7 = -96
            if (r1 != r4) goto L57
            if (r0 < r7) goto L64
        L57:
            r4 = -19
            if (r1 != r4) goto L5d
            if (r0 >= r7) goto L64
        L5d:
            long r11 = r11 + r8
            byte r0 = com.google.protobuf.j2.getByte(r10, r2)
            if (r0 <= r6) goto L7
        L64:
            return r5
        L65:
            r4 = 3
            if (r0 >= r4) goto L6d
            int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
            return r10
        L6d:
            int r13 = r13 + (-4)
            long r2 = r2 + r11
            byte r0 = com.google.protobuf.j2.getByte(r10, r11)
            if (r0 > r6) goto L8f
            int r1 = r1 << 28
            int r0 = r0 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L8f
            long r8 = r8 + r11
            byte r0 = com.google.protobuf.j2.getByte(r10, r2)
            if (r0 > r6) goto L8f
            r0 = 3
            long r11 = r11 + r0
            byte r0 = com.google.protobuf.j2.getByte(r10, r8)
            if (r0 <= r6) goto L7
        L8f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o2.partialIsValidUtf8(byte[], long, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int partialIsValidUtf8(long r10, int r12) {
        /*
            int r0 = unsafeEstimateConsecutiveAscii(r10, r12)
            long r1 = (long) r0
            long r10 = r10 + r1
            int r12 = r12 - r0
        L7:
            r0 = 0
            r1 = r0
        L9:
            r2 = 1
            if (r12 <= 0) goto L1a
            long r4 = r10 + r2
            byte r1 = com.google.protobuf.j2.getByte(r10)
            if (r1 < 0) goto L19
            int r12 = r12 + (-1)
            r10 = r4
            goto L9
        L19:
            r10 = r4
        L1a:
            if (r12 != 0) goto L1d
            return r0
        L1d:
            int r0 = r12 + (-1)
            r4 = -32
            r5 = -1
            r6 = -65
            if (r1 >= r4) goto L3a
            if (r0 != 0) goto L29
            return r1
        L29:
            int r12 = r12 + (-2)
            r0 = -62
            if (r1 < r0) goto L39
            long r2 = r2 + r10
            byte r10 = com.google.protobuf.j2.getByte(r10)
            if (r10 <= r6) goto L37
            goto L39
        L37:
            r10 = r2
            goto L7
        L39:
            return r5
        L3a:
            r7 = -16
            r8 = 2
            if (r1 >= r7) goto L65
            r7 = 2
            if (r0 >= r7) goto L48
            int r10 = unsafeIncompleteStateFor(r10, r1, r0)
            return r10
        L48:
            int r12 = r12 + (-3)
            long r2 = r2 + r10
            byte r0 = com.google.protobuf.j2.getByte(r10)
            if (r0 > r6) goto L64
            r7 = -96
            if (r1 != r4) goto L57
            if (r0 < r7) goto L64
        L57:
            r4 = -19
            if (r1 != r4) goto L5d
            if (r0 >= r7) goto L64
        L5d:
            long r10 = r10 + r8
            byte r0 = com.google.protobuf.j2.getByte(r2)
            if (r0 <= r6) goto L7
        L64:
            return r5
        L65:
            r4 = 3
            if (r0 >= r4) goto L6d
            int r10 = unsafeIncompleteStateFor(r10, r1, r0)
            return r10
        L6d:
            int r12 = r12 + (-4)
            long r2 = r2 + r10
            byte r0 = com.google.protobuf.j2.getByte(r10)
            if (r0 > r6) goto L8f
            int r1 = r1 << 28
            int r0 = r0 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L8f
            long r8 = r8 + r10
            byte r0 = com.google.protobuf.j2.getByte(r2)
            if (r0 > r6) goto L8f
            r0 = 3
            long r10 = r10 + r0
            byte r0 = com.google.protobuf.j2.getByte(r8)
            if (r0 <= r6) goto L7
        L8f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o2.partialIsValidUtf8(long, int):int");
    }
}
