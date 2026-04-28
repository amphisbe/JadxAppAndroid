package tb;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: tb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4478p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37676e = AtomicReferenceFieldUpdater.newUpdater(C4478p.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f37677f = AtomicLongFieldUpdater.newUpdater(C4478p.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G1.a f37678g = new G1.a("REMOVE_FROZEN", 1);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f37682d;

    public C4478p(int i7, boolean z3) {
        this.f37679a = i7;
        this.f37680b = z3;
        int i9 = i7 - 1;
        this.f37681c = i9;
        this.f37682d = new AtomicReferenceArray(i7);
        if (i9 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i7 & i9) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.Runnable r14) {
        /*
            r13 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = tb.C4478p.f37677f
            long r2 = r6.get(r13)
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r7 = 0
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L19
            r4 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r2 = r2 & r4
            int r14 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r14 == 0) goto L18
            r1 = 2
        L18:
            return r1
        L19:
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r0 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r9 = 30
            long r4 = r4 >> r9
            int r10 = (int) r4
            int r4 = r10 + 2
            int r11 = r13.f37681c
            r4 = r4 & r11
            r5 = r0 & r11
            if (r4 != r5) goto L32
            return r1
        L32:
            java.util.concurrent.atomic.AtomicReferenceArray r12 = r13.f37682d
            boolean r4 = r13.f37680b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 != 0) goto L51
            r4 = r10 & r11
            java.lang.Object r4 = r12.get(r4)
            if (r4 == 0) goto L51
            r2 = 1024(0x400, float:1.435E-42)
            int r3 = r13.f37679a
            if (r3 < r2) goto L50
            int r10 = r10 - r0
            r0 = r10 & r5
            int r2 = r3 >> 1
            if (r0 <= r2) goto L0
        L50:
            return r1
        L51:
            int r0 = r10 + 1
            r0 = r0 & r5
            r4 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r4 = r4 & r2
            long r0 = (long) r0
            long r0 = r0 << r9
            long r4 = r4 | r0
            r0 = r6
            r1 = r13
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            r0 = r10 & r11
            r12.set(r0, r14)
            r0 = r13
        L6b:
            long r1 = r6.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L94
            tb.p r0 = r0.c()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f37682d
            int r2 = r0.f37681c
            r2 = r2 & r10
            java.lang.Object r3 = r1.get(r2)
            boolean r4 = r3 instanceof tb.C4477o
            if (r4 == 0) goto L91
            tb.o r3 = (tb.C4477o) r3
            int r3 = r3.f37675a
            if (r3 != r10) goto L91
            r1.set(r2, r14)
            goto L92
        L91:
            r0 = 0
        L92:
            if (r0 != 0) goto L6b
        L94:
            r14 = 0
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: tb.C4478p.a(java.lang.Runnable):int");
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f37677f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    public final C4478p c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        while (true) {
            atomicLongFieldUpdater = f37677f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                break;
            }
            long j9 = j | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j, j9)) {
                j = j9;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37676e;
            C4478p c4478p = (C4478p) atomicReferenceFieldUpdater.get(this);
            if (c4478p != null) {
                return c4478p;
            }
            C4478p c4478p2 = new C4478p(this.f37679a * 2, this.f37680b);
            int i7 = (int) (1073741823 & j);
            int i9 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i10 = this.f37681c;
                int i11 = i7 & i10;
                if (i11 == (i10 & i9)) {
                    break;
                }
                Object c4477o = this.f37682d.get(i11);
                if (c4477o == null) {
                    c4477o = new C4477o(i7);
                }
                c4478p2.f37682d.set(c4478p2.f37681c & i7, c4477o);
                i7++;
            }
            atomicLongFieldUpdater.set(c4478p2, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c4478p2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37677f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                return f37678g;
            }
            int i7 = (int) (j & 1073741823);
            int i9 = this.f37681c;
            int i10 = i7 & i9;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i9) == i10) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f37682d;
            Object obj = atomicReferenceArray.get(i10);
            boolean z3 = this.f37680b;
            if (obj == null) {
                if (z3) {
                    return null;
                }
            } else {
                if (obj instanceof C4477o) {
                    return null;
                }
                long j9 = (i7 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j, (j & (-1073741824)) | j9)) {
                    atomicReferenceArray.set(i10, null);
                    return obj;
                }
                if (z3) {
                    C4478p c4478pC = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f37677f;
                        long j10 = atomicLongFieldUpdater2.get(c4478pC);
                        int i11 = (int) (j10 & 1073741823);
                        if ((j10 & 1152921504606846976L) != 0) {
                            c4478pC = c4478pC.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(c4478pC, j10, (j10 & (-1073741824)) | j9)) {
                                c4478pC.f37682d.set(c4478pC.f37681c & i11, null);
                                c4478pC = null;
                            } else {
                                continue;
                            }
                        }
                        if (c4478pC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
