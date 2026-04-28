package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f28991a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.mbridge.msdk.tracker.network.b f28996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f28997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f28998h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f28992b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<t<?>> f28993c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<t<?>> f28994d = new PriorityBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c> f28999i = new ArrayList();
    private boolean j = false;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "NetworkDispatcher");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new n(u.this.f28994d, u.this.f28997g, u.this.f28996f, u.this.f28998h).run();
            } catch (Throwable unused) {
            }
        }
    }

    public interface c {
        void a(t<?> tVar, int i7);
    }

    public u(m mVar, w wVar, int i7, com.mbridge.msdk.tracker.network.b bVar) {
        this.f28995e = i7;
        this.f28996f = bVar;
        this.f28997g = mVar;
        this.f28998h = wVar;
    }

    private void a(int i7) {
        if (this.f28991a != null) {
            return;
        }
        try {
            b(i7);
        } catch (Throwable unused) {
            try {
                b(5);
            } catch (Exception unused2) {
                this.f28991a = null;
            }
        }
    }

    public void b() {
        if (!this.j || this.f28991a == null) {
            a(this.f28995e);
            this.j = true;
        }
    }

    public <T> void c(t<T> tVar) {
        synchronized (this.f28993c) {
            this.f28993c.remove(tVar);
        }
        a(tVar, 5);
    }

    public <T> void d(t<T> tVar) {
        this.f28994d.add(tVar);
    }

    private void b(int i7) {
        this.f28991a = new ThreadPoolExecutor(i7, i7, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public int a() {
        return this.f28992b.incrementAndGet();
    }

    public <T> void b(t<T> tVar) {
        d(tVar);
    }

    public <T> t<T> a(t<T> tVar) {
        tVar.a(this);
        synchronized (this.f28993c) {
            this.f28993c.add(tVar);
        }
        tVar.b(a());
        tVar.a("add-to-queue");
        a(tVar, 0);
        b(tVar);
        if (this.f28991a == null) {
            a(this.f28995e);
        }
        if (!this.f28991a.isShutdown()) {
            this.f28991a.execute(new b());
        }
        return tVar;
    }

    public void a(t<?> tVar, int i7) {
        synchronized (this.f28999i) {
            try {
                Iterator<c> it = this.f28999i.iterator();
                while (it.hasNext()) {
                    it.next().a(tVar, i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
