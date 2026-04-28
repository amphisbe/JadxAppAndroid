package com.bytedance.adsdk.ed.ys;

import android.graphics.Color;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GEA implements bE<com.bytedance.adsdk.ed.JXf.ed.pc> {
    private int ZAy;

    public GEA(int i7) {
        this.ZAy = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.adsdk.ed.JXf.ed.pc ed(android.util.JsonReader r18, float r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.GEA.ed(android.util.JsonReader, float):com.bytedance.adsdk.ed.JXf.ed.pc");
    }

    private com.bytedance.adsdk.ed.JXf.ed.pc ZAy(com.bytedance.adsdk.ed.JXf.ed.pc pcVar, List<Float> list) {
        int i7 = this.ZAy * 4;
        if (list.size() <= i7) {
            return pcVar;
        }
        float[] fArrZAy = pcVar.ZAy();
        int[] iArrEd = pcVar.ed();
        int size = (list.size() - i7) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i9 = 0;
        while (i7 < list.size()) {
            if (i7 % 2 == 0) {
                fArr[i9] = list.get(i7).floatValue();
            } else {
                fArr2[i9] = list.get(i7).floatValue();
                i9++;
            }
            i7++;
        }
        float[] fArrZAy2 = ZAy(pcVar.ZAy(), fArr);
        int length = fArrZAy2.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            float f5 = fArrZAy2[i10];
            int iBinarySearch = Arrays.binarySearch(fArrZAy, f5);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f5);
            if (iBinarySearch >= 0 && iBinarySearch2 <= 0) {
                iArr[i10] = ZAy(f5, iArrEd[iBinarySearch], fArr, fArr2);
            } else {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i10] = ZAy(f5, fArr2[iBinarySearch2], fArrZAy, iArrEd);
            }
        }
        return new com.bytedance.adsdk.ed.JXf.ed.pc(fArrZAy2, iArr);
    }

    public int ZAy(float f5, float f10, float[] fArr, int[] iArr) {
        if (iArr.length >= 2 && f5 != fArr[0]) {
            for (int i7 = 1; i7 < fArr.length; i7++) {
                float f11 = fArr[i7];
                if (f11 >= f5 || i7 == fArr.length - 1) {
                    int i9 = i7 - 1;
                    float f12 = fArr[i9];
                    float f13 = (f5 - f12) / (f11 - f12);
                    int i10 = iArr[i7];
                    int i11 = iArr[i9];
                    return Color.argb((int) (f10 * 255.0f), com.bytedance.adsdk.ed.HFI.ed.ZAy(f13, Color.red(i11), Color.red(i10)), com.bytedance.adsdk.ed.HFI.ed.ZAy(f13, Color.green(i11), Color.green(i10)), com.bytedance.adsdk.ed.HFI.ed.ZAy(f13, Color.blue(i11), Color.blue(i10)));
                }
            }
            throw new IllegalArgumentException("Unreachable code.");
        }
        return iArr[0];
    }

    private int ZAy(float f5, int i7, float[] fArr, float[] fArr2) {
        float fZAy;
        if (fArr2.length >= 2 && f5 > fArr[0]) {
            for (int i9 = 1; i9 < fArr.length; i9++) {
                float f10 = fArr[i9];
                if (f10 >= f5 || i9 == fArr.length - 1) {
                    if (f10 <= f5) {
                        fZAy = fArr2[i9];
                    } else {
                        int i10 = i9 - 1;
                        float f11 = fArr[i10];
                        fZAy = com.bytedance.adsdk.ed.HFI.ys.ZAy(fArr2[i10], fArr2[i9], (f5 - f11) / (f10 - f11));
                    }
                    return Color.argb((int) (fZAy * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
                }
            }
            throw new IllegalArgumentException("Unreachable code.");
        }
        return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
    }

    public static float[] ZAy(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f5 = i9 < fArr.length ? fArr[i9] : Float.NaN;
            float f10 = i10 < fArr2.length ? fArr2[i10] : Float.NaN;
            if (!Float.isNaN(f10) && f5 >= f10) {
                if (!Float.isNaN(f5) && f10 >= f5) {
                    fArr3[i11] = f5;
                    i9++;
                    i10++;
                    i7++;
                } else {
                    fArr3[i11] = f10;
                    i10++;
                }
            } else {
                fArr3[i11] = f5;
                i9++;
            }
        }
        return i7 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i7);
    }
}
