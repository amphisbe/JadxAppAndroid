package ka;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: renamed from: ka.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3795J implements InterfaceC3796K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33978a;

    public C3795J(ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        this.f33978a = packageFragments;
    }

    @Override // ka.InterfaceC3793H
    public final List a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = this.f33978a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.areEqual(((AbstractC4046B) ((InterfaceC3792G) obj)).f35045e, fqName)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // ka.InterfaceC3796K
    public final void b(Ia.c fqName, ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        for (Object obj : this.f33978a) {
            if (Intrinsics.areEqual(((AbstractC4046B) ((InterfaceC3792G) obj)).f35045e, fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // ka.InterfaceC3796K
    public final boolean c(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = this.f33978a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((AbstractC4046B) ((InterfaceC3792G) it.next())).f35045e, fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ka.InterfaceC3793H
    public final Collection d(Ia.c fqName, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return lb.k.Z(lb.k.N(lb.k.V(K9.t.u0(this.f33978a), C3824s.f34032c), new C3794I(fqName, 0)));
    }
}
