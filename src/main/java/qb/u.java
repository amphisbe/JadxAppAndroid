package qb;

import kotlin.jvm.internal.Reflection;
import ob.J0;
import tb.AbstractC4469g;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final EnumC4291a f36518m;

    public u(int i7, EnumC4291a enumC4291a, W9.l lVar) {
        super(i7, lVar);
        this.f36518m = enumC4291a;
        if (enumC4291a != EnumC4291a.f36456a) {
            if (i7 < 1) {
                throw new IllegalArgumentException(AbstractC4549a.e(i7, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(j.class).getSimpleName() + " instead").toString());
        }
    }

    public final Object K(Object obj, boolean z3) {
        r rVar;
        W9.l lVar;
        A0.f fVarB;
        EnumC4291a enumC4291a = EnumC4291a.f36458c;
        J9.A a3 = J9.A.f4453a;
        if (this.f36518m == enumC4291a) {
            Object objF = super.f(obj);
            if (!(objF instanceof p) || (objF instanceof o)) {
                return objF;
            }
            if (!z3 || (lVar = this.f36486b) == null || (fVarB = AbstractC4469g.b(lVar, obj, null)) == null) {
                return a3;
            }
            throw fVarB;
        }
        G1.f fVar = l.f36492d;
        r rVar2 = (r) j.f36482h.get(this);
        while (true) {
            long andIncrement = j.f36478d.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i7 = l.f36490b;
            long j9 = i7;
            long j10 = j / j9;
            int i9 = (int) (j % j9);
            if (rVar2.f37691c != j10) {
                r rVarB = j.b(this, j10, rVar2);
                if (rVarB != null) {
                    rVar = rVarB;
                } else if (zV) {
                    return new o(s());
                }
            } else {
                rVar = rVar2;
            }
            int iD = j.d(this, rVar, i9, obj, j, fVar, zV);
            if (iD == 0) {
                rVar.b();
                return a3;
            }
            if (iD == 1) {
                return a3;
            }
            if (iD == 2) {
                if (zV) {
                    rVar.i();
                    return new o(s());
                }
                J0 j02 = fVar instanceof J0 ? (J0) fVar : null;
                if (j02 != null) {
                    j02.c(rVar, i9 + i7);
                }
                n((rVar.f37691c * j9) + ((long) i9));
                return a3;
            }
            if (iD == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iD == 4) {
                if (j < j.f36479e.get(this)) {
                    rVar.b();
                }
                return new o(s());
            }
            if (iD == 5) {
                rVar.b();
            }
            rVar2 = rVar;
        }
    }

    @Override // qb.j, qb.InterfaceC4288A
    public final Object e(N9.d dVar, Object obj) throws Throwable {
        A0.f fVarB;
        if (!(K(obj, true) instanceof o)) {
            return J9.A.f4453a;
        }
        W9.l lVar = this.f36486b;
        if (lVar == null || (fVarB = AbstractC4469g.b(lVar, obj, null)) == null) {
            throw s();
        }
        u0.b(fVarB, s());
        throw fVarB;
    }

    @Override // qb.j, qb.InterfaceC4288A
    public final Object f(Object obj) {
        return K(obj, false);
    }

    @Override // qb.j
    public final boolean y() {
        return this.f36518m == EnumC4291a.f36457b;
    }
}
