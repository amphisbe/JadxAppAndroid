package q4;

import J9.A;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f36301b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, N9.d dVar) {
        super(2, dVar);
        this.f36301b = sVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new p(this.f36301b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36300a;
        if (i7 == 0) {
            I4.d.u(obj);
            u uVarO = this.f36301b.o();
            this.f36300a = 1;
            if (uVarO.d(this) == aVar) {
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
