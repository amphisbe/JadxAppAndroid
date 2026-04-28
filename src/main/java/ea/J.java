package ea;

import ba.InterfaceC1004i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends n0 implements InterfaceC1004i {
    public final K j;

    public J(K property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        this.j.set(obj);
        return J9.A.f4453a;
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
