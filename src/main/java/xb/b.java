package xb;

import E4.r;
import J9.A;
import W9.q;
import h4.C3598c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ob.C4155k;
import ob.InterfaceC4153j;
import ob.J0;
import qb.C4292b;
import tb.y;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC4153j, J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4155k f38884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f38885b;

    public b(c cVar, C4155k c4155k) {
        this.f38885b = cVar;
        this.f38884a = c4155k;
    }

    @Override // ob.InterfaceC4153j
    public final G1.a b(Object obj, q qVar) {
        c cVar = this.f38885b;
        C4292b c4292b = new C4292b(3, cVar, this);
        G1.a aVarD = this.f38884a.D((A) obj, c4292b);
        if (aVarD != null) {
            c.f38886h.set(cVar, null);
        }
        return aVarD;
    }

    @Override // ob.J0
    public final void c(y yVar, int i7) {
        this.f38884a.c(yVar, i7);
    }

    @Override // N9.d
    public final N9.i getContext() {
        return this.f38884a.f35634e;
    }

    @Override // ob.InterfaceC4153j
    public final boolean isActive() {
        return this.f38884a.isActive();
    }

    @Override // ob.InterfaceC4153j
    public final void n(Object obj, q qVar) {
        A a3 = A.f4453a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f38886h;
        c cVar = this.f38885b;
        atomicReferenceFieldUpdater.set(cVar, null);
        r rVar = new r(10, cVar, this);
        C4155k c4155k = this.f38884a;
        c4155k.A(a3, c4155k.f35583c, new C3598c(rVar, 3));
    }

    @Override // ob.InterfaceC4153j
    public final void p(Object obj) {
        this.f38884a.p(obj);
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        this.f38884a.resumeWith(obj);
    }
}
