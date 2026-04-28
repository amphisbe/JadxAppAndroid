package com.bytedance.adsdk.ed;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
class NJ implements Interpolator {
    private final float[] ZAy;
    private final float[] ed;

    public NJ(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i7 = (int) (length / 0.002f);
        int i9 = i7 + 1;
        this.ZAy = new float[i9];
        this.ed = new float[i9];
        float[] fArr = new float[2];
        for (int i10 = 0; i10 < i9; i10++) {
            pathMeasure.getPosTan((i10 * length) / i7, fArr, null);
            this.ZAy[i10] = fArr[0];
            this.ed[i10] = fArr[1];
        }
    }

    private static Path ZAy(float f5, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f5, f10, f11, f12, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f5) {
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        int length = this.ZAy.length - 1;
        int i7 = 0;
        while (length - i7 > 1) {
            int i9 = (i7 + length) / 2;
            if (f5 < this.ZAy[i9]) {
                length = i9;
            } else {
                i7 = i9;
            }
        }
        float[] fArr = this.ZAy;
        float f10 = fArr[length];
        float f11 = fArr[i7];
        float f12 = f10 - f11;
        if (f12 == 0.0f) {
            return this.ed[i7];
        }
        float f13 = (f5 - f11) / f12;
        float[] fArr2 = this.ed;
        float f14 = fArr2[i7];
        return AbstractC3879d.e(fArr2[length], f14, f13, f14);
    }

    public NJ(float f5, float f10, float f11, float f12) {
        this(ZAy(f5, f10, f11, f12));
    }
}
