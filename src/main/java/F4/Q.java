package f4;

import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class Q extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31840a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new Q(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31840a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31840a = 1;
            if (AbstractC4133C.k(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        S.f31852n.pause();
        S.f31848h = false;
        return J9.A.f4453a;
    }
}
