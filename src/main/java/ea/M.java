package ea;

import ba.InterfaceC1003h;
import ba.InterfaceC1006k;
import ba.InterfaceC1007l;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: loaded from: classes4.dex */
public final class M extends e0 implements InterfaceC1007l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31494p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(G container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f31494p = C8.a.k(J9.h.f4468b, new Ka.g(this, 16));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1010o
    public final InterfaceC1003h getSetter() {
        return (L) this.f31494p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1007l, ba.InterfaceC1010o
    public final InterfaceC1006k getSetter() {
        return (L) this.f31494p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f31494p = C8.a.k(J9.h.f4468b, new Ka.g(this, 16));
    }
}
