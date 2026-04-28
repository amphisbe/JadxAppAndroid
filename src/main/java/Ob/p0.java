package ob;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import tb.C4472j;
import tb.C4475m;

/* JADX INFO: loaded from: classes4.dex */
public class p0 implements InterfaceC4150h0, w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35649a = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35650b = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public p0(boolean z3) {
        this._state$volatile = z3 ? AbstractC4133C.j : AbstractC4133C.f35567i;
    }

    public static C4160o P(C4475m c4475m) {
        while (c4475m.g()) {
            C4475m c4475mD = c4475m.d();
            if (c4475mD == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4475m.f37672b;
                Object obj = atomicReferenceFieldUpdater.get(c4475m);
                while (true) {
                    c4475m = (C4475m) obj;
                    if (!c4475m.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c4475m);
                }
            } else {
                c4475m = c4475mD;
            }
        }
        while (true) {
            c4475m = c4475m.f();
            if (!c4475m.g()) {
                if (c4475m instanceof C4160o) {
                    return (C4160o) c4475m;
                }
                if (c4475m instanceof s0) {
                    return null;
                }
            }
        }
    }

    public static String W(Object obj) {
        if (!(obj instanceof o0)) {
            return obj instanceof InterfaceC4140c0 ? ((InterfaceC4140c0) obj).isActive() ? "Active" : "New" : obj instanceof C4164t ? "Cancelled" : "Completed";
        }
        o0 o0Var = (o0) obj;
        return o0Var.d() ? "Cancelling" : o0.f35645b.get(o0Var) != 0 ? "Completing" : "Active";
    }

    public final Object A(o0 o0Var, Object obj) {
        Throwable thC;
        C4164t c4164t = obj instanceof C4164t ? (C4164t) obj : null;
        Throwable th = c4164t != null ? c4164t.f35658a : null;
        synchronized (o0Var) {
            o0Var.d();
            ArrayList<Throwable> arrayListE = o0Var.e(th);
            thC = C(o0Var, arrayListE);
            if (thC != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                for (Throwable th2 : arrayListE) {
                    if (th2 != thC && th2 != thC && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        y6.u0.b(thC, th2);
                    }
                }
            }
        }
        if (thC != null && thC != th) {
            obj = new C4164t(false, thC);
        }
        if (thC != null && (v(thC) || G(thC))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C4164t c4164t2 = (C4164t) obj;
            c4164t2.getClass();
            C4164t.f35657b.compareAndSet(c4164t2, 0, 1);
        }
        R(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35649a;
        Object c4142d0 = obj instanceof InterfaceC4140c0 ? new C4142d0((InterfaceC4140c0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, o0Var, c4142d0) && atomicReferenceFieldUpdater.get(this) == o0Var) {
        }
        y(o0Var, obj);
        return obj;
    }

    public final Object B() throws Throwable {
        Object obj = f35649a.get(this);
        if (obj instanceof InterfaceC4140c0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C4164t) {
            throw ((C4164t) obj).f35658a;
        }
        return AbstractC4133C.F(obj);
    }

    public final Throwable C(o0 o0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (o0Var.d()) {
                return new C4152i0(w(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof C0)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean D() {
        return true;
    }

    public boolean E() {
        return this instanceof C4162q;
    }

    public final s0 F(InterfaceC4140c0 interfaceC4140c0) {
        s0 s0VarB = interfaceC4140c0.b();
        if (s0VarB != null) {
            return s0VarB;
        }
        if (interfaceC4140c0 instanceof P) {
            return new s0();
        }
        if (interfaceC4140c0 instanceof l0) {
            U((l0) interfaceC4140c0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC4140c0).toString());
    }

    public boolean G(Throwable th) {
        return false;
    }

    public void H(A0.f fVar) {
        throw fVar;
    }

    public final void I(InterfaceC4150h0 interfaceC4150h0) {
        u0 u0Var = u0.f35660a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35650b;
        if (interfaceC4150h0 == null) {
            atomicReferenceFieldUpdater.set(this, u0Var);
            return;
        }
        interfaceC4150h0.start();
        InterfaceC4159n interfaceC4159nJ = interfaceC4150h0.j(this);
        atomicReferenceFieldUpdater.set(this, interfaceC4159nJ);
        if (K()) {
            interfaceC4159nJ.dispose();
            atomicReferenceFieldUpdater.set(this, u0Var);
        }
    }

    public final O J(boolean z3, l0 l0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        u0 u0Var;
        boolean z7;
        boolean zC;
        l0Var.f35636d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f35649a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj instanceof P;
            u0Var = u0.f35660a;
            z7 = true;
            if (!z10) {
                if (!(obj instanceof InterfaceC4140c0)) {
                    z7 = false;
                    break;
                }
                InterfaceC4140c0 interfaceC4140c0 = (InterfaceC4140c0) obj;
                s0 s0VarB = interfaceC4140c0.b();
                if (s0VarB == null) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    U((l0) obj);
                } else {
                    if (l0Var.i()) {
                        o0 o0Var = interfaceC4140c0 instanceof o0 ? (o0) interfaceC4140c0 : null;
                        Throwable thC = o0Var != null ? o0Var.c() : null;
                        if (thC != null) {
                            if (z3) {
                                l0Var.j(thC);
                            }
                            return u0Var;
                        }
                        zC = s0VarB.c(l0Var, 5);
                    } else {
                        zC = s0VarB.c(l0Var, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                P p7 = (P) obj;
                if (p7.f35590a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, l0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                T(p7);
            }
        }
        if (z7) {
            return l0Var;
        }
        if (z3) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C4164t c4164t = obj2 instanceof C4164t ? (C4164t) obj2 : null;
            l0Var.j(c4164t != null ? c4164t.f35658a : null);
        }
        return u0Var;
    }

    public final boolean K() {
        return !(f35649a.get(this) instanceof InterfaceC4140c0);
    }

    public boolean L() {
        return this instanceof C4145f;
    }

    public final boolean M(Object obj) {
        Object objX;
        do {
            objX = X(f35649a.get(this), obj);
            if (objX == AbstractC4133C.f35562d) {
                return false;
            }
            if (objX == AbstractC4133C.f35563e) {
                return true;
            }
        } while (objX == AbstractC4133C.f35564f);
        q(objX);
        return true;
    }

    public final Object N(Object obj) {
        Object objX;
        do {
            objX = X(f35649a.get(this), obj);
            if (objX == AbstractC4133C.f35562d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C4164t c4164t = obj instanceof C4164t ? (C4164t) obj : null;
                throw new IllegalStateException(str, c4164t != null ? c4164t.f35658a : null);
            }
        } while (objX == AbstractC4133C.f35564f);
        return objX;
    }

    public String O() {
        return getClass().getSimpleName();
    }

    public final void Q(s0 s0Var, Throwable th) {
        s0Var.c(new C4472j(4), 4);
        Object obj = C4475m.f37671a.get(s0Var);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        A0.f fVar = null;
        for (C4475m c4475mF = (C4475m) obj; !Intrinsics.areEqual(c4475mF, s0Var); c4475mF = c4475mF.f()) {
            if ((c4475mF instanceof l0) && ((l0) c4475mF).i()) {
                try {
                    ((l0) c4475mF).j(th);
                } catch (Throwable th2) {
                    if (fVar != null) {
                        y6.u0.b(fVar, th2);
                    } else {
                        fVar = new A0.f("Exception in completion handler " + c4475mF + " for " + this, th2);
                    }
                }
            }
        }
        if (fVar != null) {
            H(fVar);
        }
        v(th);
    }

    public void R(Object obj) {
    }

    public void S() {
    }

    public final void T(P p7) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        s0 s0Var = new s0();
        Object c4138b0 = s0Var;
        if (!p7.f35590a) {
            c4138b0 = new C4138b0(s0Var);
        }
        do {
            atomicReferenceFieldUpdater = f35649a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, p7, c4138b0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == p7);
    }

    public final void U(l0 l0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        s0 s0Var = new s0();
        l0Var.getClass();
        C4475m.f37672b.set(s0Var, l0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C4475m.f37671a;
        atomicReferenceFieldUpdater2.set(s0Var, l0Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(l0Var) == l0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(l0Var, l0Var, s0Var)) {
                    if (atomicReferenceFieldUpdater2.get(l0Var) != l0Var) {
                        break;
                    }
                }
                s0Var.e(l0Var);
                break loop0;
            }
            break;
        }
        C4475m c4475mF = l0Var.f();
        do {
            atomicReferenceFieldUpdater = f35649a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, l0Var, c4475mF)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == l0Var);
    }

    public final int V(Object obj) {
        boolean z3 = obj instanceof P;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35649a;
        if (z3) {
            if (((P) obj).f35590a) {
                return 0;
            }
            P p7 = AbstractC4133C.j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, p7)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            S();
            return 1;
        }
        if (!(obj instanceof C4138b0)) {
            return 0;
        }
        s0 s0Var = ((C4138b0) obj).f35609a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        S();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final Object X(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC4140c0)) {
            return AbstractC4133C.f35562d;
        }
        if (((obj instanceof P) || (obj instanceof l0)) && !(obj instanceof C4160o) && !(obj2 instanceof C4164t)) {
            InterfaceC4140c0 interfaceC4140c0 = (InterfaceC4140c0) obj;
            Object c4142d0 = obj2 instanceof InterfaceC4140c0 ? new C4142d0((InterfaceC4140c0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f35649a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC4140c0, c4142d0)) {
                    R(obj2);
                    y(interfaceC4140c0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC4140c0);
            return AbstractC4133C.f35564f;
        }
        InterfaceC4140c0 interfaceC4140c02 = (InterfaceC4140c0) obj;
        s0 s0VarF = F(interfaceC4140c02);
        if (s0VarF == null) {
            return AbstractC4133C.f35564f;
        }
        o0 o0Var = interfaceC4140c02 instanceof o0 ? (o0) interfaceC4140c02 : null;
        if (o0Var == null) {
            o0Var = new o0(s0VarF, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (o0Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = o0.f35645b;
                if (atomicIntegerFieldUpdater.get(o0Var) != 0) {
                    return AbstractC4133C.f35562d;
                }
                atomicIntegerFieldUpdater.set(o0Var, 1);
                if (o0Var != interfaceC4140c02) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f35649a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC4140c02, o0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC4140c02) {
                            return AbstractC4133C.f35564f;
                        }
                    }
                }
                boolean zD = o0Var.d();
                C4164t c4164t = obj2 instanceof C4164t ? (C4164t) obj2 : null;
                if (c4164t != null) {
                    o0Var.a(c4164t.f35658a);
                }
                ?? C10 = zD ? 0 : o0Var.c();
                objectRef.element = C10;
                if (C10 != 0) {
                    Q(s0VarF, C10);
                }
                C4160o c4160oP = P(s0VarF);
                if (c4160oP != null && Y(o0Var, c4160oP, obj2)) {
                    return AbstractC4133C.f35563e;
                }
                s0VarF.c(new C4472j(2), 2);
                C4160o c4160oP2 = P(s0VarF);
                return (c4160oP2 == null || !Y(o0Var, c4160oP2, obj2)) ? A(o0Var, obj2) : AbstractC4133C.f35563e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean Y(o0 o0Var, C4160o c4160o, Object obj) {
        while (c4160o.f35644e.J(false, new n0(this, o0Var, c4160o, obj)) == u0.f35660a) {
            c4160o = P(c4160o);
            if (c4160o == null) {
                return false;
            }
        }
        return true;
    }

    @Override // ob.InterfaceC4150h0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C4152i0(w(), null, this);
        }
        u(cancellationException);
    }

    public Object d() {
        return B();
    }

    @Override // N9.i
    public final Object fold(Object obj, W9.p operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // N9.i
    public final N9.g get(N9.h hVar) {
        return com.facebook.appevents.i.i(this, hVar);
    }

    @Override // N9.g
    public final N9.h getKey() {
        return C4148g0.f35625a;
    }

    @Override // ob.InterfaceC4150h0
    public final CancellationException h() {
        CancellationException cancellationException;
        Object obj = f35649a.get(this);
        if (!(obj instanceof o0)) {
            if (obj instanceof InterfaceC4140c0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C4164t)) {
                return new C4152i0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C4164t) obj).f35658a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C4152i0(w(), th, this) : cancellationException;
        }
        Throwable thC = ((o0) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = w();
        }
        return new C4152i0(strConcat, thC, this);
    }

    @Override // ob.InterfaceC4150h0
    public final O i(boolean z3, boolean z7, C4156k0 c4156k0) {
        return J(z7, z3 ? new C4146f0(c4156k0) : new C4158m(c4156k0, 2));
    }

    @Override // ob.InterfaceC4150h0
    public boolean isActive() {
        Object obj = f35649a.get(this);
        return (obj instanceof InterfaceC4140c0) && ((InterfaceC4140c0) obj).isActive();
    }

    @Override // ob.InterfaceC4150h0
    public final InterfaceC4159n j(p0 p0Var) {
        C4160o c4160o = new C4160o(p0Var);
        c4160o.f35636d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35649a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof P) {
                P p7 = (P) obj;
                if (p7.f35590a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4160o)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                T(p7);
            } else {
                boolean z3 = obj instanceof InterfaceC4140c0;
                u0 u0Var = u0.f35660a;
                if (!z3) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C4164t c4164t = obj2 instanceof C4164t ? (C4164t) obj2 : null;
                    c4160o.j(c4164t != null ? c4164t.f35658a : null);
                    return u0Var;
                }
                s0 s0VarB = ((InterfaceC4140c0) obj).b();
                if (s0VarB == null) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    U((l0) obj);
                } else if (!s0VarB.c(c4160o, 7)) {
                    boolean zC = s0VarB.c(c4160o, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof o0) {
                        thC = ((o0) obj3).c();
                    } else {
                        C4164t c4164t2 = obj3 instanceof C4164t ? (C4164t) obj3 : null;
                        if (c4164t2 != null) {
                            thC = c4164t2.f35658a;
                        }
                    }
                    c4160o.j(thC);
                    if (zC) {
                        break loop0;
                    }
                    return u0Var;
                }
            }
        }
        return c4160o;
    }

    @Override // ob.InterfaceC4150h0
    public final O k(W9.l lVar) {
        return J(true, new C4158m(lVar, 2));
    }

    @Override // N9.i
    public final N9.i minusKey(N9.h hVar) {
        return com.facebook.appevents.i.n(this, hVar);
    }

    @Override // ob.InterfaceC4150h0
    public final boolean o() {
        Object obj = f35649a.get(this);
        return (obj instanceof C4164t) || ((obj instanceof o0) && ((o0) obj).d());
    }

    @Override // N9.i
    public final N9.i plus(N9.i iVar) {
        return com.facebook.appevents.i.s(this, iVar);
    }

    public void q(Object obj) {
    }

    public void r(Object obj) {
        q(obj);
    }

    public final Object s(N9.d frame) throws Throwable {
        Object obj;
        do {
            obj = f35649a.get(this);
            if (!(obj instanceof InterfaceC4140c0)) {
                if (obj instanceof C4164t) {
                    throw ((C4164t) obj).f35658a;
                }
                return AbstractC4133C.F(obj);
            }
        } while (V(obj) < 0);
        m0 m0Var = new m0(fc.a.t(frame), this);
        m0Var.s();
        m0Var.v(new C4149h(AbstractC4133C.t(this, new C4158m(m0Var, 3)), 2));
        Object objR = m0Var.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    @Override // ob.InterfaceC4150h0
    public final boolean start() {
        int iV;
        do {
            iV = V(f35649a.get(this));
            if (iV == 0) {
                return false;
            }
        } while (iV != 1);
        return true;
    }

    public final boolean t(Object obj) {
        G1.a aVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objX = AbstractC4133C.f35562d;
        if (E()) {
            do {
                Object obj2 = f35649a.get(this);
                if (obj2 instanceof InterfaceC4140c0) {
                    if (obj2 instanceof o0) {
                        o0 o0Var = (o0) obj2;
                        o0Var.getClass();
                        if (o0.f35645b.get(o0Var) != 0) {
                        }
                    }
                    objX = X(obj2, new C4164t(false, z(obj)));
                }
                objX = AbstractC4133C.f35562d;
                break;
            } while (objX == AbstractC4133C.f35564f);
            if (objX == AbstractC4133C.f35563e) {
                return true;
            }
        }
        if (objX == AbstractC4133C.f35562d) {
            Throwable thZ = null;
            loop1: while (true) {
                Object obj3 = f35649a.get(this);
                if (!(obj3 instanceof o0)) {
                    if (!(obj3 instanceof InterfaceC4140c0)) {
                        aVar = AbstractC4133C.f35565g;
                        break;
                    }
                    if (thZ == null) {
                        thZ = z(obj);
                    }
                    InterfaceC4140c0 interfaceC4140c0 = (InterfaceC4140c0) obj3;
                    if (interfaceC4140c0.isActive()) {
                        s0 s0VarF = F(interfaceC4140c0);
                        if (s0VarF == null) {
                            continue;
                        } else {
                            o0 o0Var2 = new o0(s0VarF, thZ);
                            do {
                                atomicReferenceFieldUpdater = f35649a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC4140c0, o0Var2)) {
                                    Q(s0VarF, thZ);
                                    aVar = AbstractC4133C.f35562d;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC4140c0);
                        }
                    } else {
                        Object objX2 = X(obj3, new C4164t(false, thZ));
                        if (objX2 == AbstractC4133C.f35562d) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objX2 != AbstractC4133C.f35564f) {
                            objX = objX2;
                            break;
                        }
                    }
                } else {
                    synchronized (obj3) {
                        try {
                            o0 o0Var3 = (o0) obj3;
                            o0Var3.getClass();
                            if (o0.f35647d.get(o0Var3) == AbstractC4133C.f35566h) {
                                aVar = AbstractC4133C.f35565g;
                            } else {
                                boolean zD = ((o0) obj3).d();
                                if (obj != null || !zD) {
                                    if (thZ == null) {
                                        thZ = z(obj);
                                    }
                                    ((o0) obj3).a(thZ);
                                }
                                Throwable thC = zD ? null : ((o0) obj3).c();
                                if (thC != null) {
                                    Q(((o0) obj3).f35648a, thC);
                                }
                                aVar = AbstractC4133C.f35562d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            objX = aVar;
        }
        if (objX != AbstractC4133C.f35562d && objX != AbstractC4133C.f35563e) {
            if (objX == AbstractC4133C.f35565g) {
                return false;
            }
            q(objX);
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(O() + '{' + W(f35649a.get(this)) + '}');
        sb2.append('@');
        sb2.append(AbstractC4133C.p(this));
        return sb2.toString();
    }

    public void u(CancellationException cancellationException) {
        t(cancellationException);
    }

    public final boolean v(Throwable th) {
        if (L()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC4159n interfaceC4159n = (InterfaceC4159n) f35650b.get(this);
        return (interfaceC4159n == null || interfaceC4159n == u0.f35660a) ? z3 : interfaceC4159n.a(th) || z3;
    }

    public String w() {
        return "Job was cancelled";
    }

    public boolean x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return t(th) && D();
    }

    public final void y(InterfaceC4140c0 interfaceC4140c0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35650b;
        InterfaceC4159n interfaceC4159n = (InterfaceC4159n) atomicReferenceFieldUpdater.get(this);
        if (interfaceC4159n != null) {
            interfaceC4159n.dispose();
            atomicReferenceFieldUpdater.set(this, u0.f35660a);
        }
        A0.f fVar = null;
        C4164t c4164t = obj instanceof C4164t ? (C4164t) obj : null;
        Throwable th = c4164t != null ? c4164t.f35658a : null;
        if (interfaceC4140c0 instanceof l0) {
            try {
                ((l0) interfaceC4140c0).j(th);
                return;
            } catch (Throwable th2) {
                H(new A0.f("Exception in completion handler " + interfaceC4140c0 + " for " + this, th2));
                return;
            }
        }
        s0 s0VarB = interfaceC4140c0.b();
        if (s0VarB != null) {
            s0VarB.c(new C4472j(1), 1);
            Object obj2 = C4475m.f37671a.get(s0VarB);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (C4475m c4475mF = (C4475m) obj2; !Intrinsics.areEqual(c4475mF, s0VarB); c4475mF = c4475mF.f()) {
                if (c4475mF instanceof l0) {
                    try {
                        ((l0) c4475mF).j(th);
                    } catch (Throwable th3) {
                        if (fVar != null) {
                            y6.u0.b(fVar, th3);
                        } else {
                            fVar = new A0.f("Exception in completion handler " + c4475mF + " for " + this, th3);
                        }
                    }
                }
            }
            if (fVar != null) {
                H(fVar);
            }
        }
    }

    public final Throwable z(Object obj) {
        Throwable thC;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C4152i0(w(), null, this) : th;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        p0 p0Var = (p0) ((w0) obj);
        p0Var.getClass();
        Object obj2 = f35649a.get(p0Var);
        if (obj2 instanceof o0) {
            thC = ((o0) obj2).c();
        } else if (obj2 instanceof C4164t) {
            thC = ((C4164t) obj2).f35658a;
        } else {
            if (obj2 instanceof InterfaceC4140c0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thC = null;
        }
        CancellationException c4152i0 = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (c4152i0 == null) {
            c4152i0 = new C4152i0("Parent job is ".concat(W(obj2)), thC, p0Var);
        }
        return c4152i0;
    }
}
