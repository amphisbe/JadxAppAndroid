package E3;

import J9.A;
import P9.j;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2127a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new e(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2127a;
        if (i7 == 0) {
            I4.d.u(obj);
            g gVar = g.f2131a;
            this.f2127a = 1;
            if (gVar.b(this) == aVar) {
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
