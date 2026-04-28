package com.applovin.impl;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class r5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ExecutorService f15397o = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f15399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f15406i;
    private final Map j = new HashMap();
    private final List k = new ArrayList(5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f15407l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15409n;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15410a;

        static {
            int[] iArr = new int[b.values().length];
            f15410a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15410a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15410a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15410a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    public class c implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15417a;

        public class a implements Thread.UncaughtExceptionHandler {
            public a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                com.applovin.impl.sdk.o unused = r5.this.f15399b;
                if (com.applovin.impl.sdk.o.a()) {
                    r5.this.f15399b.a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        public c(String str) {
            this.f15417a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.f15417a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) r5.this.f15398a.a(l4.f14359O)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f15420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f15421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f15422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w4 f15423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f15424e;

        public d(com.applovin.impl.sdk.k kVar, w4 w4Var, b bVar) {
            this.f15420a = kVar;
            this.f15422c = kVar.O();
            this.f15421b = w4Var.c();
            this.f15423d = w4Var;
            this.f15424e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1104k0.a();
                if (!this.f15420a.E0() || this.f15423d.d()) {
                    ScheduledFuture scheduledFutureB = this.f15423d.b(Thread.currentThread(), ((Long) this.f15420a.a(l4.f14604w)).longValue());
                    this.f15423d.run();
                    if (scheduledFutureB != null) {
                        scheduledFutureB.cancel(false);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f15422c.d(this.f15421b, "Task re-scheduled...");
                    }
                    this.f15420a.q0().a(this.f15423d, this.f15424e, 2000L);
                }
            } catch (Throwable th) {
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f15422c.a(this.f15421b, "Task failed execution", th);
                    }
                    this.f15423d.a(th);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f15422c.d(this.f15421b, this.f15424e + " queue finished task " + this.f15423d.c());
                    }
                } finally {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f15422c.d(this.f15421b, this.f15424e + " queue finished task " + this.f15423d.c());
                    }
                }
            }
        }
    }

    public r5(com.applovin.impl.sdk.k kVar) {
        this.f15398a = kVar;
        this.f15399b = kVar.O();
        this.f15409n = ((Boolean) kVar.a(l4.f14380R)).booleanValue();
        this.f15400c = a("auxiliary_operations", ((Integer) kVar.a(l4.f14348M)).intValue());
        this.f15401d = a("shared_thread_pool", ((Integer) kVar.a(l4.f14341L)).intValue());
        this.f15402e = a("core", ((Integer) kVar.a(l4.f14386S)).intValue());
        this.f15404g = a("caching", ((Integer) kVar.a(l4.f14392T)).intValue());
        this.f15405h = a("mediation", ((Integer) kVar.a(l4.f14399U)).intValue());
        this.f15403f = a("timeout", ((Integer) kVar.a(l4.f14406V)).intValue());
        this.f15406i = a("other", ((Integer) kVar.a(l4.f14413W)).intValue());
    }

    public Executor c() {
        return this.f15409n ? this.f15402e : this.f15401d;
    }

    public boolean d() {
        return this.f15408m;
    }

    public void e() {
        synchronized (this.f15407l) {
            try {
                this.f15408m = true;
                for (d dVar : this.k) {
                    a(dVar.f15423d, dVar.f15424e);
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        synchronized (this.f15407l) {
            this.f15408m = false;
        }
    }

    public void a(w4 w4Var, b bVar) {
        a(w4Var, bVar, 0L);
    }

    public void a(w4 w4Var, b bVar, long j) {
        a(w4Var, bVar, j, false);
    }

    public ScheduledFuture b(w4 w4Var, b bVar, long j) {
        if (this.f15409n) {
            return a(new d(this.f15398a, w4Var, bVar)).schedule(w4Var, j, TimeUnit.MILLISECONDS);
        }
        return this.f15400c.schedule(w4Var, j, TimeUnit.MILLISECONDS);
    }

    public void a(w4 w4Var, b bVar, long j, boolean z3) {
        if (w4Var == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j >= 0) {
            d dVar = new d(this.f15398a, w4Var, bVar);
            if (!b(dVar)) {
                a(dVar, j, z3);
                return;
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15399b.d(w4Var.c(), "Task execution delayed until after init");
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(Z1.a.f(j, "Invalid delay (millis) specified: "));
    }

    public ExecutorService b() {
        return this.f15409n ? this.f15404g : f15397o;
    }

    private boolean b(d dVar) {
        if (dVar.f15423d.d()) {
            return false;
        }
        synchronized (this.f15407l) {
            try {
                if (this.f15408m) {
                    return false;
                }
                this.k.add(dVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Runnable runnable, b bVar) {
        if (this.f15409n) {
            com.applovin.impl.sdk.k kVar = this.f15398a;
            d dVar = new d(kVar, new f6(kVar, "auxiliaryOperation", runnable), bVar);
            a(dVar).submit(dVar);
            return;
        }
        this.f15400c.submit(runnable);
    }

    public ExecutorService a() {
        return this.f15409n ? this.f15406i : this.f15400c;
    }

    public void a(w4 w4Var) {
        if (w4Var != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f15409n ? this.f15402e : this.f15401d;
            try {
                if (a7.h()) {
                    scheduledThreadPoolExecutor.submit(new d(this.f15398a, w4Var, b.CORE));
                    return;
                }
                ScheduledFuture scheduledFutureB = w4Var.b(Thread.currentThread(), ((Long) this.f15398a.a(l4.f14604w)).longValue());
                w4Var.run();
                if (scheduledFutureB != null) {
                    scheduledFutureB.cancel(false);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15399b.a(w4Var.c(), "Task failed execution", th);
                }
                w4Var.a(th);
                return;
            }
        }
        throw new IllegalArgumentException("No task specified");
    }

    public void a(w4 w4Var, a3 a3Var) {
        String strB = a3Var.b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = (ScheduledThreadPoolExecutor) this.j.get(strB);
        if (scheduledThreadPoolExecutorA == null) {
            scheduledThreadPoolExecutorA = a(strB, 1);
            this.j.put(strB, scheduledThreadPoolExecutorA);
        }
        scheduledThreadPoolExecutorA.submit(new d(this.f15398a, w4Var, b.MEDIATION));
    }

    private void a(d dVar, long j, boolean z3) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = this.f15409n ? a(dVar) : this.f15401d;
        if (j <= 0) {
            scheduledThreadPoolExecutorA.submit(dVar);
        } else if (z3) {
            C1088c0.a(j, this.f15398a, new E(2, scheduledThreadPoolExecutorA, dVar));
        } else {
            scheduledThreadPoolExecutorA.schedule(dVar, j, TimeUnit.MILLISECONDS);
        }
    }

    private ScheduledThreadPoolExecutor a(d dVar) {
        int i7 = a.f15410a[dVar.f15424e.ordinal()];
        if (i7 == 1) {
            return this.f15402e;
        }
        if (i7 == 2) {
            return this.f15404g;
        }
        if (i7 == 3) {
            return this.f15405h;
        }
        if (i7 != 4) {
            return this.f15406i;
        }
        return this.f15403f;
    }

    private ScheduledThreadPoolExecutor a(String str, int i7) {
        return new ScheduledThreadPoolExecutor(i7, new c(str));
    }
}
