package com.bytedance.adsdk.ed.HFI;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.bytedance.adsdk.ed.ZAy.ZAy.nZD;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public final class HFI {
    private static final ThreadLocal<PathMeasure> ZAy = new ThreadLocal<PathMeasure>() { // from class: com.bytedance.adsdk.ed.HFI.HFI.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };
    private static final ThreadLocal<Path> ed = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.ed.HFI.HFI.2
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<Path> JXf = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.ed.HFI.HFI.3
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final ThreadLocal<float[]> f17129pc = new ThreadLocal<float[]>() { // from class: com.bytedance.adsdk.ed.HFI.HFI.4
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    };
    private static final float ys = (float) (Math.sqrt(2.0d) / 2.0d);

    public static int ZAy(float f5, float f10, float f11, float f12) {
        int i7 = f5 != 0.0f ? (int) (f5 * 527.0f) : 17;
        if (f10 != 0.0f) {
            i7 = (int) (i7 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i7 = (int) (i7 * 31 * f11);
        }
        return f12 != 0.0f ? (int) (i7 * 31 * f12) : i7;
    }

    public static boolean ed(Matrix matrix) {
        float[] fArr = f17129pc.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static boolean ZAy(int i7, int i9, int i10, int i11, int i12, int i13) {
        if (i7 < i11) {
            return false;
        }
        if (i7 > i11) {
            return true;
        }
        if (i9 < i12) {
            return false;
        }
        return i9 > i12 || i10 >= i13;
    }

    public static Path ZAy(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            float f5 = pointF3.x + pointF.x;
            float f10 = pointF.y + pointF3.y;
            float f11 = pointF2.x;
            float f12 = f11 + pointF4.x;
            float f13 = pointF2.y;
            path.cubicTo(f5, f10, f12, f13 + pointF4.y, f11, f13);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void ZAy(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static float ZAy(Matrix matrix) {
        float[] fArr = f17129pc.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f5 = ys;
        fArr[2] = f5;
        fArr[3] = f5;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void ZAy(Path path, nZD nzd) {
        if (nzd == null || nzd.HFI()) {
            return;
        }
        ZAy(path, ((com.bytedance.adsdk.ed.ZAy.ed.pc) nzd.JXf()).JEb() / 100.0f, ((com.bytedance.adsdk.ed.ZAy.ed.pc) nzd.pc()).JEb() / 100.0f, ((com.bytedance.adsdk.ed.ZAy.ed.pc) nzd.ys()).JEb() / 360.0f);
    }

    public static void ZAy(Path path, float f5, float f10, float f11) {
        com.bytedance.adsdk.ed.ys.ZAy("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = ZAy.get();
        Path path2 = ed.get();
        Path path3 = JXf.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f5 == 1.0f && f10 == 0.0f) {
            com.bytedance.adsdk.ed.ys.ed("applyTrimPathIfNeeded");
            return;
        }
        if (length >= 1.0f && Math.abs((f10 - f5) - 1.0f) >= 0.01d) {
            float f12 = f5 * length;
            float f13 = f10 * length;
            float f14 = f11 * length;
            float fMin = Math.min(f12, f13) + f14;
            float fMax = Math.max(f12, f13) + f14;
            if (fMin >= length && fMax >= length) {
                fMin = ys.ZAy(fMin, length);
                fMax = ys.ZAy(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = ys.ZAy(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = ys.ZAy(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                com.bytedance.adsdk.ed.ys.ed("applyTrimPathIfNeeded");
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            com.bytedance.adsdk.ed.ys.ed("applyTrimPathIfNeeded");
            return;
        }
        com.bytedance.adsdk.ed.ys.ed("applyTrimPathIfNeeded");
    }

    public static float ZAy() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float ZAy(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap ZAy(Bitmap bitmap, int i7, int i9) {
        if (bitmap.getWidth() == i7 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i7, i9, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static boolean ZAy(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static void ZAy(Canvas canvas, RectF rectF, Paint paint) {
        ZAy(canvas, rectF, paint, 31);
    }

    public static void ZAy(Canvas canvas, RectF rectF, Paint paint, int i7) {
        com.bytedance.adsdk.ed.ys.ZAy("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        com.bytedance.adsdk.ed.ys.ed("Utils#saveLayer");
    }
}
