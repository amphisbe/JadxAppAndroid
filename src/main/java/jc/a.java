package jc;

import J9.A;
import P9.j;
import W9.p;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends j implements p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new a(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        ((a) create((Throwable) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
        return Boolean.TRUE;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        return Boolean.TRUE;
    }
}
