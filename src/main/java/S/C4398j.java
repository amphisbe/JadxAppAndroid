package s;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: s.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4398j implements j6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f37194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4397i f37195b = new C4397i(this);

    public C4398j(C4396h c4396h) {
        this.f37194a = new WeakReference(c4396h);
    }

    @Override // j6.c
    public final void addListener(Runnable runnable, Executor executor) {
        this.f37195b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        C4396h c4396h = (C4396h) this.f37194a.get();
        boolean zCancel = this.f37195b.cancel(z3);
        if (zCancel && c4396h != null) {
            c4396h.f37189a = null;
            c4396h.f37190b = null;
            c4396h.f37191c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f37195b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f37195b.f37186a instanceof C4389a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f37195b.isDone();
    }

    public final String toString() {
        return this.f37195b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f37195b.get(j, timeUnit);
    }
}
