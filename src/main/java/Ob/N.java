package ob;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class N implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f35589a;

    public N(ScheduledFuture scheduledFuture) {
        this.f35589a = scheduledFuture;
    }

    @Override // ob.O
    public final void dispose() {
        this.f35589a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f35589a + ']';
    }
}
