package ob;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class L implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4167w f35586a;

    public L(AbstractC4167w abstractC4167w) {
        this.f35586a = abstractC4167w;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        N9.j jVar = N9.j.f5971a;
        AbstractC4167w abstractC4167w = this.f35586a;
        if (abstractC4167w.isDispatchNeeded(jVar)) {
            abstractC4167w.dispatch(jVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f35586a.toString();
    }
}
