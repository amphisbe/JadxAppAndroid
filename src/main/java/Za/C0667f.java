package Za;

import ab.C0718h;
import ab.C0723m;
import ab.InterfaceC0712b;
import db.EnumC3327b;
import db.InterfaceC3328c;
import db.InterfaceC3329d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.C4059O;

/* JADX INFO: renamed from: Za.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0667f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0667f f8982a = new C0667f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0667f f8983b = new C0667f();

    public static final boolean a(InterfaceC0712b interfaceC0712b, db.e eVar) {
        if (!interfaceC0712b.Q(eVar)) {
            if (eVar instanceof InterfaceC3328c) {
                U uI = interfaceC0712b.i(interfaceC0712b.m((InterfaceC3328c) eVar));
                if (interfaceC0712b.A0(uI) || !interfaceC0712b.Q(interfaceC0712b.e(interfaceC0712b.B0(uI)))) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean b(InterfaceC0712b interfaceC0712b, O o9, db.e eVar, db.e eVar2, boolean z3) {
        Collection<InterfaceC3329d> collectionO = interfaceC0712b.o(eVar);
        if ((collectionO instanceof Collection) && collectionO.isEmpty()) {
            return false;
        }
        for (InterfaceC3329d interfaceC3329d : collectionO) {
            if (Intrinsics.areEqual(interfaceC0712b.I(interfaceC3329d), interfaceC0712b.b(eVar2)) || (z3 && k(f8982a, o9, eVar2, interfaceC3329d))) {
                return true;
            }
        }
        return false;
    }

    public static List c(O o9, db.e eVar, db.g gVar) {
        AbstractC0664c abstractC0664cJ;
        InterfaceC0712b interfaceC0712b = (InterfaceC0712b) o9.f8949d;
        interfaceC0712b.D(eVar, gVar);
        boolean zC = interfaceC0712b.c(gVar);
        K9.w wVar = K9.w.f4882a;
        if (!zC && interfaceC0712b.e0(eVar)) {
            return wVar;
        }
        if (interfaceC0712b.d0(gVar)) {
            if (!interfaceC0712b.c0(interfaceC0712b.b(eVar), gVar)) {
                return wVar;
            }
            EnumC3327b enumC3327b = EnumC3327b.f31166a;
            B bA = interfaceC0712b.a(eVar);
            if (bA != null) {
                eVar = bA;
            }
            return Yb.l.X(eVar);
        }
        jb.g gVar2 = new jb.g();
        o9.b();
        ArrayDeque arrayDeque = (ArrayDeque) o9.f8952g;
        Intrinsics.checkNotNull(arrayDeque);
        jb.j jVar = (jb.j) o9.f8953h;
        Intrinsics.checkNotNull(jVar);
        arrayDeque.push(eVar);
        while (!arrayDeque.isEmpty()) {
            if (jVar.b() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + eVar + ". Supertypes = " + K9.t.J0(jVar, null, null, null, null, 63)).toString());
            }
            db.e eVar2 = (db.e) arrayDeque.pop();
            Intrinsics.checkNotNull(eVar2);
            if (jVar.add(eVar2)) {
                EnumC3327b enumC3327b2 = EnumC3327b.f31166a;
                db.e eVarA = interfaceC0712b.a(eVar2);
                if (eVarA == null) {
                    eVarA = eVar2;
                }
                boolean zC0 = interfaceC0712b.c0(interfaceC0712b.b(eVarA), gVar);
                N n10 = N.f8943c;
                if (zC0) {
                    gVar2.add(eVarA);
                    abstractC0664cJ = n10;
                } else {
                    abstractC0664cJ = interfaceC0712b.t0(eVarA) == 0 ? N.f8942b : interfaceC0712b.J(eVarA);
                }
                if (Intrinsics.areEqual(abstractC0664cJ, n10)) {
                    abstractC0664cJ = null;
                }
                if (abstractC0664cJ != null) {
                    Iterator it = interfaceC0712b.E0(interfaceC0712b.b(eVar2)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(abstractC0664cJ.E(o9, (InterfaceC3329d) it.next()));
                    }
                }
            }
        }
        o9.a();
        return gVar2;
    }

    public static List d(O o9, db.e eVar, db.g gVar) {
        int i7;
        List listC = c(o9, eVar, gVar);
        if (listC.size() < 2) {
            return listC;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            InterfaceC0712b interfaceC0712b = (InterfaceC0712b) o9.f8949d;
            db.f fVarU0 = interfaceC0712b.u0((db.e) obj);
            int iU = interfaceC0712b.U(fVarU0);
            while (true) {
                if (i7 >= iU) {
                    arrayList.add(obj);
                    break;
                }
                i7 = interfaceC0712b.O(interfaceC0712b.B0(interfaceC0712b.i0(fVarU0, i7))) == null ? i7 + 1 : 0;
            }
        }
        return !arrayList.isEmpty() ? arrayList : listC;
    }

    public static Q f(C0667f c0667f, Map map) {
        c0667f.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        return new Q(map, false);
    }

    public static boolean g(O state, InterfaceC3329d a3, InterfaceC3329d b8) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        if (a3 == b8) {
            return true;
        }
        C0667f c0667f = f8982a;
        InterfaceC0712b interfaceC0712b = (InterfaceC0712b) state.f8949d;
        if (i(interfaceC0712b, a3) && i(interfaceC0712b, b8)) {
            e0 e0VarC = state.c(state.d(a3));
            e0 e0VarC2 = state.c(state.d(b8));
            B bV0 = interfaceC0712b.v0(e0VarC);
            if (!interfaceC0712b.c0(interfaceC0712b.I(e0VarC), interfaceC0712b.I(e0VarC2))) {
                return false;
            }
            if (interfaceC0712b.t0(bV0) == 0) {
                return interfaceC0712b.p0(e0VarC) || interfaceC0712b.p0(e0VarC2) || interfaceC0712b.g(bV0) == interfaceC0712b.g(interfaceC0712b.v0(e0VarC2));
            }
        }
        return k(c0667f, state, a3, b8) && k(c0667f, state, b8, a3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        return r6.z(r6.I(r7), r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ka.W h(ab.InterfaceC0712b r6, db.InterfaceC3329d r7, db.e r8) {
        /*
            int r0 = r6.t0(r7)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L66
            Za.U r4 = r6.v(r7, r2)
            boolean r5 = r6.A0(r4)
            if (r5 != 0) goto L14
            r3 = r4
        L14:
            if (r3 == 0) goto L63
            Za.e0 r3 = r6.B0(r3)
            if (r3 != 0) goto L1d
            goto L63
        L1d:
            Za.B r4 = r6.v0(r3)
            db.e r4 = r6.r0(r4)
            boolean r4 = r6.T(r4)
            if (r4 == 0) goto L3b
            Za.B r4 = r6.v0(r8)
            db.e r4 = r6.r0(r4)
            boolean r4 = r6.T(r4)
            if (r4 == 0) goto L3b
            r4 = 1
            goto L3c
        L3b:
            r4 = r1
        L3c:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r5 != 0) goto L5a
            if (r4 == 0) goto L53
            Za.P r4 = r6.I(r3)
            Za.P r5 = r6.I(r8)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L53
            goto L5a
        L53:
            ka.W r3 = h(r6, r3, r8)
            if (r3 == 0) goto L63
            return r3
        L5a:
            Za.P r7 = r6.I(r7)
            ka.W r6 = r6.z(r7, r2)
            return r6
        L63:
            int r2 = r2 + 1
            goto L6
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.C0667f.h(ab.b, db.d, db.e):ka.W");
    }

    public static boolean i(InterfaceC0712b interfaceC0712b, InterfaceC3329d interfaceC3329d) {
        if (interfaceC0712b.G0(interfaceC0712b.I(interfaceC3329d))) {
            interfaceC0712b.F(interfaceC3329d);
            if (!interfaceC0712b.K(interfaceC3329d) && !interfaceC0712b.y0(interfaceC3329d) && !interfaceC0712b.C(interfaceC3329d)) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(O o9, db.f capturedSubArguments, db.e superType) {
        boolean zK;
        Intrinsics.checkNotNullParameter(o9, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        InterfaceC0712b interfaceC0712b = (InterfaceC0712b) o9.f8949d;
        P pB = interfaceC0712b.b(superType);
        int iU = interfaceC0712b.U(capturedSubArguments);
        int iX0 = interfaceC0712b.x0(pB);
        if (iU != iX0 || iU != interfaceC0712b.t0(superType)) {
            return false;
        }
        for (int i7 = 0; i7 < iX0; i7++) {
            U uV = interfaceC0712b.v(superType, i7);
            if (!interfaceC0712b.A0(uV)) {
                e0 e0VarB0 = interfaceC0712b.B0(uV);
                U uI0 = interfaceC0712b.i0(capturedSubArguments, i7);
                interfaceC0712b.d(uI0);
                db.h hVar = db.h.f31170d;
                e0 e0VarB02 = interfaceC0712b.B0(uI0);
                db.h declared = interfaceC0712b.u(interfaceC0712b.z(pB, i7));
                db.h useSite = interfaceC0712b.d(uV);
                Intrinsics.checkNotNullParameter(declared, "declared");
                Intrinsics.checkNotNullParameter(useSite, "useSite");
                if (declared == hVar) {
                    declared = useSite;
                } else if (useSite != hVar && declared != useSite) {
                    declared = null;
                }
                if (declared == null) {
                    return o9.f8947b;
                }
                C0667f c0667f = f8982a;
                if (declared == hVar) {
                    l(interfaceC0712b, e0VarB02, e0VarB0);
                    l(interfaceC0712b, e0VarB0, e0VarB02);
                }
                int i9 = o9.f8946a;
                if (i9 > 100) {
                    throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + e0VarB02).toString());
                }
                o9.f8946a = i9 + 1;
                int iOrdinal = declared.ordinal();
                if (iOrdinal == 0) {
                    zK = k(c0667f, o9, e0VarB0, e0VarB02);
                } else if (iOrdinal == 1) {
                    zK = k(c0667f, o9, e0VarB02, e0VarB0);
                } else {
                    if (iOrdinal != 2) {
                        throw new A0.f();
                    }
                    zK = g(o9, e0VarB02, e0VarB0);
                }
                o9.f8946a--;
                if (!zK) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean k(Za.C0667f r23, Za.O r24, db.InterfaceC3329d r25, db.InterfaceC3329d r26) {
        /*
            Method dump skipped, instruction units count: 1532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.C0667f.k(Za.f, Za.O, db.d, db.d):boolean");
    }

    public static void l(InterfaceC0712b interfaceC0712b, InterfaceC3329d interfaceC3329d, InterfaceC3329d interfaceC3329d2) {
        db.f fVarN0 = interfaceC0712b.n0(interfaceC3329d);
        if (fVarN0 instanceof InterfaceC3328c) {
            InterfaceC3328c interfaceC3328c = (InterfaceC3328c) fVarN0;
            if (!interfaceC0712b.W(interfaceC3328c) && interfaceC0712b.A0(interfaceC0712b.i(interfaceC0712b.m(interfaceC3328c))) && interfaceC0712b.N(interfaceC3328c) == EnumC3327b.f31166a) {
                interfaceC0712b.I(interfaceC3329d2);
            }
        }
    }

    public static C0677p m(e0 type, boolean z3) {
        boolean zH;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof C0677p) {
            return (C0677p) type;
        }
        type.h0();
        if ((type.h0().d() instanceof ka.W) || (type instanceof C0718h)) {
            InterfaceC3814i interfaceC3814iD = type.h0().d();
            C4059O c4059o = interfaceC3814iD instanceof C4059O ? (C4059O) interfaceC3814iD : null;
            zH = true;
            if (c4059o == null || c4059o.f35086l) {
                if (z3 && (type.h0().d() instanceof ka.W)) {
                    zH = c0.e(type);
                } else {
                    Intrinsics.checkNotNullParameter(type, "type");
                    zH = true ^ AbstractC0664c.h(com.bumptech.glide.c.g(false, true, C0723m.f9156a, null, null, 24), AbstractC0664c.m(type), N.f8942b);
                }
            }
        } else {
            zH = false;
        }
        if (!zH) {
            return null;
        }
        if (type instanceof AbstractC0680t) {
            AbstractC0680t abstractC0680t = (AbstractC0680t) type;
            Intrinsics.areEqual(abstractC0680t.f9011b.h0(), abstractC0680t.f9012c.h0());
        }
        return new C0677p(AbstractC0664c.m(type).u0(false), z3);
    }

    public X e(P typeConstructor, List argumentsList) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(argumentsList, "arguments");
        List parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        ka.W w9 = (ka.W) K9.t.M0(parameters);
        if (w9 == null || !w9.F()) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(argumentsList, "argumentsList");
            return new C0683w((ka.W[]) parameters.toArray(new ka.W[0]), (U[]) argumentsList.toArray(new U[0]), false);
        }
        List parameters2 = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
        List list = parameters2;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ka.W) it.next()).l());
        }
        return f(this, K9.F.H(K9.t.i1(arrayList, argumentsList)));
    }
}
