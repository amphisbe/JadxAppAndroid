package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends l0 implements ba.v {
    public final e0 j;

    public d0(e0 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((d0) this.j.f31545n.getValue()).call(obj);
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
