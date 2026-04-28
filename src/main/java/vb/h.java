package vb;

import java.util.concurrent.Executor;
import ob.Y;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorC4543c f38382a;

    public h(int i7, int i9, long j, String str) {
        this.f38382a = new ExecutorC4543c(i7, i9, j, str);
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        ExecutorC4543c.f(this.f38382a, runnable, false, 6);
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(N9.i iVar, Runnable runnable) {
        ExecutorC4543c.f(this.f38382a, runnable, true, 2);
    }

    @Override // ob.Y
    public final Executor l() {
        return this.f38382a;
    }
}
