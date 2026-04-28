package m4;

import E4.b0;
import J9.A;
import W9.p;
import i4.C3677h;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3916g extends P9.j implements p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3916g(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3916g c3916g = (C3916g) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3916g.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        b0.p(new C3677h(2));
        return A.f4453a;
    }
}
