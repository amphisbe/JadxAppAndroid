package Sa;

import K9.w;
import ba.z;
import java.util.Collection;
import java.util.List;
import ka.InterfaceC3800O;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.AbstractC4064b;
import na.C4054J;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z[] f7356d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(h.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4064b f7357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.i f7358c;

    public h(Ya.o storageManager, AbstractC4064b containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f7357b = containingClass;
        Ka.g gVar = new Ka.g(this, 3);
        Ya.l lVar = (Ya.l) storageManager;
        lVar.getClass();
        this.f7358c = new Ya.i(lVar, gVar);
    }

    @Override // Sa.p, Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Collection collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) U8.b.v(this.f7358c, f7356d[0]);
        if (list.isEmpty()) {
            collection = w.f4882a;
        } else {
            jb.g gVar = new jb.g();
            for (Object obj : list) {
                if ((obj instanceof C4054J) && Intrinsics.areEqual(((C4054J) obj).getName(), name)) {
                    gVar.add(obj);
                }
            }
            collection = gVar;
        }
        return collection;
    }

    @Override // Sa.p, Sa.q
    public final Collection c(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return !kindFilter.a(f.f7346n.f7353b) ? w.f4882a : (List) U8.b.v(this.f7358c, f7356d[0]);
    }

    @Override // Sa.p, Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Collection collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) U8.b.v(this.f7358c, f7356d[0]);
        if (list.isEmpty()) {
            collection = w.f4882a;
        } else {
            jb.g gVar = new jb.g();
            for (Object obj : list) {
                if ((obj instanceof InterfaceC3800O) && Intrinsics.areEqual(((InterfaceC3800O) obj).getName(), name)) {
                    gVar.add(obj);
                }
            }
            collection = gVar;
        }
        return collection;
    }

    public abstract List h();
}
