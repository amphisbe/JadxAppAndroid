package com.ss.texturerender.base;

import android.hardware.HardwareBuffer;
import android.opengl.EGLDisplay;
import com.ss.texturerender.TextureRenderLog;

/* JADX INFO: loaded from: classes3.dex */
public class EGLExt {
    private static boolean isLibLoaded;

    static {
        try {
            try {
                System.loadLibrary("texturerender_native");
            } catch (Exception e2) {
                TextureRenderLog.e(-1, "EGLExt", "load texturerender_native fail,error:" + e2.toString());
            }
        } finally {
            TextureRenderLog.d(-1, "EGLExt", "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public static int bindHardwareBufferToTexture(EGLDisplay eGLDisplay, HardwareBuffer hardwareBuffer, int i7, int i9) {
        if (eGLDisplay == null || hardwareBuffer == null || i7 == 0 || !isLibLoaded) {
            return -1;
        }
        return nBindHardwareBufferToTexture(eGLDisplay.getNativeHandle(), hardwareBuffer, i7, i9);
    }

    private static native int nBindHardwareBufferToTexture(long j, HardwareBuffer hardwareBuffer, int i7, int i9);
}
