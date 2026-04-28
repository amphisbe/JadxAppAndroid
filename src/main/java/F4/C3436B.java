package f4;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3436B extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3440F f31796b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3436B(C3440F c3440f, N9.d dVar) {
        super(2, dVar);
        this.f31796b = c3440f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3436B(this.f31796b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3436B) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31795a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31795a = 1;
            if (this.f31796b.u(true, this) == aVar) {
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
