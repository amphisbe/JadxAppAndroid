package ea;

import ba.InterfaceC1003h;
import ba.InterfaceC1004i;
import ba.InterfaceC1005j;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: loaded from: classes4.dex */
public final class K extends C3384b0 implements InterfaceC1005j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31493p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f31493p = C8.a.k(J9.h.f4468b, new Ka.g(this, 15));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1010o
    public final InterfaceC1003h getSetter() {
        return (J) this.f31493p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1005j
    public final void set(Object obj) {
        ((J) this.f31493p.getValue()).call(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC1005j, ba.InterfaceC1010o
    public final InterfaceC1004i getSetter() {
        return (J) this.f31493p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(G container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f31493p = C8.a.k(J9.h.f4468b, new Ka.g(this, 15));
    }
}
