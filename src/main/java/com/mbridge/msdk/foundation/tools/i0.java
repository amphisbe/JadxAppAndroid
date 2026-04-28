package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f25906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f25907b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f25906a = charArray;
        int[] iArr = new int[256];
        f25907b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i7 = 0; i7 < length; i7++) {
            f25907b[f25906a[i7]] = i7;
        }
        f25907b[61] = 0;
    }

    public static String a(String str) {
        byte[] bArrB = b(str);
        return (bArrB == null || bArrB.length == 0) ? "" : new String(bArrB, StandardCharsets.UTF_8);
    }

    public static byte[] b(String str) {
        int i7;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i9 = length - 1;
        int i10 = 0;
        while (i10 < i9 && f25907b[str.charAt(i10) & 255] < 0) {
            i10++;
        }
        while (i9 > 0 && f25907b[str.charAt(i9) & 255] < 0) {
            i9--;
        }
        int i11 = str.charAt(i9) == '=' ? str.charAt(i9 + (-1)) == '=' ? 2 : 1 : 0;
        int i12 = (i9 - i10) + 1;
        if (length > 76) {
            i7 = (str.charAt(76) == '\r' ? i12 / 78 : 0) << 1;
        } else {
            i7 = 0;
        }
        int i13 = (((i12 - i7) * 6) >> 3) - i11;
        byte[] bArr = new byte[i13];
        int i14 = (i13 / 3) * 3;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i14) {
            int[] iArr = f25907b;
            int i17 = i10 + 4;
            int i18 = iArr[str.charAt(i10 + 3)] | (iArr[str.charAt(i10 + 1)] << 12) | (iArr[str.charAt(i10)] << 18) | (iArr[str.charAt(i10 + 2)] << 6);
            bArr[i15] = (byte) (i18 >> 16);
            int i19 = i15 + 2;
            bArr[i15 + 1] = (byte) (i18 >> 8);
            i15 += 3;
            bArr[i19] = (byte) i18;
            if (i7 <= 0 || (i16 = i16 + 1) != 19) {
                i10 = i17;
            } else {
                i10 += 6;
                i16 = 0;
            }
        }
        if (i15 < i13) {
            int i20 = 0;
            int i21 = 0;
            while (i10 <= i9 - i11) {
                i20 |= f25907b[str.charAt(i10)] << (18 - (i21 * 6));
                i21++;
                i10++;
            }
            int i22 = 16;
            while (i15 < i13) {
                bArr[i15] = (byte) (i20 >> i22);
                i22 -= 8;
                i15++;
            }
        }
        return bArr;
    }
}
