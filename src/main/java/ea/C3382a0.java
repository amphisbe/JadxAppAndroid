package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3382a0 extends l0 implements ba.t {
    public final C3384b0 j;

    public C3382a0(C3384b0 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.j = property;
    }

    @Override // ba.InterfaceC1013r
    public final ba.z a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        return ((C3382a0) this.j.f31534n.getValue()).call(new Object[0]);
    }

    @Override // ea.j0
    public final o0 k() {
        return this.j;
    }
}
