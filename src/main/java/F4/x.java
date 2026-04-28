package f4;

import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3440F f31906b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(C3440F c3440f, N9.d dVar) {
        super(2, dVar);
        this.f31906b = c3440f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new x(this.f31906b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31905a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31905a = 1;
            if (AbstractC4133C.k(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        C4350b c4350b = C3440F.f31802S;
        this.f31906b.getClass();
        return J9.A.f4453a;
    }
}
