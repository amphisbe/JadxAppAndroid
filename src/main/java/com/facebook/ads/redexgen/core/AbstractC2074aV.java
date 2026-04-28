package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2074aV {
    public static float A00(C1703Mp c1703Mp) {
        int height = c1703Mp.A0H().A01();
        int width = c1703Mp.A0H().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d9) {
        int availableWidth = (int) (((double) (AbstractC1951Wk.A00().widthPixels - (AbstractC2083ae.A07 * 2))) / d9);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = XP.A01(16);
        int ctaTextHeight = AbstractC2054aB.A0D;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC2083ae.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = AbstractC1951Wk.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC2073aU A03(KE ke, String str) {
        return new ViewOnClickListenerC2073aU(ke, str);
    }

    public static boolean A04(double d9) {
        return d9 < 0.9d;
    }

    public static boolean A05(double d9, int i7) {
        return A02(i7) < A01(d9);
    }

    public static boolean A06(int i7, int i9, double d9) {
        return i7 == 2 || A05(d9, i9);
    }
}
