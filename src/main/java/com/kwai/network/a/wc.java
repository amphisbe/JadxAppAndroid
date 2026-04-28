package com.kwai.network.a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class wc<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Executor f23628g = w6.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Thread f23629a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FutureTask<uc<T>> f23633e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<rc<T>> f23630b = new LinkedHashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<rc<Throwable>> f23631c = new LinkedHashSet(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f23632d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile uc<T> f23634f = null;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f23635a;

        public a(String str) {
            super(str);
            this.f23635a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!isInterrupted() && !this.f23635a) {
                if (wc.this.f23633e.isDone()) {
                    try {
                        wc wcVar = wc.this;
                        wcVar.a(wcVar.f23633e.get());
                    } catch (InterruptedException | ExecutionException e2) {
                        wc.this.a(new uc<>(e2));
                    }
                    this.f23635a = true;
                    wc.this.b();
                }
            }
        }
    }

    public wc(Callable<uc<T>> callable, boolean z3) {
        FutureTask<uc<T>> futureTask = new FutureTask<>(callable);
        this.f23633e = futureTask;
        if (!z3) {
            f23628g.execute(futureTask);
            a();
        } else {
            try {
                a(callable.call());
            } catch (Throwable th) {
                a(new uc<>(th));
            }
        }
    }

    public synchronized wc<T> a(rc<Throwable> rcVar) {
        try {
            if (this.f23634f != null && this.f23634f.f23392b != null) {
                rcVar.a(this.f23634f.f23392b);
            }
            this.f23631c.add(rcVar);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized wc<T> b(rc<T> rcVar) {
        try {
            if (this.f23634f != null && this.f23634f.f23391a != null) {
                rcVar.a(this.f23634f.f23391a);
            }
            this.f23630b.add(rcVar);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized wc<T> c(rc<Throwable> rcVar) {
        this.f23631c.remove(rcVar);
        b();
        return this;
    }

    public synchronized wc<T> d(rc<T> rcVar) {
        this.f23630b.remove(rcVar);
        b();
        return this;
    }

    public final void a(@Nullable uc<T> ucVar) {
        if (this.f23634f == null) {
            this.f23634f = ucVar;
            this.f23632d.post(new vc(this));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public final synchronized void b() {
        try {
            Thread thread = this.f23629a;
            if (thread == null || !thread.isAlive()) {
                return;
            }
            if (this.f23630b.isEmpty() || this.f23634f != null) {
                this.f23629a.interrupt();
                this.f23629a = null;
                kc.b("Stopping TaskObserver thread");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a() {
        try {
            Thread thread = this.f23629a;
            if ((thread == null || !thread.isAlive()) && this.f23634f == null) {
                a aVar = new a("LottieTaskObserver");
                this.f23629a = aVar;
                aVar.start();
                kc.b("Starting TaskObserver thread");
            }
        } finally {
        }
    }
}
