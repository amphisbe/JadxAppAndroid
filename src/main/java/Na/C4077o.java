package na;

import Za.AbstractC0671j;
import Za.AbstractC0685y;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: renamed from: na.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4077o extends Sa.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.e f35125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.e f35126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f35127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4078p f35128e;

    public C4077o(C4078p c4078p, Ya.o oVar) {
        if (oVar == null) {
            h(0);
            throw null;
        }
        this.f35128e = c4078p;
        Ya.l lVar = (Ya.l) oVar;
        this.f35125b = lVar.b(new C4076n(this, 0));
        this.f35126c = lVar.b(new C4076n(this, 1));
        this.f35127d = new Ya.i(lVar, new Ka.g(this, 25));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void h(int r13) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na.C4077o.h(int):void");
    }

    @Override // Sa.p, Sa.o
    public final Set a() {
        Set set = (Set) this.f35128e.f35131i.invoke();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // Sa.p, Sa.o
    public final Collection b(Ia.f fVar, InterfaceC4417a interfaceC4417a) {
        if (fVar != null) {
            return (Collection) this.f35125b.invoke(fVar);
        }
        h(5);
        throw null;
    }

    @Override // Sa.p, Sa.q
    public final Collection c(Sa.f fVar, W9.l lVar) {
        if (fVar == null) {
            h(13);
            throw null;
        }
        if (lVar == null) {
            h(14);
            throw null;
        }
        Collection collection = (Collection) this.f35127d.invoke();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // Sa.p, Sa.o
    public final Collection d(Ia.f fVar, EnumC4419c enumC4419c) {
        if (fVar != null) {
            return (Collection) this.f35126c.invoke(fVar);
        }
        h(1);
        throw null;
    }

    @Override // Sa.p, Sa.o
    public final Set e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        h(18);
        throw null;
    }

    @Override // Sa.p, Sa.o
    public final Set f() {
        Set set = (Set) this.f35128e.f35131i.invoke();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    public final Sa.o i() {
        Sa.o oVarV = ((AbstractC0685y) ((AbstractC0671j) this.f35128e.l()).e().iterator().next()).v();
        if (oVarV != null) {
            return oVarV;
        }
        h(9);
        throw null;
    }

    public final LinkedHashSet j(Ia.f fVar, Collection collection) {
        if (fVar == null) {
            h(10);
            throw null;
        }
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        La.n.f5431c.h(fVar, collection, Collections.emptySet(), this.f35128e, new Xa.g(linkedHashSet, 1));
        return linkedHashSet;
    }
}
