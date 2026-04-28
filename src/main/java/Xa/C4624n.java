package xa;

import K9.AbstractC0528l;
import K9.K;
import Za.AbstractC0685y;
import Za.J;
import Za.a0;
import Za.c0;
import Za.e0;
import a5.AbstractC0702b;
import ab.C0722l;
import ab.InterfaceC0714d;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.C3804T;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.C3859f;
import la.C3860g;
import na.C4052H;
import na.C4053I;
import na.C4054J;
import na.C4061Q;
import na.C4082t;
import qa.AbstractC4285c;
import sa.EnumC4419c;
import sa.InterfaceC4417a;
import ta.AbstractC4456e;
import ta.AbstractC4457f;
import ta.AbstractC4458g;
import ta.C4452a;
import ta.H;
import va.C4535b;
import va.C4537d;
import va.C4538e;
import va.C4539f;
import wa.C4568a;
import wa.C4570c;
import y6.u0;
import ya.C4724a;
import za.InterfaceC4748a;

/* JADX INFO: renamed from: xa.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4624n extends z {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f38837v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC3811f f38838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final qa.n f38839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f38840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ya.i f38841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ya.i f38842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ya.i f38843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ya.i f38844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Ya.j f38845u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4624n(A5.e c5, InterfaceC3811f ownerDescriptor, qa.n jClass, boolean z3, C4624n c4624n) {
        super(c5, c4624n);
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f38838n = ownerDescriptor;
        this.f38839o = jClass;
        this.f38840p = z3;
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        C4620j c4620j = new C4620j(this, c5);
        lVar.getClass();
        this.f38841q = new Ya.i(lVar, c4620j);
        C4621k c4621k = new C4621k(this, 0);
        lVar.getClass();
        this.f38842r = new Ya.i(lVar, c4621k);
        C4620j c4620j2 = new C4620j(c5, this);
        lVar.getClass();
        this.f38843s = new Ya.i(lVar, c4620j2);
        C4621k c4621k2 = new C4621k(this, 1);
        lVar.getClass();
        this.f38844t = new Ya.i(lVar, c4621k2);
        this.f38845u = lVar.c(new Aa.a(5, this, c5));
    }

    public static C4054J A(C4054J c4054j, InterfaceC3827v interfaceC3827v, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return c4054j;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            C4054J c4054j2 = (C4054J) it.next();
            if (!Intrinsics.areEqual(c4054j, c4054j2) && c4054j2.f35155B == null && D(c4054j2, interfaceC3827v)) {
                InterfaceC3827v interfaceC3827vBuild = c4054j.p0().n().build();
                Intrinsics.checkNotNull(interfaceC3827vBuild);
                return (C4054J) interfaceC3827vBuild;
            }
        }
        return c4054j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static na.C4054J B(na.C4054J r5) {
        /*
            java.util.List r0 = r5.w()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r0 = K9.t.M0(r0)
            na.Q r0 = (na.C4061Q) r0
            r2 = 0
            if (r0 == 0) goto L7e
            r3 = r0
            na.S r3 = (na.AbstractC4062S) r3
            Za.y r3 = r3.getType()
            Za.P r3 = r3.h0()
            ka.i r3 = r3.d()
            if (r3 == 0) goto L38
            Ia.e r3 = Pa.e.h(r3)
            if (r3 == 0) goto L38
            boolean r4 = r3.d()
            if (r4 == 0) goto L30
            goto L31
        L30:
            r3 = r2
        L31:
            if (r3 == 0) goto L38
            Ia.c r3 = r3.g()
            goto L39
        L38:
            r3 = r2
        L39:
            Ia.c r4 = ha.p.f32921g
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L42
            goto L43
        L42:
            r0 = r2
        L43:
            if (r0 != 0) goto L46
            goto L7e
        L46:
            ka.u r2 = r5.p0()
            java.util.List r5 = r5.w()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            java.util.List r5 = K9.t.y0(r5)
            ka.u r5 = r2.c(r5)
            na.S r0 = (na.AbstractC4062S) r0
            Za.y r0 = r0.getType()
            java.util.List r0 = r0.b0()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            Za.U r0 = (Za.U) r0
            Za.y r0 = r0.b()
            ka.u r5 = r5.y(r0)
            ka.v r5 = r5.build()
            na.J r5 = (na.C4054J) r5
            if (r5 == 0) goto L7d
            r0 = 1
            r5.f35171u = r0
        L7d:
            return r5
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xa.C4624n.B(na.J):na.J");
    }

    public static boolean D(InterfaceC3827v interfaceC3827v, InterfaceC3827v interfaceC3827v2) {
        La.l lVarB = La.n.f5431c.n(interfaceC3827v2, interfaceC3827v, true).b();
        Intrinsics.checkNotNullExpressionValue(lVarB, "getResult(...)");
        return lVarB == La.l.f5423a && !u0.s(interfaceC3827v2, interfaceC3827v);
    }

    public static boolean E(C4054J c4054j, C4054J c4054j2) {
        int i7 = AbstractC4456e.f37571l;
        Intrinsics.checkNotNullParameter(c4054j, "<this>");
        if (Intrinsics.areEqual(c4054j.getName().b(), "removeAt") && Intrinsics.areEqual(fc.a.g(c4054j), H.f37541g.f37524e)) {
            c4054j2 = c4054j2.a();
        }
        Intrinsics.checkNotNull(c4054j2);
        return D(c4054j2, c4054j);
    }

    public static C4054J F(InterfaceC3800O interfaceC3800O, String str, W9.l lVar) {
        C4054J c4054j;
        Ia.f fVarE = Ia.f.e(str);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        Iterator it = ((Iterable) lVar.invoke(fVarE)).iterator();
        do {
            c4054j = null;
            if (!it.hasNext()) {
                break;
            }
            C4054J c4054j2 = (C4054J) it.next();
            if (c4054j2.w().size() == 0) {
                C0722l c0722l = InterfaceC0714d.f9136a;
                AbstractC0685y abstractC0685y = c4054j2.f35159g;
                if (abstractC0685y == null ? false : c0722l.b(abstractC0685y, interfaceC3800O.getType())) {
                    c4054j = c4054j2;
                }
            }
        } while (c4054j == null);
        return c4054j;
    }

    public static C4054J H(InterfaceC3800O interfaceC3800O, W9.l lVar) {
        C4054J c4054j;
        AbstractC0685y abstractC0685y;
        String strB = interfaceC3800O.getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        Ia.f fVarE = Ia.f.e(ta.x.b(strB));
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        Iterator it = ((Iterable) lVar.invoke(fVarE)).iterator();
        do {
            c4054j = null;
            if (!it.hasNext()) {
                break;
            }
            C4054J c4054j2 = (C4054J) it.next();
            if (c4054j2.w().size() == 1 && (abstractC0685y = c4054j2.f35159g) != null) {
                Ia.f fVar = ha.i.f32836e;
                if (ha.i.D(abstractC0685y, ha.o.f32893d)) {
                    C0722l c0722l = InterfaceC0714d.f9136a;
                    List listW = c4054j2.w();
                    Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                    if (c0722l.a(((C4061Q) K9.t.T0(listW)).getType(), interfaceC3800O.getType())) {
                        c4054j = c4054j2;
                    }
                }
            }
        } while (c4054j == null);
        return c4054j;
    }

    public static boolean K(C4054J c4054j, InterfaceC3827v interfaceC3827v) {
        String strF = fc.a.f(c4054j, 2);
        InterfaceC3827v interfaceC3827vA = interfaceC3827v.a();
        Intrinsics.checkNotNullExpressionValue(interfaceC3827vA, "getOriginal(...)");
        return Intrinsics.areEqual(strF, fc.a.f(interfaceC3827vA, 2)) && !D(c4054j, interfaceC3827v);
    }

    public final boolean C(InterfaceC3800O interfaceC3800O, W9.l lVar) {
        if (AbstractC3777b.p(interfaceC3800O)) {
            return false;
        }
        C4054J c4054jG = G(interfaceC3800O, lVar);
        C4054J c4054jH = H(interfaceC3800O, lVar);
        if (c4054jG == null) {
            return false;
        }
        if (interfaceC3800O.B()) {
            return c4054jH != null && c4054jH.h() == c4054jG.h();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final C4054J G(InterfaceC3800O interfaceC3800O, W9.l lVar) {
        Ia.f fVar;
        C4052H getter = interfaceC3800O.getGetter();
        String strB = null;
        C4052H c4052h = getter != null ? (C4052H) I4.d.j(getter) : null;
        if (c4052h != null) {
            Intrinsics.checkNotNullParameter(c4052h, "<this>");
            ha.i.z(c4052h);
            InterfaceC3809d interfaceC3809dB = Pa.e.b(Pa.e.k(c4052h), C4452a.f37547e);
            if (interfaceC3809dB != null && (fVar = (Ia.f) AbstractC4458g.f37573a.get(Pa.e.g(interfaceC3809dB))) != null) {
                strB = fVar.b();
            }
        }
        if (strB != null && !I4.d.m(this.f38838n, c4052h)) {
            return F(interfaceC3800O, strB, lVar);
        }
        String strB2 = interfaceC3800O.getName().b();
        Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
        return F(interfaceC3800O, ta.x.a(strB2), lVar);
    }

    public final LinkedHashSet I(Ia.f fVar) {
        Collection collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            K9.r.o0(((AbstractC0685y) it.next()).v().b(fVar, EnumC4419c.f37291e), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final Set J(Ia.f fVar) {
        Collection collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionD = ((AbstractC0685y) it.next()).v().d(fVar, EnumC4419c.f37291e);
            ArrayList arrayList2 = new ArrayList(K9.q.k0(collectionD, 10));
            Iterator it2 = collectionD.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC3800O) it2.next());
            }
            K9.r.o0(arrayList2, arrayList);
        }
        return K9.t.g1(arrayList);
    }

    public final boolean L(C4054J c4054j) {
        Iterable iterableG0;
        Ia.f methodName = c4054j.getName();
        Intrinsics.checkNotNullExpressionValue(methodName, "getName(...)");
        Intrinsics.checkNotNullParameter(methodName, "name");
        String name = methodName.b();
        Intrinsics.checkNotNullExpressionValue(name, "asString(...)");
        Ia.c cVar = ta.x.f37609a;
        Intrinsics.checkNotNullParameter(name, "name");
        if (mb.u.g0(name, "get", false) || mb.u.g0(name, "is", false)) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Ia.f fVarS = C8.a.s(methodName, "get", null, 12);
            if (fVarS == null) {
                fVarS = C8.a.s(methodName, "is", null, 8);
            }
            iterableG0 = K9.p.g0(fVarS);
        } else {
            Intrinsics.checkNotNullParameter(name, "name");
            if (mb.u.g0(name, "set", false)) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Ia.f fVarS2 = C8.a.s(methodName, "set", null, 4);
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Ia.f[] elements = {fVarS2, C8.a.s(methodName, "set", "is", 4)};
                Intrinsics.checkNotNullParameter(elements, "elements");
                iterableG0 = AbstractC0528l.s0(elements);
            } else {
                Object obj = AbstractC4458g.f37573a;
                Intrinsics.checkNotNullParameter(methodName, "name1");
                iterableG0 = (List) AbstractC4458g.f37574b.get(methodName);
                if (iterableG0 == null) {
                    iterableG0 = K9.w.f4882a;
                }
            }
        }
        Iterable iterable = iterableG0;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Set<InterfaceC3800O> setJ = J((Ia.f) it.next());
                if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                    for (InterfaceC3800O interfaceC3800O : setJ) {
                        if (C(interfaceC3800O, new Aa.a(6, c4054j, this))) {
                            if (!interfaceC3800O.B()) {
                                String name2 = c4054j.getName().b();
                                Intrinsics.checkNotNullExpressionValue(name2, "asString(...)");
                                Intrinsics.checkNotNullParameter(name2, "name");
                                if (!mb.u.g0(name2, "set", false)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = H.f37535a;
        Ia.f name3 = c4054j.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        Intrinsics.checkNotNullParameter(name3, "name");
        Ia.f fVar = (Ia.f) H.k.get(name3);
        if (fVar != null) {
            LinkedHashSet linkedHashSetI = I(fVar);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : linkedHashSetI) {
                C4054J c4054j2 = (C4054J) obj2;
                Intrinsics.checkNotNullParameter(c4054j2, "<this>");
                if (I4.d.j(c4054j2) != null) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC3826u interfaceC3826uP0 = c4054j.p0();
                interfaceC3826uP0.j(fVar);
                interfaceC3826uP0.B();
                interfaceC3826uP0.s();
                InterfaceC3827v interfaceC3827vBuild = interfaceC3826uP0.build();
                Intrinsics.checkNotNull(interfaceC3827vBuild);
                C4054J c4054j3 = (C4054J) interfaceC3827vBuild;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (E((C4054J) it2.next(), c4054j3)) {
                            return false;
                        }
                    }
                }
            }
        }
        int i7 = AbstractC4457f.f37572l;
        Ia.f name4 = c4054j.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
        if (AbstractC4457f.b(name4)) {
            Ia.f name5 = c4054j.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            LinkedHashSet linkedHashSetI2 = I(name5);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = linkedHashSetI2.iterator();
            while (it3.hasNext()) {
                InterfaceC3827v interfaceC3827vA = AbstractC4457f.a((C4054J) it3.next());
                if (interfaceC3827vA != null) {
                    arrayList3.add(interfaceC3827vA);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (K(c4054j, (InterfaceC3827v) it4.next())) {
                        return false;
                    }
                }
            }
        }
        C4054J c4054jB = B(c4054j);
        if (c4054jB != null) {
            Ia.f name6 = c4054j.getName();
            Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
            LinkedHashSet<C4054J> linkedHashSetI3 = I(name6);
            if (!linkedHashSetI3.isEmpty()) {
                for (C4054J c4054j4 : linkedHashSetI3) {
                    if (c4054j4.isSuspend() && D(c4054jB, c4054j4)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void M(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        C4568a c4568a = (C4568a) this.f38875b.f190b;
        com.bumptech.glide.d.t0(c4568a.f38611n, location, this.f38838n, name);
    }

    public final ArrayList N(Ia.f fVar) {
        Collection collectionD = ((InterfaceC4613c) this.f38878e.invoke()).d(fVar);
        ArrayList arrayList = new ArrayList(K9.q.k0(collectionD, 10));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(t((qa.w) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(Ia.f fVar) {
        LinkedHashSet linkedHashSetI = I(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            C4054J c4054j = (C4054J) obj;
            Intrinsics.checkNotNullParameter(c4054j, "<this>");
            if (I4.d.j(c4054j) == null && AbstractC4457f.a(c4054j) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // xa.z, Sa.p, Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        return super.b(name, location);
    }

    @Override // xa.z, Sa.p, Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        return super.d(name, location);
    }

    @Override // Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Ya.j jVar;
        InterfaceC3811f interfaceC3811f;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        C4624n c4624n = (C4624n) this.f38876c;
        return (c4624n == null || (jVar = c4624n.f38845u) == null || (interfaceC3811f = (InterfaceC3811f) jVar.invoke(name)) == null) ? (InterfaceC3814i) this.f38845u.invoke(name) : interfaceC3811f;
    }

    @Override // xa.z
    public final Set h(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return K.E((Set) this.f38842r.invoke(), ((Map) this.f38844t.invoke()).keySet());
    }

    @Override // xa.z
    public final Set i(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        InterfaceC3811f interfaceC3811f = this.f38838n;
        Collection collectionE = interfaceC3811f.l().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            K9.r.o0(((AbstractC0685y) it.next()).v().a(), linkedHashSet);
        }
        Ya.i iVar = this.f38878e;
        linkedHashSet.addAll(((InterfaceC4613c) iVar.invoke()).a());
        linkedHashSet.addAll(((InterfaceC4613c) iVar.invoke()).b());
        linkedHashSet.addAll(h(kindFilter, lVar));
        A5.e eVar = this.f38875b;
        linkedHashSet.addAll(((Qa.a) ((C4568a) eVar.f190b).f38621x).e(interfaceC3811f, eVar));
        return linkedHashSet;
    }

    @Override // xa.z
    public final void j(Ia.f name, ArrayList result) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        boolean zG = this.f38839o.g();
        InterfaceC3811f interfaceC3811f = this.f38838n;
        A5.e eVar = this.f38875b;
        if (zG) {
            Ya.i iVar = this.f38878e;
            if (((InterfaceC4613c) iVar.invoke()).e(name) != null) {
                if (result.isEmpty()) {
                    qa.z zVarE = ((InterfaceC4613c) iVar.invoke()).e(name);
                    Intrinsics.checkNotNull(zVarE);
                    C4570c c4570cU = com.facebook.appevents.i.u(eVar, zVarE);
                    Ia.f fVarC = zVarE.c();
                    C4568a c4568a = (C4568a) eVar.f190b;
                    C4538e c4538eU0 = C4538e.U0(interfaceC3811f, c4570cU, fVarC, c4568a.j.a(zVarE), true);
                    Intrinsics.checkNotNullExpressionValue(c4538eU0, "createJavaMethod(...)");
                    C4724a c4724aX = J4.i.x(a0.f8966b, false, false, null, 6);
                    AbstractC0685y abstractC0685yG = ((a2.f) eVar.f194f).G(zVarE.f(), c4724aX);
                    C4082t c4082tP = p();
                    K9.w wVar = K9.w.f4882a;
                    EnumC3786A.f33961a.getClass();
                    c4538eU0.T0(null, c4082tP, wVar, wVar, wVar, abstractC0685yG, C3804T.a(false, false, true), AbstractC3822q.f34021e, null);
                    c4538eU0.f38350D = 1;
                    c4568a.f38606g.getClass();
                    result.add(c4538eU0);
                } else {
                    Iterator it = result.iterator();
                    while (it.hasNext()) {
                        if (((C4054J) it.next()).w().isEmpty()) {
                            break;
                        }
                    }
                    qa.z zVarE2 = ((InterfaceC4613c) iVar.invoke()).e(name);
                    Intrinsics.checkNotNull(zVarE2);
                    C4570c c4570cU2 = com.facebook.appevents.i.u(eVar, zVarE2);
                    Ia.f fVarC2 = zVarE2.c();
                    C4568a c4568a2 = (C4568a) eVar.f190b;
                    C4538e c4538eU02 = C4538e.U0(interfaceC3811f, c4570cU2, fVarC2, c4568a2.j.a(zVarE2), true);
                    Intrinsics.checkNotNullExpressionValue(c4538eU02, "createJavaMethod(...)");
                    C4724a c4724aX2 = J4.i.x(a0.f8966b, false, false, null, 6);
                    AbstractC0685y abstractC0685yG2 = ((a2.f) eVar.f194f).G(zVarE2.f(), c4724aX2);
                    C4082t c4082tP2 = p();
                    K9.w wVar2 = K9.w.f4882a;
                    EnumC3786A.f33961a.getClass();
                    c4538eU02.T0(null, c4082tP2, wVar2, wVar2, wVar2, abstractC0685yG2, C3804T.a(false, false, true), AbstractC3822q.f34021e, null);
                    c4538eU02.f38350D = 1;
                    c4568a2.f38606g.getClass();
                    result.add(c4538eU02);
                }
            }
        }
        ((Qa.a) ((C4568a) eVar.f190b).f38621x).b(interfaceC3811f, name, result, eVar);
    }

    @Override // xa.z
    public final InterfaceC4613c k() {
        return new C4611a(this.f38839o, C4622l.f38829b);
    }

    @Override // xa.z
    public final void m(LinkedHashSet result, Ia.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashSet linkedHashSetI = I(name);
        ArrayList arrayList = H.f37535a;
        Intrinsics.checkNotNullParameter(name, "<this>");
        if (!H.j.contains(name) && !AbstractC4457f.b(name)) {
            if (!linkedHashSetI.isEmpty()) {
                Iterator it = linkedHashSetI.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3827v) it.next()).isSuspend()) {
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI) {
                if (L((C4054J) obj)) {
                    arrayList2.add(obj);
                }
            }
            w(result, name, arrayList2, false);
            return;
        }
        jb.j jVar = new jb.j();
        LinkedHashSet linkedHashSetY = AbstractC0702b.y(name, linkedHashSetI, K9.w.f4882a, this.f38838n, Va.m.f8020a, ((C4568a) this.f38875b.f190b).f38618u.f9155d);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetY, "resolveOverridesForNonStaticMembers(...)");
        int i7 = 1;
        x(name, result, linkedHashSetY, result, new Wa.b(i7, this, 4));
        x(name, result, linkedHashSetY, jVar, new Wa.b(i7, this, 5));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((C4054J) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(result, name, K9.t.Q0(jVar, arrayList3), true);
    }

    /* JADX WARN: Type inference failed for: r10v7, types: [J9.g, java.lang.Object] */
    @Override // xa.z
    public final void n(Ia.f name, ArrayList result) {
        Set setG1;
        qa.w typeParameterOwner;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean zIsAnnotation = this.f38839o.f36427a.isAnnotation();
        A5.e eVar = this.f38875b;
        if (zIsAnnotation && (typeParameterOwner = (qa.w) K9.t.U0(((InterfaceC4613c) this.f38878e.invoke()).d(name))) != null) {
            C3804T c3804t = EnumC3786A.f33961a;
            C4539f containingDeclaration = C4539f.N0(this.f38838n, com.facebook.appevents.i.u(eVar, typeParameterOwner), J4.i.y(typeParameterOwner.e()), false, typeParameterOwner.c(), ((C4568a) eVar.f190b).j.a(typeParameterOwner), false);
            Intrinsics.checkNotNullExpressionValue(containingDeclaration, "create(...)");
            C4052H c4052hJ = u0.j(containingDeclaration, C3860g.f34179a);
            Intrinsics.checkNotNullExpressionValue(c4052hJ, "createDefaultGetter(...)");
            containingDeclaration.J0(c4052hJ, null, null, null);
            Intrinsics.checkNotNullParameter(eVar, "<this>");
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
            AbstractC0685y abstractC0685yL = z.l(typeParameterOwner, new A5.e((C4568a) eVar.f190b, new Gb.y(eVar, containingDeclaration, typeParameterOwner, 0), eVar.f192d));
            K9.w wVar = K9.w.f4882a;
            containingDeclaration.M0(abstractC0685yL, wVar, p(), null, wVar);
            c4052hJ.f35076m = abstractC0685yL;
            result.add(containingDeclaration);
        }
        Set setJ = J(name);
        if (setJ.isEmpty()) {
            return;
        }
        jb.j elements = new jb.j();
        AbstractCollection jVar = new jb.j();
        y(setJ, result, elements, new C4623m(this, 0));
        Intrinsics.checkNotNullParameter(setJ, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        if (elements.isEmpty()) {
            setG1 = K9.t.g1(setJ);
        } else if (elements instanceof Set) {
            Set linkedHashSet = new LinkedHashSet();
            for (Object obj : setJ) {
                if (!elements.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            setG1 = linkedHashSet;
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(setJ);
            linkedHashSet2.removeAll(elements);
            setG1 = linkedHashSet2;
        }
        y(setG1, jVar, null, new C4623m(this, 1));
        LinkedHashSet linkedHashSetE = K.E(setJ, jVar);
        C4568a c4568a = (C4568a) eVar.f190b;
        LinkedHashSet linkedHashSetY = AbstractC0702b.y(name, linkedHashSetE, result, this.f38838n, c4568a.f38605f, c4568a.f38618u.f9155d);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetY, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(linkedHashSetY);
    }

    @Override // xa.z
    public final Set o(Sa.f kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (this.f38839o.f36427a.isAnnotation()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC4613c) this.f38878e.invoke()).c());
        Collection collectionE = this.f38838n.l().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            K9.r.o0(((AbstractC0685y) it.next()).v().f(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // xa.z
    public final C4082t p() {
        InterfaceC3811f interfaceC3811f = this.f38838n;
        if (interfaceC3811f != null) {
            int i7 = La.e.f5410a;
            return interfaceC3811f.s0();
        }
        La.e.a(0);
        throw null;
    }

    @Override // xa.z
    public final InterfaceC3817l q() {
        return this.f38838n;
    }

    @Override // xa.z
    public final boolean r(C4538e c4538e) {
        Intrinsics.checkNotNullParameter(c4538e, "<this>");
        if (this.f38839o.f36427a.isAnnotation()) {
            return false;
        }
        return L(c4538e);
    }

    @Override // xa.z
    public final C4635y s(qa.w method, ArrayList methodTypeParameters, AbstractC0685y returnType, List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        ((C4568a) this.f38875b.f190b).f38604e.getClass();
        if (method == null) {
            ua.h.a(0);
            throw null;
        }
        if (this.f38838n == null) {
            ua.h.a(1);
            throw null;
        }
        if (returnType == null) {
            ua.h.a(2);
            throw null;
        }
        if (valueParameters == null) {
            ua.h.a(3);
            throw null;
        }
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(new J(returnType, valueParameters, methodTypeParameters, listEmptyList), "resolvePropagatedSignature(...)");
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        Intrinsics.checkNotNullExpressionValue(methodTypeParameters, "getTypeParameters(...)");
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "getErrors(...)");
        return new C4635y(returnType, valueParameters, methodTypeParameters, listEmptyList);
    }

    @Override // xa.z
    public final String toString() {
        return "Lazy Java member scope for " + this.f38839o.c();
    }

    public final void v(ArrayList arrayList, C4535b c4535b, int i7, qa.w wVar, AbstractC0685y abstractC0685y, AbstractC0685y abstractC0685y2) {
        InterfaceC4748a sVar;
        C4624n c4624n;
        e0 e0VarG;
        C3859f c3859f = C3860g.f34179a;
        Ia.f fVarC = wVar.c();
        if (abstractC0685y == null) {
            c0.a(2);
            throw null;
        }
        e0 e0VarG2 = c0.g(abstractC0685y, false);
        Intrinsics.checkNotNullExpressionValue(e0VarG2, "makeNotNullable(...)");
        Object value = wVar.f36435a.getDefaultValue();
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            sVar = AbstractC4285c.e(value.getClass()) ? new qa.s(null, (Enum) value) : value instanceof Annotation ? new qa.f(null, (Annotation) value) : value instanceof Object[] ? new qa.g(null, (Object[]) value) : value instanceof Class ? new qa.o(null, (Class) value) : new qa.u(null, value);
        } else {
            sVar = null;
        }
        boolean z3 = sVar != null;
        if (abstractC0685y2 != null) {
            c4624n = this;
            e0VarG = c0.g(abstractC0685y2, false);
        } else {
            c4624n = this;
            e0VarG = null;
        }
        arrayList.add(new C4061Q(c4535b, null, i7, c3859f, fVarC, e0VarG2, z3, false, false, e0VarG, ((C4568a) c4624n.f38875b.f190b).j.a(wVar)));
    }

    public final void w(LinkedHashSet linkedHashSet, Ia.f fVar, ArrayList arrayList, boolean z3) {
        C4568a c4568a = (C4568a) this.f38875b.f190b;
        LinkedHashSet<C4054J> linkedHashSetY = AbstractC0702b.y(fVar, arrayList, linkedHashSet, this.f38838n, c4568a.f38605f, c4568a.f38618u.f9155d);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetY, "resolveOverridesForNonStaticMembers(...)");
        if (!z3) {
            linkedHashSet.addAll(linkedHashSetY);
            return;
        }
        ArrayList arrayListQ0 = K9.t.Q0(linkedHashSetY, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(K9.q.k0(linkedHashSetY, 10));
        for (C4054J c4054jA : linkedHashSetY) {
            C4054J c4054j = (C4054J) I4.d.k(c4054jA);
            if (c4054j == null) {
                Intrinsics.checkNotNull(c4054jA);
            } else {
                Intrinsics.checkNotNull(c4054jA);
                c4054jA = A(c4054jA, c4054j, arrayListQ0);
            }
            arrayList2.add(c4054jA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(Ia.f r11, java.util.LinkedHashSet r12, java.util.LinkedHashSet r13, java.util.AbstractSet r14, W9.l r15) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa.C4624n.x(Ia.f, java.util.LinkedHashSet, java.util.LinkedHashSet, java.util.AbstractSet, W9.l):void");
    }

    public final void y(Set set, AbstractCollection abstractCollection, jb.j jVar, W9.l lVar) {
        C4054J c4054jH;
        C4053I c4053iR;
        C4537d c4537d;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC3800O overriddenProperty = (InterfaceC3800O) it.next();
            if (C(overriddenProperty, lVar)) {
                C4054J getterMethod = G(overriddenProperty, lVar);
                Intrinsics.checkNotNull(getterMethod);
                if (overriddenProperty.B()) {
                    c4054jH = H(overriddenProperty, lVar);
                    Intrinsics.checkNotNull(c4054jH);
                } else {
                    c4054jH = null;
                }
                if (c4054jH != null) {
                    c4054jH.h();
                    getterMethod.h();
                }
                InterfaceC3811f ownerDescriptor = this.f38838n;
                Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
                Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
                Intrinsics.checkNotNullParameter(overriddenProperty, "overriddenProperty");
                C4537d c4537d2 = new C4537d(ownerDescriptor, C3860g.f34179a, getterMethod.h(), getterMethod.getVisibility(), c4054jH != null, overriddenProperty.getName(), getterMethod.getSource(), null, EnumC3808c.f33990a, false, null);
                AbstractC0685y abstractC0685y = getterMethod.f35159g;
                Intrinsics.checkNotNull(abstractC0685y);
                K9.w wVar = K9.w.f4882a;
                c4537d2.M0(abstractC0685y, wVar, p(), null, wVar);
                C4052H c4052hP = u0.p(c4537d2, getterMethod.getAnnotations(), false, getterMethod.getSource());
                c4052hP.f35056l = getterMethod;
                c4052hP.I0(c4537d2.getType());
                Intrinsics.checkNotNullExpressionValue(c4052hP, "apply(...)");
                if (c4054jH != null) {
                    List listW = c4054jH.w();
                    Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                    C4061Q c4061q = (C4061Q) K9.t.E0(listW);
                    if (c4061q == null) {
                        throw new AssertionError("No parameter found for " + c4054jH);
                    }
                    c4053iR = u0.r(c4537d2, c4054jH.getAnnotations(), c4061q.getAnnotations(), false, c4054jH.getVisibility(), c4054jH.getSource());
                    c4053iR.f35056l = c4054jH;
                } else {
                    c4053iR = null;
                }
                c4537d2.J0(c4052hP, c4053iR, null, null);
                c4537d = c4537d2;
            } else {
                c4537d = null;
            }
            if (c4537d != null) {
                abstractCollection.add(c4537d);
                if (jVar != null) {
                    jVar.add(overriddenProperty);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z3 = this.f38840p;
        InterfaceC3811f classDescriptor = this.f38838n;
        if (z3) {
            Collection collectionE = classDescriptor.l().e();
            Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
            return collectionE;
        }
        ((C4568a) this.f38875b.f190b).f38618u.getClass();
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Collection collectionE2 = classDescriptor.l().e();
        Intrinsics.checkNotNullExpressionValue(collectionE2, "getSupertypes(...)");
        return collectionE2;
    }
}
