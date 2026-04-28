package vb;

import ob.AbstractC4167w;
import tb.AbstractC4469g;
import tb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends AbstractC4167w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f38392a = new l();

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        C4545e.f38380b.f38382a.e(runnable, true, false);
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(N9.i iVar, Runnable runnable) {
        C4545e.f38380b.f38382a.e(runnable, true, true);
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return i7 >= k.f38389d ? str != null ? new u(this, str) : this : super.limitedParallelism(i7, str);
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return "Dispatchers.IO";
    }
}
