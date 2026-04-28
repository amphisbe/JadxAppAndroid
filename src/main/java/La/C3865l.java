package la;

import Za.C0668g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: la.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3865l implements InterfaceC3861h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3861h f34187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0668g f34188b;

    public C3865l(InterfaceC3861h delegate, C0668g fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this.f34187a = delegate;
        this.f34188b = fqNameFilter;
    }

    @Override // la.InterfaceC3861h
    public final InterfaceC3855b d(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (((Boolean) this.f34188b.invoke(fqName)).booleanValue()) {
            return this.f34187a.d(fqName);
        }
        return null;
    }

    @Override // la.InterfaceC3861h
    public final boolean f(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (((Boolean) this.f34188b.invoke(fqName)).booleanValue()) {
            return this.f34187a.f(fqName);
        }
        return false;
    }

    @Override // la.InterfaceC3861h
    public final boolean isEmpty() {
        InterfaceC3861h interfaceC3861h = this.f34187a;
        if ((interfaceC3861h instanceof Collection) && ((Collection) interfaceC3861h).isEmpty()) {
            return false;
        }
        Iterator it = interfaceC3861h.iterator();
        while (it.hasNext()) {
            Ia.c cVarB = ((InterfaceC3855b) it.next()).b();
            if (cVarB != null && ((Boolean) this.f34188b.invoke(cVarB)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f34187a) {
            Ia.c cVarB = ((InterfaceC3855b) obj).b();
            if (cVarB != null && ((Boolean) this.f34188b.invoke(cVarB)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }
}
