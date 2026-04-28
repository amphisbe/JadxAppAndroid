package com.bytedance.adsdk.ed.HFI;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.ed.JXf.ed.bzE;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static final PointF ZAy = new PointF();

    public static boolean JXf(float f5, float f10, float f11) {
        return f5 >= f10 && f5 <= f11;
    }

    public static int ZAy(int i7, int i9, float f5) {
        return (int) ((f5 * (i9 - i7)) + i7);
    }

    private static int ed(int i7, int i9) {
        int i10 = i7 / i9;
        return (((i7 ^ i9) >= 0) || i7 % i9 == 0) ? i10 : i10 - 1;
    }

    public static PointF ZAy(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void ZAy(bzE bze, Path path) {
        path.reset();
        PointF pointFZAy = bze.ZAy();
        path.moveTo(pointFZAy.x, pointFZAy.y);
        ZAy.set(pointFZAy.x, pointFZAy.y);
        for (int i7 = 0; i7 < bze.JXf().size(); i7++) {
            com.bytedance.adsdk.ed.JXf.ZAy zAy = bze.JXf().get(i7);
            PointF pointFZAy2 = zAy.ZAy();
            PointF pointFEd = zAy.ed();
            PointF pointFJXf = zAy.JXf();
            PointF pointF = ZAy;
            if (pointFZAy2.equals(pointF) && pointFEd.equals(pointFJXf)) {
                path.lineTo(pointFJXf.x, pointFJXf.y);
            } else {
                path.cubicTo(pointFZAy2.x, pointFZAy2.y, pointFEd.x, pointFEd.y, pointFJXf.x, pointFJXf.y);
            }
            pointF.set(pointFJXf.x, pointFJXf.y);
        }
        if (bze.ed()) {
            path.close();
        }
    }

    public static float ed(float f5, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f5));
    }

    public static float ZAy(float f5, float f10, float f11) {
        return AbstractC3879d.e(f10, f5, f11, f5);
    }

    public static int ZAy(float f5, float f10) {
        return ZAy((int) f5, (int) f10);
    }

    private static int ZAy(int i7, int i9) {
        return i7 - (i9 * ed(i7, i9));
    }

    public static int ZAy(int i7, int i9, int i10) {
        return Math.max(i9, Math.min(i10, i7));
    }
}
