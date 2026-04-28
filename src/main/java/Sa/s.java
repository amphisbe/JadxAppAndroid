package Sa;

import ba.z;
import java.util.Collection;
import java.util.List;
import ka.EnumC3812g;
import ka.InterfaceC3800O;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.C4054J;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z[] f7374f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(s.class), "functions", "getFunctions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(s.class), "properties", "getProperties()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xa.k f7375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f7377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.i f7378e;

    public s(Ya.o storageManager, Xa.k containingClass, boolean z3) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f7375b = containingClass;
        this.f7376c = z3;
        EnumC3812g enumC3812g = EnumC3812g.f34002a;
        r rVar = new r(this, 0);
        Ya.l lVar = (Ya.l) storageManager;
        lVar.getClass();
        this.f7377d = new Ya.i(lVar, rVar);
        this.f7378e = new Ya.i(lVar, new r(this, 1));
    }

    @Override // Sa.p, Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) U8.b.v(this.f7377d, f7374f[0]);
        jb.g gVar = new jb.g();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((C4054J) obj).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    @Override // Sa.p, Sa.q
    public final Collection c(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Ya.i iVar = this.f7377d;
        z[] zVarArr = f7374f;
        return K9.t.Q0((List) U8.b.v(this.f7378e, zVarArr[1]), (List) U8.b.v(iVar, zVarArr[0]));
    }

    @Override // Sa.p, Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) U8.b.v(this.f7378e, f7374f[1]);
        jb.g gVar = new jb.g();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((InterfaceC3800O) obj).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    @Override // Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }
}
