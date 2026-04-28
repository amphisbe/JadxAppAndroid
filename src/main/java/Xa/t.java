package Xa;

import Da.C;
import Da.X;
import Da.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC3928c;
import na.AbstractC4046B;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC4046B f8557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ia.c f8559i;

    public t(AbstractC4046B packageDescriptor, C proto, Fa.f nameResolver, Fa.a metadataVersion, Ba.h hVar, Va.j components, String debugName, W9.a classNames) {
        Intrinsics.checkNotNullParameter(packageDescriptor, "packageDescriptor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        X x3 = proto.f1564g;
        Intrinsics.checkNotNullExpressionValue(x3, "getTypeTable(...)");
        Fa.g gVar = new Fa.g(x3);
        Fa.h hVar2 = Fa.h.f3076b;
        e0 e0Var = proto.f1565h;
        Intrinsics.checkNotNullExpressionValue(e0Var, "getVersionRequirementTable(...)");
        D6.e eVarA = components.a(packageDescriptor, nameResolver, gVar, T8.a.g(e0Var), metadataVersion, hVar);
        List list = proto.f1561d;
        Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
        List list2 = proto.f1562e;
        Intrinsics.checkNotNullExpressionValue(list2, "getPropertyList(...)");
        List list3 = proto.f1563f;
        Intrinsics.checkNotNullExpressionValue(list3, "getTypeAliasList(...)");
        super(eVarA, list, list2, list3, classNames);
        this.f8557g = packageDescriptor;
        this.f8558h = debugName;
        this.f8559i = packageDescriptor.f35045e;
    }

    @Override // Sa.p, Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        EnumC4419c enumC4419c = EnumC4419c.f37287a;
        Collection collectionI = i(kindFilter, nameFilter);
        Iterable iterable = ((Va.j) this.f8553b.f1488a).k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            K9.r.o0(((InterfaceC3928c) it.next()).a(this.f8559i), arrayList);
        }
        return K9.t.Q0(arrayList, collectionI);
    }

    @Override // Xa.s, Sa.p, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        com.bumptech.glide.d.u0(((Va.j) this.f8553b.f1488a).f8003i, location, this.f8557g, name);
        return super.g(name, location);
    }

    @Override // Xa.s
    public final void h(ArrayList result, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
    }

    @Override // Xa.s
    public final Ia.b l(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Ia.b(this.f8559i, name);
    }

    @Override // Xa.s
    public final Set n() {
        return K9.y.f4884a;
    }

    @Override // Xa.s
    public final Set o() {
        return K9.y.f4884a;
    }

    @Override // Xa.s
    public final Set p() {
        return K9.y.f4884a;
    }

    @Override // Xa.s
    public final boolean q(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!super.q(name)) {
            Iterable iterable = ((Va.j) this.f8553b.f1488a).k;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3928c) it.next()).c(this.f8559i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.f8558h;
    }
}
