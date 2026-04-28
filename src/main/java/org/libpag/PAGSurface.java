package org.libpag;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.util.Pair;
import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
public class PAGSurface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Surface f35736a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35737b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35738c = 0;
    long nativeSurface;

    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    private PAGSurface(long j) {
        this.nativeSurface = j;
    }

    public static PAGSurface FromSurface(Surface surface) {
        return FromSurface(surface, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture) {
        return FromSurfaceTexture(surfaceTexture, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromTexture(int i7, int i9, int i10) {
        return FromTexture(i7, i9, i10, false);
    }

    public static PAGSurface FromTextureForAsyncThread(int i7, int i9, int i10) {
        return FromTextureForAsyncThread(i7, i9, i10, false);
    }

    public static PAGSurface MakeOffscreen(int i7, int i9) {
        long jSetupOffscreen = SetupOffscreen(i7, i9);
        if (jSetupOffscreen == 0) {
            return null;
        }
        return new PAGSurface(jSetupOffscreen);
    }

    private static native long SetupFromSurfaceWithGLContext(Surface surface, long j);

    public static native long SetupFromTexture(int i7, int i9, int i10, boolean z3, boolean z7);

    private static native long SetupOffscreen(int i7, int i9);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean clearAll();

    public native boolean copyPixelsTo(Bitmap bitmap);

    public void finalize() {
        nativeFinalize();
    }

    public native void freeCache();

    public native int height();

    public Bitmap makeSnapshot() {
        Pair pairA = a.a(width(), height(), true);
        if (pairA.first == null) {
            return null;
        }
        Object obj = pairA.second;
        if (obj != null) {
            ((HardwareBuffer) obj).close();
        }
        if (copyPixelsTo((Bitmap) pairA.first)) {
            return (Bitmap) pairA.first;
        }
        return null;
    }

    public void release() {
        Surface surface;
        freeCache();
        if (this.f35737b && (surface = this.f35736a) != null) {
            surface.release();
        }
        nativeRelease();
    }

    public native void updateSize();

    public native int width();

    public static PAGSurface FromSurface(Surface surface, EGLContext eGLContext) {
        if (surface == null) {
            return null;
        }
        long jSetupFromSurfaceWithGLContext = SetupFromSurfaceWithGLContext(surface, (eGLContext == null || eGLContext == EGL14.EGL_NO_CONTEXT) ? 0L : eGLContext.getNativeHandle());
        if (jSetupFromSurfaceWithGLContext == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromSurfaceWithGLContext);
        pAGSurface.f35736a = surface;
        return pAGSurface;
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture, EGLContext eGLContext) {
        if (surfaceTexture == null) {
            return null;
        }
        PAGSurface pAGSurfaceFromSurface = FromSurface(new Surface(surfaceTexture), eGLContext);
        if (pAGSurfaceFromSurface != null) {
            pAGSurfaceFromSurface.f35737b = true;
        }
        return pAGSurfaceFromSurface;
    }

    public static PAGSurface FromTexture(int i7, int i9, int i10, boolean z3) {
        long jSetupFromTexture = SetupFromTexture(i7, i9, i10, z3, false);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f35738c = i7;
        return pAGSurface;
    }

    public static PAGSurface FromTextureForAsyncThread(int i7, int i9, int i10, boolean z3) {
        long jSetupFromTexture = SetupFromTexture(i7, i9, i10, z3, true);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f35738c = i7;
        return pAGSurface;
    }
}
