package ob;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;
import tb.C4468f;

/* JADX INFO: renamed from: ob.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4158m extends l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35638f;

    public /* synthetic */ C4158m(Object obj, int i7) {
        this.f35637e = i7;
        this.f35638f = obj;
    }

    @Override // ob.l0
    public final boolean i() {
        switch (this.f35637e) {
        }
        return false;
    }

    @Override // ob.l0
    public final void j(Throwable th) {
        switch (this.f35637e) {
            case 0:
                p0 p0VarH = h();
                C4155k c4155k = (C4155k) this.f35638f;
                Throwable thQ = c4155k.q(p0VarH);
                if (c4155k.w()) {
                    N9.d dVar = c4155k.f35633d;
                    Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
                    C4468f c4468f = (C4468f) dVar;
                    c4468f.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4468f.f37652h;
                        Object obj = atomicReferenceFieldUpdater.get(c4468f);
                        G1.a aVar = AbstractC4469g.f37658b;
                        if (Intrinsics.areEqual(obj, aVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c4468f, aVar, thQ)) {
                                if (atomicReferenceFieldUpdater.get(c4468f) != aVar) {
                                }
                                break;
                            }
                        } else if (!(obj instanceof Throwable)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c4468f, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(c4468f) != obj) {
                                }
                            }
                        }
                    }
                }
                c4155k.l(thQ);
                if (!c4155k.w()) {
                    c4155k.m();
                }
                break;
            case 1:
                ((O) this.f35638f).dispose();
                break;
            case 2:
                ((W9.l) this.f35638f).invoke(th);
                break;
            default:
                p0 p0VarH2 = h();
                p0VarH2.getClass();
                Object obj2 = p0.f35649a.get(p0VarH2);
                boolean z3 = obj2 instanceof C4164t;
                m0 m0Var = (m0) this.f35638f;
                if (!z3) {
                    m0Var.resumeWith(AbstractC4133C.F(obj2));
                } else {
                    m0Var.resumeWith(I4.d.e(((C4164t) obj2).f35658a));
                }
                break;
        }
    }
}
