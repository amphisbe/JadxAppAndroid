package Za;

import ab.C0719i;
import fb.C3490b;
import fb.C3491c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.C3862i;
import la.C3865l;
import la.InterfaceC3854a;
import la.InterfaceC3861h;
import t.AbstractC4428f;
import y6.u0;
import ya.C4731h;

/* JADX INFO: loaded from: classes4.dex */
public final class Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z f8961b = e(X.f8960a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f8962a;

    public Z(X x3) {
        if (x3 != null) {
            this.f8962a = x3;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instruction units count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.Z.a(int):void");
    }

    public static f0 b(f0 f0Var, f0 f0Var2) {
        if (f0Var == null) {
            a(38);
            throw null;
        }
        if (f0Var2 == null) {
            a(39);
            throw null;
        }
        f0 f0Var3 = f0.f8984c;
        if (f0Var == f0Var3) {
            if (f0Var2 != null) {
                return f0Var2;
            }
            a(40);
            throw null;
        }
        if (f0Var2 == f0Var3) {
            if (f0Var != null) {
                return f0Var;
            }
            a(41);
            throw null;
        }
        if (f0Var == f0Var2) {
            if (f0Var2 != null) {
                return f0Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + f0Var + "' and projection kind '" + f0Var2 + "' cannot be combined");
    }

    public static int c(f0 f0Var, f0 f0Var2) {
        f0 f0Var3 = f0.f8985d;
        if (f0Var == f0Var3 && f0Var2 == f0.f8986e) {
            return 3;
        }
        return (f0Var == f0.f8986e && f0Var2 == f0Var3) ? 2 : 1;
    }

    public static Z d(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(6);
            throw null;
        }
        return e(S.f8956b.e(abstractC0685y.h0(), abstractC0685y.b0()));
    }

    public static Z e(X x3) {
        if (x3 != null) {
            return new Z(x3);
        }
        a(0);
        throw null;
    }

    public static Z f(X first, X second) {
        if (first == null) {
            a(3);
            throw null;
        }
        if (second == null) {
            a(4);
            throw null;
        }
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.f()) {
            first = second;
        } else if (!second.f()) {
            first = new C0679s(first, second);
        }
        return e(first);
    }

    public static String i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (jb.m.i(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    public final X g() {
        X x3 = this.f8962a;
        if (x3 != null) {
            return x3;
        }
        a(8);
        throw null;
    }

    public final AbstractC0685y h(AbstractC0685y abstractC0685y, f0 f0Var) {
        if (abstractC0685y == null) {
            a(9);
            throw null;
        }
        if (this.f8962a.f()) {
            return abstractC0685y;
        }
        try {
            AbstractC0685y abstractC0685yB = k(new G(abstractC0685y, f0Var), null, 0).b();
            if (abstractC0685yB != null) {
                return abstractC0685yB;
            }
            a(12);
            throw null;
        } catch (Y e2) {
            return bb.l.c(bb.k.k, e2.getMessage());
        }
    }

    public final AbstractC0685y j(AbstractC0685y abstractC0685y, f0 f0Var) {
        if (abstractC0685y == null) {
            a(14);
            throw null;
        }
        if (f0Var == null) {
            a(15);
            throw null;
        }
        U g10 = new G(g().g(abstractC0685y, f0Var), f0Var);
        X x3 = this.f8962a;
        if (!x3.f()) {
            try {
                g10 = k(g10, null, 0);
            } catch (Y unused) {
                g10 = null;
            }
        }
        if (x3.a() || x3.b()) {
            boolean zB = x3.b();
            if (g10 == null) {
                g10 = null;
            } else if (!g10.c()) {
                AbstractC0685y abstractC0685yB = g10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
                if (c0.c(abstractC0685yB, C3490b.f31987a, null)) {
                    f0 f0VarA = g10.a();
                    Intrinsics.checkNotNullExpressionValue(f0VarA, "getProjectionKind(...)");
                    if (f0VarA == f0.f8986e) {
                        g10 = new G((AbstractC0685y) u0.d(abstractC0685yB).f31986b, f0VarA);
                    } else if (zB) {
                        g10 = new G((AbstractC0685y) u0.d(abstractC0685yB).f31985a, f0VarA);
                    } else {
                        Z zE = e(new C3491c());
                        Intrinsics.checkNotNullExpressionValue(zE, "create(...)");
                        if (!zE.f8962a.f()) {
                            try {
                                g10 = zE.k(g10, null, 0);
                            } catch (Y unused2) {
                                g10 = null;
                            }
                        }
                    }
                }
            }
        }
        if (g10 == null) {
            return null;
        }
        return g10.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final U k(U u10, ka.W w9, int i7) throws Y {
        char c5;
        Z z3;
        Z z7 = this;
        int i9 = 0;
        int i10 = 2;
        AbstractC0685y abstractC0685yJ = null;
        if (u10 == null) {
            a(18);
            throw null;
        }
        X x3 = z7.f8962a;
        if (i7 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + i(u10) + "; substitution: " + i(x3));
        }
        if (u10.c()) {
            return u10;
        }
        AbstractC0685y abstractC0685yB = u10.b();
        if (abstractC0685yB instanceof d0) {
            d0 d0Var = (d0) abstractC0685yB;
            e0 e0VarZ = d0Var.Z();
            AbstractC0685y abstractC0685yK = d0Var.k();
            U uK = z7.k(new G(e0VarZ, u10.a()), w9, i7 + 1);
            return uK.c() ? uK : new G(AbstractC0664c.H(uK.b().t0(), z7.j(abstractC0685yK, u10.a())), uK.a());
        }
        Intrinsics.checkNotNullParameter(abstractC0685yB, "<this>");
        abstractC0685yB.t0();
        if (abstractC0685yB.t0() instanceof C4731h) {
            return u10;
        }
        U uE = x3.e(abstractC0685yB);
        if (uE == null) {
            uE = null;
        } else if (abstractC0685yB.getAnnotations().f(ha.o.f32913y)) {
            P pH0 = uE.b().h0();
            if (pH0 instanceof C0719i) {
                U u11 = ((C0719i) pH0).f9146a;
                f0 f0VarA = u11.a();
                if (c(u10.a(), f0VarA) == 3) {
                    uE = new G(u11.b());
                } else if (w9 != null && c(w9.getVariance(), f0VarA) == 3) {
                    uE = new G(u11.b());
                }
            }
        }
        f0 f0VarA2 = u10.a();
        if (uE == null && AbstractC0664c.l(abstractC0685yB)) {
            Intrinsics.checkNotNullParameter(abstractC0685yB, "<this>");
            InterfaceC3854a interfaceC3854aT0 = abstractC0685yB.t0();
            InterfaceC0675n interfaceC0675n = interfaceC3854aT0 instanceof InterfaceC0675n ? (InterfaceC0675n) interfaceC3854aT0 : null;
            if (!(interfaceC0675n != null ? interfaceC0675n.D() : false)) {
                Intrinsics.checkNotNullParameter(abstractC0685yB, "<this>");
                e0 e0VarT0 = abstractC0685yB.t0();
                Intrinsics.checkNotNull(e0VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
                AbstractC0680t abstractC0680t = (AbstractC0680t) e0VarT0;
                int i11 = i7 + 1;
                U uK2 = z7.k(new G(abstractC0680t.f9011b, f0VarA2), w9, i11);
                B b8 = abstractC0680t.f9012c;
                U uK3 = z7.k(new G(b8, f0VarA2), w9, i11);
                return (uK2.b() == abstractC0680t.f9011b && uK3.b() == b8) ? u10 : new G(AbstractC0664c.f(AbstractC0664c.b(uK2.b()), AbstractC0664c.b(uK3.b())), uK2.a());
            }
        }
        if (ha.i.E(abstractC0685yB) || AbstractC0664c.k(abstractC0685yB)) {
            return u10;
        }
        if (uE != null) {
            int iC = c(f0VarA2, uE.a());
            Intrinsics.checkNotNullParameter(abstractC0685yB, "<this>");
            if (!(abstractC0685yB.h0() instanceof Ma.b)) {
                int iD = AbstractC4428f.d(iC);
                if (iD == 1) {
                    return new G(abstractC0685yB.h0().c().o(), f0.f8986e);
                }
                if (iD == 2) {
                    throw new Y("Out-projection in in-position");
                }
            }
            Intrinsics.checkNotNullParameter(abstractC0685yB, "<this>");
            InterfaceC3854a interfaceC3854aT02 = abstractC0685yB.t0();
            InterfaceC0675n interfaceC0675n2 = interfaceC3854aT02 instanceof InterfaceC0675n ? (InterfaceC0675n) interfaceC3854aT02 : null;
            if (interfaceC0675n2 == null || !interfaceC0675n2.D()) {
                interfaceC0675n2 = null;
            }
            if (uE.c()) {
                return uE;
            }
            AbstractC0685y abstractC0685yI = interfaceC0675n2 != null ? interfaceC0675n2.i(uE.b()) : c0.h(uE.b(), abstractC0685yB.m0());
            if (!abstractC0685yB.getAnnotations().isEmpty()) {
                InterfaceC3861h interfaceC3861hD = x3.d(abstractC0685yB.getAnnotations());
                if (interfaceC3861hD == null) {
                    a(33);
                    throw null;
                }
                if (interfaceC3861hD.f(ha.o.f32913y)) {
                    interfaceC3861hD = new C3865l(interfaceC3861hD, new C0668g(i10));
                }
                abstractC0685yI = com.bumptech.glide.e.E(abstractC0685yI, new C3862i(new InterfaceC3861h[]{abstractC0685yI.getAnnotations(), interfaceC3861hD}));
            }
            if (iC == 1) {
                f0VarA2 = b(f0VarA2, uE.a());
            }
            return new G(abstractC0685yI, f0VarA2);
        }
        AbstractC0685y abstractC0685yB2 = u10.b();
        f0 f0VarA3 = u10.a();
        if (abstractC0685yB2.h0().d() instanceof ka.W) {
            return u10;
        }
        Intrinsics.checkNotNullParameter(abstractC0685yB2, "<this>");
        Intrinsics.checkNotNullParameter(abstractC0685yB2, "<this>");
        e0 e0VarT02 = abstractC0685yB2.t0();
        C0662a c0662a = e0VarT02 instanceof C0662a ? (C0662a) e0VarT02 : null;
        B b10 = c0662a != null ? c0662a.f8964c : null;
        if (b10 != null) {
            if ((x3 instanceof C0683w) && x3.b()) {
                C0683w c0683w = (C0683w) x3;
                z3 = new Z(new C0683w(c0683w.f9015b, c0683w.f9016c, false));
            } else {
                z3 = z7;
            }
            abstractC0685yJ = z3.j(b10, f0.f8984c);
        }
        List parameters = abstractC0685yB2.h0().getParameters();
        List newArguments = abstractC0685yB2.b0();
        ArrayList arrayList = new ArrayList(parameters.size());
        boolean z10 = false;
        while (i9 < parameters.size()) {
            ka.W w10 = (ka.W) parameters.get(i9);
            U u12 = (U) newArguments.get(i9);
            U uK4 = z7.k(u12, w10, i7 + 1);
            int iD2 = AbstractC4428f.d(c(w10.getVariance(), uK4.a()));
            if (iD2 != 0) {
                if (iD2 != 1) {
                    c5 = 2;
                    if (iD2 == 2) {
                    }
                } else {
                    c5 = 2;
                }
                uK4 = c0.j(w10);
            } else {
                c5 = 2;
                f0 variance = w10.getVariance();
                f0 f0Var = f0.f8984c;
                if (variance != f0Var && !uK4.c()) {
                    uK4 = new G(uK4.b(), f0Var);
                }
            }
            if (uK4 != u12) {
                z10 = true;
            }
            arrayList.add(uK4);
            i9++;
            z7 = this;
        }
        if (z10) {
            newArguments = arrayList;
        }
        InterfaceC3861h newAnnotations = x3.d(abstractC0685yB2.getAnnotations());
        Intrinsics.checkNotNullParameter(abstractC0685yB2, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        AbstractC0685y abstractC0685yQ = AbstractC0664c.q(abstractC0685yB2, newArguments, newAnnotations, 4);
        if ((abstractC0685yQ instanceof B) && (abstractC0685yJ instanceof B)) {
            abstractC0685yQ = AbstractC0664c.G((B) abstractC0685yQ, (B) abstractC0685yJ);
        }
        return new G(abstractC0685yQ, f0VarA3);
    }
}
