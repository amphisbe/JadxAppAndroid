package com.ss.texturerender;

import android.opengl.GLES20;
import android.opengl.GLUtils;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class TexGLUtils {
    private static final String LOG_TAG = "GLUtils";

    public static int checkGLError(int i7, String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sbC = AbstractC4428f.c(str, ": gl error = ");
            sbC.append(GLUtils.getEGLErrorString(iGlGetError));
            TextureRenderLog.e(i7, LOG_TAG, sbC.toString());
        }
        return iGlGetError;
    }

    public static int createFbo() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        checkGLError(-1, "createFbo");
        return iArr[0];
    }

    public static void deleteFbo(int i7) {
        if (i7 > 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
        }
    }

    public static void deleteTexture(int i7) {
        if (i7 > 0) {
            GLES20.glDeleteTextures(1, new int[]{i7}, 0);
        }
    }

    public static int genTexture(int i7) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        checkGLError(-1, "glGenTextures");
        int i9 = iArr[0];
        if (i9 != 0) {
            GLES20.glBindTexture(i7, i9);
            GLES20.glTexParameteri(i7, 10242, 33071);
            GLES20.glTexParameteri(i7, 10243, 33071);
            GLES20.glTexParameteri(i7, 10241, 9729);
            GLES20.glTexParameteri(i7, 10240, 9729);
        }
        return iArr[0];
    }

    public static String texTargetToString(int i7) {
        return i7 == 36197 ? "texture_oes" : i7 == 3553 ? "texture_2d" : Integer.toString(i7);
    }

    public static int genTexture(int i7, int i9) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        checkGLError(-1, "glGenTextures");
        int i10 = iArr[0];
        if (i10 != 0) {
            GLES20.glBindTexture(i7, i10);
            GLES20.glTexParameteri(i7, 10242, 33071);
            GLES20.glTexParameteri(i7, 10243, 33071);
            GLES20.glTexParameteri(i7, 10241, i9);
            GLES20.glTexParameteri(i7, 10240, i9);
        }
        return iArr[0];
    }
}
