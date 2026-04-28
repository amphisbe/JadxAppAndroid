package ob;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import nb.C4088a;
import o4.C4113f;
import tb.AbstractC4469g;
import tb.C4465c;
import tb.C4468f;
import vb.C4545e;

/* JADX INFO: renamed from: ob.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4133C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G1.a f35559a = new G1.a("RESUME_TOKEN", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G1.a f35560b = new G1.a("REMOVED_TASK", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G1.a f35561c = new G1.a("CLOSED_EMPTY", 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G1.a f35562d = new G1.a("COMPLETING_ALREADY", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G1.a f35563e = new G1.a("COMPLETING_WAITING_CHILDREN", 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G1.a f35564f = new G1.a("COMPLETING_RETRY", 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G1.a f35565g = new G1.a("TOO_LATE_TO_CANCEL", 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G1.a f35566h = new G1.a("SEALED", 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final P f35567i = new P(false);
    public static final P j = new P(true);

    public static final Object A(N9.i iVar, W9.p pVar) throws Throwable {
        W wA;
        N9.i iVarA;
        Thread threadCurrentThread = Thread.currentThread();
        N9.h hVar = N9.e.f5970a;
        N9.f fVar = (N9.f) iVar.get(hVar);
        N9.j jVar = N9.j.f5971a;
        if (fVar == null) {
            wA = A0.a();
            iVarA = AbstractC4165u.a(jVar, iVar.plus(wA), true);
            C4545e c4545e = M.f35587a;
            if (iVarA != c4545e && iVarA.get(hVar) == null) {
                iVarA = iVarA.plus(c4545e);
            }
        } else {
            if (fVar instanceof W) {
            }
            wA = (W) A0.f35550a.get();
            iVarA = AbstractC4165u.a(jVar, iVar, true);
            C4545e c4545e2 = M.f35587a;
            if (iVarA != c4545e2 && iVarA.get(hVar) == null) {
                iVarA = iVarA.plus(c4545e2);
            }
        }
        C4145f c4145f = new C4145f(iVarA, threadCurrentThread, wA);
        c4145f.b0(EnumC4132B.f35551a, c4145f, pVar);
        W w9 = c4145f.f35621e;
        if (w9 != null) {
            int i7 = W.f35600d;
            w9.p(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jS = w9 != null ? w9.s() : Long.MAX_VALUE;
                if (c4145f.K()) {
                    if (w9 != null) {
                        int i9 = W.f35600d;
                        w9.l(false);
                    }
                    Object objF = F(p0.f35649a.get(c4145f));
                    C4164t c4164t = objF instanceof C4164t ? (C4164t) objF : null;
                    if (c4164t == null) {
                        return objF;
                    }
                    throw c4164t.f35658a;
                }
                LockSupport.parkNanos(c4145f, jS);
            } catch (Throwable th) {
                if (w9 != null) {
                    int i10 = W.f35600d;
                    w9.l(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c4145f.t(interruptedException);
        throw interruptedException;
    }

    public static Object C(W9.a aVar, P9.c cVar) {
        return G(N9.j.f5971a, new C4144e0(aVar, null), cVar);
    }

    public static final String D(N9.d dVar) {
        Object objE;
        if (dVar instanceof C4468f) {
            return ((C4468f) dVar).toString();
        }
        try {
            objE = dVar + '@' + p(dVar);
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (J9.l.a(objE) != null) {
            objE = dVar.getClass().getName() + '@' + p(dVar);
        }
        return (String) objE;
    }

    public static final long E(long j9) {
        nb.g gVar = C4088a.f35201b;
        boolean z3 = j9 > 0;
        if (z3) {
            return C4088a.d(C4088a.g(j9, M4.l.G(999999L, nb.c.f35206b)));
        }
        if (z3) {
            throw new A0.f();
        }
        return 0L;
    }

    public static final Object F(Object obj) {
        InterfaceC4140c0 interfaceC4140c0;
        C4142d0 c4142d0 = obj instanceof C4142d0 ? (C4142d0) obj : null;
        return (c4142d0 == null || (interfaceC4140c0 = c4142d0.f35615a) == null) ? obj : interfaceC4140c0;
    }

    public static final Object G(N9.i iVar, W9.p pVar, N9.d frame) {
        Object objF;
        N9.i context = frame.getContext();
        N9.i iVarPlus = !((Boolean) iVar.fold(Boolean.FALSE, new C4113f(2))).booleanValue() ? context.plus(iVar) : AbstractC4165u.a(context, iVar, false);
        m(iVarPlus);
        if (iVarPlus == context) {
            tb.x xVar = new tb.x(frame, iVarPlus);
            objF = android.support.v4.media.session.a.Q(xVar, xVar, pVar);
        } else {
            N9.e eVar = N9.e.f5970a;
            if (Intrinsics.areEqual(iVarPlus.get(eVar), context.get(eVar))) {
                H0 h02 = new H0(frame, iVarPlus);
                N9.i iVar2 = h02.f35606c;
                Object objM = AbstractC4469g.m(iVar2, null);
                try {
                    Object objQ = android.support.v4.media.session.a.Q(h02, h02, pVar);
                    AbstractC4469g.h(iVar2, objM);
                    objF = objQ;
                } catch (Throwable th) {
                    AbstractC4469g.h(iVar2, objM);
                    throw th;
                }
            } else {
                J j9 = new J(frame, iVarPlus);
                try {
                    AbstractC4469g.i(fc.a.t(fc.a.i(j9, j9, pVar)), J9.A.f4453a);
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = J.f35582e;
                        int i7 = atomicIntegerFieldUpdater.get(j9);
                        if (i7 != 0) {
                            if (i7 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objF = F(p0.f35649a.get(j9));
                            if (objF instanceof C4164t) {
                                throw ((C4164t) objF).f35658a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(j9, 0, 1)) {
                            objF = O9.a.f6161a;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    j9.resumeWith(I4.d.e(th2));
                    throw th2;
                }
            }
        }
        if (objF == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objF;
    }

    public static C4162q a() {
        C4162q c4162q = new C4162q(true);
        c4162q.I(null);
        return c4162q;
    }

    public static final C4465c b(N9.i iVar) {
        if (iVar.get(C4148g0.f35625a) == null) {
            iVar = iVar.plus(c());
        }
        return new C4465c(iVar);
    }

    public static C4154j0 c() {
        return new C4154j0(null);
    }

    public static final C4465c d() {
        y0 y0VarE = e();
        C4545e c4545e = M.f35587a;
        return new C4465c(com.facebook.appevents.i.s(y0VarE, tb.r.f37683a));
    }

    public static y0 e() {
        return new y0(null);
    }

    public static final Executor f(AbstractC4167w abstractC4167w) {
        Executor executorL;
        Y y10 = abstractC4167w instanceof Y ? (Y) abstractC4167w : null;
        return (y10 == null || (executorL = y10.l()) == null) ? new L(abstractC4167w) : executorL;
    }

    public static G g(InterfaceC4131A interfaceC4131A, W9.p pVar) {
        N9.j jVar = N9.j.f5971a;
        EnumC4132B enumC4132B = EnumC4132B.f35551a;
        N9.i iVarB = AbstractC4165u.b(interfaceC4131A, jVar);
        EnumC4132B enumC4132B2 = EnumC4132B.f35551a;
        G g10 = new G(iVarB, true);
        g10.b0(enumC4132B, g10, pVar);
        return g10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void h(P9.c r4) {
        /*
            boolean r0 = r4 instanceof ob.I
            if (r0 == 0) goto L13
            r0 = r4
            ob.I r0 = (ob.I) r0
            int r1 = r0.f35580b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35580b = r1
            goto L18
        L13:
            ob.I r0 = new ob.I
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f35579a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f35580b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            I4.d.u(r4)
            goto L4e
        L2f:
            I4.d.u(r4)
            r0.f35580b = r3
            ob.k r4 = new ob.k
            N9.d r2 = fc.a.t(r0)
            r4.<init>(r3, r2)
            r4.s()
            java.lang.Object r4 = r4.r()
            if (r4 != r1) goto L4b
            java.lang.String r2 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
        L4b:
            if (r4 != r1) goto L4e
            return
        L4e:
            A0.f r4 = new A0.f
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.AbstractC4133C.h(P9.c):void");
    }

    public static void i(InterfaceC4131A interfaceC4131A) {
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) interfaceC4131A.getCoroutineContext().get(C4148g0.f35625a);
        if (interfaceC4150h0 != null) {
            interfaceC4150h0.a(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC4131A).toString());
        }
    }

    public static final Object j(W9.p pVar, N9.d frame) throws Throwable {
        tb.x xVar = new tb.x(frame, frame.getContext());
        Object objQ = android.support.v4.media.session.a.Q(xVar, xVar, pVar);
        if (objQ == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objQ;
    }

    public static final Object k(long j9, N9.d frame) {
        J9.A a3 = J9.A.f4453a;
        if (j9 <= 0) {
            return a3;
        }
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        if (j9 < Long.MAX_VALUE) {
            o(c4155k.f35634e).f(j9, c4155k);
        }
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : a3;
    }

    public static final long l(long j9) {
        if (j9 <= 0) {
            return 0L;
        }
        if (j9 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j9;
    }

    public static final void m(N9.i iVar) {
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) iVar.get(C4148g0.f35625a);
        if (interfaceC4150h0 != null && !interfaceC4150h0.isActive()) {
            throw interfaceC4150h0.h();
        }
    }

    public static final AbstractC4167w n(Executor executor) {
        AbstractC4167w abstractC4167w;
        L l9 = executor instanceof L ? (L) executor : null;
        return (l9 == null || (abstractC4167w = l9.f35586a) == null) ? new Z(executor) : abstractC4167w;
    }

    public static final H o(N9.i iVar) {
        N9.g gVar = iVar.get(N9.e.f5970a);
        H h9 = gVar instanceof H ? (H) gVar : null;
        return h9 == null ? E.f35572a : h9;
    }

    public static final String p(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final InterfaceC4150h0 q(N9.i iVar) {
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) iVar.get(C4148g0.f35625a);
        if (interfaceC4150h0 != null) {
            return interfaceC4150h0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final C4155k r(N9.d dVar) {
        C4155k c4155k;
        C4155k c4155k2;
        if (!(dVar instanceof C4468f)) {
            return new C4155k(1, dVar);
        }
        C4468f c4468f = (C4468f) dVar;
        c4468f.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4468f.f37652h;
            Object obj = atomicReferenceFieldUpdater.get(c4468f);
            G1.a aVar = AbstractC4469g.f37658b;
            c4155k = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c4468f, aVar);
                c4155k2 = null;
                break;
            }
            if (obj instanceof C4155k) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c4468f, obj, aVar)) {
                    if (atomicReferenceFieldUpdater.get(c4468f) != obj) {
                        break;
                    }
                }
                c4155k2 = (C4155k) obj;
                break loop0;
            }
            if (obj != aVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c4155k2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C4155k.f35631g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c4155k2);
            if (!(obj2 instanceof C4163s) || ((C4163s) obj2).f35655d == null) {
                C4155k.f35630f.set(c4155k2, 536870911);
                atomicReferenceFieldUpdater2.set(c4155k2, C4137b.f35608a);
                c4155k = c4155k2;
            } else {
                c4155k2.m();
            }
            if (c4155k != null) {
                return c4155k;
            }
        }
        return new C4155k(2, dVar);
    }

    public static final void s(N9.i iVar, Throwable th) {
        try {
            InterfaceC4169y interfaceC4169y = (InterfaceC4169y) iVar.get(C4168x.f35663a);
            if (interfaceC4169y != null) {
                interfaceC4169y.handleException(iVar, th);
            } else {
                AbstractC4469g.e(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                y6.u0.b(runtimeException, th);
                th = runtimeException;
            }
            AbstractC4469g.e(iVar, th);
        }
    }

    public static O t(InterfaceC4150h0 interfaceC4150h0, l0 l0Var) {
        return interfaceC4150h0 instanceof p0 ? ((p0) interfaceC4150h0).J(true, l0Var) : interfaceC4150h0.i(l0Var.i(), true, new C4156k0(1, l0Var, l0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static final boolean u(InterfaceC4131A interfaceC4131A) {
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) interfaceC4131A.getCoroutineContext().get(C4148g0.f35625a);
        if (interfaceC4150h0 != null) {
            return interfaceC4150h0.isActive();
        }
        return true;
    }

    public static final boolean v(int i7) {
        return i7 == 1 || i7 == 2;
    }

    public static x0 w(InterfaceC4131A interfaceC4131A, N9.i iVar, EnumC4132B enumC4132B, W9.p pVar, int i7) {
        if ((i7 & 1) != 0) {
            iVar = N9.j.f5971a;
        }
        if ((i7 & 2) != 0) {
            enumC4132B = EnumC4132B.f35551a;
        }
        N9.i iVarB = AbstractC4165u.b(interfaceC4131A, iVar);
        enumC4132B.getClass();
        x0 q0Var = enumC4132B == EnumC4132B.f35552b ? new q0(iVarB, pVar) : new x0(iVarB, true);
        q0Var.b0(enumC4132B, q0Var, pVar);
        return q0Var;
    }

    public static final C4465c x(InterfaceC4131A interfaceC4131A, N9.a aVar) {
        return new C4465c(interfaceC4131A.getCoroutineContext().plus(aVar));
    }

    public static final Object y(Object obj) {
        return obj instanceof C4164t ? I4.d.e(((C4164t) obj).f35658a) : obj;
    }

    public static final void z(C4155k c4155k, N9.d dVar, boolean z3) {
        Object obj = C4155k.f35631g.get(c4155k);
        Throwable thE = c4155k.e(obj);
        Object objE = thE != null ? I4.d.e(thE) : c4155k.f(obj);
        if (!z3) {
            dVar.resumeWith(objE);
            return;
        }
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C4468f c4468f = (C4468f) dVar;
        N9.d dVar2 = c4468f.f37654e;
        N9.i context = dVar2.getContext();
        Object objM = AbstractC4469g.m(context, c4468f.f37656g);
        H0 h0C = objM != AbstractC4469g.f37659c ? AbstractC4165u.c(dVar2, context, objM) : null;
        try {
            c4468f.f37654e.resumeWith(objE);
        } finally {
            if (h0C == null || h0C.c0()) {
                AbstractC4469g.h(context, objM);
            }
        }
    }
}
