package f4;

import ob.InterfaceC4131A;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3440F f31910b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C3440F c3440f, N9.d dVar) {
        super(2, dVar);
        this.f31910b = c3440f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new z(this.f31910b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31909a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31909a = 1;
            C4350b c4350b = C3440F.f31802S;
            if (this.f31910b.u(false, this) == aVar) {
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
