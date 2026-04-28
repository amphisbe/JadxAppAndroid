package C6;

import A0.p;
import A5.e;
import Za.J;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l5.C3844a;
import l5.f;
import v6.C4526a;
import v6.x;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f971i;
    public int j;
    public long k;

    public d(e eVar, D6.c cVar, J j) {
        double d9 = cVar.f1483d;
        long j9 = ((long) cVar.f1485f) * 1000;
        this.f963a = d9;
        this.f964b = cVar.f1484e;
        this.f965c = j9;
        this.f970h = eVar;
        this.f971i = j;
        this.f966d = SystemClock.elapsedRealtime();
        int i7 = (int) d9;
        this.f967e = i7;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i7);
        this.f968f = arrayBlockingQueue;
        this.f969g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.k = 0L;
    }

    public final int a() {
        if (this.k == 0) {
            this.k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.k) / this.f965c);
        int iMin = this.f968f.size() == this.f967e ? Math.min(100, this.j + iCurrentTimeMillis) : Math.max(0, this.j - iCurrentTimeMillis);
        if (this.j != iMin) {
            this.j = iMin;
            this.k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(final C4526a c4526a, final TaskCompletionSource taskCompletionSource) {
        String str = "Sending report through Google DataTransport: " + c4526a.f38209b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        final boolean z3 = SystemClock.elapsedRealtime() - this.f966d < 2000;
        this.f970h.y(new C3844a(c4526a.f38208a, l5.c.f34144c), new f() { // from class: C6.b
            @Override // l5.f
            public final void b(Exception exc) throws Throwable {
                d dVar = this.f955a;
                dVar.getClass();
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if (exc != null) {
                    taskCompletionSource2.trySetException(exc);
                    return;
                }
                if (z3) {
                    boolean z7 = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new p(2, dVar, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = x.f38306a;
                    boolean z10 = false;
                    try {
                        long nanos = timeUnit.toNanos(2L);
                        long jNanoTime = System.nanoTime() + nanos;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (InterruptedException unused) {
                                    nanos = jNanoTime - System.nanoTime();
                                    z10 = true;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (z7) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z10) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z7 = z10;
                    }
                }
                taskCompletionSource2.trySetResult(c4526a);
            }
        });
    }
}
