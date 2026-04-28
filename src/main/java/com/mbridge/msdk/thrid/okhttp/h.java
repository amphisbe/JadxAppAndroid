package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.connection.g;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Executor f28205g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp ConnectionPool", true));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ boolean f28206h = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f28209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Deque<com.mbridge.msdk.thrid.okhttp.internal.connection.c> f28210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.connection.d f28211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f28212f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long jA = h.this.a(System.nanoTime());
                if (jA == -1) {
                    return;
                }
                if (jA > 0) {
                    long j = jA / 1000000;
                    long j9 = jA - (1000000 * j);
                    synchronized (h.this) {
                        try {
                            h.this.wait(j, (int) j9);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    public h() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.c a(com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, a0 a0Var) {
        if (!f28206h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar : this.f28210d) {
            if (cVar.a(aVar, a0Var)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    public void b(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
        if (!f28206h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f28212f) {
            this.f28212f = true;
            f28205g.execute(this.f28209c);
        }
        this.f28210d.add(cVar);
    }

    public h(int i7, long j, TimeUnit timeUnit) {
        this.f28209c = new a();
        this.f28210d = new ArrayDeque();
        this.f28211e = new com.mbridge.msdk.thrid.okhttp.internal.connection.d();
        this.f28207a = i7;
        this.f28208b = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "keepAliveDuration <= 0: "));
        }
    }

    public Socket a(com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar) {
        if (!f28206h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar : this.f28210d) {
            if (cVar.a(aVar, null) && cVar.f() && cVar != gVar.c()) {
                return gVar.b(cVar);
            }
        }
        return null;
    }

    public boolean a(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
        if (!f28206h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!cVar.k && this.f28207a != 0) {
            notifyAll();
            return false;
        }
        this.f28210d.remove(cVar);
        return true;
    }

    public long a(long j) {
        synchronized (this) {
            try {
                com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar = null;
                long j9 = Long.MIN_VALUE;
                int i7 = 0;
                int i9 = 0;
                for (com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2 : this.f28210d) {
                    if (a(cVar2, j) > 0) {
                        i9++;
                    } else {
                        i7++;
                        long j10 = j - cVar2.f28276o;
                        if (j10 > j9) {
                            cVar = cVar2;
                            j9 = j10;
                        }
                    }
                }
                long j11 = this.f28208b;
                if (j9 < j11 && i7 <= this.f28207a) {
                    if (i7 > 0) {
                        return j11 - j9;
                    }
                    if (i9 > 0) {
                        return j11;
                    }
                    this.f28212f = false;
                    return -1L;
                }
                this.f28210d.remove(cVar);
                com.mbridge.msdk.thrid.okhttp.internal.c.a(cVar.g());
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int a(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar, long j) {
        List<Reference<com.mbridge.msdk.thrid.okhttp.internal.connection.g>> list = cVar.f28275n;
        int i7 = 0;
        while (i7 < list.size()) {
            Reference<com.mbridge.msdk.thrid.okhttp.internal.connection.g> reference = list.get(i7);
            if (reference.get() != null) {
                i7++;
            } else {
                com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("A connection to " + cVar.c().a().k() + " was leaked. Did you forget to close a response body?", ((g.a) reference).f28303a);
                list.remove(i7);
                cVar.k = true;
                if (list.isEmpty()) {
                    cVar.f28276o = j - this.f28208b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
