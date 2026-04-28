package v4;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f38140b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, N9.d dVar) {
        super(2, dVar);
        this.f38140b = kVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new h(this.f38140b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38139a;
        if (i7 == 0) {
            I4.d.u(obj);
            m mVarO = this.f38140b.o();
            this.f38139a = 1;
            if (mVarO.d(this) == aVar) {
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
