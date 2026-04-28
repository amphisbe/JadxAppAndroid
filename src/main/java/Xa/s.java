package Xa;

import ba.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3814i;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends Sa.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z[] f8552f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(s.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(s.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D6.e f8553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f8554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f8555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.h f8556e;

    public s(D6.e c5, List functionList, List propertyList, List typeAliasList, W9.a classNames) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        this.f8553b = c5;
        ((Va.j) c5.f1488a).f7997c.getClass();
        this.f8554c = new r(this, functionList, propertyList, typeAliasList);
        Va.j jVar = (Va.j) c5.f1488a;
        Ya.o oVar = jVar.f7995a;
        Sa.j jVar2 = new Sa.j(classNames, 1);
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        this.f8555d = new Ya.i(lVar, jVar2);
        Ya.o oVar2 = jVar.f7995a;
        Ka.g gVar = new Ka.g(this, 8);
        Ya.l lVar2 = (Ya.l) oVar2;
        lVar2.getClass();
        this.f8556e = new Ya.h(lVar2, gVar);
    }

    @Override // Sa.p, Sa.o
    public final Set a() {
        return (Set) U8.b.v(this.f8554c.f8549g, r.j[0]);
    }

    @Override // Sa.p, Sa.o
    public Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f8554c.a(name, location);
    }

    @Override // Sa.p, Sa.o
    public Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f8554c.b(name, location);
    }

    @Override // Sa.p, Sa.o
    public final Set e() {
        Ya.h hVar = this.f8556e;
        z p7 = f8552f[1];
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        Intrinsics.checkNotNullParameter(p7, "p");
        return (Set) hVar.invoke();
    }

    @Override // Sa.p, Sa.o
    public final Set f() {
        return (Set) U8.b.v(this.f8554c.f8550h, r.j[1]);
    }

    @Override // Sa.p, Sa.q
    public InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (q(name)) {
            return ((Va.j) this.f8553b.f1488a).b(l(name));
        }
        r rVar = this.f8554c;
        if (!rVar.f8545c.keySet().contains(name)) {
            return null;
        }
        rVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return (V) rVar.f8548f.invoke(name);
    }

    public abstract void h(ArrayList arrayList, W9.l lVar);

    public final Collection i(Sa.f kindFilter, W9.l nameFilter) {
        EnumC4419c location = EnumC4419c.f37290d;
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        ArrayList result = new ArrayList(0);
        if (kindFilter.a(Sa.f.f7340f)) {
            h(result, nameFilter);
        }
        r rVar = this.f8554c;
        rVar.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        boolean zA = kindFilter.a(Sa.f.j);
        La.j INSTANCE = La.j.f5420b;
        if (zA) {
            Set<Ia.f> set = (Set) U8.b.v(rVar.f8550h, r.j[1]);
            ArrayList arrayList = new ArrayList();
            for (Ia.f fVar : set) {
                if (((Boolean) nameFilter.invoke(fVar)).booleanValue()) {
                    arrayList.addAll(rVar.b(fVar, location));
                }
            }
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            K9.q.n0(arrayList, INSTANCE);
            result.addAll(arrayList);
        }
        if (kindFilter.a(Sa.f.f7343i)) {
            Set<Ia.f> set2 = (Set) U8.b.v(rVar.f8549g, r.j[0]);
            ArrayList arrayList2 = new ArrayList();
            for (Ia.f fVar2 : set2) {
                if (((Boolean) nameFilter.invoke(fVar2)).booleanValue()) {
                    arrayList2.addAll(rVar.a(fVar2, location));
                }
            }
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            K9.q.n0(arrayList2, INSTANCE);
            result.addAll(arrayList2);
        }
        if (kindFilter.a(Sa.f.f7344l)) {
            for (Ia.f fVar3 : m()) {
                if (((Boolean) nameFilter.invoke(fVar3)).booleanValue()) {
                    jb.m.b(result, ((Va.j) this.f8553b.f1488a).b(l(fVar3)));
                }
            }
        }
        if (kindFilter.a(Sa.f.f7341g)) {
            for (Object name : rVar.f8545c.keySet()) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    rVar.getClass();
                    Intrinsics.checkNotNullParameter(name, "name");
                    jb.m.b(result, (V) rVar.f8548f.invoke(name));
                }
            }
        }
        return jb.m.e(result);
    }

    public void j(Ia.f name, ArrayList functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
    }

    public void k(Ia.f name, ArrayList descriptors) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    public abstract Ia.b l(Ia.f fVar);

    public final Set m() {
        return (Set) U8.b.v(this.f8555d, f8552f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m().contains(name);
    }

    public boolean r(v function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return true;
    }
}
