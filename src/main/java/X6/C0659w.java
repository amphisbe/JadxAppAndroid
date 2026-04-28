package X6;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: X6.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0659w extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f8474b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0659w(E e2, N9.d dVar) {
        super(2, dVar);
        this.f8474b = e2;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0659w(this.f8474b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0659w) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8473a;
        if (i7 == 0) {
            I4.d.u(obj);
            E e2 = this.f8474b;
            qc.c cVar = e2.f8336d;
            C0658v c0658v = new C0658v(e2, 0);
            this.f8473a = 1;
            if (cVar.collect(c0658v, this) == aVar) {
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
