package s;

import com.kuaishou.weapon.p0.t;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import m.AbstractC3879d;

/* JADX INFO: renamed from: s.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4395g implements j6.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f37182d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f37183e = Logger.getLogger(AbstractC4395g.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.bumptech.glide.e f37184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f37185g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f37186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C4391c f37187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile C4394f f37188c;

    static {
        com.bumptech.glide.e c4393e;
        try {
            c4393e = new C4392d(AtomicReferenceFieldUpdater.newUpdater(C4394f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C4394f.class, C4394f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC4395g.class, C4394f.class, t.j), AtomicReferenceFieldUpdater.newUpdater(AbstractC4395g.class, C4391c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC4395g.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c4393e = new C4393e();
        }
        f37184f = c4393e;
        if (th != null) {
            f37183e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f37185g = new Object();
    }

    public static void c(AbstractC4395g abstractC4395g) {
        C4394f c4394f;
        C4391c c4391c;
        C4391c c4391c2;
        C4391c c4391c3;
        do {
            c4394f = abstractC4395g.f37188c;
        } while (!f37184f.f(abstractC4395g, c4394f, C4394f.f37179c));
        while (true) {
            c4391c = null;
            if (c4394f == null) {
                break;
            }
            Thread thread = c4394f.f37180a;
            if (thread != null) {
                c4394f.f37180a = null;
                LockSupport.unpark(thread);
            }
            c4394f = c4394f.f37181b;
        }
        abstractC4395g.b();
        do {
            c4391c2 = abstractC4395g.f37187b;
        } while (!f37184f.d(abstractC4395g, c4391c2, C4391c.f37170d));
        while (true) {
            c4391c3 = c4391c;
            c4391c = c4391c2;
            if (c4391c == null) {
                break;
            }
            c4391c2 = c4391c.f37173c;
            c4391c.f37173c = c4391c3;
        }
        while (c4391c3 != null) {
            C4391c c4391c4 = c4391c3.f37173c;
            d(c4391c3.f37171a, c4391c3.f37172b);
            c4391c3 = c4391c4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f37183e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof C4389a) {
            CancellationException cancellationException = ((C4389a) obj).f37168b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C4390b) {
            throw new ExecutionException(((C4390b) obj).f37169a);
        }
        if (obj == f37185g) {
            return null;
        }
        return obj;
    }

    public static Object f(AbstractC4395g abstractC4395g) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = abstractC4395g.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object objF = f(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objF == this ? "this future" : String.valueOf(objF));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e2.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        }
    }

    @Override // j6.c
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        C4391c c4391c = this.f37187b;
        C4391c c4391c2 = C4391c.f37170d;
        if (c4391c != c4391c2) {
            C4391c c4391c3 = new C4391c(runnable, executor);
            do {
                c4391c3.f37173c = c4391c;
                if (f37184f.d(this, c4391c, c4391c3)) {
                    return;
                } else {
                    c4391c = this.f37187b;
                }
            } while (c4391c != c4391c2);
        }
        d(runnable, executor);
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        Object obj = this.f37186a;
        if (obj != null) {
            return false;
        }
        if (!f37184f.e(this, obj, f37182d ? new C4389a(z3, new CancellationException("Future.cancel() was called.")) : z3 ? C4389a.f37165c : C4389a.f37166d)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f37186a;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C4394f c4394f = this.f37188c;
            C4394f c4394f2 = C4394f.f37179c;
            if (c4394f != c4394f2) {
                C4394f c4394f3 = new C4394f();
                do {
                    com.bumptech.glide.e eVar = f37184f;
                    eVar.A(c4394f3, c4394f);
                    if (eVar.f(this, c4394f, c4394f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(c4394f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f37186a;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(c4394f3);
                    } else {
                        c4394f = this.f37188c;
                    }
                } while (c4394f != c4394f2);
            }
            return e(this.f37186a);
        }
        while (nanos > 0) {
            Object obj3 = this.f37186a;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbR = AbstractC3879d.r(j, "Waited ", " ");
        sbR.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbR.toString();
        if (nanos + 1000 < 0) {
            String strM = AbstractC3879d.m(string3, " (plus ");
            long j9 = -nanos;
            long jConvert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
            long nanos2 = j9 - timeUnit.toNanos(jConvert);
            boolean z3 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strM2 = strM + jConvert + " " + lowerCase;
                if (z3) {
                    strM2 = AbstractC3879d.m(strM2, ",");
                }
                strM = AbstractC3879d.m(strM2, " ");
            }
            if (z3) {
                strM = strM + nanos2 + " nanoseconds ";
            }
            string3 = AbstractC3879d.m(strM, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC3879d.m(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC3879d.n(string3, " for ", string));
    }

    public final void h(C4394f c4394f) {
        c4394f.f37180a = null;
        while (true) {
            C4394f c4394f2 = this.f37188c;
            if (c4394f2 == C4394f.f37179c) {
                return;
            }
            C4394f c4394f3 = null;
            while (c4394f2 != null) {
                C4394f c4394f4 = c4394f2.f37181b;
                if (c4394f2.f37180a != null) {
                    c4394f3 = c4394f2;
                } else if (c4394f3 != null) {
                    c4394f3.f37181b = c4394f4;
                    if (c4394f3.f37180a == null) {
                        break;
                    }
                } else if (!f37184f.f(this, c4394f2, c4394f4)) {
                    break;
                }
                c4394f2 = c4394f4;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = f37185g;
        }
        if (!f37184f.e(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f37186a instanceof C4389a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f37186a != null;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!f37184f.e(this, null, new C4390b(th))) {
            return false;
        }
        c(this);
        return true;
    }

    public final String toString() {
        String strG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f37186a instanceof C4389a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e2) {
                strG = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                AbstractC3879d.v(sb2, "PENDING, info=[", strG, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f37186a;
            if (obj2 != null) {
                return e(obj2);
            }
            C4394f c4394f = this.f37188c;
            C4394f c4394f2 = C4394f.f37179c;
            if (c4394f != c4394f2) {
                C4394f c4394f3 = new C4394f();
                do {
                    com.bumptech.glide.e eVar = f37184f;
                    eVar.A(c4394f3, c4394f);
                    if (eVar.f(this, c4394f, c4394f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f37186a;
                            } else {
                                h(c4394f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    c4394f = this.f37188c;
                } while (c4394f != c4394f2);
            }
            return e(this.f37186a);
        }
        throw new InterruptedException();
    }
}
