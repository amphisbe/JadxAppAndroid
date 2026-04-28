package com.facebook.ads.redexgen.core;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class P6 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f5) {
        float f10 = f5 - 1.0f;
        return (f10 * f10 * f10 * f10 * f10) + 1.0f;
    }
}
