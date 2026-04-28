package C1;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: C1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0356b extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.j f749a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356b(J4.j jVar, N9.d dVar) {
        super(2, dVar);
        this.f749a = jVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0356b(this.f749a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0356b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        return this.f749a.call();
    }
}
