package com.applovin.impl;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f15998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f16000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f16001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f16003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f16004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f16005i = new Object();

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                t6.this.f16003g.run();
                synchronized (t6.this.f16005i) {
                    try {
                        if (t6.this.f16002f) {
                            t6.this.f15999c = System.currentTimeMillis();
                            t6 t6Var = t6.this;
                            t6Var.f16000d = t6Var.f16001e;
                        } else {
                            t6.this.f15998b = null;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (t6.this.f15997a != null) {
                        t6.this.f15997a.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            t6.this.f15997a.O().a("Timer", "Encountered error while executing timed task", th);
                        }
                        t6.this.f15997a.E().a("Timer", "executingTimedTask", th);
                    }
                    synchronized (t6.this.f16005i) {
                        try {
                            if (t6.this.f16002f) {
                                t6.this.f15999c = System.currentTimeMillis();
                                t6 t6Var2 = t6.this;
                                t6Var2.f16000d = t6Var2.f16001e;
                            } else {
                                t6.this.f15998b = null;
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (t6.this.f16005i) {
                        try {
                            if (t6.this.f16002f) {
                                t6.this.f15999c = System.currentTimeMillis();
                                t6 t6Var3 = t6.this;
                                t6Var3.f16000d = t6Var3.f16001e;
                            } else {
                                t6.this.f15998b = null;
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    private t6(com.applovin.impl.sdk.k kVar, Runnable runnable) {
        this.f15997a = kVar;
        this.f16003g = runnable;
    }

    public long c() {
        if (this.f15998b == null) {
            return this.f16000d - this.f16004h;
        }
        return this.f16000d - (System.currentTimeMillis() - this.f15999c);
    }

    public void d() {
        synchronized (this.f16005i) {
            Timer timer = this.f15998b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f16004h = Math.max(1L, System.currentTimeMillis() - this.f15999c);
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f15997a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f15997a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f15997a.O().a("Timer", "Encountered error while pausing timer", th);
                                }
                            }
                        }
                        this.f15998b = null;
                    } finally {
                        this.f15998b = null;
                    }
                }
            }
        }
    }

    public void e() {
        synchronized (this.f16005i) {
            long j = this.f16004h;
            if (j > 0) {
                try {
                    long j9 = this.f16000d - j;
                    this.f16000d = j9;
                    if (j9 < 0) {
                        this.f16000d = 0L;
                    }
                    this.f15998b = new Timer();
                    a(b(), this.f16000d, this.f16002f, this.f16001e);
                    this.f15999c = System.currentTimeMillis();
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f15997a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f15997a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f15997a.O().a("Timer", "Encountered error while resuming timer", th);
                                }
                            }
                        }
                        this.f16004h = 0L;
                    } finally {
                        this.f16004h = 0L;
                    }
                }
            }
        }
    }

    private TimerTask b() {
        return new a();
    }

    public static t6 a(long j, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return a(j, false, kVar, runnable);
    }

    public static t6 a(long j, boolean z3, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        if (j < 0) {
            throw new IllegalArgumentException(N.k(j, "Cannot create a scheduled timer. Invalid fire time passed in: ", "."));
        }
        if (runnable != null) {
            t6 t6Var = new t6(kVar, runnable);
            t6Var.f15999c = System.currentTimeMillis();
            t6Var.f16000d = j;
            t6Var.f16002f = z3;
            t6Var.f16001e = j;
            try {
                t6Var.f15998b = new Timer();
                t6Var.a(t6Var.b(), j, z3, t6Var.f16001e);
            } catch (OutOfMemoryError e2) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("Timer", "Failed to create timer due to OOM error", e2);
                }
            }
            return t6Var;
        }
        throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
    }

    public void a() {
        synchronized (this.f16005i) {
            Timer timer = this.f15998b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f15998b = null;
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f15997a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f15997a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f15997a.O().a("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.f15998b = null;
                    } catch (Throwable th2) {
                        this.f15998b = null;
                        this.f16004h = 0L;
                        throw th2;
                    }
                }
                this.f16004h = 0L;
            }
        }
    }

    private void a(TimerTask timerTask, long j, boolean z3, long j9) {
        if (z3) {
            this.f15998b.schedule(timerTask, j, j9);
        } else {
            this.f15998b.schedule(timerTask, j);
        }
    }
}
