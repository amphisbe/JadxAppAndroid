package s4;

import J9.A;
import P9.j;
import W9.p;
import c4.C1054b;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: s4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4413d extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37249a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4413d(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4413d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37249a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f37249a = 1;
            if (AbstractC4133C.k(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        new C1054b().q();
        return A.f4453a;
    }
}
