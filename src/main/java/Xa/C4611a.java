package xa;

import K9.F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4611a implements InterfaceC4613c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qa.n f38786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f38787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Aa.b f38788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f38789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f38790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f38791f;

    public C4611a(qa.n jClass, W9.l memberFilter) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(memberFilter, "memberFilter");
        this.f38786a = jClass;
        this.f38787b = memberFilter;
        Aa.b bVar = new Aa.b(this, 27);
        this.f38788c = bVar;
        lb.f fVarN = lb.k.N(K9.t.u0(jClass.d()), bVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        lb.e eVar = new lb.e(fVarN);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            Ia.f fVarC = ((qa.w) next).c();
            Object arrayList = linkedHashMap.get(fVarC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fVarC, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f38789d = linkedHashMap;
        lb.f fVarN2 = lb.k.N(K9.t.u0(this.f38786a.b()), this.f38787b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        lb.e eVar2 = new lb.e(fVarN2);
        while (eVar2.hasNext()) {
            Object next2 = eVar2.next();
            linkedHashMap2.put(((qa.t) next2).c(), next2);
        }
        this.f38790e = linkedHashMap2;
        ArrayList arrayListF = this.f38786a.f();
        W9.l lVar = this.f38787b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListF) {
            if (((Boolean) lVar.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iA = F.A(K9.q.k0(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((qa.z) obj2).c(), obj2);
        }
        this.f38791f = linkedHashMap3;
    }

    @Override // xa.InterfaceC4613c
    public final Set a() {
        lb.f fVarN = lb.k.N(K9.t.u0(this.f38786a.d()), this.f38788c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        lb.e eVar = new lb.e(fVarN);
        while (eVar.hasNext()) {
            linkedHashSet.add(((qa.w) eVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // xa.InterfaceC4613c
    public final Set b() {
        return this.f38791f.keySet();
    }

    @Override // xa.InterfaceC4613c
    public final Set c() {
        lb.f fVarN = lb.k.N(K9.t.u0(this.f38786a.b()), this.f38787b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        lb.e eVar = new lb.e(fVarN);
        while (eVar.hasNext()) {
            linkedHashSet.add(((qa.t) eVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // xa.InterfaceC4613c
    public final Collection d(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) this.f38789d.get(name);
        return list != null ? list : K9.w.f4882a;
    }

    @Override // xa.InterfaceC4613c
    public final qa.z e(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (qa.z) this.f38791f.get(name);
    }

    @Override // xa.InterfaceC4613c
    public final qa.t f(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (qa.t) this.f38790e.get(name);
    }
}
