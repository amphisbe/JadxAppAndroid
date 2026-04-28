package Sa;

import K9.AbstractC0528l;
import K9.w;
import K9.y;
import a.AbstractC0687a;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import k6.AbstractC3777b;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.InterfaceC3831z;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o[] f7331c;

    public a(String str, o[] oVarArr) {
        this.f7330b = str;
        this.f7331c = oVarArr;
    }

    @Override // Sa.o
    public final Set a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (o oVar : this.f7331c) {
            K9.r.o0(oVar.a(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        o[] oVarArr = this.f7331c;
        int length = oVarArr.length;
        if (length == 0) {
            return w.f4882a;
        }
        if (length == 1) {
            return oVarArr[0].b(name, location);
        }
        Collection collectionH = null;
        for (o oVar : oVarArr) {
            collectionH = AbstractC3777b.h(collectionH, oVar.b(name, location));
        }
        return collectionH == null ? y.f4884a : collectionH;
    }

    @Override // Sa.q
    public final Collection c(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        o[] oVarArr = this.f7331c;
        int length = oVarArr.length;
        if (length == 0) {
            return w.f4882a;
        }
        if (length == 1) {
            return oVarArr[0].c(kindFilter, nameFilter);
        }
        Collection collectionH = null;
        for (o oVar : oVarArr) {
            collectionH = AbstractC3777b.h(collectionH, oVar.c(kindFilter, nameFilter));
        }
        return collectionH == null ? y.f4884a : collectionH;
    }

    @Override // Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        o[] oVarArr = this.f7331c;
        int length = oVarArr.length;
        if (length == 0) {
            return w.f4882a;
        }
        if (length == 1) {
            return oVarArr[0].d(name, location);
        }
        Collection collectionH = null;
        for (o oVar : oVarArr) {
            collectionH = AbstractC3777b.h(collectionH, oVar.d(name, location));
        }
        return collectionH == null ? y.f4884a : collectionH;
    }

    @Override // Sa.o
    public final Set e() {
        return AbstractC0687a.i(AbstractC0528l.m0(this.f7331c));
    }

    @Override // Sa.o
    public final Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (o oVar : this.f7331c) {
            K9.r.o0(oVar.f(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3814i interfaceC3814i = null;
        for (o oVar : this.f7331c) {
            InterfaceC3814i interfaceC3814iG = oVar.g(name, location);
            if (interfaceC3814iG != null) {
                if (!(interfaceC3814iG instanceof InterfaceC3815j) || !((InterfaceC3831z) interfaceC3814iG).W()) {
                    return interfaceC3814iG;
                }
                if (interfaceC3814i == null) {
                    interfaceC3814i = interfaceC3814iG;
                }
            }
        }
        return interfaceC3814i;
    }

    public final String toString() {
        return this.f7330b;
    }
}
