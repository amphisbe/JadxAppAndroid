package ea;

import ba.InterfaceC1008m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class N extends n0 implements InterfaceC1008m {
    public final O j;

    public N(O property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) throws H0.o {
        ((N) this.j.f31495p.getValue()).call(obj, obj2, obj3);
        return J9.A.f4453a;
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
