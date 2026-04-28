package vb;

import java.util.concurrent.Executor;
import ob.AbstractC4167w;
import ob.Y;
import tb.AbstractC4460A;
import tb.AbstractC4469g;

/* JADX INFO: renamed from: vb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC4544d extends Y implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorC4544d f38378a = new ExecutorC4544d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC4167w f38379b;

    static {
        l lVar = l.f38392a;
        int i7 = AbstractC4460A.f37641a;
        if (64 >= i7) {
            i7 = 64;
        }
        f38379b = AbstractC4167w.limitedParallelism$default(lVar, AbstractC4469g.k(i7, 0, 0, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        f38379b.dispatch(iVar, runnable);
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(N9.i iVar, Runnable runnable) {
        f38379b.dispatchYield(iVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(N9.j.f5971a, runnable);
    }

    @Override // ob.Y
    public final Executor l() {
        return this;
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        return l.f38392a.limitedParallelism(i7, str);
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return "Dispatchers.IO";
    }
}
