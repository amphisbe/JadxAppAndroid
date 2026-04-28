package u4;

import E4.b0;
import J9.A;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37788a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new c(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37788a;
        if (i7 == 0) {
            I4.d.u(obj);
            b0 b0Var = b0.f2232a;
            this.f37788a = 1;
            if (b0Var.s(this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
