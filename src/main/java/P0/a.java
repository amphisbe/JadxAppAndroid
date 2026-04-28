package P0;

import A0.A;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A0.g f6177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f6178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Error f6179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RuntimeException f6180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f6181e;

    public final void a(int i7) {
        EGLConfig eGLConfig;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f6177a.getClass();
        A0.g gVar = this.f6177a;
        gVar.getClass();
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new A0.f("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new A0.f("eglInitialize failed");
        }
        gVar.f31c = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, A0.g.f28g, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (!zEglChooseConfig || iArr2[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
            int i9 = A.f7a;
            throw new A0.f(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr));
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(gVar.f31c, eGLConfig, EGL14.EGL_NO_CONTEXT, i7 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext == null) {
            throw new A0.f("eglCreateContext failed");
        }
        gVar.f32d = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = gVar.f31c;
        if (i7 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i7 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new A0.f("eglCreatePbufferSurface failed");
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new A0.f("eglMakeCurrent failed");
        }
        gVar.f33e = eGLSurfaceEglCreatePbufferSurface;
        int[] iArr3 = gVar.f30b;
        GLES20.glGenTextures(1, iArr3, 0);
        int i10 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            Log.e("GlUtil", strValueOf.length() != 0 ? "glError ".concat(strValueOf) : new String("glError "));
            i10 = iGlGetError;
        }
        if (i10 != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i10));
            Log.e("GlUtil", strValueOf2.length() != 0 ? "glError ".concat(strValueOf2) : new String("glError "));
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        gVar.f34f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(gVar);
        SurfaceTexture surfaceTexture2 = this.f6177a.f34f;
        surfaceTexture2.getClass();
        this.f6181e = new b(this, surfaceTexture2, i7 != 0);
    }

    public final void b() {
        this.f6177a.getClass();
        A0.g gVar = this.f6177a;
        gVar.f29a.removeCallbacks(gVar);
        try {
            SurfaceTexture surfaceTexture = gVar.f34f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, gVar.f30b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = gVar.f31c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = gVar.f31c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = gVar.f33e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(gVar.f31c, gVar.f33e);
            }
            EGLContext eGLContext = gVar.f32d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(gVar.f31c, eGLContext);
            }
            if (A.f7a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = gVar.f31c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(gVar.f31c);
            }
            gVar.f31c = null;
            gVar.f32d = null;
            gVar.f33e = null;
            gVar.f34f = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i7 = message.what;
        try {
            if (i7 != 1) {
                if (i7 != 2) {
                    return true;
                }
                try {
                    b();
                } finally {
                    try {
                    } finally {
                    }
                }
                return true;
            }
            try {
                a(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e2) {
                A0.b.j("DummySurface", "Failed to initialize dummy surface", e2);
                this.f6179c = e2;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e10) {
                A0.b.j("DummySurface", "Failed to initialize dummy surface", e10);
                this.f6180d = e10;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
