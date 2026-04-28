package ea;

import ba.InterfaceC1003h;
import fa.InterfaceC3487g;
import ka.InterfaceC3799N;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.C4053I;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n0 extends j0 implements InterfaceC1003h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31578i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(n0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f31579g = com.bumptech.glide.c.r(null, new m0(this, 0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f31580h = C8.a.k(J9.h.f4468b, new m0(this, 1));

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.r
    public final InterfaceC3487g c() {
        return (InterfaceC3487g) this.f31580h.getValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n0) && Intrinsics.areEqual(k(), ((n0) obj).k());
    }

    @Override // ea.r
    public final InterfaceC3809d f() {
        ba.z zVar = f31578i[0];
        Object objInvoke = this.f31579g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (C4053I) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final String getName() {
        return com.applovin.impl.N.n(new StringBuilder("<set-"), k().f31585h, '>');
    }

    public final int hashCode() {
        return k().hashCode();
    }

    @Override // ea.j0
    public final InterfaceC3799N j() {
        ba.z zVar = f31578i[0];
        Object objInvoke = this.f31579g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (C4053I) objInvoke;
    }

    public final String toString() {
        return "setter of " + k();
    }
}
