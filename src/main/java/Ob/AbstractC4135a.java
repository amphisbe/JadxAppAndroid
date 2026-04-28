package ob;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import tb.AbstractC4469g;

/* JADX INFO: renamed from: ob.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4135a extends p0 implements N9.d, InterfaceC4131A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N9.i f35606c;

    public AbstractC4135a(N9.i iVar, boolean z3) {
        super(z3);
        I((InterfaceC4150h0) iVar.get(C4148g0.f35625a));
        this.f35606c = iVar.plus(this);
    }

    @Override // ob.p0
    public final void H(A0.f fVar) {
        AbstractC4133C.s(this.f35606c, fVar);
    }

    @Override // ob.p0
    public final void R(Object obj) {
        if (!(obj instanceof C4164t)) {
            a0(obj);
            return;
        }
        C4164t c4164t = (C4164t) obj;
        Throwable th = c4164t.f35658a;
        c4164t.getClass();
        Z(C4164t.f35657b.get(c4164t) != 0, th);
    }

    public void Z(boolean z3, Throwable th) {
    }

    public void a0(Object obj) {
    }

    public final void b0(EnumC4132B enumC4132B, AbstractC4135a abstractC4135a, W9.p pVar) {
        int iOrdinal = enumC4132B.ordinal();
        J9.A a3 = J9.A.f4453a;
        if (iOrdinal == 0) {
            try {
                AbstractC4469g.i(fc.a.t(fc.a.i(abstractC4135a, this, pVar)), a3);
                return;
            } finally {
                resumeWith(I4.d.e(th));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                Intrinsics.checkNotNullParameter(pVar, "<this>");
                Intrinsics.checkNotNullParameter(this, "completion");
                fc.a.t(fc.a.i(abstractC4135a, this, pVar)).resumeWith(a3);
            } else {
                if (iOrdinal != 3) {
                    throw new A0.f();
                }
                Intrinsics.checkNotNullParameter(this, "completion");
                try {
                    N9.i iVar = this.f35606c;
                    Object objM = AbstractC4469g.m(iVar, null);
                    try {
                        Intrinsics.checkNotNullParameter(this, "frame");
                        Object objInvoke = ((W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(abstractC4135a, this);
                        if (objInvoke != O9.a.f6161a) {
                            resumeWith(objInvoke);
                        }
                    } finally {
                        AbstractC4469g.h(iVar, objM);
                    }
                } catch (Throwable th) {
                }
            }
        }
    }

    @Override // N9.d
    public final N9.i getContext() {
        return this.f35606c;
    }

    @Override // ob.InterfaceC4131A
    public final N9.i getCoroutineContext() {
        return this.f35606c;
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        Throwable thA = J9.l.a(obj);
        if (thA != null) {
            obj = new C4164t(false, thA);
        }
        Object objN = N(obj);
        if (objN == AbstractC4133C.f35563e) {
            return;
        }
        r(objN);
    }

    @Override // ob.p0
    public final String w() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
