package xa;

import a5.AbstractC0702b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ka.EnumC3808c;
import ka.InterfaceC3800O;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;
import sa.EnumC4419c;
import sa.InterfaceC4417a;
import wa.C4568a;
import y6.u0;

/* JADX INFO: renamed from: xa.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4608C extends AbstractC4609D {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f38782p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final qa.n f38783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4619i f38784o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4608C(A5.e c5, qa.n jClass, C4619i ownerDescriptor) {
        super(c5);
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f38783n = jClass;
        this.f38784o = ownerDescriptor;
    }

    public static InterfaceC3800O v(InterfaceC3800O interfaceC3800O) {
        EnumC3808c kind = interfaceC3800O.getKind();
        kind.getClass();
        if (kind != EnumC3808c.f33991b) {
            return interfaceC3800O;
        }
        Collection collectionE = interfaceC3800O.e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
        Collection<InterfaceC3800O> collection = collectionE;
        ArrayList arrayList = new ArrayList(K9.q.k0(collection, 10));
        for (InterfaceC3800O interfaceC3800O2 : collection) {
            Intrinsics.checkNotNull(interfaceC3800O2);
            arrayList.add(v(interfaceC3800O2));
        }
        return (InterfaceC3800O) K9.t.T0(K9.t.w0(arrayList));
    }

    @Override // Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // xa.z
    public final Set h(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return K9.y.f4884a;
    }

    @Override // xa.z
    public final Set i(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set setF1 = K9.t.f1(((InterfaceC4613c) this.f38878e.invoke()).a());
        C4619i c4619i = this.f38784o;
        C4608C c4608cN = com.bumptech.glide.c.n(c4619i);
        Set setA = c4608cN != null ? c4608cN.a() : null;
        if (setA == null) {
            setA = K9.y.f4884a;
        }
        setF1.addAll(setA);
        if (this.f38783n.f36427a.isEnum()) {
            setF1.addAll(K9.p.f0(ha.p.f32917c, ha.p.f32915a));
        }
        A5.e eVar = this.f38875b;
        setF1.addAll(((Qa.a) ((C4568a) eVar.f190b).f38621x).g(c4619i, eVar));
        return setF1;
    }

    @Override // xa.z
    public final void j(Ia.f name, ArrayList result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        A5.e eVar = this.f38875b;
        ((Qa.a) ((C4568a) eVar.f190b).f38621x).d(this.f38784o, name, result, eVar);
    }

    @Override // xa.z
    public final InterfaceC4613c k() {
        return new C4611a(this.f38783n, C4622l.f38831d);
    }

    @Override // xa.z
    public final void m(LinkedHashSet result, Ia.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        C4619i c4619i = this.f38784o;
        C4608C c4608cN = com.bumptech.glide.c.n(c4619i);
        Collection collectionG1 = c4608cN == null ? K9.y.f4884a : K9.t.g1(c4608cN.b(name, EnumC4419c.f37291e));
        C4568a c4568a = (C4568a) this.f38875b.f190b;
        LinkedHashSet linkedHashSetZ = AbstractC0702b.z(name, collectionG1, result, this.f38784o, c4568a.f38605f, c4568a.f38618u.f9155d);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetZ, "resolveOverridesForStaticMembers(...)");
        result.addAll(linkedHashSetZ);
        if (this.f38783n.f36427a.isEnum()) {
            if (Intrinsics.areEqual(name, ha.p.f32917c)) {
                C4054J c4054jM = u0.m(c4619i);
                Intrinsics.checkNotNullExpressionValue(c4054jM, "createEnumValueOfMethod(...)");
                result.add(c4054jM);
            } else if (Intrinsics.areEqual(name, ha.p.f32915a)) {
                C4054J c4054jN = u0.n(c4619i);
                Intrinsics.checkNotNullExpressionValue(c4054jN, "createEnumValuesMethod(...)");
                result.add(c4054jN);
            }
        }
    }

    @Override // xa.AbstractC4609D, xa.z
    public final void n(Ia.f name, ArrayList result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Aa.b bVar = new Aa.b(name, 29);
        C4619i c4619i = this.f38784o;
        jb.m.f(Yb.l.X(c4619i), C4606A.f38778a, new C4607B(c4619i, linkedHashSet, bVar));
        boolean zIsEmpty = result.isEmpty();
        A5.e eVar = this.f38875b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                InterfaceC3800O interfaceC3800OV = v((InterfaceC3800O) obj);
                Object arrayList = linkedHashMap.get(interfaceC3800OV);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(interfaceC3800OV, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                C4568a c4568a = (C4568a) eVar.f190b;
                LinkedHashSet linkedHashSetZ = AbstractC0702b.z(name, collection, result, this.f38784o, c4568a.f38605f, c4568a.f38618u.f9155d);
                Intrinsics.checkNotNullExpressionValue(linkedHashSetZ, "resolveOverridesForStaticMembers(...)");
                K9.r.o0(linkedHashSetZ, arrayList2);
            }
            result.addAll(arrayList2);
        } else {
            C4568a c4568a2 = (C4568a) eVar.f190b;
            LinkedHashSet linkedHashSetZ2 = AbstractC0702b.z(name, linkedHashSet, result, this.f38784o, c4568a2.f38605f, c4568a2.f38618u.f9155d);
            Intrinsics.checkNotNullExpressionValue(linkedHashSetZ2, "resolveOverridesForStaticMembers(...)");
            result.addAll(linkedHashSetZ2);
        }
        if (this.f38783n.f36427a.isEnum() && Intrinsics.areEqual(name, ha.p.f32916b)) {
            jb.m.b(result, u0.l(c4619i));
        }
    }

    @Override // xa.z
    public final Set o(Sa.f kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set setF1 = K9.t.f1(((InterfaceC4613c) this.f38878e.invoke()).c());
        C4622l c4622l = C4622l.f38832e;
        C4619i c4619i = this.f38784o;
        jb.m.f(Yb.l.X(c4619i), C4606A.f38778a, new C4607B(c4619i, setF1, c4622l));
        if (this.f38783n.f36427a.isEnum()) {
            setF1.add(ha.p.f32916b);
        }
        return setF1;
    }

    @Override // xa.z
    public final InterfaceC3817l q() {
        return this.f38784o;
    }
}
