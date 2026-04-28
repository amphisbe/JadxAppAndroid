package ea;

import ba.InterfaceC1003h;
import ba.InterfaceC1008m;
import ba.InterfaceC1009n;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: loaded from: classes4.dex */
public final class O extends h0 implements InterfaceC1009n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31495p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(G container, String name, String signature) {
        super(container, name, signature);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f31495p = C8.a.k(J9.h.f4468b, new Ka.g(this, 17));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1010o
    public final InterfaceC1003h getSetter() {
        return (N) this.f31495p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1009n, ba.InterfaceC1010o
    public final InterfaceC1008m getSetter() {
        return (N) this.f31495p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f31495p = C8.a.k(J9.h.f4468b, new Ka.g(this, 17));
    }
}
