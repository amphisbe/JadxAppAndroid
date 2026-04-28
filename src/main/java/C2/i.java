package c2;

import com.kuaishou.weapon.p0.t;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements j6.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f11968d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f11969e = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final U8.b f11970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f11971g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f11972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C1032d f11973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h f11974c;

    static {
        U8.b gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(i.class, h.class, t.j), AtomicReferenceFieldUpdater.newUpdater(i.class, C1032d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g(10);
        }
        f11970f = gVar;
        if (th != null) {
            f11969e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f11971g = new Object();
    }

    public static void b(i iVar) {
        C1032d c1032d;
        C1032d c1032d2;
        C1032d c1032d3 = null;
        while (true) {
            h hVar = iVar.f11974c;
            if (f11970f.i(iVar, hVar, h.f11965c)) {
                while (hVar != null) {
                    Thread thread = hVar.f11966a;
                    if (thread != null) {
                        hVar.f11966a = null;
                        LockSupport.unpark(thread);
                    }
                    hVar = hVar.f11967b;
                }
                do {
                    c1032d = iVar.f11973b;
                } while (!f11970f.g(iVar, c1032d, C1032d.f11954d));
                while (true) {
                    c1032d2 = c1032d3;
                    c1032d3 = c1032d;
                    if (c1032d3 == null) {
                        break;
                    }
                    c1032d = c1032d3.f11957c;
                    c1032d3.f11957c = c1032d2;
                }
                while (c1032d2 != null) {
                    c1032d3 = c1032d2.f11957c;
                    Runnable runnable = c1032d2.f11955a;
                    if (runnable instanceof f) {
                        f fVar = (f) runnable;
                        iVar = fVar.f11963a;
                        if (iVar.f11972a == fVar) {
                            if (f11970f.h(iVar, fVar, e(fVar.f11964b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, c1032d2.f11956b);
                    }
                    c1032d2 = c1032d3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f11969e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof C1029a) {
            CancellationException cancellationException = ((C1029a) obj).f11950b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C1031c) {
            throw new ExecutionException(((C1031c) obj).f11953a);
        }
        if (obj == f11971g) {
            return null;
        }
        return obj;
    }

    public static Object e(j6.c cVar) {
        if (cVar instanceof i) {
            Object obj = ((i) cVar).f11972a;
            if (!(obj instanceof C1029a)) {
                return obj;
            }
            C1029a c1029a = (C1029a) obj;
            return c1029a.f11949a ? c1029a.f11950b != null ? new C1029a(false, c1029a.f11950b) : C1029a.f11948d : obj;
        }
        boolean zIsCancelled = cVar.isCancelled();
        if ((!f11968d) && zIsCancelled) {
            return C1029a.f11948d;
        }
        try {
            Object objF = f(cVar);
            return objF == null ? f11971g : objF;
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new C1029a(false, e2);
            }
            return new C1031c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + cVar, e2));
        } catch (ExecutionException e10) {
            return new C1031c(e10.getCause());
        } catch (Throwable th) {
            return new C1031c(th);
        }
    }

    public static Object f(j6.c cVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = cVar.get();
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
        C1032d c1032d = this.f11973b;
        C1032d c1032d2 = C1032d.f11954d;
        if (c1032d != c1032d2) {
            C1032d c1032d3 = new C1032d(runnable, executor);
            do {
                c1032d3.f11957c = c1032d;
                if (f11970f.g(this, c1032d, c1032d3)) {
                    return;
                } else {
                    c1032d = this.f11973b;
                }
            } while (c1032d != c1032d2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        Object obj = this.f11972a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        C1029a c1029a = f11968d ? new C1029a(z3, new CancellationException("Future.cancel() was called.")) : z3 ? C1029a.f11947c : C1029a.f11948d;
        i iVar = this;
        boolean z7 = false;
        while (true) {
            if (f11970f.h(iVar, obj, c1029a)) {
                b(iVar);
                if (!(obj instanceof f)) {
                    return true;
                }
                j6.c cVar = ((f) obj).f11964b;
                if (!(cVar instanceof i)) {
                    cVar.cancel(z3);
                    return true;
                }
                iVar = (i) cVar;
                obj = iVar.f11972a;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z7 = true;
            } else {
                obj = iVar.f11972a;
                if (!(obj instanceof f)) {
                    return z7;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g() {
        Object obj = this.f11972a;
        if (obj instanceof f) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            j6.c cVar = ((f) obj).f11964b;
            return com.mbridge.msdk.video.bt.component.e.i(sb2, cVar == this ? "this future" : String.valueOf(cVar), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00a8 -> B:36:0x0074). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.i.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void h(h hVar) {
        hVar.f11966a = null;
        while (true) {
            h hVar2 = this.f11974c;
            if (hVar2 == h.f11965c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f11967b;
                if (hVar2.f11966a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f11967b = hVar4;
                    if (hVar3.f11966a == null) {
                        break;
                    }
                } else if (!f11970f.i(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f11972a instanceof C1029a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof f)) & (this.f11972a != null);
    }

    public final String toString() {
        String strG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f11972a instanceof C1029a) {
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
            Object obj2 = this.f11972a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return d(obj2);
            }
            h hVar = this.f11974c;
            h hVar2 = h.f11965c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    U8.b bVar = f11970f;
                    bVar.E(hVar3, hVar);
                    if (bVar.i(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f11972a;
                            } else {
                                h(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return d(obj);
                    }
                    hVar = this.f11974c;
                } while (hVar != hVar2);
            }
            return d(this.f11972a);
        }
        throw new InterruptedException();
    }
}
