package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P9.j f2137b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public B(W9.l lVar, N9.d dVar) {
        super(1, dVar);
        this.f2137b = (P9.j) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.l] */
    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new B(this.f2137b, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((B) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [P9.j, W9.l] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2136a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f2136a = 1;
            obj = this.f2137b.invoke(this);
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
