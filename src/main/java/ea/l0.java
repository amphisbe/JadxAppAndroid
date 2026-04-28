package ea;

import ba.InterfaceC1014s;
import fa.InterfaceC3487g;
import ka.InterfaceC3799N;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.C4052H;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l0 extends j0 implements InterfaceC1014s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31565i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(l0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f31566g = com.bumptech.glide.c.r(null, new k0(this, 0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f31567h = C8.a.k(J9.h.f4468b, new k0(this, 1));

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.r
    public final InterfaceC3487g c() {
        return (InterfaceC3487g) this.f31567h.getValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l0) && Intrinsics.areEqual(k(), ((l0) obj).k());
    }

    @Override // ea.r
    public final InterfaceC3809d f() {
        ba.z zVar = f31565i[0];
        Object objInvoke = this.f31566g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (C4052H) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final String getName() {
        return com.applovin.impl.N.n(new StringBuilder("<get-"), k().f31585h, '>');
    }

    public final int hashCode() {
        return k().hashCode();
    }

    @Override // ea.j0
    public final InterfaceC3799N j() {
        ba.z zVar = f31565i[0];
        Object objInvoke = this.f31566g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (C4052H) objInvoke;
    }

    public final String toString() {
        return "getter of " + k();
    }
}
