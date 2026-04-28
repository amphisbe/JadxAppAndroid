package rb;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: rb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4371h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4368e f37094b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4371h(InterfaceC4368e interfaceC4368e, N9.d dVar) {
        super(2, dVar);
        this.f37094b = interfaceC4368e;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4371h(this.f37094b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4371h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37093a;
        J9.A a3 = J9.A.f4453a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f37093a = 1;
            Object objCollect = this.f37094b.collect(sb.r.f37340a, this);
            if (objCollect != aVar) {
                objCollect = a3;
            }
            if (objCollect == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return a3;
    }
}
