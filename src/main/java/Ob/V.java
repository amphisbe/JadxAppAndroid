package ob;

import K9.C0525i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import tb.C4461B;
import tb.C4478p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class V extends W implements H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35597e = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35598f = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35599g = AtomicIntegerFieldUpdater.newUpdater(V.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    public final void G() {
        T tB;
        U u10 = (U) f35598f.get(this);
        if (u10 == null || C4461B.f37642b.get(u10) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (u10) {
                try {
                    T[] tArr = u10.f37643a;
                    T t10 = tArr != null ? tArr[0] : null;
                    if (t10 != null) {
                        tB = ((jNanoTime - t10.f35594a) > 0L ? 1 : ((jNanoTime - t10.f35594a) == 0L ? 0 : -1)) >= 0 ? I(t10) : false ? u10.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (tB != null);
    }

    public final boolean I(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35597e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f35599g.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof C4478p)) {
                if (obj == AbstractC4133C.f35561c) {
                    return false;
                }
                C4478p c4478p = new C4478p(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c4478p.a((Runnable) obj);
                c4478p.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4478p)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
            C4478p c4478p2 = (C4478p) obj;
            int iA = c4478p2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                C4478p c4478pC = c4478p2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4478pC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean K() {
        C0525i c0525i = this.f35603c;
        if (!(c0525i != null ? c0525i.isEmpty() : true)) {
            return false;
        }
        U u10 = (U) f35598f.get(this);
        if (u10 != null && C4461B.f37642b.get(u10) != 0) {
            return false;
        }
        Object obj = f35597e.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C4478p) {
            long j = C4478p.f37677f.get((C4478p) obj);
            if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC4133C.f35561c) {
            return true;
        }
        return false;
    }

    public final void P(long j, T t10) {
        int iB;
        Thread threadN;
        boolean z3 = f35599g.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35598f;
        if (z3) {
            iB = 1;
        } else {
            U u10 = (U) atomicReferenceFieldUpdater.get(this);
            if (u10 == null) {
                U u11 = new U();
                u11.f35596c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, u11) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                Intrinsics.checkNotNull(obj);
                u10 = (U) obj;
            }
            iB = t10.b(j, u10, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                w(j, t10);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        U u12 = (U) atomicReferenceFieldUpdater.get(this);
        if (u12 != null) {
            synchronized (u12) {
                T[] tArr = u12.f37643a;
                t = tArr != null ? tArr[0] : null;
            }
        }
        if (t != t10 || Thread.currentThread() == (threadN = n())) {
            return;
        }
        LockSupport.unpark(threadN);
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        y(runnable);
    }

    public O e(long j, Runnable runnable, N9.i iVar) {
        return E.f35572a.e(j, runnable, iVar);
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        long jL = AbstractC4133C.l(j);
        if (jL < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            Q q10 = new Q(this, jL + jNanoTime, c4155k);
            P(jNanoTime, q10);
            c4155k.v(new C4149h(q10, 2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    @Override // ob.W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long s() {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.V.s():long");
    }

    @Override // ob.W
    public void shutdown() {
        T tB;
        A0.f35550a.set(null);
        f35599g.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35597e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            G1.a aVar = AbstractC4133C.f35561c;
            if (obj != null) {
                if (!(obj instanceof C4478p)) {
                    if (obj != aVar) {
                        C4478p c4478p = new C4478p(8, true);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                        c4478p.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4478p)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((C4478p) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, aVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (s() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            U u10 = (U) f35598f.get(this);
            if (u10 == null) {
                return;
            }
            synchronized (u10) {
                tB = C4461B.f37642b.get(u10) > 0 ? u10.b(0) : null;
            }
            if (tB == null) {
                return;
            } else {
                w(jNanoTime, tB);
            }
        }
    }

    public void y(Runnable runnable) {
        G();
        if (!I(runnable)) {
            RunnableC4134D.f35569h.y(runnable);
            return;
        }
        Thread threadN = n();
        if (Thread.currentThread() != threadN) {
            LockSupport.unpark(threadN);
        }
    }
}
