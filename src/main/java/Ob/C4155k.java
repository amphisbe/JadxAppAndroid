package ob;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;
import tb.C4468f;

/* JADX INFO: renamed from: ob.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4155k extends K implements InterfaceC4153j, P9.d, J0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35630f = AtomicIntegerFieldUpdater.newUpdater(C4155k.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35631g = AtomicReferenceFieldUpdater.newUpdater(C4155k.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35632h = AtomicReferenceFieldUpdater.newUpdater(C4155k.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N9.d f35633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N9.i f35634e;

    public C4155k(int i7, N9.d dVar) {
        super(i7);
        this.f35633d = dVar;
        this.f35634e = dVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C4137b.f35608a;
    }

    public static Object C(v0 v0Var, Object obj, int i7, W9.q qVar) {
        if ((obj instanceof C4164t) || !AbstractC4133C.v(i7)) {
            return obj;
        }
        if (qVar != null || (v0Var instanceof InterfaceC4151i)) {
            return new C4163s(obj, v0Var instanceof InterfaceC4151i ? (InterfaceC4151i) v0Var : null, qVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(v0 v0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + v0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i7, W9.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35631g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof v0) {
                Object objC = C((v0) obj2, obj, i7, qVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!w()) {
                    m();
                }
                o(i7);
                return;
            }
            if (obj2 instanceof C4157l) {
                C4157l c4157l = (C4157l) obj2;
                c4157l.getClass();
                if (C4157l.f35635c.compareAndSet(c4157l, 0, 1)) {
                    if (qVar != null) {
                        j(qVar, c4157l.f35658a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final void B(AbstractC4167w abstractC4167w) {
        J9.A a3 = J9.A.f4453a;
        N9.d dVar = this.f35633d;
        C4468f c4468f = dVar instanceof C4468f ? (C4468f) dVar : null;
        A(a3, (c4468f != null ? c4468f.f37653d : null) == abstractC4167w ? 4 : this.f35583c, null);
    }

    public final G1.a D(Object obj, W9.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35631g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof v0;
            G1.a aVar = AbstractC4133C.f35559a;
            if (!z3) {
                boolean z7 = obj2 instanceof C4163s;
                return null;
            }
            Object objC = C((v0) obj2, obj, this.f35583c, qVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!w()) {
                m();
            }
            return aVar;
        }
    }

    @Override // ob.K
    public final void a(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35631g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof v0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C4164t) {
                return;
            }
            if (!(obj instanceof C4163s)) {
                C4163s c4163s = new C4163s(obj, (InterfaceC4151i) null, (W9.q) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4163s)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C4163s c4163s2 = (C4163s) obj;
            if (c4163s2.f35656e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C4163s c4163sA = C4163s.a(c4163s2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4163sA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC4151i interfaceC4151i = c4163s2.f35653b;
            if (interfaceC4151i != null) {
                i(interfaceC4151i, cancellationException);
            }
            W9.q qVar = c4163s2.f35654c;
            if (qVar != null) {
                j(qVar, cancellationException, c4163s2.f35652a);
                return;
            }
            return;
        }
    }

    @Override // ob.InterfaceC4153j
    public final G1.a b(Object obj, W9.q qVar) {
        return D(obj, qVar);
    }

    @Override // ob.J0
    public final void c(tb.y yVar, int i7) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f35630f;
            i9 = atomicIntegerFieldUpdater.get(this);
            if ((i9 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, ((i9 >> 29) << 29) + i7));
        v(yVar);
    }

    @Override // ob.K
    public final N9.d d() {
        return this.f35633d;
    }

    @Override // ob.K
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // ob.K
    public final Object f(Object obj) {
        return obj instanceof C4163s ? ((C4163s) obj).f35652a : obj;
    }

    @Override // P9.d
    public final P9.d getCallerFrame() {
        N9.d dVar = this.f35633d;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // N9.d
    public final N9.i getContext() {
        return this.f35634e;
    }

    @Override // ob.K
    public final Object h() {
        return f35631g.get(this);
    }

    public final void i(InterfaceC4151i interfaceC4151i, Throwable th) {
        try {
            interfaceC4151i.a(th);
        } catch (Throwable th2) {
            AbstractC4133C.s(this.f35634e, new A0.f("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // ob.InterfaceC4153j
    public final boolean isActive() {
        return f35631g.get(this) instanceof v0;
    }

    public final void j(W9.q qVar, Throwable th, Object obj) {
        N9.i iVar = this.f35634e;
        try {
            qVar.invoke(th, obj, iVar);
        } catch (Throwable th2) {
            AbstractC4133C.s(iVar, new A0.f("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(tb.y yVar, Throwable th) {
        N9.i iVar = this.f35634e;
        int i7 = f35630f.get(this) & 536870911;
        if (i7 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            yVar.h(i7, iVar);
        } catch (Throwable th2) {
            AbstractC4133C.s(iVar, new A0.f("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean l(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35631g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof v0)) {
                return false;
            }
            C4157l c4157l = new C4157l(this, th, (obj instanceof InterfaceC4151i) || (obj instanceof tb.y));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4157l)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            v0 v0Var = (v0) obj;
            if (v0Var instanceof InterfaceC4151i) {
                i((InterfaceC4151i) obj, th);
            } else if (v0Var instanceof tb.y) {
                k((tb.y) obj, th);
            }
            if (!w()) {
                m();
            }
            o(this.f35583c);
            return true;
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35632h;
        O o9 = (O) atomicReferenceFieldUpdater.get(this);
        if (o9 == null) {
            return;
        }
        o9.dispose();
        atomicReferenceFieldUpdater.set(this, u0.f35660a);
    }

    @Override // ob.InterfaceC4153j
    public final void n(Object obj, W9.q qVar) {
        A(obj, this.f35583c, qVar);
    }

    public final void o(int i7) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f35630f;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z3 = i7 == 4;
                N9.d dVar = this.f35633d;
                if (z3 || !(dVar instanceof C4468f) || AbstractC4133C.v(i7) != AbstractC4133C.v(this.f35583c)) {
                    AbstractC4133C.z(this, dVar, z3);
                    return;
                }
                C4468f c4468f = (C4468f) dVar;
                AbstractC4167w abstractC4167w = c4468f.f37653d;
                N9.i context = c4468f.f37654e.getContext();
                if (abstractC4167w.isDispatchNeeded(context)) {
                    abstractC4167w.dispatch(context, this);
                    return;
                }
                W wA = A0.a();
                if (wA.q()) {
                    wA.m(this);
                    return;
                }
                wA.p(true);
                try {
                    AbstractC4133C.z(this, dVar, true);
                    do {
                    } while (wA.u());
                } finally {
                    try {
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1073741824 + (536870911 & i9)));
    }

    @Override // ob.InterfaceC4153j
    public final void p(Object obj) {
        o(this.f35583c);
    }

    public Throwable q(p0 p0Var) {
        return p0Var.h();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        boolean zW = w();
        do {
            atomicIntegerFieldUpdater = f35630f;
            i7 = atomicIntegerFieldUpdater.get(this);
            int i9 = i7 >> 29;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zW) {
                    z();
                }
                Object obj = f35631g.get(this);
                if (obj instanceof C4164t) {
                    throw ((C4164t) obj).f35658a;
                }
                if (AbstractC4133C.v(this.f35583c)) {
                    InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) this.f35634e.get(C4148g0.f35625a);
                    if (interfaceC4150h0 != null && !interfaceC4150h0.isActive()) {
                        CancellationException cancellationExceptionH = interfaceC4150h0.h();
                        a(cancellationExceptionH);
                        throw cancellationExceptionH;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, com.ss.ttm.player.C.ENCODING_PCM_A_LAW + (536870911 & i7)));
        if (((O) f35632h.get(this)) == null) {
            t();
        }
        if (zW) {
            z();
        }
        return O9.a.f6161a;
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        Throwable thA = J9.l.a(obj);
        if (thA != null) {
            obj = new C4164t(false, thA);
        }
        A(obj, this.f35583c, null);
    }

    public final void s() {
        O oT = t();
        if (oT == null || (f35631g.get(this) instanceof v0)) {
            return;
        }
        oT.dispose();
        f35632h.set(this, u0.f35660a);
    }

    public final O t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) this.f35634e.get(C4148g0.f35625a);
        if (interfaceC4150h0 == null) {
            return null;
        }
        O oT = AbstractC4133C.t(interfaceC4150h0, new C4158m(this, 0));
        do {
            atomicReferenceFieldUpdater = f35632h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, oT)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return oT;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y());
        sb2.append('(');
        sb2.append(AbstractC4133C.D(this.f35633d));
        sb2.append("){");
        Object obj = f35631g.get(this);
        sb2.append(obj instanceof v0 ? "Active" : obj instanceof C4157l ? "Cancelled" : "Completed");
        sb2.append("}@");
        sb2.append(AbstractC4133C.p(this));
        return sb2.toString();
    }

    public final void u(W9.l lVar) {
        v(new C4149h(lVar, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ba, code lost:
    
        x(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00bd, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(ob.v0 r10) {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ob.C4155k.f35631g
            java.lang.Object r7 = r0.get(r9)
            boolean r1 = r7 instanceof ob.C4137b
            if (r1 == 0) goto L18
        La:
            boolean r1 = r0.compareAndSet(r9, r7, r10)
            if (r1 == 0) goto L11
            return
        L11:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto La
            goto L0
        L18:
            boolean r1 = r7 instanceof ob.InterfaceC4151i
            r2 = 0
            if (r1 != 0) goto Lba
            boolean r1 = r7 instanceof tb.y
            if (r1 != 0) goto Lba
            boolean r1 = r7 instanceof ob.C4164t
            if (r1 == 0) goto L5c
            r0 = r7
            ob.t r0 = (ob.C4164t) r0
            r0.getClass()
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = ob.C4164t.f35657b
            r4 = 0
            boolean r1 = r3.compareAndSet(r0, r4, r1)
            if (r1 == 0) goto L58
            boolean r1 = r7 instanceof ob.C4157l
            if (r1 == 0) goto L57
            boolean r1 = r7 instanceof ob.C4164t
            if (r1 == 0) goto L3e
            goto L3f
        L3e:
            r0 = r2
        L3f:
            if (r0 == 0) goto L43
            java.lang.Throwable r2 = r0.f35658a
        L43:
            boolean r0 = r10 instanceof ob.InterfaceC4151i
            if (r0 == 0) goto L4d
            ob.i r10 = (ob.InterfaceC4151i) r10
            r9.i(r10, r2)
            goto L57
        L4d:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
            tb.y r10 = (tb.y) r10
            r9.k(r10, r2)
        L57:
            return
        L58:
            x(r10, r7)
            throw r2
        L5c:
            boolean r1 = r7 instanceof ob.C4163s
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L95
            r1 = r7
            ob.s r1 = (ob.C4163s) r1
            ob.i r4 = r1.f35653b
            if (r4 != 0) goto L91
            boolean r4 = r10 instanceof tb.y
            if (r4 == 0) goto L6e
            return
        L6e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r3)
            r3 = r10
            ob.i r3 = (ob.InterfaceC4151i) r3
            java.lang.Throwable r4 = r1.f35656e
            if (r4 == 0) goto L7c
            r9.i(r3, r4)
            return
        L7c:
            r4 = 29
            ob.s r1 = ob.C4163s.a(r1, r3, r2, r4)
        L82:
            boolean r2 = r0.compareAndSet(r9, r7, r1)
            if (r2 == 0) goto L89
            return
        L89:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r7) goto L82
            goto L0
        L91:
            x(r10, r7)
            throw r2
        L95:
            boolean r1 = r10 instanceof tb.y
            if (r1 == 0) goto L9a
            return
        L9a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r3)
            r3 = r10
            ob.i r3 = (ob.InterfaceC4151i) r3
            ob.s r8 = new ob.s
            r4 = 0
            r5 = 0
            r6 = 28
            r1 = r8
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
        Lab:
            boolean r1 = r0.compareAndSet(r9, r7, r8)
            if (r1 == 0) goto Lb2
            return
        Lb2:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto Lab
            goto L0
        Lba:
            x(r10, r7)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.C4155k.v(ob.v0):void");
    }

    public final boolean w() {
        if (this.f35583c == 2) {
            N9.d dVar = this.f35633d;
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C4468f c4468f = (C4468f) dVar;
            c4468f.getClass();
            if (C4468f.f37652h.get(c4468f) != null) {
                return true;
            }
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        N9.d dVar = this.f35633d;
        Throwable th = null;
        C4468f c4468f = dVar instanceof C4468f ? (C4468f) dVar : null;
        if (c4468f != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4468f.f37652h;
                Object obj = atomicReferenceFieldUpdater.get(c4468f);
                G1.a aVar = AbstractC4469g.f37658b;
                if (obj == aVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c4468f, aVar, this)) {
                        if (atomicReferenceFieldUpdater.get(c4468f) != aVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c4468f, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c4468f) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m();
            l(th);
        }
    }
}
