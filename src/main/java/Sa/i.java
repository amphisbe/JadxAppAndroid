package Sa;

import K9.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f7359b;

    public i(o workerScope) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        this.f7359b = workerScope;
    }

    @Override // Sa.p, Sa.o
    public final Set a() {
        return this.f7359b.a();
    }

    @Override // Sa.p, Sa.q
    public final Collection c(f kindFilter, W9.l nameFilter) {
        Collection collection;
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        int i7 = f.f7344l & kindFilter.f7353b;
        f fVar = i7 == 0 ? null : new f(i7, kindFilter.f7352a);
        if (fVar == null) {
            collection = w.f4882a;
        } else {
            Collection collectionC = this.f7359b.c(fVar, nameFilter);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionC) {
                if (obj instanceof InterfaceC3815j) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // Sa.p, Sa.o
    public final Set e() {
        return this.f7359b.e();
    }

    @Override // Sa.p, Sa.o
    public final Set f() {
        return this.f7359b.f();
    }

    @Override // Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3814i interfaceC3814iG = this.f7359b.g(name, location);
        if (interfaceC3814iG == null) {
            return null;
        }
        InterfaceC3811f interfaceC3811f = interfaceC3814iG instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iG : null;
        if (interfaceC3811f != null) {
            return interfaceC3811f;
        }
        if (interfaceC3814iG instanceof V) {
            return (V) interfaceC3814iG;
        }
        return null;
    }

    public final String toString() {
        return "Classes from " + this.f7359b;
    }
}
