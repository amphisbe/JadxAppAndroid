package v4;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f38136b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, N9.d dVar) {
        super(2, dVar);
        this.f38136b = kVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f38136b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38135a;
        if (i7 == 0) {
            I4.d.u(obj);
            m mVarO = this.f38136b.o();
            this.f38135a = 1;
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
