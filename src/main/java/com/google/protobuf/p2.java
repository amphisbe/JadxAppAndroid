package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final l2 processor;

    static {
        processor = (!o2.isAvailable() || C3063c.isOnAndroidDevice()) ? new m2() : new o2();
    }

    private p2() {
    }

    public static String decodeUtf8(ByteBuffer byteBuffer, int i7, int i9) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(byteBuffer, i7, i9);
    }

    public static int encode(CharSequence charSequence, byte[] bArr, int i7, int i9) {
        return processor.encodeUtf8(charSequence, bArr, i7, i9);
    }

    public static void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        processor.encodeUtf8(charSequence, byteBuffer);
    }

    public static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int iEncodedLengthGeneral = length;
        while (true) {
            if (i7 < length) {
                char cCharAt = charSequence.charAt(i7);
                if (cCharAt >= 2048) {
                    iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i7);
                    break;
                }
                iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
                i7++;
            } else {
                break;
            }
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iEncodedLengthGeneral) + 4294967296L));
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i9 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 2048) {
                i9 += (127 - cCharAt) >>> 31;
            } else {
                i9 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i7) < 65536) {
                        throw new n2(i7, length);
                    }
                    i7++;
                }
            }
            i7++;
        }
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int estimateConsecutiveAscii(ByteBuffer byteBuffer, int i7, int i9) {
        int i10 = i9 - 7;
        int i11 = i7;
        while (i11 < i10 && (byteBuffer.getLong(i11) & ASCII_MASK_LONG) == 0) {
            i11 += 8;
        }
        return i11 - i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7) {
        if (i7 > -12) {
            return -1;
        }
        return i7;
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    public static int partialIsValidUtf8(int i7, byte[] bArr, int i9, int i10) {
        return processor.partialIsValidUtf8(i7, bArr, i9, i10);
    }

    public static String decodeUtf8(byte[] bArr, int i7, int i9) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(bArr, i7, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7, int i9) {
        if (i7 > -12 || i9 > -65) {
            return -1;
        }
        return i7 ^ (i9 << 8);
    }

    public static boolean isValidUtf8(byte[] bArr, int i7, int i9) {
        return processor.isValidUtf8(bArr, i7, i9);
    }

    public static int partialIsValidUtf8(int i7, ByteBuffer byteBuffer, int i9, int i10) {
        return processor.partialIsValidUtf8(i7, byteBuffer, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7, int i9, int i10) {
        if (i7 > -12 || i9 > -65 || i10 > -65) {
            return -1;
        }
        return (i7 ^ (i9 << 8)) ^ (i10 << 16);
    }

    public static boolean isValidUtf8(ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bArr, int i7, int i9) {
        byte b8 = bArr[i7 - 1];
        int i10 = i9 - i7;
        if (i10 == 0) {
            return incompleteStateFor(b8);
        }
        if (i10 == 1) {
            return incompleteStateFor(b8, bArr[i7]);
        }
        if (i10 == 2) {
            return incompleteStateFor(b8, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(ByteBuffer byteBuffer, int i7, int i9, int i10) {
        if (i10 == 0) {
            return incompleteStateFor(i7);
        }
        if (i10 == 1) {
            return incompleteStateFor(i7, byteBuffer.get(i9));
        }
        if (i10 == 2) {
            return incompleteStateFor(i7, byteBuffer.get(i9), byteBuffer.get(i9 + 1));
        }
        throw new AssertionError();
    }
}
