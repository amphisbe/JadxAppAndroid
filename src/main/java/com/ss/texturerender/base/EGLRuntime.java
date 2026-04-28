package com.ss.texturerender.base;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.text.TextUtils;
import android.view.Surface;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public class EGLRuntime {
    private static String LOG_TAG = "TR_EGLRuntime";
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public EGLSurface eglDummySurface;
    protected long mDrawingObjectId;
    private ErrorCallback mErrorCallback;
    protected volatile EGLConfig mSharedEglConfig;
    protected volatile EGLContext mSharedEglContext;
    private int mTexType;
    private int mIsSupport2020PQ = -1;
    private boolean mUseGL3 = false;
    private int mBitDepth = 8;

    public interface ErrorCallback {
        void onError(EGLRuntime eGLRuntime, int i7, String str);
    }

    public EGLRuntime(int i7, ErrorCallback errorCallback) {
        this.mTexType = i7;
        this.mErrorCallback = errorCallback;
    }

    private EGLConfig chooseEglConfig() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[][] iArr2 = {getRGB10Attributes(), getRGB888Attributes(), getRGB565Attributes()};
        for (int i7 = this.mBitDepth > 8 ? 0 : 1; i7 < 3; i7++) {
            if (EGL14.eglChooseConfig(this.eglDisplay, iArr2[i7], 0, eGLConfigArr, 0, 1, iArr, 0) && iArr[0] > 0) {
                TextureRenderLog.d(this.mTexType, LOG_TAG, this + ",chooseConfig:" + Arrays.toString(iArr2[i7]));
                return eGLConfigArr[0];
            }
        }
        notifyEGLError(0, "eglChooseConfig failed");
        return null;
    }

    private EGLContext createContext(EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        int[] iArr;
        if (this.mTexType == 1 && this.mUseGL3 && isSupportGL3()) {
            iArr = new int[]{12440, 3, 12344};
            TextureRenderLog.i(this.mTexType, LOG_TAG, "use GL3");
        } else {
            iArr = new int[]{12440, 2, 12344};
            TextureRenderLog.i(this.mTexType, LOG_TAG, "use GL2");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            notifyEGLError(0, "eglcreateContext failed");
        }
        return eGLContextEglCreateContext;
    }

    private EGLDisplay getDefaultDisplay() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            notifyEGLError(0, "egl get display failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        notifyEGLError(0, "eglInitialize failed");
        return null;
    }

    private int[] getRGB10Attributes() {
        return new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, TextureRenderKeys.EGL_COLOR_COMPONENT_TYPE_EXT, TextureRenderKeys.EGL_COLOR_COMPONENT_TYPE_FIXED_EXT, 12344};
    }

    private int[] getRGB565Attributes() {
        return new int[]{12352, 4, 12324, 5, 12323, 6, 12322, 5, 12344};
    }

    private int[] getRGB888Attributes() {
        return new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344};
    }

    private boolean isSupportGL3() {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        try {
            Context context = TextureRenderManager.getManager().getContext();
            if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null) {
                z = deviceConfigurationInfo.reqGlEsVersion >= 196608;
                TextureRenderLog.i(this.mTexType, LOG_TAG, "gles version: " + deviceConfigurationInfo.reqGlEsVersion + ", isSupportGL3: " + z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return z;
    }

    private void notifyEGLError(int i7, String str) {
        ErrorCallback errorCallback = this.mErrorCallback;
        if (errorCallback != null) {
            errorCallback.onError(this, i7, str);
        }
    }

    public int clearSurface(Surface surface) {
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        try {
            TextureRenderLog.i(this.mTexType, LOG_TAG, this + ",create window surface from " + surface);
            eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, surface, new int[]{12344}, 0);
        } catch (Exception unused) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "create current exception failed");
        }
        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "create window surface failed" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
            return 0;
        }
        if (!EGL14.eglMakeCurrent(this.eglDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.eglContext)) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "make current failed = " + eGLSurfaceEglCreateWindowSurface);
            return 0;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        EGL14.eglSwapBuffers(this.eglDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglDummySurface;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
        EGL14.eglDestroySurface(this.eglDisplay, eGLSurfaceEglCreateWindowSurface);
        return 0;
    }

    public void deinitEGL() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return;
        }
        try {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.eglDummySurface;
            if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.eglDisplay, eGLSurface2);
                this.eglDummySurface = EGL14.EGL_NO_SURFACE;
            }
            EGLContext eGLContext = this.eglContext;
            if (eGLContext != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(this.eglDisplay, eGLContext);
                this.eglContext = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglTerminate(this.eglDisplay);
            this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        } catch (Exception unused) {
        }
        TextureRenderLog.i(this.mTexType, LOG_TAG, this + "OpenGL deinit OK.");
    }

    public long getDrawingObjectId() {
        return this.mDrawingObjectId;
    }

    public int initEGL() {
        EGLDisplay defaultDisplay = getDefaultDisplay();
        this.eglDisplay = defaultDisplay;
        if (defaultDisplay == null) {
            return -1;
        }
        if (this.mSharedEglConfig != null) {
            this.eglConfig = this.mSharedEglConfig;
        } else {
            this.eglConfig = chooseEglConfig();
        }
        if (this.eglConfig == null) {
            return -1;
        }
        if (this.mSharedEglContext != null) {
            this.eglContext = EGL14.eglCreateContext(this.eglDisplay, this.mSharedEglConfig, this.mSharedEglContext, new int[]{12440, 3, 12344}, 0);
        } else {
            this.eglContext = createContext(this.eglDisplay, this.eglConfig);
        }
        if (this.eglContext == EGL14.EGL_NO_CONTEXT) {
            return -1;
        }
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        this.eglDummySurface = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            try {
                if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                    notifyEGLError(0, "create eglCreatePbufferSurface failed");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                notifyEGLError(0, "create dummy env failed");
                return -1;
            }
        } else {
            notifyEGLError(0, "create eglCreatePbufferSurface failed");
        }
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglDummySurface;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext)) {
            notifyEGLError(0, "eglMakeCurrent failed");
        }
        return 0;
    }

    public boolean isCurrentObject(long j) {
        return this.mDrawingObjectId == j;
    }

    public int isSupportBt2020PQ() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay == null) {
            return -1;
        }
        int i7 = this.mIsSupport2020PQ;
        if (i7 >= 0) {
            return i7;
        }
        String strEglQueryString = EGL14.eglQueryString(eGLDisplay, 12373);
        if (TextUtils.isEmpty(strEglQueryString) || !strEglQueryString.contains("EGL_EXT_gl_colorspace_bt2020_pq")) {
            this.mIsSupport2020PQ = 0;
        } else {
            this.mIsSupport2020PQ = 1;
        }
        return this.mIsSupport2020PQ;
    }

    public void setBitDepth(int i7) {
        this.mBitDepth = i7;
    }

    public void setDrawingObjectId(long j) {
        this.mDrawingObjectId = j;
        TextureRenderLog.d(this.mTexType, LOG_TAG, "setDrawingObjectId:" + this.mDrawingObjectId);
    }

    public void setUseGL3(boolean z3) {
        this.mUseGL3 = z3;
    }

    public EGLRuntime(int i7, ErrorCallback errorCallback, EGLContext eGLContext, EGLConfig eGLConfig) {
        this.mTexType = i7;
        this.mErrorCallback = errorCallback;
        this.mSharedEglContext = eGLContext;
        this.mSharedEglConfig = eGLConfig;
    }
}
