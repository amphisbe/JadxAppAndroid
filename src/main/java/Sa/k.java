package Sa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import ka.InterfaceC3807b;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7362b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7363c;

    public k(o oVar) {
        this.f7363c = oVar;
    }

    @Override // Sa.o
    public final Set a() {
        return l().a();
    }

    @Override // Sa.o
    public Collection b(Ia.f name, InterfaceC4417a location) {
        switch (this.f7362b) {
            case 1:
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(location, "location");
                return I4.d.r(j(name, location), l.f7365c);
            default:
                return j(name, location);
        }
    }

    @Override // Sa.q
    public Collection c(f kindFilter, W9.l nameFilter) {
        switch (this.f7362b) {
            case 1:
                Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
                Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
                Collection collectionI = i(kindFilter, nameFilter);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionI) {
                    if (((InterfaceC3817l) obj) instanceof InterfaceC3807b) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
                return K9.t.Q0(arrayList2, I4.d.r(arrayList, l.f7367e));
            default:
                return i(kindFilter, nameFilter);
        }
    }

    @Override // Sa.o
    public Collection d(Ia.f name, EnumC4419c location) {
        switch (this.f7362b) {
            case 1:
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(location, "location");
                return I4.d.r(k(name, location), l.f7366d);
            default:
                return k(name, location);
        }
    }

    @Override // Sa.o
    public final Set e() {
        return l().e();
    }

    @Override // Sa.o
    public final Set f() {
        return l().f();
    }

    @Override // Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return l().g(name, location);
    }

    public final o h() {
        if (!(l() instanceof k)) {
            return l();
        }
        o oVarL = l();
        Intrinsics.checkNotNull(oVarL, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((k) oVarL).h();
    }

    public final Collection i(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return l().c(kindFilter, nameFilter);
    }

    public final Collection j(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return l().b(name, location);
    }

    public final Collection k(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return l().d(name, location);
    }

    public final o l() {
        switch (this.f7362b) {
            case 0:
                return (o) ((Ya.i) this.f7363c).invoke();
            default:
                return (o) this.f7363c;
        }
    }

    public k(Ya.o storageManager, W9.a getScope) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(getScope, "getScope");
        j jVar = new j(getScope, 0);
        Ya.l lVar = (Ya.l) storageManager;
        lVar.getClass();
        this.f7363c = new Ya.i(lVar, jVar);
    }
}
