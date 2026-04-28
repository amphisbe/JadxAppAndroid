package m4;

import J9.A;
import W9.p;
import c4.T;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3915f extends P9.j implements p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3915f(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3915f c3915f = (C3915f) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3915f.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        new T().q();
        return A.f4453a;
    }
}
