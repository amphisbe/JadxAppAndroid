package ab;

import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.B;
import Za.C0677p;
import Za.G;
import Za.P;
import Za.U;
import Za.e0;
import db.C3326a;
import db.EnumC3327b;
import db.InterfaceC3328c;
import db.InterfaceC3329d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: ab.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0723m implements InterfaceC0712b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0723m f9156a = new C0723m();

    public static /* synthetic */ void h(int i7) {
        Object[] objArr = new Object[3];
        switch (i7) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i7) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // ab.InterfaceC0712b
    public boolean A0(U u10) {
        return com.bumptech.glide.d.Z(u10);
    }

    @Override // ab.InterfaceC0712b
    public e0 B(ArrayList types) {
        B b8;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (e0) K9.t.T0(types);
        }
        ArrayList arrayList = new ArrayList(K9.q.k0(types, 10));
        Iterator it = types.iterator();
        boolean z3 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            z3 = z3 || AbstractC0664c.k(e0Var);
            if (e0Var instanceof B) {
                b8 = (B) e0Var;
            } else {
                if (!(e0Var instanceof AbstractC0680t)) {
                    throw new A0.f();
                }
                Intrinsics.checkNotNullParameter(e0Var, "<this>");
                e0Var.t0();
                b8 = ((AbstractC0680t) e0Var).f9011b;
                z7 = true;
            }
            arrayList.add(b8);
        }
        if (z3) {
            return bb.l.c(bb.k.f11903x, types.toString());
        }
        u uVar = u.f9165a;
        if (!z7) {
            return uVar.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(K9.q.k0(types, 10));
        Iterator it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC0664c.F((e0) it2.next()));
        }
        return AbstractC0664c.f(uVar.b(arrayList), uVar.b(arrayList2));
    }

    @Override // ab.InterfaceC0712b
    public e0 B0(U u10) {
        return com.bumptech.glide.d.F(u10);
    }

    @Override // ab.InterfaceC0712b
    public boolean C(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        return !Intrinsics.areEqual(com.bumptech.glide.d.x0(v0(interfaceC3329d)), com.bumptech.glide.d.x0(e(interfaceC3329d)));
    }

    @Override // ab.InterfaceC0712b
    public void D(db.e eVar, db.g constructor) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
    }

    @Override // ab.InterfaceC0712b
    public B E(db.e eVar, boolean z3) {
        return com.bumptech.glide.d.C0(eVar, z3);
    }

    @Override // ab.InterfaceC0712b
    public Collection E0(db.g gVar) {
        return com.bumptech.glide.d.w0(gVar);
    }

    @Override // ab.InterfaceC0712b
    public void F(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null) {
            com.bumptech.glide.d.g(abstractC0680tH);
        }
    }

    @Override // ab.InterfaceC0712b
    public B G(AbstractC0680t abstractC0680t) {
        return com.bumptech.glide.d.c0(abstractC0680t);
    }

    @Override // ab.InterfaceC0712b
    public boolean G0(db.g gVar) {
        return com.bumptech.glide.d.P(gVar);
    }

    @Override // ab.InterfaceC0712b
    public e0 H(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.d0(interfaceC3328c);
    }

    @Override // ab.InterfaceC0712b
    public P I(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        if (bJ == null) {
            bJ = v0(interfaceC3329d);
        }
        return com.bumptech.glide.d.x0(bJ);
    }

    @Override // ab.InterfaceC0712b
    public C0711a J(db.e eVar) {
        return com.bumptech.glide.d.v0(this, eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean K(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        return (bJ != null ? com.bumptech.glide.d.f(bJ) : null) != null;
    }

    @Override // ab.InterfaceC0712b
    public boolean M(db.e eVar) {
        return com.bumptech.glide.d.Q(eVar);
    }

    @Override // ab.InterfaceC0712b
    public EnumC3327b N(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.q(interfaceC3328c);
    }

    @Override // ab.InterfaceC0712b
    public AbstractC0680t O(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.h(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public boolean P(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.Y(interfaceC3328c);
    }

    @Override // ab.InterfaceC0712b
    public boolean Q(db.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.S(com.bumptech.glide.d.x0(eVar));
    }

    @Override // ab.InterfaceC0712b
    public boolean S(db.e eVar, db.e eVar2) {
        return com.bumptech.glide.d.L(eVar, eVar2);
    }

    @Override // ab.InterfaceC0712b
    public boolean T(db.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        B bJ = com.bumptech.glide.d.j(eVar);
        return (bJ != null ? com.bumptech.glide.d.e(this, bJ) : null) != null;
    }

    @Override // ab.InterfaceC0712b
    public int U(db.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof db.e) {
            return com.bumptech.glide.d.c((InterfaceC3329d) fVar);
        }
        if (fVar instanceof C3326a) {
            return ((C3326a) fVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + fVar + ", " + Reflection.getOrCreateKotlinClass(fVar.getClass())).toString());
    }

    @Override // ab.InterfaceC0712b
    public boolean W(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof Ma.a;
    }

    @Override // ab.InterfaceC0712b
    public G X(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.l(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public B a(db.e eVar) {
        EnumC3327b enumC3327b = EnumC3327b.f31166a;
        return com.bumptech.glide.d.p(eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean a0(db.g gVar) {
        return com.bumptech.glide.d.V(gVar);
    }

    @Override // ab.InterfaceC0712b
    public P b(db.e eVar) {
        return com.bumptech.glide.d.x0(eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean c(db.g gVar) {
        return com.bumptech.glide.d.N(gVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean c0(db.g gVar, db.g gVar2) {
        return com.bumptech.glide.d.b(gVar, gVar2);
    }

    @Override // ab.InterfaceC0712b
    public db.h d(U u10) {
        return com.bumptech.glide.d.H(u10);
    }

    @Override // ab.InterfaceC0712b
    public boolean d0(db.g gVar) {
        return com.bumptech.glide.d.O(gVar);
    }

    @Override // ab.InterfaceC0712b
    public B e(InterfaceC3329d interfaceC3329d) {
        B bZ0;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null && (bZ0 = com.bumptech.glide.d.z0(abstractC0680tH)) != null) {
            return bZ0;
        }
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        Intrinsics.checkNotNull(bJ);
        return bJ;
    }

    @Override // ab.InterfaceC0712b
    public boolean e0(db.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.N(com.bumptech.glide.d.x0(eVar));
    }

    @Override // ab.InterfaceC0712b
    public InterfaceC3328c f(db.e eVar) {
        return com.bumptech.glide.d.e(this, eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean f0(db.g gVar) {
        return com.bumptech.glide.d.M(gVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean g(db.e eVar) {
        return com.bumptech.glide.d.U(eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean g0(db.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.V(I(eVar)) && !com.bumptech.glide.d.W(eVar);
    }

    @Override // ab.InterfaceC0712b
    public B h0(AbstractC0680t abstractC0680t) {
        return com.bumptech.glide.d.z0(abstractC0680t);
    }

    @Override // ab.InterfaceC0712b
    public U i(Ma.b bVar) {
        return com.bumptech.glide.d.r0(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ab.InterfaceC0712b
    public U i0(db.f fVar, int i7) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof db.e) {
            return com.bumptech.glide.d.x((InterfaceC3329d) fVar, i7);
        }
        if (fVar instanceof C3326a) {
            E e2 = ((C3326a) fVar).get(i7);
            Intrinsics.checkNotNullExpressionValue(e2, "get(...)");
            return (U) e2;
        }
        throw new IllegalStateException(("unknown type argument list type: " + fVar + ", " + Reflection.getOrCreateKotlinClass(fVar.getClass())).toString());
    }

    @Override // ab.InterfaceC0712b
    public e0 j(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.e0(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public e0 k(db.e eVar, db.e eVar2) {
        return com.bumptech.glide.d.s(this, eVar, eVar2);
    }

    public InterfaceC3329d l(InterfaceC3329d interfaceC3329d) {
        B bC0;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        return (bJ == null || (bC0 = com.bumptech.glide.d.C0(bJ, true)) == null) ? interfaceC3329d : bC0;
    }

    @Override // ab.InterfaceC0712b
    public InterfaceC3329d l0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.D0(this, interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public C0719i m(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.y0(interfaceC3328c);
    }

    @Override // ab.InterfaceC0712b
    public U m0(db.e eVar, int i7) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (i7 < 0 || i7 >= com.bumptech.glide.d.c(eVar)) {
            return null;
        }
        return com.bumptech.glide.d.x(eVar, i7);
    }

    @Override // ab.InterfaceC0712b
    public boolean n(db.g gVar) {
        return com.bumptech.glide.d.T(gVar);
    }

    @Override // ab.InterfaceC0712b
    public B n0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.j(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public Collection o(db.e eVar) {
        return com.bumptech.glide.d.q0(this, eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean p0(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        return com.bumptech.glide.d.U(v0(e0Var)) != com.bumptech.glide.d.U(e(e0Var));
    }

    @Override // ab.InterfaceC0712b
    public boolean q(db.g gVar) {
        return com.bumptech.glide.d.S(gVar);
    }

    @Override // ab.InterfaceC0712b
    public void r(db.e eVar) {
        com.bumptech.glide.d.a0(eVar);
    }

    @Override // ab.InterfaceC0712b
    public db.e r0(db.e eVar) {
        B bO0;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        C0677p c0677pF = com.bumptech.glide.d.f(eVar);
        return (c0677pF == null || (bO0 = com.bumptech.glide.d.o0(c0677pF)) == null) ? eVar : bO0;
    }

    @Override // ab.InterfaceC0712b
    public C0677p s(db.e eVar) {
        return com.bumptech.glide.d.f(eVar);
    }

    @Override // ab.InterfaceC0712b
    public B s0(C0677p c0677p) {
        return com.bumptech.glide.d.o0(c0677p);
    }

    @Override // ab.InterfaceC0712b
    public void t(db.e eVar) {
        com.bumptech.glide.d.b0(eVar);
    }

    @Override // ab.InterfaceC0712b
    public int t0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.c(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public db.h u(W w9) {
        return com.bumptech.glide.d.I(w9);
    }

    @Override // ab.InterfaceC0712b
    public db.f u0(db.e eVar) {
        return com.bumptech.glide.d.d(eVar);
    }

    @Override // ab.InterfaceC0712b
    public U v(InterfaceC3329d interfaceC3329d, int i7) {
        return com.bumptech.glide.d.x(interfaceC3329d, i7);
    }

    @Override // ab.InterfaceC0712b
    public B v0(InterfaceC3329d interfaceC3329d) {
        B bC0;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null && (bC0 = com.bumptech.glide.d.c0(abstractC0680tH)) != null) {
            return bC0;
        }
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        Intrinsics.checkNotNull(bJ);
        return bJ;
    }

    @Override // ab.InterfaceC0712b
    public boolean x(W w9, db.g gVar) {
        return com.bumptech.glide.d.K(w9, gVar);
    }

    @Override // ab.InterfaceC0712b
    public int x0(db.g gVar) {
        return com.bumptech.glide.d.p0(gVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean y0(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof Aa.i;
    }

    @Override // ab.InterfaceC0712b
    public W z(db.g gVar, int i7) {
        return com.bumptech.glide.d.C(gVar, i7);
    }
}
