package rb;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
public final class L extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4368e f37017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V f37018c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(InterfaceC4368e interfaceC4368e, V v10, N9.d dVar) {
        super(2, dVar);
        this.f37017b = interfaceC4368e;
        this.f37018c = v10;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new L(this.f37017b, this.f37018c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((L) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37016a;
        J9.A a3 = J9.A.f4453a;
        V v10 = this.f37018c;
        InterfaceC4368e interfaceC4368e = this.f37017b;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f37016a = 1;
            if (interfaceC4368e.collect(v10, this) == aVar) {
                return aVar;
            }
        } else if (i7 == 1) {
            I4.d.u(obj);
        } else if (i7 != 2) {
            if (i7 != 3 && i7 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        } else {
            I4.d.u(obj);
            this.f37016a = 3;
            if (interfaceC4368e.collect(v10, this) == aVar) {
                return aVar;
            }
        }
        return a3;
    }
}
