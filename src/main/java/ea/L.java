package ea;

import ba.InterfaceC1006k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class L extends n0 implements InterfaceC1006k {
    public final M j;

    public L(M property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws H0.o {
        ((L) this.j.f31494p.getValue()).call(obj, obj2);
        return J9.A.f4453a;
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
