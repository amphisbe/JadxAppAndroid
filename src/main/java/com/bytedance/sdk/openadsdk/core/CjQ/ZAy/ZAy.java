package com.bytedance.sdk.openadsdk.core.CjQ.ZAy;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static Pair<Float, Float> ZAy(Window window, int i7) {
        View decorView = window.getDecorView();
        float[] fArrZAy = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArrZAy[0] = DZJ.JXf(window.getContext(), fArrZAy[0]);
        float fJXf = DZJ.JXf(window.getContext(), fArrZAy[1]);
        fArrZAy[1] = fJXf;
        if (fArrZAy[0] < 10.0f || fJXf < 10.0f) {
            fArrZAy = ZAy(window.getContext(), DZJ.JXf(window.getContext(), DZJ.ZAy()), i7);
        }
        float fMax = Math.max(fArrZAy[0], fArrZAy[1]);
        float fMin = Math.min(fArrZAy[0], fArrZAy[1]);
        if (i7 == 1) {
            fArrZAy[0] = fMin;
            fArrZAy[1] = fMax;
        } else {
            fArrZAy[0] = fMax;
            fArrZAy[1] = fMin;
        }
        return new Pair<>(Float.valueOf(fArrZAy[0]), Float.valueOf(fArrZAy[1]));
    }

    public static float ed(Context context) {
        return DZJ.JXf(context, DZJ.TH(context));
    }

    private static float[] ZAy(Context context, int i7, int i9) {
        float fZAy = ZAy(context);
        float fEd = ed(context);
        if ((i9 == 1) != (fZAy > fEd)) {
            float f5 = fZAy + fEd;
            fEd = f5 - fEd;
            fZAy = f5 - fEd;
        }
        if (i9 == 1) {
            fZAy -= i7;
        } else {
            fEd -= i7;
        }
        return new float[]{fEd, fZAy};
    }

    public static float ZAy(Context context) {
        return DZJ.JXf(context, DZJ.QgL(context));
    }
}
