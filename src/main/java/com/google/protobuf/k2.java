package com.google.protobuf;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class k2 {
    private k2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleFourBytes(byte b8, byte b10, byte b11, byte b12, char[] cArr, int i7) throws InvalidProtocolBufferException {
        if (!isNotTrailingByte(b10)) {
            if ((((b10 + 112) + (b8 << 28)) >> 30) == 0 && !isNotTrailingByte(b11) && !isNotTrailingByte(b12)) {
                int iTrailingByteValue = ((b8 & 7) << 18) | (trailingByteValue(b10) << 12) | (trailingByteValue(b11) << 6) | trailingByteValue(b12);
                cArr[i7] = highSurrogate(iTrailingByteValue);
                cArr[i7 + 1] = lowSurrogate(iTrailingByteValue);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleOneByte(byte b8, char[] cArr, int i7) {
        cArr[i7] = (char) b8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleThreeBytes(byte b8, byte b10, byte b11, char[] cArr, int i7) throws InvalidProtocolBufferException {
        if (isNotTrailingByte(b10) || ((b8 == -32 && b10 < -96) || ((b8 == -19 && b10 >= -96) || isNotTrailingByte(b11)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i7] = (char) (((b8 & 15) << 12) | (trailingByteValue(b10) << 6) | trailingByteValue(b11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleTwoBytes(byte b8, byte b10, char[] cArr, int i7) throws InvalidProtocolBufferException {
        if (b8 < -62 || isNotTrailingByte(b10)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i7] = (char) (((b8 & 31) << 6) | trailingByteValue(b10));
    }

    private static char highSurrogate(int i7) {
        return (char) ((i7 >>> 10) + 55232);
    }

    private static boolean isNotTrailingByte(byte b8) {
        return b8 > -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isOneByte(byte b8) {
        return b8 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isThreeBytes(byte b8) {
        return b8 < -16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTwoBytes(byte b8) {
        return b8 < -32;
    }

    private static char lowSurrogate(int i7) {
        return (char) ((i7 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD) + 56320);
    }

    private static int trailingByteValue(byte b8) {
        return b8 & 63;
    }
}
