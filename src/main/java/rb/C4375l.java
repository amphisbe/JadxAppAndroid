package rb;

import X6.C0658v;

/* JADX INFO: renamed from: rb.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4375l extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f37109c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4375l(c0 c0Var, N9.d dVar) {
        super(2, dVar);
        this.f37109c = c0Var;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4375l c4375l = new C4375l(this.f37109c, dVar);
        c4375l.f37108b = obj;
        return c4375l;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4375l) create((qb.x) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37107a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            return J9.A.f4453a;
        }
        I4.d.u(obj);
        C0658v c0658v = new C0658v((qb.x) this.f37108b, 1);
        this.f37107a = 1;
        this.f37109c.collect(c0658v, this);
        return aVar;
    }
}
