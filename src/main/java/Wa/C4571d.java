package wa;

import K9.p;
import K9.w;
import Va.A;
import Ya.f;
import Ya.g;
import Ya.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import jb.m;
import ka.InterfaceC3796K;
import kotlin.jvm.internal.Intrinsics;
import qa.x;
import xa.C4626p;

/* JADX INFO: renamed from: wa.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4571d implements InterfaceC3796K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.e f38628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.e f38629b;

    public C4571d(C4568a components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f38628a = new A5.e(components, C4569b.f38623b, new J9.d(null));
        l lVar = components.f38600a;
        lVar.getClass();
        this.f38629b = new Ya.e(lVar, new ConcurrentHashMap(3, 1.0f, 2), new f(), 0);
    }

    @Override // ka.InterfaceC3793H
    public final List a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return p.g0(e(fqName));
    }

    @Override // ka.InterfaceC3796K
    public final void b(Ia.c fqName, ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        m.b(packageFragments, e(fqName));
    }

    @Override // ka.InterfaceC3796K
    public final boolean c(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ((C4568a) this.f38628a.f190b).f38601b.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return false;
    }

    @Override // ka.InterfaceC3793H
    public final Collection d(Ia.c fqName, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Collection collection = (List) e(fqName).k.invoke();
        if (collection == null) {
            collection = w.f4882a;
        }
        return collection;
    }

    public final C4626p e(Ia.c fqName) throws Throwable {
        ((C4568a) this.f38628a.f190b).f38601b.getClass();
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        A a3 = new A(17, this, new x(fqName));
        Ya.e eVar = this.f38629b;
        eVar.getClass();
        Object objInvoke = eVar.invoke(new g(fqName, a3));
        if (objInvoke != null) {
            return (C4626p) objInvoke;
        }
        Ya.e.a(3);
        throw null;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((C4568a) this.f38628a.f190b).f38612o;
    }
}
