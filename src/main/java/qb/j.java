package qb;

import h4.C3598c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ka.C3829x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import ob.C4155k;
import ob.InterfaceC4153j;
import ob.J0;
import tb.AbstractC4463a;
import tb.AbstractC4469g;
import w1.AbstractC4549a;
import wb.C4577e;
import wb.EnumC4581i;
import wb.InterfaceC4578f;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public class j implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36478d = AtomicLongFieldUpdater.newUpdater(j.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36479e = AtomicLongFieldUpdater.newUpdater(j.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36480f = AtomicLongFieldUpdater.newUpdater(j.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36481g = AtomicLongFieldUpdater.newUpdater(j.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36482h = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36483i = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36484l = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f36486b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3598c f36487c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public j(int i7, W9.l lVar) {
        this.f36485a = i7;
        this.f36486b = lVar;
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        r rVar = l.f36489a;
        this.bufferEnd$volatile = i7 != 0 ? i7 != Integer.MAX_VALUE ? i7 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f36480f.get(this);
        r rVar2 = new r(0L, null, this, 3);
        this.sendSegment$volatile = rVar2;
        this.receiveSegment$volatile = rVar2;
        if (z()) {
            rVar2 = l.f36489a;
            Intrinsics.checkNotNull(rVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = rVar2;
        this.f36487c = lVar != null ? new C3598c(this, 4) : null;
        this._closeCause$volatile = l.f36505s;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object C(qb.j r13, P9.c r14) {
        /*
            boolean r0 = r14 instanceof qb.h
            if (r0 == 0) goto L14
            r0 = r14
            qb.h r0 = (qb.h) r0
            int r1 = r0.f36474c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f36474c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            qb.h r0 = new qb.h
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f36472a
            O9.a r0 = O9.a.f6161a
            int r1 = r6.f36474c
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            I4.d.u(r14)
            qb.q r14 = (qb.q) r14
            java.lang.Object r13 = r14.f36511a
            goto L99
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            I4.d.u(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = qb.j.f36483i
            java.lang.Object r14 = r14.get(r13)
            qb.r r14 = (qb.r) r14
        L41:
            boolean r1 = r13.w()
            if (r1 == 0) goto L51
            java.lang.Throwable r13 = r13.q()
            qb.o r14 = new qb.o
            r14.<init>(r13)
            goto L9f
        L51:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = qb.j.f36479e
            long r4 = r1.getAndIncrement(r13)
            int r1 = qb.l.f36490b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f37691c
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L6d
            qb.r r1 = r13.p(r9, r14)
            if (r1 != 0) goto L6c
            goto L41
        L6c:
            r14 = r1
        L6d:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = r7.H(r8, r9, r10, r12)
            G1.a r7 = qb.l.f36499m
            if (r1 == r7) goto La0
            G1.a r7 = qb.l.f36501o
            if (r1 != r7) goto L8a
            long r7 = r13.t()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L41
            r14.b()
            goto L41
        L8a:
            G1.a r7 = qb.l.f36500n
            if (r1 != r7) goto L9b
            r6.f36474c = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.D(r2, r3, r4, r6)
            if (r13 != r0) goto L99
            return r0
        L99:
            r14 = r13
            goto L9f
        L9b:
            r14.b()
            r14 = r1
        L9f:
            return r14
        La0:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.C(qb.j, P9.c):java.lang.Object");
    }

    public static final r b(j jVar, long j9, r rVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        long j11;
        jVar.getClass();
        r rVar2 = l.f36489a;
        k kVar = k.f36488a;
        loop0: while (true) {
            objA = AbstractC4463a.a(rVar, j9, kVar);
            if (!AbstractC4469g.f(objA)) {
                tb.y yVarD = AbstractC4469g.d(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36482h;
                    tb.y yVar = (tb.y) atomicReferenceFieldUpdater.get(jVar);
                    if (yVar.f37691c >= yVarD.f37691c) {
                        break loop0;
                    }
                    if (!yVarD.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(jVar, yVar, yVarD)) {
                        if (atomicReferenceFieldUpdater.get(jVar) != yVar) {
                            if (yVarD.f()) {
                                yVarD.e();
                            }
                        }
                    }
                    if (yVar.f()) {
                        yVar.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zF = AbstractC4469g.f(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36479e;
        if (zF) {
            jVar.x();
            if (rVar.f37691c * ((long) l.f36490b) >= atomicLongFieldUpdater2.get(jVar)) {
                return null;
            }
            rVar.b();
            return null;
        }
        r rVar3 = (r) AbstractC4469g.d(objA);
        long j12 = rVar3.f37691c;
        if (j12 <= j9) {
            return rVar3;
        }
        long j13 = ((long) l.f36490b) * j12;
        do {
            atomicLongFieldUpdater = f36478d;
            j10 = atomicLongFieldUpdater.get(jVar);
            j11 = 1152921504606846975L & j10;
            if (j11 >= j13) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(jVar, j10, j11 + (((long) ((int) (j10 >> 60))) << 60)));
        if (j12 * ((long) l.f36490b) >= atomicLongFieldUpdater2.get(jVar)) {
            return null;
        }
        rVar3.b();
        return null;
    }

    public static final void c(j jVar, Object obj, C4155k c4155k) {
        W9.l lVar = jVar.f36486b;
        if (lVar != null) {
            AbstractC4469g.a(lVar, obj, c4155k.f35634e);
        }
        c4155k.resumeWith(I4.d.e(jVar.s()));
    }

    public static final int d(j jVar, r rVar, int i7, Object obj, long j9, Object obj2, boolean z3) {
        jVar.getClass();
        rVar.n(i7, obj);
        if (z3) {
            return jVar.I(rVar, i7, obj, j9, obj2, z3);
        }
        Object objL = rVar.l(i7);
        if (objL == null) {
            if (jVar.h(j9)) {
                if (rVar.k(i7, null, l.f36492d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (rVar.k(i7, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof J0) {
            rVar.n(i7, null);
            if (jVar.F(objL, obj)) {
                rVar.o(i7, l.f36497i);
                return 0;
            }
            G1.a aVar = l.k;
            if (rVar.f36513f.getAndSet((i7 * 2) + 1, aVar) != aVar) {
                rVar.m(i7, true);
            }
            return 5;
        }
        return jVar.I(rVar, i7, obj, j9, obj2, z3);
    }

    public static void u(j jVar) {
        jVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36481g;
        if ((atomicLongFieldUpdater.addAndGet(jVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(jVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(long r5, qb.r r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f37691c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            tb.b r0 = r7.c()
            qb.r r0 = (qb.r) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            tb.b r5 = r7.c()
            qb.r r5 = (qb.r) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = qb.j.j
            java.lang.Object r6 = r5.get(r4)
            tb.y r6 = (tb.y) r6
            long r0 = r6.f37691c
            long r2 = r7.f37691c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.f()
            if (r5 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.A(long, qb.r):void");
    }

    public final Object B(N9.d frame, Object obj) {
        A0.f fVarB;
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        W9.l lVar = this.f36486b;
        if (lVar == null || (fVarB = AbstractC4469g.b(lVar, obj, null)) == null) {
            c4155k.resumeWith(I4.d.e(s()));
        } else {
            u0.b(fVarB, s());
            c4155k.resumeWith(I4.d.e(fVarB));
        }
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : J9.A.f4453a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(qb.r r17, int r18, long r19, P9.c r21) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.D(qb.r, int, long, P9.c):java.lang.Object");
    }

    public final void E(J0 j02, boolean z3) {
        if (j02 instanceof InterfaceC4153j) {
            ((N9.d) j02).resumeWith(I4.d.e(z3 ? r() : s()));
            return;
        }
        if (j02 instanceof y) {
            ((y) j02).f36523a.resumeWith(new q(new o(q())));
            return;
        }
        if (!(j02 instanceof C4294d)) {
            if (j02 instanceof InterfaceC4578f) {
                ((C4577e) ((InterfaceC4578f) j02)).g(this, l.f36498l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + j02).toString());
            }
        }
        C4294d c4294d = (C4294d) j02;
        C4155k c4155k = c4294d.f36467b;
        Intrinsics.checkNotNull(c4155k);
        c4294d.f36467b = null;
        c4294d.f36466a = l.f36498l;
        Throwable thQ = c4294d.f36468c.q();
        if (thQ == null) {
            c4155k.resumeWith(Boolean.FALSE);
        } else {
            c4155k.resumeWith(I4.d.e(thQ));
        }
    }

    public final boolean F(Object obj, Object obj2) {
        if (obj instanceof InterfaceC4578f) {
            return ((C4577e) ((InterfaceC4578f) obj)).g(this, obj2) == 0;
        }
        boolean z3 = obj instanceof y;
        W9.l lVar = this.f36486b;
        if (z3) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return l.a(((y) obj).f36523a, new q(obj2), lVar != null ? new C4295e(this, 1) : null);
        }
        if (!(obj instanceof C4294d)) {
            if (obj instanceof InterfaceC4153j) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return l.a((InterfaceC4153j) obj, obj2, lVar != null ? new C4295e(this, 0) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C4294d c4294d = (C4294d) obj;
        C4155k c4155k = c4294d.f36467b;
        Intrinsics.checkNotNull(c4155k);
        c4294d.f36467b = null;
        c4294d.f36466a = obj2;
        Boolean bool = Boolean.TRUE;
        W9.l lVar2 = c4294d.f36468c.f36486b;
        return l.a(c4155k, bool, lVar2 != null ? new C4292b(0, lVar2, obj2) : null);
    }

    public final boolean G(Object obj, r rVar, int i7) {
        EnumC4581i enumC4581i;
        boolean z3 = obj instanceof InterfaceC4153j;
        J9.A a3 = J9.A.f4453a;
        if (z3) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return l.a((InterfaceC4153j) obj, a3, null);
        }
        if (!(obj instanceof InterfaceC4578f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iG = ((C4577e) obj).g(this, a3);
        if (iG == 0) {
            enumC4581i = EnumC4581i.f38657a;
        } else if (iG == 1) {
            enumC4581i = EnumC4581i.f38658b;
        } else if (iG == 2) {
            enumC4581i = EnumC4581i.f38659c;
        } else {
            if (iG != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iG).toString());
            }
            enumC4581i = EnumC4581i.f38660d;
        }
        if (enumC4581i == EnumC4581i.f38658b) {
            rVar.n(i7, null);
        }
        return enumC4581i == EnumC4581i.f38657a;
    }

    public final Object H(r rVar, int i7, long j9, Object obj) {
        Object objL = rVar.l(i7);
        AtomicReferenceArray atomicReferenceArray = rVar.f36513f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36478d;
        if (objL == null) {
            if (j9 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return l.f36500n;
                }
                if (rVar.k(i7, objL, obj)) {
                    o();
                    return l.f36499m;
                }
            }
        } else if (objL == l.f36492d && rVar.k(i7, objL, l.f36497i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i7 * 2);
            rVar.n(i7, null);
            return obj2;
        }
        while (true) {
            Object objL2 = rVar.l(i7);
            if (objL2 == null || objL2 == l.f36493e) {
                if (j9 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (rVar.k(i7, objL2, l.f36496h)) {
                        o();
                        return l.f36501o;
                    }
                } else {
                    if (obj == null) {
                        return l.f36500n;
                    }
                    if (rVar.k(i7, objL2, obj)) {
                        o();
                        return l.f36499m;
                    }
                }
            } else {
                if (objL2 != l.f36492d) {
                    G1.a aVar = l.j;
                    if (objL2 != aVar && objL2 != l.f36496h) {
                        if (objL2 == l.f36498l) {
                            o();
                            return l.f36501o;
                        }
                        if (objL2 != l.f36495g && rVar.k(i7, objL2, l.f36494f)) {
                            boolean z3 = objL2 instanceof F;
                            if (z3) {
                                objL2 = ((F) objL2).f36455a;
                            }
                            if (G(objL2, rVar, i7)) {
                                rVar.o(i7, l.f36497i);
                                o();
                                Object obj3 = atomicReferenceArray.get(i7 * 2);
                                rVar.n(i7, null);
                                return obj3;
                            }
                            rVar.o(i7, aVar);
                            rVar.i();
                            if (z3) {
                                o();
                            }
                            return l.f36501o;
                        }
                    }
                    return l.f36501o;
                }
                if (rVar.k(i7, objL2, l.f36497i)) {
                    o();
                    Object obj4 = atomicReferenceArray.get(i7 * 2);
                    rVar.n(i7, null);
                    return obj4;
                }
            }
        }
    }

    public final int I(r rVar, int i7, Object obj, long j9, Object obj2, boolean z3) {
        while (true) {
            Object objL = rVar.l(i7);
            if (objL == null) {
                if (!h(j9) || z3) {
                    if (z3) {
                        if (rVar.k(i7, null, l.j)) {
                            rVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (rVar.k(i7, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (rVar.k(i7, null, l.f36492d)) {
                    return 1;
                }
            } else {
                if (objL != l.f36493e) {
                    G1.a aVar = l.k;
                    if (objL == aVar) {
                        rVar.n(i7, null);
                        return 5;
                    }
                    if (objL == l.f36496h) {
                        rVar.n(i7, null);
                        return 5;
                    }
                    if (objL == l.f36498l) {
                        rVar.n(i7, null);
                        x();
                        return 4;
                    }
                    rVar.n(i7, null);
                    if (objL instanceof F) {
                        objL = ((F) objL).f36455a;
                    }
                    if (F(objL, obj)) {
                        rVar.o(i7, l.f36497i);
                        return 0;
                    }
                    if (rVar.f36513f.getAndSet((i7 * 2) + 1, aVar) == aVar) {
                        return 5;
                    }
                    rVar.m(i7, true);
                    return 5;
                }
                if (rVar.k(i7, objL, l.f36492d)) {
                    return 1;
                }
            }
        }
    }

    public final void J(long j9) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        long j11;
        if (z()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f36480f;
        } while (atomicLongFieldUpdater.get(this) <= j9);
        int i7 = l.f36491c;
        int i9 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36481g;
            if (i9 >= i7) {
                do {
                    j10 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j10, 4611686018427387904L + (j10 & 4611686018427387903L)));
                while (true) {
                    long j12 = atomicLongFieldUpdater.get(this);
                    long j13 = atomicLongFieldUpdater2.get(this);
                    long j14 = j13 & 4611686018427387903L;
                    boolean z3 = (j13 & 4611686018427387904L) != 0;
                    if (j12 == j14 && j12 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z3) {
                        atomicLongFieldUpdater2.compareAndSet(this, j13, j14 + 4611686018427387904L);
                    }
                }
                do {
                    j11 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j11, j11 & 4611686018427387903L));
                return;
            }
            long j15 = atomicLongFieldUpdater.get(this);
            if (j15 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j15 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i9++;
            }
        }
    }

    @Override // qb.z
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(true, cancellationException);
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f0, code lost:
    
        r5 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        c(r26, r28, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f6, code lost:
    
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fb, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0142, code lost:
    
        if (r23 >= r5.get(r26)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0144, code lost:
    
        r21.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0147, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0149, code lost:
    
        c(r26, r28, r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [ob.k] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // qb.InterfaceC4288A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(N9.d r27, java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.e(N9.d, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r1;
     */
    @Override // qb.InterfaceC4288A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.f(java.lang.Object):java.lang.Object");
    }

    @Override // qb.z
    public final Y1.h g() {
        C4296f c4296f = C4296f.f36470a;
        Intrinsics.checkNotNull(c4296f, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        W9.q qVar = (W9.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(c4296f, 3);
        g gVar = g.f36471a;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new Y1.h(27, this, qVar, (W9.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(gVar, 3), this.f36487c);
    }

    public final boolean h(long j9) {
        return j9 < f36480f.get(this) || j9 < f36479e.get(this) + ((long) this.f36485a);
    }

    public final boolean i(Throwable th) {
        return j(false, th);
    }

    public final boolean j(boolean z3, Throwable th) {
        boolean z7;
        long j9;
        long j10;
        long j11;
        Object obj;
        long j12;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36478d;
        if (z3) {
            do {
                j13 = atomicLongFieldUpdater.get(this);
                if (((int) (j13 >> 60)) != 0) {
                    break;
                }
                r rVar = l.f36489a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j13, (((long) 1) << 60) + (j13 & 1152921504606846975L)));
        }
        G1.a aVar = l.f36505s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, th)) {
                z7 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != aVar) {
                z7 = false;
                break;
            }
        }
        if (z3) {
            do {
                j12 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j12, (((long) 3) << 60) + (j12 & 1152921504606846975L)));
        } else {
            do {
                j9 = atomicLongFieldUpdater.get(this);
                int i7 = (int) (j9 >> 60);
                if (i7 == 0) {
                    j10 = j9 & 1152921504606846975L;
                    j11 = 2;
                } else {
                    if (i7 != 1) {
                        break;
                    }
                    j10 = j9 & 1152921504606846975L;
                    j11 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j9, (j11 << 60) + j10));
        }
        x();
        if (z7) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f36484l;
                obj = atomicReferenceFieldUpdater2.get(this);
                G1.a aVar2 = obj == null ? l.f36503q : l.f36504r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, aVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                ((W9.l) obj).invoke(q());
            }
        }
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (qb.r) ((tb.AbstractC4464b) tb.AbstractC4464b.f37648b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final qb.r k(long r13) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.k(long):qb.r");
    }

    @Override // qb.z
    public final Object l() {
        r rVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36479e;
        long j9 = atomicLongFieldUpdater.get(this);
        long j10 = f36478d.get(this);
        if (v(j10, true)) {
            return new o(q());
        }
        long j11 = j10 & 1152921504606846975L;
        Object obj = q.f36510b;
        if (j9 >= j11) {
            return obj;
        }
        Object obj2 = l.k;
        r rVar2 = (r) f36483i.get(this);
        while (!w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = l.f36490b;
            long j13 = andIncrement / j12;
            int i7 = (int) (andIncrement % j12);
            if (rVar2.f37691c != j13) {
                r rVarP = p(j13, rVar2);
                if (rVarP == null) {
                    continue;
                } else {
                    rVar = rVarP;
                }
            } else {
                rVar = rVar2;
            }
            Object objH = H(rVar, i7, andIncrement, obj2);
            if (objH == l.f36499m) {
                J0 j02 = obj2 instanceof J0 ? (J0) obj2 : null;
                if (j02 != null) {
                    j02.c(rVar, i7);
                }
                J(andIncrement);
                rVar.i();
            } else if (objH == l.f36501o) {
                if (andIncrement < t()) {
                    rVar.b();
                }
                rVar2 = rVar;
            } else {
                if (objH == l.f36500n) {
                    throw new IllegalStateException("unexpected");
                }
                rVar.b();
                obj = objH;
            }
            return obj;
        }
        return new o(q());
    }

    @Override // qb.z
    public final Object m(sb.l lVar) {
        return C(this, lVar);
    }

    public final void n(long j9) {
        A0.f fVarB;
        r rVar = (r) f36483i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f36479e;
            long j10 = atomicLongFieldUpdater.get(this);
            if (j9 < Math.max(((long) this.f36485a) + j10, f36480f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j10, j10 + 1)) {
                long j11 = l.f36490b;
                long j12 = j10 / j11;
                int i7 = (int) (j10 % j11);
                if (rVar.f37691c != j12) {
                    r rVarP = p(j12, rVar);
                    if (rVarP == null) {
                        continue;
                    } else {
                        rVar = rVarP;
                    }
                }
                Object objH = H(rVar, i7, j10, null);
                if (objH != l.f36501o) {
                    rVar.b();
                    W9.l lVar = this.f36486b;
                    if (lVar != null && (fVarB = AbstractC4469g.b(lVar, objH, null)) != null) {
                        throw fVarB;
                    }
                } else if (j10 < t()) {
                    rVar.b();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0194, code lost:
    
        u(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0197, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.o():void");
    }

    public final r p(long j9, r rVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        r rVar2 = l.f36489a;
        k kVar = k.f36488a;
        loop0: while (true) {
            objA = AbstractC4463a.a(rVar, j9, kVar);
            if (!AbstractC4469g.f(objA)) {
                tb.y yVarD = AbstractC4469g.d(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36483i;
                    tb.y yVar = (tb.y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.f37691c >= yVarD.f37691c) {
                        break loop0;
                    }
                    if (!yVarD.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarD)) {
                        if (atomicReferenceFieldUpdater.get(this) != yVar) {
                            if (yVarD.f()) {
                                yVarD.e();
                            }
                        }
                    }
                    if (yVar.f()) {
                        yVar.e();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC4469g.f(objA)) {
            x();
            if (rVar.f37691c * ((long) l.f36490b) >= t()) {
                return null;
            }
            rVar.b();
            return null;
        }
        r rVar3 = (r) AbstractC4469g.d(objA);
        boolean z3 = z();
        long j11 = rVar3.f37691c;
        if (!z3 && j9 <= f36480f.get(this) / ((long) l.f36490b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                tb.y yVar2 = (tb.y) atomicReferenceFieldUpdater2.get(this);
                if (yVar2.f37691c >= j11 || !rVar3.j()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, yVar2, rVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != yVar2) {
                        if (rVar3.f()) {
                            rVar3.e();
                        }
                    }
                }
                if (yVar2.f()) {
                    yVar2.e();
                }
            }
        }
        if (j11 <= j9) {
            return rVar3;
        }
        long j12 = ((long) l.f36490b) * j11;
        do {
            atomicLongFieldUpdater = f36479e;
            j10 = atomicLongFieldUpdater.get(this);
            if (j10 >= j12) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j12));
        if (j11 * ((long) l.f36490b) >= t()) {
            return null;
        }
        rVar3.b();
        return null;
    }

    public final Throwable q() {
        return (Throwable) k.get(this);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new t("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new C3829x("Channel was closed") : thQ;
    }

    public final long t() {
        return f36478d.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b1, code lost:
    
        r3 = (qb.r) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b8, code lost:
    
        if (r3 != null) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        r0 = (qb.r) ((tb.AbstractC4464b) tb.AbstractC4464b.f37648b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(long r19, boolean r21) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.j.v(long, boolean):boolean");
    }

    public final boolean w() {
        return v(f36478d.get(this), true);
    }

    public final boolean x() {
        return v(f36478d.get(this), false);
    }

    public boolean y() {
        return false;
    }

    public final boolean z() {
        long j9 = f36480f.get(this);
        return j9 == 0 || j9 == Long.MAX_VALUE;
    }
}
