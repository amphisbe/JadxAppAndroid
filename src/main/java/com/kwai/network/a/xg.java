package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class xg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathMeasure f23699a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f23700b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f23701c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f23702d = new float[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f23703e = (float) Math.sqrt(2.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f23704f = -1.0f;

    public static float a() {
        if (f23704f == -1.0f) {
            f23704f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f23704f;
    }

    public static float a(Matrix matrix) {
        float[] fArr = f23702d;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f5 = f23703e;
        fArr[2] = f5;
        fArr[3] = f5;
        matrix.mapPoints(fArr);
        return ((float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1])) / 2.0f;
    }

    public static int a(float f5, float f10, float f11, float f12) {
        int i7 = f5 != 0.0f ? (int) (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER * f5) : 17;
        if (f10 != 0.0f) {
            i7 = (int) (i7 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i7 = (int) (i7 * 31 * f11);
        }
        return f12 != 0.0f ? (int) (i7 * 31 * f12) : i7;
    }

    public static Path a(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f5 = pointF3.x + pointF.x;
            float f10 = pointF.y + pointF3.y;
            float f11 = pointF2.x;
            float f12 = f11 + pointF4.x;
            float f13 = pointF2.y;
            path.cubicTo(f5, f10, f12, f13 + pointF4.y, f11, f13);
        }
        return path;
    }

    public static void a(Path path, float f5, float f10, float f11) {
        kc.a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f23699a;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f5 == 1.0f && f10 == 0.0f) {
            kc.c("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f10 - f5) - 1.0f) < 0.01d) {
            kc.c("applyTrimPathIfNeeded");
            return;
        }
        float f12 = f5 * length;
        float f13 = f10 * length;
        float f14 = f11 * length;
        float fMin = Math.min(f12, f13) + f14;
        float fMax = Math.max(f12, f13) + f14;
        if (fMin >= length && fMax >= length) {
            fMin = u8.a(fMin, length);
            fMax = u8.a(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = u8.a(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = u8.a(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
        } else {
            if (fMin >= fMax) {
                fMin -= length;
            }
            Path path2 = f23700b;
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                Path path3 = f23701c;
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                Path path4 = f23701c;
                path4.reset();
                pathMeasure.getSegment(fMin + length, length, path4, true);
                path2.addPath(path4);
            }
            path.set(path2);
        }
        kc.c("applyTrimPathIfNeeded");
    }

    public static void a(Path path, @Nullable pd pdVar) {
        if (pdVar == null) {
            return;
        }
        a(path, pdVar.f23024d.f().floatValue() / 100.0f, pdVar.f23025e.f().floatValue() / 100.0f, pdVar.f23026f.f().floatValue() / 360.0f);
    }
}
