package k0;

/* JADX INFO: renamed from: k0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3741g extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3738d f33621b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3741g(InterfaceC3738d interfaceC3738d, N9.d dVar) {
        super(1, dVar);
        this.f33621b = interfaceC3738d;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new C3741g(this.f33621b, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((C3741g) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33620a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f33620a = 1;
            if (this.f33621b.cleanUp(this) == aVar) {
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
