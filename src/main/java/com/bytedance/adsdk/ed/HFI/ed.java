package com.bytedance.adsdk.ed.HFI;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static float ZAy(float f5) {
        return f5 <= 0.0031308f ? f5 * 12.92f : (float) ((Math.pow(f5, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float ed(float f5) {
        return f5 <= 0.04045f ? f5 / 12.92f : (float) Math.pow((f5 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int ZAy(float f5, int i7, int i9) {
        if (i7 == i9) {
            return i7;
        }
        float f10 = ((i7 >> 24) & 255) / 255.0f;
        float f11 = ((i9 >> 24) & 255) / 255.0f;
        float fEd = ed(((i7 >> 16) & 255) / 255.0f);
        float fEd2 = ed(((i7 >> 8) & 255) / 255.0f);
        float fEd3 = ed((i7 & 255) / 255.0f);
        float fEd4 = ed(((i9 >> 16) & 255) / 255.0f);
        float fEd5 = ed(((i9 >> 8) & 255) / 255.0f);
        float fEd6 = ed((i9 & 255) / 255.0f);
        float fE = AbstractC3879d.e(f11, f10, f5, f10);
        float fE2 = AbstractC3879d.e(fEd4, fEd, f5, fEd);
        float fE3 = AbstractC3879d.e(fEd5, fEd2, f5, fEd2);
        float fE4 = AbstractC3879d.e(fEd6, fEd3, f5, fEd3);
        float fZAy = ZAy(fE2) * 255.0f;
        float fZAy2 = ZAy(fE3) * 255.0f;
        return Math.round(ZAy(fE4) * 255.0f) | (Math.round(fZAy) << 16) | (Math.round(fE * 255.0f) << 24) | (Math.round(fZAy2) << 8);
    }
}
