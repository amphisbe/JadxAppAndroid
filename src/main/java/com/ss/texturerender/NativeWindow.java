package com.ss.texturerender;

import android.view.Surface;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class NativeWindow {
    private static String TAG = "TR_NativeWindow";
    private static boolean isLibLoaded;
    private long mHandle;
    private Surface mSurface;
    private int mTexType;

    static {
        try {
            try {
                System.loadLibrary("texturerender_native");
            } catch (Exception e2) {
                TextureRenderLog.e(-1, TAG, "load texturerender_native fail,error:" + e2.toString());
            }
        } finally {
            TextureRenderLog.d(-1, TAG, "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public NativeWindow(int i7, Surface surface) {
        this.mSurface = null;
        this.mHandle = 0L;
        if (!isLibLoaded) {
            TextureRenderLog.d(this.mTexType, TAG, "lib not loaded");
            return;
        }
        this.mSurface = surface;
        this.mHandle = nativeSetSurface(surface);
        this.mTexType = i7;
    }

    public static int getFormat(Surface surface) {
        if (isLibLoaded) {
            return nativeGetFormat(surface);
        }
        TextureRenderLog.d(-1, TAG, "lib not loaded");
        return -1;
    }

    private static native int nativeGetFormat(Surface surface);

    private static native int nativeGetHeight(long j);

    private static native int nativeGetSurfaceFormat(long j);

    private static native int nativeGetWidth(long j);

    private static native int nativeReleaseSurface(long j);

    private static native int nativeSetBuffersGeometry(long j, int i7, int i9, int i10);

    private static native long nativeSetSurface(Surface surface);

    public int getHeight() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetHeight(j);
    }

    public int getSurfaceFormat() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetSurfaceFormat(j);
    }

    public int getWidth() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetWidth(j);
    }

    public int releaseWindow() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        int iNativeReleaseSurface = nativeReleaseSurface(j);
        this.mHandle = 0L;
        return iNativeReleaseSurface;
    }

    public int setBuffersGeometry(int i7, int i9, int i10) {
        if (this.mHandle <= 0) {
            return -1;
        }
        int i11 = this.mTexType;
        String str = TAG;
        StringBuilder sbS = AbstractC3879d.s("setBuffersGeometry,w:", i7, ",h:", i9, ",fmt:");
        sbS.append(i10);
        TextureRenderLog.d(i11, str, sbS.toString());
        return nativeSetBuffersGeometry(this.mHandle, i7, i9, i10);
    }
}
