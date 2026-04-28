package Va;

import Da.C0387j;
import Da.EnumC0386i;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends C1.E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0387j f8046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f8047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ia.b f8048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC0386i f8049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8050i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(C0387j classProto, Fa.f nameResolver, Fa.g typeTable, InterfaceC3803S interfaceC3803S, u uVar) {
        super(nameResolver, typeTable, interfaceC3803S);
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        this.f8046e = classProto;
        this.f8047f = uVar;
        this.f8048g = com.bumptech.glide.e.o(nameResolver, classProto.f1896e);
        EnumC0386i enumC0386i = (EnumC0386i) Fa.e.f3055f.c(classProto.f1895d);
        this.f8049h = enumC0386i == null ? EnumC0386i.CLASS : enumC0386i;
        this.f8050i = AbstractC4549a.r(Fa.e.f3056g, classProto.f1895d, "get(...)");
        Intrinsics.checkNotNullExpressionValue(Fa.e.f3057h.c(classProto.f1895d), "get(...)");
    }

    @Override // C1.E
    public final Ia.c c() {
        return this.f8048g.a();
    }
}
