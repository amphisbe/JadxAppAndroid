package p0;

import A0.z;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import d6.w;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n6.C4034b;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: p0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4184m implements InterfaceC4178g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A5.e f35794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4034b f35795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f35797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f35798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f35799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.facebook.appevents.i f35800h;

    public C4184m(Context context, A5.e eVar) {
        C4034b c4034b = C4185n.f35801d;
        this.f35796d = new Object();
        L.f.d(context, "Context cannot be null");
        this.f35793a = context.getApplicationContext();
        this.f35794b = eVar;
        this.f35795c = c4034b;
    }

    @Override // p0.InterfaceC4178g
    public final void a(com.facebook.appevents.i iVar) {
        synchronized (this.f35796d) {
            this.f35800h = iVar;
        }
        synchronized (this.f35796d) {
            try {
                if (this.f35800h == null) {
                    return;
                }
                if (this.f35798f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new z("emojiCompat", 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f35799g = threadPoolExecutor;
                    this.f35798f = threadPoolExecutor;
                }
                this.f35798f.execute(new w(this, 1));
            } finally {
            }
        }
    }

    public final void b() {
        synchronized (this.f35796d) {
            try {
                this.f35800h = null;
                Handler handler = this.f35797e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f35797e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f35799g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f35798f = null;
                this.f35799g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final J.g c() {
        try {
            C4034b c4034b = this.f35795c;
            Context context = this.f35793a;
            A5.e eVar = this.f35794b;
            c4034b.getClass();
            A0.o oVarA = J.b.a(context, eVar);
            int i7 = oVarA.f52b;
            if (i7 != 0) {
                throw new RuntimeException(AbstractC4549a.e(i7, "fetchFonts failed (", ")"));
            }
            J.g[] gVarArr = (J.g[]) oVarA.f53c;
            if (gVarArr == null || gVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return gVarArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }
}
