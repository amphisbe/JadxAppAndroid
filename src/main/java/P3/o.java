package p3;

import J9.A;
import R0.G;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35967a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new o(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35967a;
        if (i7 == 0) {
            I4.d.u(obj);
            G g10 = com.facebook.appevents.i.f19518c;
            if (g10 == null) {
                throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
            }
            this.f35967a = 1;
            if (g10.g(this) == aVar) {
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
