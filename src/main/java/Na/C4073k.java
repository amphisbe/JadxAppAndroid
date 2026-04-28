package na;

import a.AbstractC0687a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3793H;
import ka.InterfaceC3796K;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: na.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4073k implements InterfaceC3796K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35119b;

    public C4073k(List providers, String debugName) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        this.f35118a = providers;
        this.f35119b = debugName;
        providers.size();
        K9.t.g1(providers).size();
    }

    @Override // ka.InterfaceC3793H
    public final List a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f35118a.iterator();
        while (it.hasNext()) {
            AbstractC0687a.e((InterfaceC3793H) it.next(), fqName, arrayList);
        }
        return K9.t.c1(arrayList);
    }

    @Override // ka.InterfaceC3796K
    public final void b(Ia.c fqName, ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        Iterator it = this.f35118a.iterator();
        while (it.hasNext()) {
            AbstractC0687a.e((InterfaceC3793H) it.next(), fqName, packageFragments);
        }
    }

    @Override // ka.InterfaceC3796K
    public final boolean c(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        List list = this.f35118a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC0687a.q((InterfaceC3793H) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ka.InterfaceC3793H
    public final Collection d(Ia.c fqName, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f35118a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC3793H) it.next()).d(fqName, nameFilter));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f35119b;
    }
}
