package p2;

import J9.A;
import androidx.view.Lifecycle;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes.dex */
public final class r extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f35923a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, N9.d dVar) {
        super(2, dVar);
        this.f35923a = sVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new r(this.f35923a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        rVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        s sVar = this.f35923a;
        q qVar = sVar.f35927d;
        if (qVar != null) {
            qVar.f35922e.a(null);
            Lifecycle lifecycle = qVar.f35921d;
            r2.a aVar2 = qVar.f35920c;
            if (aVar2 != null) {
                lifecycle.removeObserver(aVar2);
            }
            lifecycle.removeObserver(qVar);
        }
        sVar.f35927d = null;
        return A.f4453a;
    }
}
