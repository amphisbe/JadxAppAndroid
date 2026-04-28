package xa;

import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4046B;
import wa.C4568a;

/* JADX INFO: renamed from: xa.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4626p extends AbstractC4046B {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f38848m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4626p.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4626p.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qa.x f38849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A5.e f38850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ya.i f38851i;
    public final C4614d j;
    public final Ya.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC3861h f38852l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4626p(A5.e outerContext, qa.x jPackage) {
        super(((C4568a) outerContext.f190b).f38612o, jPackage.f36436a);
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        this.f38849g = jPackage;
        A5.e eVarB = com.facebook.appevents.g.b(outerContext, this, null, 6);
        this.f38850h = eVarB;
        jb.m.j(((C4568a) outerContext.f190b).f38603d.c().f7997c);
        C4568a c4568a = (C4568a) eVarB.f190b;
        Ya.l lVar = c4568a.f38600a;
        C4625o c4625o = new C4625o(this, 0);
        lVar.getClass();
        this.f38851i = new Ya.i(lVar, c4625o);
        this.j = new C4614d(eVarB, jPackage, this);
        C4625o c4625o2 = new C4625o(this, 1);
        lVar.getClass();
        this.k = new Ya.c(lVar, c4625o2);
        this.f38852l = c4568a.f38619v.f37603c ? C3860g.f34179a : com.facebook.appevents.i.u(eVarB, jPackage);
        lVar.a(new C4625o(this, 2));
    }

    @Override // B.L, la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return this.f38852l;
    }

    @Override // na.AbstractC4046B, na.AbstractC4075m, ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        return new Ba.o(this);
    }

    @Override // na.AbstractC4046B, na.AbstractC4074l
    public final String toString() {
        return "Lazy Java package fragment: " + this.f35045e + " of module " + ((C4568a) this.f38850h.f190b).f38612o;
    }

    @Override // ka.InterfaceC3792G
    public final Sa.o v() {
        return this.j;
    }
}
