package C1;

import n3.CallableC4013a;
import ob.C4155k;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: C1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0358d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CallableC4013a f753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4155k f754b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0358d(CallableC4013a callableC4013a, C4155k c4155k, N9.d dVar) {
        super(2, dVar);
        this.f753a = callableC4013a;
        this.f754b = c4155k;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0358d(this.f753a, this.f754b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C0358d c0358d = (C0358d) create((InterfaceC4131A) obj, (N9.d) obj2);
        J9.A a3 = J9.A.f4453a;
        c0358d.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        C4155k c4155k = this.f754b;
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        try {
            c4155k.resumeWith(this.f753a.call());
        } catch (Throwable th) {
            c4155k.resumeWith(I4.d.e(th));
        }
        return J9.A.f4453a;
    }
}
