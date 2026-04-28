package tb;

import ob.AbstractC4167w;
import ob.C4155k;
import ob.H;
import ob.O;
import ob.r0;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends r0 implements H {
    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        m();
        throw null;
    }

    @Override // ob.H
    public final O e(long j, Runnable runnable, N9.i iVar) {
        m();
        throw null;
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        m();
        throw null;
    }

    @Override // ob.AbstractC4167w
    public final boolean isDispatchNeeded(N9.i iVar) {
        m();
        throw null;
    }

    @Override // ob.r0
    public final r0 l() {
        return this;
    }

    @Override // ob.r0, ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        m();
        throw null;
    }

    public final void m() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @Override // ob.r0, ob.AbstractC4167w
    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.f(']', "Dispatchers.Main[missing", "");
    }
}
