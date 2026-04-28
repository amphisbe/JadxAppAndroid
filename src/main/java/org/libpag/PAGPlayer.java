package org.libpag;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class PAGPlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PAGSurface f35735a = null;
    private long nativeContext = 0;

    static {
        com.bumptech.glide.d.m("ffavc");
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    public PAGPlayer() {
        ThreadPoolExecutor threadPoolExecutor;
        Throwable th;
        nativeSetup();
        AtomicReference atomicReference = hc.e.f32954a;
        if (atomicReference.get() != hc.d.f32950a) {
            return;
        }
        atomicReference.set(hc.d.f32951b);
        try {
            threadPoolExecutor = new ThreadPoolExecutor(2, 4, 1L, TimeUnit.SECONDS, new ArrayBlockingQueue(2));
        } catch (Throwable th2) {
            threadPoolExecutor = null;
            th = th2;
        }
        try {
            threadPoolExecutor.execute(new C7.a(6));
        } catch (Throwable th3) {
            th = th3;
            try {
                th.printStackTrace();
            } finally {
                threadPoolExecutor.shutdown();
            }
        }
    }

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f5, float f10, float f11, float f12, float f13, float f14);

    private native void nativeSetSurface(long j);

    private final native void nativeSetup();

    public native boolean cacheEnabled();

    public native float cacheScale();

    public native long currentFrame();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public boolean flush() {
        return flushAndFenceSync(null);
    }

    public native boolean flushAndFenceSync(long[] jArr);

    public native RectF getBounds(PAGLayer pAGLayer);

    public native PAGComposition getComposition();

    public native PAGLayer[] getLayersUnderPoint(float f5, float f10);

    public native double getProgress();

    public PAGSurface getSurface() {
        return this.f35735a;
    }

    public native boolean hitTestPoint(PAGLayer pAGLayer, float f5, float f10, boolean z3);

    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native float maxFrameRate();

    public native void prepare();

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public native void setCacheEnabled(boolean z3);

    public native void setCacheScale(float f5);

    public native void setComposition(PAGComposition pAGComposition);

    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setMaxFrameRate(float f5);

    public native void setProgress(double d9);

    public native void setScaleMode(int i7);

    public void setSurface(PAGSurface pAGSurface) {
        this.f35735a = pAGSurface;
        if (pAGSurface == null) {
            nativeSetSurface(0L);
        } else {
            nativeSetSurface(pAGSurface.nativeSurface);
        }
    }

    public native void setUseDiskCache(boolean z3);

    public native void setVideoEnabled(boolean z3);

    public native boolean useDiskCache();

    public native boolean videoEnabled();

    public native boolean waitSync(long j);
}
