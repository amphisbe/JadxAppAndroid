package La;

import K9.t;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.C0667f;
import Za.O;
import Za.e0;
import ab.C0715e;
import ab.C0716f;
import ab.InterfaceC0713c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ServiceLoader;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3827v;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import na.AbstractC4050F;
import na.AbstractC4081s;
import na.C4051G;
import na.C4053I;
import na.C4061Q;
import na.C4082t;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f5430b = t.c1(ServiceLoader.load(h.class, h.class.getClassLoader()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f5431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f5432d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0713c f5433a;

    static {
        c cVar = new c();
        f5432d = cVar;
        f5431c = new n(cVar);
    }

    public n(InterfaceC0713c interfaceC0713c) {
        if (interfaceC0713c != null) {
            this.f5433a = interfaceC0713c;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r25) {
        /*
            Method dump skipped, instruction units count: 1296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: La.n.a(int):void");
    }

    public static boolean b(AbstractC0685y abstractC0685y, AbstractC0685y abstractC0685y2, O o9) {
        if (abstractC0685y == null) {
            a(44);
            throw null;
        }
        if (abstractC0685y2 == null) {
            a(45);
            throw null;
        }
        if (AbstractC0664c.k(abstractC0685y) && AbstractC0664c.k(abstractC0685y2)) {
            return true;
        }
        return C0667f.g(o9, abstractC0685y.t0(), abstractC0685y2.t0());
    }

    public static void c(InterfaceC3809d interfaceC3809d, LinkedHashSet linkedHashSet) {
        if (interfaceC3809d == null) {
            a(17);
            throw null;
        }
        EnumC3808c kind = interfaceC3809d.getKind();
        kind.getClass();
        if (kind != EnumC3808c.f33991b) {
            linkedHashSet.add(interfaceC3809d);
            return;
        }
        if (interfaceC3809d.e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC3809d);
        }
        Iterator it = interfaceC3809d.e().iterator();
        while (it.hasNext()) {
            c((InterfaceC3809d) it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(InterfaceC3807b interfaceC3807b) {
        C4082t c4082tC = interfaceC3807b.C();
        ArrayList arrayList = new ArrayList();
        if (c4082tC != null) {
            arrayList.add(c4082tC.getType());
        }
        Iterator it = interfaceC3807b.w().iterator();
        while (it.hasNext()) {
            arrayList.add(((C4061Q) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x015b, code lost:
    
        if (r2 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015d, code lost:
    
        r1 = ka.AbstractC3822q.f34024h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0160, code lost:
    
        r1 = ka.AbstractC3822q.f34023g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0162, code lost:
    
        r11 = ((ka.InterfaceC3809d) s(r10, new La.k(0))).G(r11, r0, r1);
        r12.v(r11, r10);
        r12.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0178, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.util.Collection r10, ka.InterfaceC3811f r11, C8.a r12) {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: La.n.e(java.util.Collection, ka.f, C8.a):void");
    }

    public static ArrayList g(Object obj, LinkedList linkedList, W9.l lVar, W9.l lVar2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC3807b interfaceC3807b = (InterfaceC3807b) lVar.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC3807b interfaceC3807b2 = (InterfaceC3807b) lVar.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                l lVarJ = j(interfaceC3807b, interfaceC3807b2);
                if (lVarJ == l.f5423a) {
                    arrayList.add(next);
                    it.remove();
                } else if (lVarJ == l.f5425c) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static m i(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        boolean z3;
        if (interfaceC3807b == null) {
            a(38);
            throw null;
        }
        if (interfaceC3807b2 == null) {
            a(39);
            throw null;
        }
        boolean z7 = interfaceC3807b instanceof InterfaceC3827v;
        if ((z7 && !(interfaceC3807b2 instanceof InterfaceC3827v)) || (((z3 = interfaceC3807b instanceof InterfaceC3800O)) && !(interfaceC3807b2 instanceof InterfaceC3800O))) {
            return m.c("Member kind mismatch");
        }
        if (!z7 && !z3) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC3807b);
        }
        if (!interfaceC3807b.getName().equals(interfaceC3807b2.getName())) {
            return m.c("Name mismatch");
        }
        m mVarC = (interfaceC3807b.C() == null) != (interfaceC3807b2.C() == null) ? m.c("Receiver presence mismatch") : interfaceC3807b.w().size() != interfaceC3807b2.w().size() ? m.c("Value parameter number mismatch") : null;
        if (mVarC != null) {
            return mVarC;
        }
        return null;
    }

    public static l j(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        n nVar = f5431c;
        l lVarB = nVar.l(interfaceC3807b2, interfaceC3807b, null).b();
        l lVarB2 = nVar.m(interfaceC3807b, interfaceC3807b2, null, false).b();
        l lVar = l.f5423a;
        if (lVarB == lVar && lVarB2 == lVar) {
            return lVar;
        }
        l lVar2 = l.f5425c;
        return (lVarB == lVar2 || lVarB2 == lVar2) ? lVar2 : l.f5424b;
    }

    public static boolean k(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        if (interfaceC3807b == null) {
            a(65);
            throw null;
        }
        if (interfaceC3807b2 == null) {
            a(66);
            throw null;
        }
        AbstractC0685y returnType = interfaceC3807b.getReturnType();
        AbstractC0685y returnType2 = interfaceC3807b2.getReturnType();
        if (!p(interfaceC3807b, interfaceC3807b2)) {
            return false;
        }
        O oF = f5431c.f(interfaceC3807b.getTypeParameters(), interfaceC3807b2.getTypeParameters());
        if (interfaceC3807b instanceof InterfaceC3827v) {
            return o(interfaceC3807b, returnType, interfaceC3807b2, returnType2, oF);
        }
        if (!(interfaceC3807b instanceof InterfaceC3800O)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC3807b.getClass());
        }
        InterfaceC3800O interfaceC3800O = (InterfaceC3800O) interfaceC3807b;
        InterfaceC3800O interfaceC3800O2 = (InterfaceC3800O) interfaceC3807b2;
        C4053I setter = interfaceC3800O.getSetter();
        C4053I setter2 = interfaceC3800O2.getSetter();
        if ((setter == null || setter2 == null) ? true : p(setter, setter2)) {
            return (interfaceC3800O.B() && interfaceC3800O2.B()) ? C0667f.g(oF, returnType.t0(), returnType2.t0()) : (interfaceC3800O.B() || !interfaceC3800O2.B()) && o(interfaceC3807b, returnType, interfaceC3807b2, returnType2, oF);
        }
        return false;
    }

    public static boolean o(InterfaceC3807b interfaceC3807b, AbstractC0685y abstractC0685y, InterfaceC3807b interfaceC3807b2, AbstractC0685y abstractC0685y2, O state) {
        if (interfaceC3807b == null) {
            a(71);
            throw null;
        }
        if (abstractC0685y == null) {
            a(72);
            throw null;
        }
        if (interfaceC3807b2 == null) {
            a(73);
            throw null;
        }
        if (abstractC0685y2 == null) {
            a(74);
            throw null;
        }
        C0667f c0667f = C0667f.f8982a;
        e0 subType = abstractC0685y.t0();
        e0 superType = abstractC0685y2.t0();
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return C0667f.k(c0667f, state, subType, superType);
    }

    public static boolean p(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        if (interfaceC3807b == null) {
            a(67);
            throw null;
        }
        if (interfaceC3807b2 != null) {
            Integer numB = AbstractC3822q.b(interfaceC3807b.getVisibility(), interfaceC3807b2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        if (interfaceC3807b == null) {
            a(13);
            throw null;
        }
        if (interfaceC3807b2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = interfaceC3807b.equals(interfaceC3807b2);
        c cVar = c.f5409a;
        if (!zEquals && cVar.c(interfaceC3807b.a(), interfaceC3807b2.a(), false, true)) {
            return true;
        }
        InterfaceC3807b interfaceC3807bA = interfaceC3807b2.a();
        int i7 = e.f5410a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.b(interfaceC3807b.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (cVar.c(interfaceC3807bA, (InterfaceC3807b) it.next(), false, true)) {
                return true;
            }
        }
        return false;
    }

    public static void r(InterfaceC3809d interfaceC3809d, W9.l lVar) {
        C3821p c3821p;
        C3821p c3821pF;
        C3821p c3821p2;
        if (interfaceC3809d == null) {
            a(105);
            throw null;
        }
        for (InterfaceC3809d interfaceC3809d2 : interfaceC3809d.e()) {
            if (interfaceC3809d2.getVisibility() == AbstractC3822q.f34023g) {
                r(interfaceC3809d2, lVar);
            }
        }
        if (interfaceC3809d.getVisibility() != AbstractC3822q.f34023g) {
            return;
        }
        Collection<InterfaceC3809d> collectionE = interfaceC3809d.e();
        if (collectionE == null) {
            a(107);
            throw null;
        }
        if (collectionE.isEmpty()) {
            c3821pF = AbstractC3822q.j;
        } else {
            Iterator it = collectionE.iterator();
            loop3: while (true) {
                c3821p = null;
                while (it.hasNext()) {
                    C3821p visibility = ((InterfaceC3809d) it.next()).getVisibility();
                    if (c3821p != null) {
                        Integer numB = AbstractC3822q.b(visibility, c3821p);
                        if (numB == null) {
                            break;
                        } else if (numB.intValue() > 0) {
                        }
                    }
                    c3821p = visibility;
                }
            }
            if (c3821p == null) {
                c3821pF = null;
                break;
            }
            Iterator it2 = collectionE.iterator();
            while (it2.hasNext()) {
                Integer numB2 = AbstractC3822q.b(c3821p, ((InterfaceC3809d) it2.next()).getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    c3821pF = null;
                    break;
                }
            }
            c3821pF = c3821p;
        }
        if (c3821pF == null) {
            c3821pF = null;
            break;
        }
        if (interfaceC3809d.getKind() == EnumC3808c.f33991b) {
            for (InterfaceC3809d interfaceC3809d3 : collectionE) {
                if (interfaceC3809d3.h() != EnumC3786A.f33965e && !interfaceC3809d3.getVisibility().equals(c3821pF)) {
                    c3821pF = null;
                    break;
                }
            }
        } else {
            c3821pF = AbstractC3822q.f(c3821pF.f34015a.c());
            Intrinsics.checkNotNullExpressionValue(c3821pF, "toDescriptorVisibility(...)");
        }
        if (c3821pF == null) {
            if (lVar != null) {
                lVar.invoke(interfaceC3809d);
            }
            c3821p2 = AbstractC3822q.f34021e;
        } else {
            c3821p2 = c3821pF;
        }
        if (interfaceC3809d instanceof C4051G) {
            C4051G c4051g = (C4051G) interfaceC3809d;
            if (c3821p2 == null) {
                C4051G.t0(20);
                throw null;
            }
            c4051g.j = c3821p2;
            Iterator it3 = ((InterfaceC3800O) interfaceC3809d).j().iterator();
            while (it3.hasNext()) {
                r((InterfaceC3799N) it3.next(), c3821pF == null ? null : lVar);
            }
            return;
        }
        if (interfaceC3809d instanceof AbstractC4081s) {
            AbstractC4081s abstractC4081s = (AbstractC4081s) interfaceC3809d;
            if (c3821p2 != null) {
                abstractC4081s.f35162l = c3821p2;
                return;
            } else {
                AbstractC4081s.t0(10);
                throw null;
            }
        }
        AbstractC4050F abstractC4050F = (AbstractC4050F) interfaceC3809d;
        abstractC4050F.k = c3821p2;
        if (c3821p2 != abstractC4050F.F0().getVisibility()) {
            abstractC4050F.f35051e = false;
        }
    }

    public static Object s(Collection collection, W9.l transform) {
        Object next;
        if (collection.size() == 1) {
            Object objB0 = t.B0(collection);
            if (objB0 != null) {
                return objB0;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList2 = new ArrayList(K9.q.k0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(transform.invoke(it.next()));
        }
        Object objB02 = t.B0(collection);
        InterfaceC3807b interfaceC3807b = (InterfaceC3807b) transform.invoke(objB02);
        for (Object obj : collection) {
            InterfaceC3807b interfaceC3807b2 = (InterfaceC3807b) transform.invoke(obj);
            if (interfaceC3807b2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
                if (!k(interfaceC3807b2, (InterfaceC3807b) it2.next())) {
                    break;
                }
            }
            if (k(interfaceC3807b2, interfaceC3807b) && !k(interfaceC3807b, interfaceC3807b2)) {
                objB02 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objB02 != null) {
                return objB02;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objB03 = t.B0(arrayList);
            if (objB03 != null) {
                return objB03;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            if (!AbstractC0664c.l(((InterfaceC3807b) transform.invoke(next)).getReturnType())) {
                break;
            }
        }
        if (next != null) {
            return next;
        }
        Object objB04 = t.B0(arrayList);
        if (objB04 != null) {
            return objB04;
        }
        a(82);
        throw null;
    }

    public final O f(List list, List list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        C0715e kotlinTypePreparator = C0715e.f9137a;
        C0716f kotlinTypeRefiner = C0716f.f9138a;
        InterfaceC0713c interfaceC0713c = this.f5433a;
        if (zIsEmpty) {
            C4015c typeSystemContext = new C4015c((HashMap) null, interfaceC0713c);
            Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
            Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new O(true, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < list.size(); i7++) {
            map.put(((W) list.get(i7)).l(), ((W) list2.get(i7)).l());
        }
        C4015c typeSystemContext2 = new C4015c(map, interfaceC0713c);
        Intrinsics.checkNotNullParameter(typeSystemContext2, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new O(true, true, typeSystemContext2, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public final void h(Ia.f fVar, Collection collection, Collection collection2, InterfaceC3811f interfaceC3811f, C8.a aVar) {
        Integer numB;
        if (fVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC3809d fromCurrent = (InterfaceC3809d) it.next();
            if (fromCurrent == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            jb.j jVar = new jb.j();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC3809d fromSuper = (InterfaceC3809d) it2.next();
                l lVarB = l(fromSuper, fromCurrent, interfaceC3811f).b();
                boolean z3 = !AbstractC3822q.e(fromSuper.getVisibility()) && AbstractC3822q.c(AbstractC3822q.f34026l, fromSuper, fromCurrent) == null;
                int iOrdinal = lVarB.ordinal();
                if (iOrdinal == 0) {
                    if (z3) {
                        jVar.add(fromSuper);
                    }
                    arrayList.add(fromSuper);
                } else if (iOrdinal == 2) {
                    if (z3) {
                        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                        aVar.f(fromSuper, fromCurrent);
                    }
                    arrayList.add(fromSuper);
                }
            }
            aVar.v(fromCurrent, jVar);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            Aa.b predicate = new Aa.b(((InterfaceC3809d) linkedHashSet.iterator().next()).d(), 4);
            Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (!((Boolean) predicate.invoke(it3.next())).booleanValue()) {
                        LinkedList<InterfaceC3809d> descriptors = new LinkedList(linkedHashSet);
                        while (!descriptors.isEmpty()) {
                            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
                            descriptors.isEmpty();
                            InterfaceC3809d interfaceC3809d = null;
                            for (InterfaceC3809d interfaceC3809d2 : descriptors) {
                                if (interfaceC3809d == null || ((numB = AbstractC3822q.b(interfaceC3809d.getVisibility(), interfaceC3809d2.getVisibility())) != null && numB.intValue() < 0)) {
                                    interfaceC3809d = interfaceC3809d2;
                                }
                            }
                            Intrinsics.checkNotNull(interfaceC3809d);
                            if (interfaceC3809d == null) {
                                a(102);
                                throw null;
                            }
                            e(g(interfaceC3809d, descriptors, new k(1), new Aa.a(2, aVar, interfaceC3809d)), interfaceC3811f, aVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((InterfaceC3809d) it4.next()), interfaceC3811f, aVar);
        }
    }

    public final m l(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2, InterfaceC3811f interfaceC3811f) {
        if (interfaceC3807b == null) {
            a(19);
            throw null;
        }
        if (interfaceC3807b2 != null) {
            return m(interfaceC3807b, interfaceC3807b2, interfaceC3811f, false);
        }
        a(20);
        throw null;
    }

    public final m m(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2, InterfaceC3811f interfaceC3811f, boolean z3) {
        if (interfaceC3807b == null) {
            a(22);
            throw null;
        }
        if (interfaceC3807b2 == null) {
            a(23);
            throw null;
        }
        m mVarN = n(interfaceC3807b, interfaceC3807b2, z3);
        boolean z7 = mVarN.b() == l.f5423a;
        List<h> list = f5430b;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            f fVar = f.f5411a;
            if (!zHasNext) {
                if (!z7) {
                    return mVarN;
                }
                for (h hVar : list) {
                    if (hVar.a() == fVar) {
                        int iOrdinal = hVar.b(interfaceC3807b, interfaceC3807b2, interfaceC3811f).ordinal();
                        if (iOrdinal == 0) {
                            throw new IllegalStateException("Contract violation in " + hVar.getClass().getName() + " condition. It's not supposed to end with success");
                        }
                        if (iOrdinal == 1) {
                            return m.c("External condition");
                        }
                    }
                }
                m mVar = m.f5427c;
                if (mVar != null) {
                    return mVar;
                }
                m.a(0);
                throw null;
            }
            h hVar2 = (h) it.next();
            if (hVar2.a() != fVar && (!z7 || hVar2.a() != f.f5412b)) {
                int iOrdinal2 = hVar2.b(interfaceC3807b, interfaceC3807b2, interfaceC3811f).ordinal();
                if (iOrdinal2 == 0) {
                    z7 = true;
                } else if (iOrdinal2 == 1) {
                    return m.c("External condition");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
    
        r15.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final La.m n(ka.InterfaceC3807b r18, ka.InterfaceC3807b r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: La.n.n(ka.b, ka.b, boolean):La.m");
    }
}
