package E;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f2028a = new ThreadLocal();

    public static void a(int i7, int i9, int i10, float[] fArr) {
        float f5;
        float fAbs;
        float f10 = i7 / 255.0f;
        float f11 = i9 / 255.0f;
        float f12 = i10 / 255.0f;
        float fMax = Math.max(f10, Math.max(f11, f12));
        float fMin = Math.min(f10, Math.min(f11, f12));
        float f13 = fMax - fMin;
        float f14 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f5 = 0.0f;
            fAbs = 0.0f;
        } else {
            f5 = fMax == f10 ? ((f11 - f12) / f13) % 6.0f : fMax == f11 ? ((f12 - f10) / f13) + 2.0f : 4.0f + ((f10 - f11) / f13);
            fAbs = f13 / (1.0f - Math.abs((2.0f * f14) - 1.0f));
        }
        float f15 = (f5 * 60.0f) % 360.0f;
        if (f15 < 0.0f) {
            f15 += 360.0f;
        }
        fArr[0] = f15 < 0.0f ? 0.0f : Math.min(f15, 360.0f);
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        fArr[2] = f14 >= 0.0f ? Math.min(f14, 1.0f) : 0.0f;
    }

    public static int b(double d9, double d10, double d11) {
        double d12 = (((-0.4986d) * d11) + (((-1.5372d) * d10) + (3.2406d * d9))) / 100.0d;
        double d13 = ((0.0415d * d11) + ((1.8758d * d10) + ((-0.9689d) * d9))) / 100.0d;
        double d14 = ((1.057d * d11) + (((-0.204d) * d10) + (0.0557d * d9))) / 100.0d;
        double dPow = d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d;
        double dPow2 = d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d;
        double dPow3 = d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound < 0 ? 0 : Math.min(iRound, 255);
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 < 0 ? 0 : Math.min(iRound2, 255);
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, 255) : 0);
    }

    public static int c(float f5, int i7, int i9) {
        float f10 = 1.0f - f5;
        return Color.argb((int) ((Color.alpha(i9) * f5) + (Color.alpha(i7) * f10)), (int) ((Color.red(i9) * f5) + (Color.red(i7) * f10)), (int) ((Color.green(i9) * f5) + (Color.green(i7) * f10)), (int) ((Color.blue(i9) * f5) + (Color.blue(i7) * f10)));
    }

    public static double d(int i7, int i9) {
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        if (Color.alpha(i7) < 255) {
            i7 = g(i7, i9);
        }
        double dE = e(i7) + 0.05d;
        double dE2 = e(i9) + 0.05d;
        return Math.max(dE, dE2) / Math.min(dE, dE2);
    }

    public static double e(int i7) {
        ThreadLocal threadLocal = f2028a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i7);
        int iGreen = Color.green(i7);
        int iBlue = Color.blue(i7);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d9 = ((double) iRed) / 255.0d;
        double dPow = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        double d10 = ((double) iGreen) / 255.0d;
        double dPow2 = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        double d11 = ((double) iBlue) / 255.0d;
        double dPow3 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d12 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d12;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d12 / 100.0d;
    }

    public static int f(float f5, int i7, int i9) {
        int i10 = 255;
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        double d9 = f5;
        if (d(i(i7, 255), i9) < d9) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 <= 10 && i10 - i11 > 1; i12++) {
            int i13 = (i11 + i10) / 2;
            if (d(i(i7, i13), i9) < d9) {
                i11 = i13;
            } else {
                i10 = i13;
            }
        }
        return i10;
    }

    public static int g(int i7, int i9) {
        int iAlpha = Color.alpha(i9);
        int iAlpha2 = Color.alpha(i7);
        int i10 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i10, h(Color.red(i7), iAlpha2, Color.red(i9), iAlpha, i10), h(Color.green(i7), iAlpha2, Color.green(i9), iAlpha, i10), h(Color.blue(i7), iAlpha2, Color.blue(i9), iAlpha, i10));
    }

    public static int h(int i7, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        return (((255 - i9) * (i10 * i11)) + ((i7 * 255) * i9)) / (i12 * 255);
    }

    public static int i(int i7, int i9) {
        if (i9 < 0 || i9 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i7 & 16777215) | (i9 << 24);
    }
}
