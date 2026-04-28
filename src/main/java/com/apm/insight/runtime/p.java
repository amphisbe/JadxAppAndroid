package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HandlerThread f13330a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Handler f13333d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue<c> f13331b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<Message> f13332c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f13334e = new Object();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!p.this.f13332c.isEmpty()) {
                if (p.this.f13333d != null) {
                    try {
                        p.this.f13333d.sendMessageAtFrontOfQueue((Message) p.this.f13332c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
            while (!p.this.f13331b.isEmpty()) {
                c cVar = (c) p.this.f13331b.poll();
                if (p.this.f13333d != null) {
                    try {
                        p.this.f13333d.sendMessageAtTime(cVar.f13339a, cVar.f13340b);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public class b extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile int f13336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f13337b;

        public b(String str) {
            super(str);
            this.f13336a = 0;
            this.f13337b = false;
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (p.this.f13334e) {
                p.this.f13333d = new Handler();
            }
            p.this.f13333d.post(p.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();
                        if (this.f13336a < 5) {
                            com.apm.insight.c.a();
                            j.a(th, "NPTH_CATCH");
                        } else if (!this.f13337b) {
                            this.f13337b = true;
                            com.apm.insight.c.a();
                            j.a(new RuntimeException(), "NPTH_ERR_MAX");
                        }
                        this.f13336a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Message f13339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f13340b;

        public c(Message message, long j) {
            this.f13339a = message;
            this.f13340b = j;
        }
    }

    static {
        new Object() { // from class: com.apm.insight.runtime.p.1
        };
        new Object() { // from class: com.apm.insight.runtime.p.2
        };
    }

    public p(String str) {
        this.f13330a = new b(str);
    }

    public final void b() {
        this.f13330a.start();
    }

    public final HandlerThread c() {
        return this.f13330a;
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.f13333d, runnable);
    }

    public final Handler a() {
        return this.f13333d;
    }

    private boolean b(Message message, long j) {
        if (this.f13333d == null) {
            synchronized (this.f13334e) {
                try {
                    if (this.f13333d == null) {
                        this.f13331b.add(new c(message, j));
                        return true;
                    }
                } finally {
                }
            }
        }
        try {
            return this.f13333d.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0L);
    }

    public final boolean a(Runnable runnable, long j) {
        return a(b(runnable), j);
    }

    private boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }
}
