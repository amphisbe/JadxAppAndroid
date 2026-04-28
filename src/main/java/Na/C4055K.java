package na;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: na.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4055K extends Sa.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f35080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ia.c f35081c;

    public C4055K(z moduleDescriptor, Ia.c fqName) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f35080b = moduleDescriptor;
        this.f35081c = fqName;
    }

    @Override // Sa.p, Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        boolean zA = kindFilter.a(Sa.f.f7342h);
        K9.w wVar = K9.w.f4882a;
        if (!zA) {
            return wVar;
        }
        Ia.c fqName = this.f35081c;
        if (fqName.d()) {
            if (kindFilter.f7352a.contains(Sa.c.f7334a)) {
                return wVar;
            }
        }
        z zVar = this.f35080b;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        zVar.E0();
        zVar.E0();
        HashSet hashSet = (HashSet) ((C4073k) zVar.k.getValue()).d(fqName, nameFilter);
        ArrayList arrayList = new ArrayList(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Ia.f name = ((Ia.c) it.next()).f();
            Intrinsics.checkNotNullExpressionValue(name, "shortName(...)");
            if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                Intrinsics.checkNotNullParameter(name, "name");
                C4084v c4084v = null;
                if (!name.f4116b) {
                    Ia.c cVarC = fqName.c(name);
                    Intrinsics.checkNotNullExpressionValue(cVarC, "child(...)");
                    C4084v c4084v2 = (C4084v) zVar.d0(cVarC);
                    if (!((Boolean) U8.b.v(c4084v2.f35186f, C4084v.f35182h[1])).booleanValue()) {
                        c4084v = c4084v2;
                    }
                }
                jb.m.b(arrayList, c4084v);
            }
        }
        return arrayList;
    }

    @Override // Sa.p, Sa.o
    public final Set e() {
        return K9.y.f4884a;
    }

    public final String toString() {
        return "subpackages of " + this.f35081c + " from " + this.f35080b;
    }
}
