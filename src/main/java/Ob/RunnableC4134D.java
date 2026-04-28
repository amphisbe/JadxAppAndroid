package ob;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4134D extends V implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RunnableC4134D f35569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f35570i;

    static {
        Long l9;
        RunnableC4134D runnableC4134D = new RunnableC4134D();
        f35569h = runnableC4134D;
        runnableC4134D.p(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l9 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l9 = 1000L;
        }
        f35570i = timeUnit.toNanos(l9.longValue());
    }

    public final synchronized void Q() {
        int i7 = debugStatus;
        if (i7 == 2 || i7 == 3) {
            debugStatus = 3;
            V.f35597e.set(this, null);
            V.f35598f.set(this, null);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @Override // ob.V, ob.H
    public final O e(long j, Runnable runnable, N9.i iVar) {
        long jL = AbstractC4133C.l(j);
        if (jL >= 4611686018427387903L) {
            return u0.f35660a;
        }
        long jNanoTime = System.nanoTime();
        S s3 = new S(runnable, jL + jNanoTime);
        P(jNanoTime, s3);
        return s3;
    }

    @Override // ob.W
    public final Thread n() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(f35569h.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zK;
        A0.f35550a.set(this);
        try {
            synchronized (this) {
                int i7 = debugStatus;
                if (i7 == 2 || i7 == 3) {
                    if (zK) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jS = s();
                    if (jS == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f35570i + jNanoTime;
                        }
                        long j9 = j - jNanoTime;
                        if (j9 <= 0) {
                            _thread = null;
                            Q();
                            if (K()) {
                                return;
                            }
                            n();
                            return;
                        }
                        if (jS > j9) {
                            jS = j9;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jS > 0) {
                        int i9 = debugStatus;
                        if (i9 == 2 || i9 == 3) {
                            _thread = null;
                            Q();
                            if (K()) {
                                return;
                            }
                            n();
                            return;
                        }
                        LockSupport.parkNanos(this, jS);
                    }
                }
            }
        } finally {
            _thread = null;
            Q();
            if (!K()) {
                n();
            }
        }
    }

    @Override // ob.V, ob.W
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // ob.W
    public final void w(long j, T t10) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // ob.V
    public final void y(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.y(runnable);
    }
}
