package m4;

import J9.A;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3910a extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3917h f34482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34483b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3910a(C3917h c3917h, String str, N9.d dVar) {
        super(2, dVar);
        this.f34482a = c3917h;
        this.f34483b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3910a(this.f34482a, this.f34483b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3910a c3910a = (C3910a) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3910a.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        this.f34482a.a(V3.b.a(), this.f34483b);
        return A.f4453a;
    }
}
