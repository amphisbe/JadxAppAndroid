package com.facebook.ads.redexgen.core;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class OP {
    public static byte[] A00;
    public static String[] A01 = {"OxqqmxACKcMb9rgd4flgeoqO4FLkDXK8", "hO921EE08Z5YovLaOXzv", "4KPhJxryuqZouci8ltOnoaa6GepMOFR6", "Qaf3Cf9SMgDDqCFg3avrhgzCiMtnLJnE", "vZFktEahG3bWOXRkYAMaCi8nGdaO1v3Q", "tZHqmUfqpLYo8cwpqndw", "zlaA7TXYCJ", "adeIrckSIlUrZ7yW4ZooAIUWBthMSkAF"};
    public static final ThreadLocal<double[]> A02;

    public static String A07(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A00 = new byte[]{26, 23, 11, 19, 26, 91, 22, 14, 8, 15, 91, 25, 30, 91, 25, 30, 15, 12, 30, 30, 21, 91, 75, 91, 26, 21, 31, 91, 73, 78, 78, 85, 59, 56, 58, 50, 62, 43, 54, 44, 55, 61, 121, 58, 56, 55, 121, 55, 54, 45, 121, 59, 60, 121, 45, 43, 56, 55, 42, 53, 44, 58, 60, 55, 45, 99, 121, 122, 63, 37, 36, 8, 41, 42, 112, 61, 37, 35, 36, 112, 56, 49, 38, 53, 112, 49, 112, 60, 53, 62, 55, 36, 56, 112, 63, 54, 112, 99, 126};
    }

    static {
        A08();
        A02 = new ThreadLocal<>();
    }

    public static double A00(int i7) {
        double[] dArrA0B = A0B();
        A0A(i7, dArrA0B);
        return dArrA0B[1] / 100.0d;
    }

    public static double A01(int i7, int i9) {
        if (Color.alpha(i9) == 255) {
            if (Color.alpha(i7) < 255) {
                i7 = A04(i7, i9);
            }
            double luminance2 = A00(i7) + 0.05d;
            double luminance1 = A00(i9) + 0.05d;
            return Math.max(luminance2, luminance1) / Math.min(luminance2, luminance1);
        }
        throw new IllegalArgumentException(A07(32, 36, 97) + Integer.toHexString(i9));
    }

    public static int A02(int i7, int i9) {
        if (i9 < 0 || i9 > 255) {
            throw new IllegalArgumentException(A07(0, 32, 67));
        }
        String[] strArr = A01;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A01[0] = "DAqAm14HDJv7tSHiVIRuluRO44d0lStM";
        return (16777215 & i7) | (i9 << 24);
    }

    public static int A03(int i7, int i9) {
        return 255 - (((255 - i9) * (255 - i7)) / 255);
    }

    public static int A04(int i7, int i9) {
        int iAlpha = Color.alpha(i9);
        int iAlpha2 = Color.alpha(i7);
        int g10 = A03(iAlpha2, iAlpha);
        int fgAlpha = Color.red(i7);
        int bgAlpha = Color.red(i9);
        int r7 = A06(fgAlpha, iAlpha2, bgAlpha, iAlpha, g10);
        int fgAlpha2 = Color.green(i7);
        int bgAlpha2 = Color.green(i9);
        int a3 = A06(fgAlpha2, iAlpha2, bgAlpha2, iAlpha, g10);
        int fgAlpha3 = Color.blue(i7);
        int bgAlpha3 = Color.blue(i9);
        return Color.argb(g10, r7, a3, A06(fgAlpha3, iAlpha2, bgAlpha3, iAlpha, g10));
    }

    public static int A05(int i7, int i9, float f5) {
        float f10 = 1.0f - f5;
        float inverseRatio = Color.alpha(i9);
        float g10 = (Color.alpha(i7) * f10) + (inverseRatio * f5);
        float inverseRatio2 = Color.red(i9);
        float r7 = (Color.red(i7) * f10) + (inverseRatio2 * f5);
        float a3 = Color.green(i7);
        float inverseRatio3 = Color.green(i9);
        float a7 = (a3 * f10) + (inverseRatio3 * f5);
        float inverseRatio4 = Color.blue(i9);
        float b8 = (Color.blue(i7) * f10) + (inverseRatio4 * f5);
        return Color.argb((int) g10, (int) r7, (int) a7, (int) b8);
    }

    public static int A06(int i7, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        return (((i7 * 255) * i9) + ((i10 * i11) * (255 - i9))) / (i12 * 255);
    }

    public static void A09(int i7, int i9, int i10, double[] dArr) {
        double sb2;
        double sr;
        double sb3;
        if (dArr.length == 3) {
            double sb4 = ((double) i7) / 255.0d;
            if (sb4 < 0.04045d) {
                sb2 = sb4 / 12.92d;
            } else {
                sb2 = Math.pow((sb4 + 0.055d) / 1.055d, 2.4d);
            }
            double sr2 = ((double) i9) / 255.0d;
            if (sr2 < 0.04045d) {
                sr = sr2 / 12.92d;
            } else {
                double sr3 = sr2 + 0.055d;
                if (A01[2].charAt(0) != 'Y') {
                    String[] strArr = A01;
                    strArr[3] = "aAOO9yx7jRsDtZ33Oh1YUTlwgCOJU7qQ";
                    strArr[4] = "tiIjGPCneBcQleUKUeg5FNX5aBHKyIuK";
                    sr = Math.pow(sr3 / 1.055d, 2.4d);
                }
                throw new RuntimeException();
            }
            double sb5 = ((double) i10) / 255.0d;
            if (sb5 >= 0.04045d) {
                String[] strArr2 = A01;
                if (strArr2[5].length() == strArr2[1].length()) {
                    String[] strArr3 = A01;
                    strArr3[5] = "axgx58ekBr3JsKBSYEIr";
                    strArr3[1] = "AyWuGeE7FNinezs3svxh";
                    double sg = 0.055d + sb5;
                    sb3 = Math.pow(sg / 1.055d, 2.4d);
                }
                throw new RuntimeException();
            }
            sb3 = sb5 / 12.92d;
            double sg2 = 0.4124d * sb2;
            dArr[0] = (sg2 + (0.3576d * sr) + (0.1805d * sb3)) * 100.0d;
            double sg3 = 0.2126d * sb2;
            dArr[1] = (sg3 + (0.7152d * sr) + (0.0722d * sb3)) * 100.0d;
            double sg4 = 0.0193d * sb2;
            dArr[2] = (sg4 + (0.1192d * sr) + (0.9505d * sb3)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException(A07(68, 31, 104));
    }

    public static void A0A(int i7, double[] dArr) {
        A09(Color.red(i7), Color.green(i7), Color.blue(i7), dArr);
    }

    public static double[] A0B() {
        double[] dArr = A02.get();
        if (dArr == null) {
            double[] dArr2 = new double[3];
            A02.set(dArr2);
            return dArr2;
        }
        return dArr;
    }
}
