package P0;

import A0.A;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import com.adjust.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f6183e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6186c;

    public b(a aVar, SurfaceTexture surfaceTexture, boolean z3) {
        super(surfaceTexture);
        this.f6185b = aVar;
        this.f6184a = z3;
    }

    public static int a(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i7 = A.f7a;
        if (i7 >= 24 && ((i7 >= 26 || !(Constants.REFERRER_API_SAMSUNG.equals(A.f9c) || "XT1650".equals(A.f10d))) && ((i7 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return (i7 >= 17 && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f6183e) {
                f6182d = a(context);
                f6183e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6182d != 0;
    }

    public static b c(Context context, boolean z3) {
        boolean z7 = false;
        A0.b.g(!z3 || b(context));
        a aVar = new a("ExoPlayer:DummySurface");
        int i7 = z3 ? f6182d : 0;
        aVar.start();
        Handler handler = new Handler(aVar.getLooper(), aVar);
        aVar.f6178b = handler;
        aVar.f6177a = new A0.g(handler);
        synchronized (aVar) {
            aVar.f6178b.obtainMessage(1, i7, 0).sendToTarget();
            while (aVar.f6181e == null && aVar.f6180d == null && aVar.f6179c == null) {
                try {
                    aVar.wait();
                } catch (InterruptedException unused) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = aVar.f6180d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = aVar.f6179c;
        if (error != null) {
            throw error;
        }
        b bVar = aVar.f6181e;
        bVar.getClass();
        return bVar;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f6185b) {
            try {
                if (!this.f6186c) {
                    a aVar = this.f6185b;
                    aVar.f6178b.getClass();
                    aVar.f6178b.sendEmptyMessage(2);
                    this.f6186c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
