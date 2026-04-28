package m4;

import J9.A;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3914e extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3917h f34491a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3914e(C3917h c3917h, N9.d dVar) {
        super(2, dVar);
        this.f34491a = c3917h;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3914e(this.f34491a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3914e c3914e = (C3914e) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3914e.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        this.f34491a.f34492a.onBackPressed();
        return A.f4453a;
    }
}
