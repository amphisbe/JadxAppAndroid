package Sa;

import K9.w;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p implements o {
    @Override // Sa.o
    public Set a() {
        Collection collectionC = c(f.f7348p, jb.c.f33513a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof C4054J) {
                Ia.f name = ((C4054J) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Sa.o
    public Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return w.f4882a;
    }

    @Override // Sa.q
    public Collection c(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return w.f4882a;
    }

    @Override // Sa.o
    public Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return w.f4882a;
    }

    @Override // Sa.o
    public Set e() {
        return null;
    }

    @Override // Sa.o
    public Set f() {
        Collection collectionC = c(f.f7349q, jb.c.f33513a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof C4054J) {
                Ia.f name = ((C4054J) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Sa.q
    public InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }
}
