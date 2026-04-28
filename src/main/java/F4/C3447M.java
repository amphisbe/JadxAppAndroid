package f4;

import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3447M extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31837a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3447M(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3447M) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31837a;
        if (i7 == 0) {
            I4.d.u(obj);
            int i9 = S.f31842b;
            S.e().getPlayAnimation().setValue(Boolean.TRUE);
            this.f31837a = 1;
            if (AbstractC4133C.k(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        int i10 = S.f31842b;
        S.e().getPlayAnimation().setValue(Boolean.FALSE);
        return J9.A.f4453a;
    }
}
