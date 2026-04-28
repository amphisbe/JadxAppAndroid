package xa;

import K9.AbstractC0528l;
import a.AbstractC0687a;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import k6.AbstractC3777b;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.InterfaceC3831z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import sa.EnumC4419c;
import sa.InterfaceC4417a;
import wa.C4568a;

/* JADX INFO: renamed from: xa.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4614d implements Sa.o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f38793f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4614d.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A5.e f38794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4626p f38795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4631u f38796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.i f38797e;

    public C4614d(A5.e c5, qa.x jPackage, C4626p packageFragment) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f38794b = c5;
        this.f38795c = packageFragment;
        this.f38796d = new C4631u(c5, jPackage, packageFragment);
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        ua.j jVar = new ua.j(this, 1);
        lVar.getClass();
        this.f38797e = new Ya.i(lVar, jVar);
    }

    @Override // Sa.o
    public final Set a() {
        Sa.o[] oVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Sa.o oVar : oVarArrH) {
            K9.r.o0(oVar.a(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f38796d.a());
        return linkedHashSet;
    }

    @Override // Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        Sa.o[] oVarArrH = h();
        Collection collectionB = this.f38796d.b(name, location);
        for (Sa.o oVar : oVarArrH) {
            collectionB = AbstractC3777b.h(collectionB, oVar.b(name, location));
        }
        return collectionB == null ? K9.y.f4884a : collectionB;
    }

    @Override // Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Sa.o[] oVarArrH = h();
        Collection collectionC = this.f38796d.c(kindFilter, nameFilter);
        for (Sa.o oVar : oVarArrH) {
            collectionC = AbstractC3777b.h(collectionC, oVar.c(kindFilter, nameFilter));
        }
        return collectionC == null ? K9.y.f4884a : collectionC;
    }

    @Override // Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        Sa.o[] oVarArrH = h();
        this.f38796d.d(name, location);
        Collection collectionH = K9.w.f4882a;
        for (Sa.o oVar : oVarArrH) {
            collectionH = AbstractC3777b.h(collectionH, oVar.d(name, location));
        }
        return collectionH == null ? K9.y.f4884a : collectionH;
    }

    @Override // Sa.o
    public final Set e() {
        HashSet hashSetI = AbstractC0687a.i(AbstractC0528l.m0(h()));
        if (hashSetI == null) {
            return null;
        }
        hashSetI.addAll(this.f38796d.e());
        return hashSetI;
    }

    @Override // Sa.o
    public final Set f() {
        Sa.o[] oVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Sa.o oVar : oVarArrH) {
            K9.r.o0(oVar.f(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f38796d.f());
        return linkedHashSet;
    }

    @Override // Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        C4631u c4631u = this.f38796d;
        c4631u.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3814i interfaceC3814i = null;
        InterfaceC3811f interfaceC3811fV = c4631u.v(name, null);
        if (interfaceC3811fV != null) {
            return interfaceC3811fV;
        }
        for (Sa.o oVar : h()) {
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

    public final Sa.o[] h() {
        return (Sa.o[]) U8.b.v(this.f38797e, f38793f[0]);
    }

    public final void i(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        C4568a c4568a = (C4568a) this.f38794b.f190b;
        com.bumptech.glide.d.u0(c4568a.f38611n, location, this.f38795c, name);
    }

    public final String toString() {
        return "scope for " + this.f38795c;
    }
}
