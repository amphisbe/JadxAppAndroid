package la;

import Za.AbstractC0685y;
import java.util.Map;
import ka.C3802Q;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: la.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3863j implements InterfaceC3855b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ha.i f34182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.c f34183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f34184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34185d;

    public C3863j(ha.i builtIns, Ia.c fqName, Map allValueArguments) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(allValueArguments, "allValueArguments");
        this.f34182a = builtIns;
        this.f34183b = fqName;
        this.f34184c = allValueArguments;
        this.f34185d = C8.a.k(J9.h.f4468b, new Ka.g(this, 22));
    }

    @Override // la.InterfaceC3855b
    public final Map a() {
        return this.f34184c;
    }

    @Override // la.InterfaceC3855b
    public final Ia.c b() {
        return this.f34183b;
    }

    @Override // la.InterfaceC3855b
    public final InterfaceC3803S getSource() {
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // la.InterfaceC3855b
    public final AbstractC0685y getType() {
        Object value = this.f34185d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AbstractC0685y) value;
    }
}
