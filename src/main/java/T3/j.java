package T3;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8.f f7533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P9.j f7534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(t8.f fVar, W9.q qVar, N9.d dVar) {
        super(2, dVar);
        this.f7533c = fVar;
        this.f7534d = (P9.j) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.q] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        j jVar = new j(this.f7533c, this.f7534d, dVar);
        jVar.f7532b = obj;
        return jVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [P9.j, W9.q] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f7531a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f7532b;
            t8.f fVar = this.f7533c;
            fVar.q();
            this.f7531a = 1;
            if (this.f7534d.invoke(interfaceC4131A, fVar, this) == aVar) {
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
