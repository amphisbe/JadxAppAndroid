package tb;

import ob.AbstractC4167w;
import ob.C4155k;
import ob.E;
import ob.H;
import ob.O;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends AbstractC4167w implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f37685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4167w f37686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37687c;

    /* JADX WARN: Multi-variable type inference failed */
    public u(AbstractC4167w abstractC4167w, String str) {
        H h9 = abstractC4167w instanceof H ? (H) abstractC4167w : null;
        this.f37685a = h9 == null ? E.f35572a : h9;
        this.f37686b = abstractC4167w;
        this.f37687c = str;
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        this.f37686b.dispatch(iVar, runnable);
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(N9.i iVar, Runnable runnable) {
        this.f37686b.dispatchYield(iVar, runnable);
    }

    @Override // ob.H
    public final O e(long j, Runnable runnable, N9.i iVar) {
        return this.f37685a.e(j, runnable, iVar);
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        this.f37685a.f(j, c4155k);
    }

    @Override // ob.AbstractC4167w
    public final boolean isDispatchNeeded(N9.i iVar) {
        return this.f37686b.isDispatchNeeded(iVar);
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return this.f37687c;
    }
}
