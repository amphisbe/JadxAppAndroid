package Xa;

import Da.C0387j;
import Za.AbstractC0685y;
import ab.C0716f;
import ab.C0722l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0716f f8507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ya.i f8508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ya.i f8509i;
    public final /* synthetic */ k j;

    public h(k kVar, C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.j = kVar;
        D6.e eVar = kVar.f8518l;
        C0387j c0387j = kVar.f8513e;
        List list = c0387j.f1906q;
        Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
        List list2 = c0387j.f1907r;
        Intrinsics.checkNotNullExpressionValue(list2, "getPropertyList(...)");
        List list3 = c0387j.f1908s;
        Intrinsics.checkNotNullExpressionValue(list3, "getTypeAliasList(...)");
        List list4 = c0387j.k;
        Intrinsics.checkNotNullExpressionValue(list4, "getNestedClassNameList(...)");
        List list5 = list4;
        Fa.f fVar = (Fa.f) kVar.f8518l.f1489b;
        ArrayList arrayList = new ArrayList(K9.q.k0(list5, 10));
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            arrayList.add(com.bumptech.glide.e.q(fVar, ((Number) it.next()).intValue()));
        }
        super(eVar, list, list2, list3, new e(0, arrayList));
        this.f8507g = kotlinTypeRefiner;
        Va.j jVar = (Va.j) eVar.f1488a;
        Ya.o oVar = jVar.f7995a;
        f fVar2 = new f(this, 0);
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        this.f8508h = new Ya.i(lVar, fVar2);
        Ya.o oVar2 = jVar.f7995a;
        f fVar3 = new f(this, 1);
        Ya.l lVar2 = (Ya.l) oVar2;
        lVar2.getClass();
        this.f8509i = new Ya.i(lVar2, fVar3);
    }

    @Override // Xa.s, Sa.p, Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        s(name, location);
        return super.b(name, location);
    }

    @Override // Sa.p, Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection) this.f8508h.invoke();
    }

    @Override // Xa.s, Sa.p, Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        s(name, location);
        return super.d(name, location);
    }

    @Override // Xa.s, Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        s(name, location);
        Y1.h hVar = this.j.f8522p;
        if (hVar != null) {
            Intrinsics.checkNotNullParameter(name, "name");
            InterfaceC3811f interfaceC3811f = (InterfaceC3811f) ((Ya.j) hVar.f8619c).invoke(name);
            if (interfaceC3811f != null) {
                return interfaceC3811f;
            }
        }
        return super.g(name, location);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v3, types: [K9.w] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // Xa.s
    public final void h(ArrayList result, W9.l nameFilter) {
        ?? arrayList;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Y1.h hVar = this.j.f8522p;
        if (hVar != null) {
            Set<Ia.f> setKeySet = ((LinkedHashMap) hVar.f8618b).keySet();
            arrayList = new ArrayList();
            for (Ia.f name : setKeySet) {
                Intrinsics.checkNotNullParameter(name, "name");
                InterfaceC3811f interfaceC3811f = (InterfaceC3811f) ((Ya.j) hVar.f8619c).invoke(name);
                if (interfaceC3811f != null) {
                    arrayList.add(interfaceC3811f);
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = K9.w.f4882a;
        }
        result.addAll(arrayList);
    }

    @Override // Xa.s
    public final void j(Ia.f name, ArrayList functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Collection) this.f8509i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList.addAll(((AbstractC0685y) it.next()).v().b(name, EnumC4419c.f37289c));
        }
        D6.e eVar = this.f8553b;
        functions.addAll(((Va.j) eVar.f1488a).f8006n.a(name, this.j));
        ArrayList arrayList2 = new ArrayList(functions);
        ((C0722l) ((Va.j) eVar.f1488a).f8009q).f9155d.h(name, arrayList, arrayList2, this.j, new g(functions, 0));
    }

    @Override // Xa.s
    public final void k(Ia.f name, ArrayList descriptors) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Collection) this.f8509i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList.addAll(((AbstractC0685y) it.next()).v().d(name, EnumC4419c.f37289c));
        }
        ArrayList arrayList2 = new ArrayList(descriptors);
        ((C0722l) ((Va.j) this.f8553b.f1488a).f8009q).f9155d.h(name, arrayList, arrayList2, this.j, new g(descriptors, 0));
    }

    @Override // Xa.s
    public final Ia.b l(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.j.f8516h.d(name);
    }

    @Override // Xa.s
    public final Set n() {
        List listE = this.j.f8520n.e();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            Set setE = ((AbstractC0685y) it.next()).v().e();
            if (setE == null) {
                return null;
            }
            K9.r.o0(setE, linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Xa.s
    public final Set o() {
        k kVar = this.j;
        List listE = kVar.f8520n.e();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            K9.r.o0(((AbstractC0685y) it.next()).v().a(), linkedHashSet);
        }
        linkedHashSet.addAll(((Va.j) this.f8553b.f1488a).f8006n.c(kVar));
        return linkedHashSet;
    }

    @Override // Xa.s
    public final Set p() {
        List listE = this.j.f8520n.e();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            K9.r.o0(((AbstractC0685y) it.next()).v().f(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Xa.s
    public final boolean r(v function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return ((Va.j) this.f8553b.f1488a).f8007o.d(this.j, function);
    }

    public final void s(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        com.bumptech.glide.d.t0(((Va.j) this.f8553b.f1488a).f8003i, location, this.j, name);
    }
}
