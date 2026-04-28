package ea;

import ba.InterfaceC1014s;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: renamed from: ea.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3384b0 extends o0 implements ba.u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f31534n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f31535o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3384b0(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        J9.h hVar = J9.h.f4468b;
        this.f31534n = C8.a.k(hVar, new Z(this, 0));
        this.f31535o = C8.a.k(hVar, new Z(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.u
    public final Object getDelegate() {
        return this.f31535o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final InterfaceC1014s getGetter() {
        return (C3382a0) this.f31534n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        return ((C3382a0) this.f31534n.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.o0
    public final l0 m() {
        return (C3382a0) this.f31534n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final ba.t getGetter() {
        return (C3382a0) this.f31534n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3384b0(G container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        J9.h hVar = J9.h.f4468b;
        this.f31534n = C8.a.k(hVar, new Z(this, 0));
        this.f31535o = C8.a.k(hVar, new Z(this, 1));
    }
}
