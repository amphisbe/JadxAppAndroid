package p3;

import J9.A;
import java.util.List;
import o3.w;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35946a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        h hVar = new h(2, dVar);
        hVar.f35946a = obj;
        return hVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((List) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        return new w((List) this.f35946a);
    }
}
