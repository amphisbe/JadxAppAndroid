package vb;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: vb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4541a extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f38354i = AtomicIntegerFieldUpdater.newUpdater(C4541a.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f38355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ref.ObjectRef f38356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC4542b f38357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f38358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f38359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExecutorC4543c f38362h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C4541a(ExecutorC4543c executorC4543c, int i7) {
        this.f38362h = executorC4543c;
        setDaemon(true);
        setContextClassLoader(executorC4543c.getClass().getClassLoader());
        this.f38355a = new m();
        this.f38356b = new Ref.ObjectRef();
        this.f38357c = EnumC4542b.f38366d;
        this.nextParkedWorker = ExecutorC4543c.k;
        int iNanoTime = (int) System.nanoTime();
        this.f38360f = iNanoTime == 0 ? 42 : iNanoTime;
        g(i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r13 = vb.m.f38395d.get(r3);
        r0 = vb.m.f38394c.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r13 == r0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (vb.m.f38396e.get(r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r0 = r0 - 1;
        r1 = r3.c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r2 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final vb.i b(boolean r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vb.C4541a.b(boolean):vb.i");
    }

    public final int c() {
        return this.indexInArray;
    }

    public final Object d() {
        return this.nextParkedWorker;
    }

    public final int e(int i7) {
        int i9 = this.f38360f;
        int i10 = i9 ^ (i9 << 13);
        int i11 = i10 ^ (i10 >> 17);
        int i12 = i11 ^ (i11 << 5);
        this.f38360f = i12;
        int i13 = i7 - 1;
        return (i13 & i7) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i7;
    }

    public final i f() {
        int iE = e(2);
        ExecutorC4543c executorC4543c = this.f38362h;
        if (iE == 0) {
            i iVar = (i) executorC4543c.f38375e.d();
            return iVar != null ? iVar : (i) executorC4543c.f38376f.d();
        }
        i iVar2 = (i) executorC4543c.f38376f.d();
        return iVar2 != null ? iVar2 : (i) executorC4543c.f38375e.d();
    }

    public final void g(int i7) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38362h.f38374d);
        sb2.append("-worker-");
        sb2.append(i7 == 0 ? "TERMINATED" : String.valueOf(i7));
        setName(sb2.toString());
        this.indexInArray = i7;
    }

    public final void h(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean i(EnumC4542b enumC4542b) {
        EnumC4542b enumC4542b2 = this.f38357c;
        boolean z3 = enumC4542b2 == EnumC4542b.f38363a;
        if (z3) {
            ExecutorC4543c.f38370i.addAndGet(this.f38362h, 4398046511104L);
        }
        if (enumC4542b2 != enumC4542b) {
            this.f38357c = enumC4542b;
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, java.lang.Object, vb.i] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [vb.i] */
    /* JADX WARN: Type inference failed for: r7v9, types: [vb.i] */
    public final i j(int i7) {
        T tC;
        long j;
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC4543c.f38370i;
        ExecutorC4543c executorC4543c = this.f38362h;
        int i9 = (int) (atomicLongFieldUpdater.get(executorC4543c) & 2097151);
        if (i9 < 2) {
            return null;
        }
        int iE = e(i9);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < i9; i10++) {
            iE++;
            if (iE > i9) {
                iE = 1;
            }
            C4541a c4541a = (C4541a) executorC4543c.f38377g.b(iE);
            if (c4541a != null && c4541a != this) {
                m mVar = c4541a.f38355a;
                if (i7 == 3) {
                    tC = mVar.b();
                } else {
                    mVar.getClass();
                    int i11 = m.f38395d.get(mVar);
                    int i12 = m.f38394c.get(mVar);
                    boolean z3 = i7 == 1;
                    while (i11 != i12 && (!z3 || m.f38396e.get(mVar) != 0)) {
                        int i13 = i11 + 1;
                        tC = mVar.c(i11, z3);
                        if (tC != 0) {
                            break;
                        }
                        i11 = i13;
                    }
                    tC = 0;
                }
                Ref.ObjectRef objectRef = this.f38356b;
                if (tC != 0) {
                    objectRef.element = tC;
                    j9 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f38393b;
                        ?? r13 = (i) atomicReferenceFieldUpdater.get(mVar);
                        j = -2;
                        if (r13 == 0) {
                            break;
                        }
                        if (((r13.f38384b ? 1 : 2) & i7) != 0) {
                            k.f38391f.getClass();
                            long jNanoTime = System.nanoTime() - r13.f38383a;
                            long j10 = k.f38387b;
                            if (jNanoTime >= j10) {
                                while (!atomicReferenceFieldUpdater.compareAndSet(mVar, r13, null)) {
                                    if (atomicReferenceFieldUpdater.get(mVar) != r13) {
                                        break;
                                    }
                                }
                                objectRef.element = r13;
                                j = -1;
                                break;
                            }
                            j = j10 - jNanoTime;
                            break;
                        }
                        break;
                    }
                    j9 = j;
                }
                if (j9 == -1) {
                    i iVar = (i) objectRef.element;
                    objectRef.element = null;
                    return iVar;
                }
                if (j9 > 0) {
                    jMin = Math.min(jMin, j9);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f38359e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        boolean z3;
        boolean z7 = false;
        loop0: while (true) {
            boolean z10 = z7;
            while (true) {
                ExecutorC4543c executorC4543c = this.f38362h;
                executorC4543c.getClass();
                if (ExecutorC4543c.j.get(executorC4543c) == 0) {
                    EnumC4542b enumC4542b = this.f38357c;
                    EnumC4542b enumC4542b2 = EnumC4542b.f38367e;
                    if (enumC4542b == enumC4542b2) {
                        break loop0;
                    }
                    i iVarB = b(this.f38361g);
                    long j = -2097152;
                    if (iVarB != null) {
                        this.f38359e = 0L;
                        this.f38358d = 0L;
                        if (this.f38357c == EnumC4542b.f38365c) {
                            this.f38357c = EnumC4542b.f38364b;
                        }
                        boolean z11 = iVarB.f38384b;
                        ExecutorC4543c executorC4543c2 = this.f38362h;
                        if (z11) {
                            if (i(EnumC4542b.f38364b) && !executorC4543c2.k() && !executorC4543c2.i(ExecutorC4543c.f38370i.get(executorC4543c2))) {
                                executorC4543c2.k();
                            }
                            executorC4543c2.getClass();
                            try {
                                iVarB.run();
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                            }
                            ExecutorC4543c.f38370i.addAndGet(executorC4543c2, -2097152L);
                            if (this.f38357c != enumC4542b2) {
                                this.f38357c = EnumC4542b.f38366d;
                            }
                        } else {
                            executorC4543c2.getClass();
                            try {
                                iVarB.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                            }
                        }
                    } else {
                        this.f38361g = z7;
                        if (this.f38359e == 0) {
                            Object obj = this.nextParkedWorker;
                            G1.a aVar = ExecutorC4543c.k;
                            if (obj != aVar ? true : z7) {
                                f38354i.set(this, -1);
                                while (this.nextParkedWorker != ExecutorC4543c.k) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f38354i;
                                    if (atomicIntegerFieldUpdater2.get(this) != -1) {
                                        break;
                                    }
                                    ExecutorC4543c executorC4543c3 = this.f38362h;
                                    executorC4543c3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = ExecutorC4543c.j;
                                    if (atomicIntegerFieldUpdater3.get(executorC4543c3) != 0) {
                                        break;
                                    }
                                    EnumC4542b enumC4542b3 = this.f38357c;
                                    EnumC4542b enumC4542b4 = EnumC4542b.f38367e;
                                    if (enumC4542b3 == enumC4542b4) {
                                        break;
                                    }
                                    i(EnumC4542b.f38365c);
                                    Thread.interrupted();
                                    if (this.f38358d == 0) {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                        this.f38358d = System.nanoTime() + this.f38362h.f38373c;
                                    } else {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                    }
                                    LockSupport.parkNanos(this.f38362h.f38373c);
                                    if (System.nanoTime() - this.f38358d >= 0) {
                                        this.f38358d = 0L;
                                        ExecutorC4543c executorC4543c4 = this.f38362h;
                                        synchronized (executorC4543c4.f38377g) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater3.get(executorC4543c4) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC4543c.f38370i;
                                                    if (((int) (atomicLongFieldUpdater.get(executorC4543c4) & 2097151)) > executorC4543c4.f38371a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i7 = this.indexInArray;
                                                        z3 = false;
                                                        g(0);
                                                        executorC4543c4.h(this, i7, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC4543c4) & 2097151);
                                                        if (andDecrement != i7) {
                                                            Object objB = executorC4543c4.f38377g.b(andDecrement);
                                                            Intrinsics.checkNotNull(objB);
                                                            C4541a c4541a = (C4541a) objB;
                                                            executorC4543c4.f38377g.c(i7, c4541a);
                                                            c4541a.g(i7);
                                                            executorC4543c4.h(c4541a, andDecrement, i7);
                                                        }
                                                        executorC4543c4.f38377g.c(andDecrement, null);
                                                        this.f38357c = enumC4542b4;
                                                    }
                                                }
                                                z3 = false;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        z3 = false;
                                    }
                                    z7 = z3;
                                }
                            } else {
                                ExecutorC4543c executorC4543c5 = this.f38362h;
                                executorC4543c5.getClass();
                                if (this.nextParkedWorker == aVar) {
                                    while (true) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC4543c.f38369h;
                                        long j9 = atomicLongFieldUpdater2.get(executorC4543c5);
                                        long j10 = (CacheDataSource.DEFAULT_MAX_CACHE_FILE_SIZE + j9) & j;
                                        int i9 = this.indexInArray;
                                        this.nextParkedWorker = executorC4543c5.f38377g.b((int) (j9 & 2097151));
                                        if (atomicLongFieldUpdater2.compareAndSet(executorC4543c5, j9, j10 | ((long) i9))) {
                                            break;
                                        } else {
                                            j = -2097152;
                                        }
                                    }
                                }
                            }
                            z7 = z7;
                        } else {
                            if (z10) {
                                i(EnumC4542b.f38365c);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f38359e);
                                this.f38359e = 0L;
                                break;
                            }
                            z10 = true;
                        }
                    }
                } else {
                    break loop0;
                }
            }
        }
        i(EnumC4542b.f38367e);
    }
}
