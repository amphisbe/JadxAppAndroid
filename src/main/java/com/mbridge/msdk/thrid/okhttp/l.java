package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ boolean f28582h = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f28585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f28586d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28583a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28584b = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<v.b> f28587e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Deque<v.b> f28588f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Deque<v> f28589g = new ArrayDeque();

    public l(ExecutorService executorService) {
        this.f28586d = executorService;
    }

    public synchronized ExecutorService a() {
        try {
            if (this.f28586d == null) {
                this.f28586d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28586d;
    }

    public void b(int i7) {
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "max < 1: "));
        }
        synchronized (this) {
            this.f28584b = i7;
        }
        b();
    }

    public synchronized int c() {
        return this.f28588f.size() + this.f28589g.size();
    }

    public void a(int i7) {
        if (i7 >= 1) {
            synchronized (this) {
                this.f28583a = i7;
            }
            b();
            return;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i7, "max < 1: "));
    }

    public l() {
    }

    private boolean b() {
        int i7;
        boolean z3;
        if (!f28582h && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<v.b> it = this.f28587e.iterator();
                while (it.hasNext()) {
                    v.b next = it.next();
                    if (this.f28588f.size() >= this.f28583a) {
                        break;
                    }
                    if (b(next) < this.f28584b) {
                        it.remove();
                        arrayList.add(next);
                        this.f28588f.add(next);
                    }
                }
                z3 = c() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i7 = 0; i7 < size; i7++) {
            ((v.b) arrayList.get(i7)).a(a());
        }
        return z3;
    }

    public synchronized void a(v vVar) {
        this.f28589g.add(vVar);
    }

    public void a(v.b bVar) {
        a(this.f28588f, bVar);
    }

    private <T> void a(Deque<T> deque, T t10) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t10)) {
                runnable = this.f28585c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (b() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private int b(v.b bVar) {
        int i7 = 0;
        for (v.b bVar2 : this.f28588f) {
            if (!bVar2.c().f28678f && bVar2.d().equals(bVar.d())) {
                i7++;
            }
        }
        return i7;
    }

    public void b(v vVar) {
        a(this.f28589g, vVar);
    }
}
