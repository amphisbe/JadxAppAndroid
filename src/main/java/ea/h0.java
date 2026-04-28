package ea;

import ba.InterfaceC1014s;
import java.lang.reflect.Member;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: loaded from: classes4.dex */
public class h0 extends o0 implements ba.y {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f31552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f31553o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(G container, String name, String signature) {
        super(container, name, signature, CallableReference.NO_RECEIVER);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        J9.h hVar = J9.h.f4468b;
        this.f31552n = C8.a.k(hVar, new f0(this, 0));
        this.f31553o = C8.a.k(hVar, new f0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.y
    public final Object getDelegate(Object obj, Object obj2) {
        return k((Member) this.f31553o.getValue(), obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final InterfaceC1014s getGetter() {
        return (g0) this.f31552n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) this.f31552n.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.o0
    public final l0 m() {
        return (g0) this.f31552n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final ba.x getGetter() {
        return (g0) this.f31552n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        J9.h hVar = J9.h.f4468b;
        this.f31552n = C8.a.k(hVar, new f0(this, 0));
        this.f31553o = C8.a.k(hVar, new f0(this, 1));
    }
}
