package zb;

import N9.i;
import ob.AbstractC4167w;
import ob.C4155k;
import ob.E;
import ob.H;
import ob.O;
import ob.r0;

/* JADX INFO: renamed from: zb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4757d extends r0 implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4756c f39957a;

    public C4757d(r0 r0Var) {
        this.f39957a = new C4756c(r0Var);
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(i iVar, Runnable runnable) {
        ((AbstractC4167w) this.f39957a.a()).dispatch(iVar, runnable);
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(i iVar, Runnable runnable) {
        ((AbstractC4167w) this.f39957a.a()).dispatchYield(iVar, runnable);
    }

    @Override // ob.H
    public final O e(long j, Runnable runnable, i iVar) {
        Object objA = this.f39957a.a();
        H h9 = objA instanceof H ? (H) objA : null;
        if (h9 == null) {
            h9 = E.f35572a;
        }
        return h9.e(j, runnable, iVar);
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        Object objA = this.f39957a.a();
        H h9 = objA instanceof H ? (H) objA : null;
        if (h9 == null) {
            h9 = E.f35572a;
        }
        h9.f(j, c4155k);
    }

    @Override // ob.AbstractC4167w
    public final boolean isDispatchNeeded(i iVar) {
        return ((AbstractC4167w) this.f39957a.a()).isDispatchNeeded(iVar);
    }

    @Override // ob.r0
    public final r0 l() {
        r0 r0VarL;
        Object objA = this.f39957a.a();
        r0 r0Var = objA instanceof r0 ? (r0) objA : null;
        return (r0Var == null || (r0VarL = r0Var.l()) == null) ? this : r0VarL;
    }
}
