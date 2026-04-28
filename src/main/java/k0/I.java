package k0;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes.dex */
public final class I extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P9.j f33592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public I(W9.p pVar, Object obj, N9.d dVar) {
        super(2, dVar);
        this.f33592b = (P9.j) pVar;
        this.f33593c = obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new I(this.f33592b, this.f33593c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [P9.j, W9.p] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33591a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f33591a = 1;
            obj = this.f33592b.invoke(this.f33593c, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }
}
