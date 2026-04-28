package androidx.loader.content;

import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ThreadPoolExecutor f10197i;
    public static k j;
    public static volatile ThreadPoolExecutor k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.j f10198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f10199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10200c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f10201d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f10202e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CountDownLatch f10203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f10205h;

    static {
        h hVar = new h();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), hVar);
        f10197i = threadPoolExecutor;
        k = threadPoolExecutor;
    }

    public a(b bVar) {
        this.f10205h = bVar;
        J4.j jVar = new J4.j(this, 2);
        this.f10198a = jVar;
        this.f10199b = new i(this, jVar);
        this.f10203f = new CountDownLatch(1);
    }

    public final void a(Object obj) {
        k kVar;
        synchronized (a.class) {
            try {
                if (j == null) {
                    j = new k(Looper.getMainLooper());
                }
                kVar = j;
            } catch (Throwable th) {
                throw th;
            }
        }
        kVar.obtainMessage(1, new j(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10204g = false;
        this.f10205h.executePendingTask();
    }
}
