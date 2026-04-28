package y4;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f39371b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, N9.d dVar) {
        super(2, dVar);
        this.f39371b = sVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new o(this.f39371b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f39370a;
        if (i7 == 0) {
            I4.d.u(obj);
            B bO = this.f39371b.o();
            this.f39370a = 1;
            if (B.i(bO, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return J9.A.f4453a;
    }
}
