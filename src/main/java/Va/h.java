package Va;

import a5.AbstractC0702b;
import java.util.Set;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f7991c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f7992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.j f7993b;

    static {
        Ia.c topLevelFqName = ha.o.f32891c.g();
        Intrinsics.checkNotNullExpressionValue(topLevelFqName, "toSafe(...)");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        f7991c = AbstractC0702b.A(new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")));
    }

    public h(j components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f7992a = components;
        this.f7993b = ((Ya.l) components.f7995a).c(new Aa.b(this, 10));
    }

    public final InterfaceC3811f a(Ia.b classId, C0633e c0633e) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return (InterfaceC3811f) this.f7993b.invoke(new g(classId, c0633e));
    }
}
