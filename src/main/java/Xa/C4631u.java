package xa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;
import wa.C4568a;

/* JADX INFO: renamed from: xa.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4631u extends AbstractC4609D {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final qa.x f38858n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4626p f38859o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ya.h f38860p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ya.j f38861q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4631u(A5.e c5, qa.x jPackage, C4626p ownerDescriptor) {
        super(c5);
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f38858n = jPackage;
        this.f38859o = ownerDescriptor;
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        Va.A a3 = new Va.A(18, c5, this);
        lVar.getClass();
        this.f38860p = new Ya.h(lVar, a3);
        this.f38861q = lVar.c(new Aa.a(7, this, c5));
    }

    @Override // xa.z, Sa.p, Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        if (!kindFilter.a(Sa.f.f7344l | Sa.f.f7339e)) {
            return K9.w.f4882a;
        }
        Iterable iterable = (Iterable) this.f38877d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC3817l interfaceC3817l = (InterfaceC3817l) obj;
            if (interfaceC3817l instanceof InterfaceC3811f) {
                Ia.f name = ((InterfaceC3811f) interfaceC3817l).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // xa.z, Sa.p, Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return K9.w.f4882a;
    }

    @Override // Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return v(name, null);
    }

    @Override // xa.z
    public final Set h(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (!kindFilter.a(Sa.f.f7339e)) {
            return K9.y.f4884a;
        }
        Set set = (Set) this.f38860p.invoke();
        Object nameFilter = lVar;
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(Ia.f.e((String) it.next()));
            }
            return hashSet;
        }
        if (lVar == null) {
            nameFilter = jb.c.f33513a;
        }
        this.f38858n.getClass();
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return new LinkedHashSet();
    }

    @Override // xa.z
    public final Set i(Sa.f kindFilter, Sa.l lVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return K9.y.f4884a;
    }

    @Override // xa.z
    public final InterfaceC4613c k() {
        return C4612b.f38792a;
    }

    @Override // xa.z
    public final void m(LinkedHashSet result, Ia.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // xa.z
    public final Set o(Sa.f kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return K9.y.f4884a;
    }

    @Override // xa.z
    public final InterfaceC3817l q() {
        return this.f38859o;
    }

    public final InterfaceC3811f v(Ia.f name, qa.n nVar) {
        Ia.f fVar = Ia.h.f4119a;
        Intrinsics.checkNotNullParameter(name, "name");
        String strB = name.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        if (strB.length() <= 0 || name.f4116b) {
            return null;
        }
        Set set = (Set) this.f38860p.invoke();
        if (nVar != null || set == null || set.contains(name.b())) {
            return (InterfaceC3811f) this.f38861q.invoke(new C4627q(name, nVar));
        }
        return null;
    }
}
