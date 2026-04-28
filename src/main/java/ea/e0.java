package ea;

import ba.InterfaceC1014s;
import java.lang.reflect.Member;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;

/* JADX INFO: loaded from: classes4.dex */
public class e0 extends o0 implements ba.w {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f31545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f31546o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(G container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        J9.h hVar = J9.h.f4468b;
        this.f31545n = C8.a.k(hVar, new C3386c0(this, 0));
        this.f31546o = C8.a.k(hVar, new C3386c0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.w
    public final Object getDelegate(Object obj) {
        return k((Member) this.f31546o.getValue(), obj, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final InterfaceC1014s getGetter() {
        return (d0) this.f31545n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((d0) this.f31545n.getValue()).call(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.o0
    public final l0 m() {
        return (d0) this.f31545n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.z
    public final ba.v getGetter() {
        return (d0) this.f31545n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(G container, C4051G descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        J9.h hVar = J9.h.f4468b;
        this.f31545n = C8.a.k(hVar, new C3386c0(this, 0));
        this.f31546o = C8.a.k(hVar, new C3386c0(this, 1));
    }
}
