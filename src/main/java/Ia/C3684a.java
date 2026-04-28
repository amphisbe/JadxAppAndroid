package ia;

import K9.t;
import K9.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC3928c;
import mb.u;
import na.C4084v;
import na.z;

/* JADX INFO: renamed from: ia.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3684a implements InterfaceC3928c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ya.l f33238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f33239b;

    public C3684a(Ya.l storageManager, z module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f33238a = storageManager;
        this.f33239b = module;
    }

    @Override // ma.InterfaceC3928c
    public final Collection a(Ia.c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return y.f4884a;
    }

    @Override // ma.InterfaceC3928c
    public final InterfaceC3811f b(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (!classId.f4104c) {
            Ia.c cVar = classId.f4103b;
            if (cVar.e().d()) {
                String strB = cVar.b();
                Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
                if (!u.F(strB, "Function", false)) {
                    return null;
                }
                m mVar = m.f33258c;
                Ia.c cVar2 = classId.f4102a;
                l lVarA = mVar.a(cVar2, strB);
                if (lVarA == null) {
                    return null;
                }
                List list = (List) U8.b.v(((C4084v) this.f33239b.d0(cVar2)).f35185e, C4084v.f35182h[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof Wa.d) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (t.E0(arrayList2) != null) {
                    throw new ClassCastException();
                }
                return new C3686c(this.f33238a, (Wa.d) t.C0(arrayList), lVarA.f33256a, lVarA.f33257b);
            }
        }
        return null;
    }

    @Override // ma.InterfaceC3928c
    public final boolean c(Ia.c packageFqName, Ia.f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        String strB = name.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return (u.g0(strB, "Function", false) || u.g0(strB, "KFunction", false) || u.g0(strB, "SuspendFunction", false) || u.g0(strB, "KSuspendFunction", false)) && m.f33258c.a(packageFqName, strB) != null;
    }
}
