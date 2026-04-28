package com.ss.texturerender.effect.vr.distortion;

import com.ss.texturerender.TextureRenderLog;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class BrownDistortion {
    private static final String LOG_TAG = "TR_BrownDistortion";
    private float[] mCoefficients;
    private int mTexType;

    public BrownDistortion(float[] fArr, int i7) {
        this.mTexType = i7;
        this.mCoefficients = Arrays.copyOf(fArr, fArr.length);
        TextureRenderLog.i(this.mTexType, LOG_TAG, "new BrownDistortion:" + Arrays.toString(this.mCoefficients));
    }

    private float distortionFactor(float f5) {
        float f10 = 1.0f;
        float f11 = 1.0f;
        for (float f12 : this.mCoefficients) {
            f11 *= f5;
            f10 += f12 * f11;
        }
        return f10;
    }

    public float[] distort(float f5, float f10) {
        float fDistortionFactor = distortionFactor((f10 * f10) + (f5 * f5));
        return new float[]{f5 * fDistortionFactor, fDistortionFactor * f10};
    }

    public float[] distortInverse(float f5, float f10) {
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f5 * f5));
        if (fSqrt - 0.0f < Math.ulp(0.0f)) {
            return new float[]{f5, f10};
        }
        float f11 = fSqrt / 2.0f;
        float f12 = fSqrt / 3.0f;
        float fDistortionFactor = fSqrt - (distortionFactor(f11 * f11) * f11);
        while (true) {
            float f13 = f12;
            float f14 = f11;
            f11 = f13;
            float f15 = f11 - f14;
            if (Math.abs(f15) <= 1.0E-4f) {
                float f16 = f11 / fSqrt;
                return new float[]{f5 * f16, f16 * f10};
            }
            float fDistortionFactor2 = fSqrt - (distortionFactor(f11 * f11) * f11);
            f12 = f11 - ((f15 / (fDistortionFactor2 - fDistortionFactor)) * fDistortionFactor2);
            fDistortionFactor = fDistortionFactor2;
        }
    }
}
