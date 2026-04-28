package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends l0 implements ba.x {
    public final h0 j;

    public g0(h0 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) this.j.f31552n.getValue()).call(obj, obj2);
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
