package vb;

import com.applovin.impl.N;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import tb.w;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: vb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC4543c implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f38369h = AtomicLongFieldUpdater.newUpdater(ExecutorC4543c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f38370i = AtomicLongFieldUpdater.newUpdater(ExecutorC4543c.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(ExecutorC4543c.class, "_isTerminated$volatile");
    public static final G1.a k = new G1.a("NOT_IN_STACK", 1);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38373c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4546f f38375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4546f f38376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f38377g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC4543c(int i7, int i9, long j9, String str) {
        this.f38371a = i7;
        this.f38372b = i9;
        this.f38373c = j9;
        this.f38374d = str;
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "Core pool size ", " should be at least 1").toString());
        }
        if (i9 < i7) {
            throw new IllegalArgumentException(Z1.a.e(i9, i7, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i9 > 2097150) {
            throw new IllegalArgumentException(AbstractC4549a.e(i9, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j9 <= 0) {
            throw new IllegalArgumentException(N.k(j9, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f38375e = new C4546f();
        this.f38376f = new C4546f();
        this.f38377g = new w((i7 + 1) * 2);
        this.controlState$volatile = ((long) i7) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void f(ExecutorC4543c executorC4543c, Runnable runnable, boolean z3, int i7) {
        if ((i7 & 4) != 0) {
            z3 = false;
        }
        executorC4543c.e(runnable, false, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = vb.ExecutorC4543c.j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Lb2
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof vb.C4541a
            r3 = 0
            if (r1 == 0) goto L18
            vb.a r0 = (vb.C4541a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            vb.c r1 = r0.f38362h
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            tb.w r1 = r8.f38377g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = vb.ExecutorC4543c.f38370i     // Catch: java.lang.Throwable -> Lc4
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc4
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L79
            r1 = r2
        L37:
            tb.w r5 = r8.f38377g
            java.lang.Object r5 = r5.b(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            vb.a r5 = (vb.C4541a) r5
            if (r5 == r0) goto L74
        L44:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L55
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L55:
            vb.m r5 = r5.f38355a
            vb.f r6 = r8.f38376f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = vb.m.f38393b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            vb.i r7 = (vb.i) r7
            if (r7 == 0) goto L69
            r6.a(r7)
        L69:
            vb.i r7 = r5.b()
            if (r7 != 0) goto L70
            goto L74
        L70:
            r6.a(r7)
            goto L69
        L74:
            if (r1 == r4) goto L79
            int r1 = r1 + 1
            goto L37
        L79:
            vb.f r1 = r8.f38376f
            r1.b()
            vb.f r1 = r8.f38375e
            r1.b()
        L83:
            if (r0 == 0) goto L8b
            vb.i r1 = r0.b(r2)
            if (r1 != 0) goto Lb3
        L8b:
            vb.f r1 = r8.f38375e
            java.lang.Object r1 = r1.d()
            vb.i r1 = (vb.i) r1
            if (r1 != 0) goto Lb3
            vb.f r1 = r8.f38376f
            java.lang.Object r1 = r1.d()
            vb.i r1 = (vb.i) r1
            if (r1 != 0) goto Lb3
            if (r0 == 0) goto La6
            vb.b r1 = vb.EnumC4542b.f38367e
            r0.i(r1)
        La6:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = vb.ExecutorC4543c.f38369h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = vb.ExecutorC4543c.f38370i
            r0.set(r8, r1)
        Lb2:
            return
        Lb3:
            r1.run()     // Catch: java.lang.Throwable -> Lb7
            goto L83
        Lb7:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L83
        Lc4:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vb.ExecutorC4543c.close():void");
    }

    public final int d() {
        synchronized (this.f38377g) {
            try {
                if (j.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f38370i;
                long j9 = atomicLongFieldUpdater.get(this);
                int i7 = (int) (j9 & 2097151);
                int i9 = i7 - ((int) ((j9 & 4398044413952L) >> 21));
                if (i9 < 0) {
                    i9 = 0;
                }
                if (i9 >= this.f38371a) {
                    return 0;
                }
                if (i7 >= this.f38372b) {
                    return 0;
                }
                int i10 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i10 <= 0 || this.f38377g.b(i10) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C4541a c4541a = new C4541a(this, i10);
                this.f38377g.c(i10, c4541a);
                if (i10 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i11 = i9 + 1;
                c4541a.start();
                return i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Runnable runnable, boolean z3, boolean z7) {
        i jVar;
        EnumC4542b enumC4542b;
        k.f38391f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f38383a = jNanoTime;
            jVar.f38384b = z3;
        } else {
            jVar = new j(runnable, jNanoTime, z3);
        }
        boolean z10 = jVar.f38384b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f38370i;
        long jAddAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, CacheDataSource.DEFAULT_MAX_CACHE_FILE_SIZE) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C4541a c4541a = threadCurrentThread instanceof C4541a ? (C4541a) threadCurrentThread : null;
        if (c4541a == null || !Intrinsics.areEqual(c4541a.f38362h, this)) {
            c4541a = null;
        }
        if (c4541a != null && (enumC4542b = c4541a.f38357c) != EnumC4542b.f38367e && (jVar.f38384b || enumC4542b != EnumC4542b.f38364b)) {
            c4541a.f38361g = true;
            m mVar = c4541a.f38355a;
            if (z7) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f38393b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f38384b ? this.f38376f.a(jVar) : this.f38375e.a(jVar))) {
                throw new RejectedExecutionException(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f38374d, " was terminated"));
            }
        }
        boolean z11 = z7 && c4541a != null;
        if (z10) {
            if (z11 || k() || i(jAddAndGet)) {
                return;
            }
            k();
            return;
        }
        if (z11 || k() || i(atomicLongFieldUpdater.get(this))) {
            return;
        }
        k();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(this, runnable, false, 6);
    }

    public final void h(C4541a c4541a, int i7, int i9) {
        while (true) {
            long j9 = f38369h.get(this);
            int i10 = (int) (2097151 & j9);
            long j10 = (CacheDataSource.DEFAULT_MAX_CACHE_FILE_SIZE + j9) & (-2097152);
            if (i10 == i7) {
                if (i9 == 0) {
                    Object objD = c4541a.d();
                    while (true) {
                        if (objD == k) {
                            i10 = -1;
                            break;
                        }
                        if (objD == null) {
                            i10 = 0;
                            break;
                        }
                        C4541a c4541a2 = (C4541a) objD;
                        int iC = c4541a2.c();
                        if (iC != 0) {
                            i10 = iC;
                            break;
                        }
                        objD = c4541a2.d();
                    }
                } else {
                    i10 = i9;
                }
            }
            if (i10 >= 0) {
                if (f38369h.compareAndSet(this, j9, ((long) i10) | j10)) {
                    return;
                }
            }
        }
    }

    public final boolean i(long j9) {
        int i7 = ((int) (2097151 & j9)) - ((int) ((j9 & 4398044413952L) >> 21));
        if (i7 < 0) {
            i7 = 0;
        }
        int i9 = this.f38371a;
        if (i7 < i9) {
            int iD = d();
            if (iD == 1 && i9 > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        G1.a aVar;
        int iC;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f38369h;
            long j9 = atomicLongFieldUpdater.get(this);
            C4541a c4541a = (C4541a) this.f38377g.b((int) (2097151 & j9));
            if (c4541a == null) {
                c4541a = null;
            } else {
                long j10 = (CacheDataSource.DEFAULT_MAX_CACHE_FILE_SIZE + j9) & (-2097152);
                Object objD = c4541a.d();
                while (true) {
                    aVar = k;
                    if (objD == aVar) {
                        iC = -1;
                        break;
                    }
                    if (objD == null) {
                        iC = 0;
                        break;
                    }
                    C4541a c4541a2 = (C4541a) objD;
                    iC = c4541a2.c();
                    if (iC != 0) {
                        break;
                    }
                    objD = c4541a2.d();
                }
                if (iC >= 0 && atomicLongFieldUpdater.compareAndSet(this, j9, j10 | ((long) iC))) {
                    c4541a.h(aVar);
                }
            }
            if (c4541a == null) {
                return false;
            }
            if (C4541a.f38354i.compareAndSet(c4541a, -1, 0)) {
                LockSupport.unpark(c4541a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        w wVar = this.f38377g;
        int iA = wVar.a();
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 1; i13 < iA; i13++) {
            C4541a c4541a = (C4541a) wVar.b(i13);
            if (c4541a != null) {
                m mVar = c4541a.f38355a;
                mVar.getClass();
                int i14 = m.f38393b.get(mVar) != null ? (m.f38394c.get(mVar) - m.f38395d.get(mVar)) + 1 : m.f38394c.get(mVar) - m.f38395d.get(mVar);
                int iOrdinal = c4541a.f38357c.ordinal();
                if (iOrdinal == 0) {
                    i7++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i14);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 1) {
                    i9++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i14);
                    sb3.append('b');
                    arrayList.add(sb3.toString());
                } else if (iOrdinal == 2) {
                    i10++;
                } else if (iOrdinal == 3) {
                    i11++;
                    if (i14 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i14);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new A0.f();
                    }
                    i12++;
                }
            }
        }
        long j9 = f38370i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f38374d);
        sb5.append('@');
        sb5.append(AbstractC4133C.p(this));
        sb5.append("[Pool Size {core = ");
        int i15 = this.f38371a;
        sb5.append(i15);
        sb5.append(", max = ");
        com.mbridge.msdk.video.bt.component.e.v(sb5, this.f38372b, "}, Worker States {CPU = ", i7, ", blocking = ");
        com.mbridge.msdk.video.bt.component.e.v(sb5, i9, ", parked = ", i10, ", dormant = ");
        com.mbridge.msdk.video.bt.component.e.v(sb5, i11, ", terminated = ", i12, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f38375e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f38376f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j9));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j9) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i15 - ((int) ((j9 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
