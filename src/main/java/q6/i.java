package q6;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import s.AbstractC4395g;
import s.C4389a;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC4395g implements ScheduledFuture {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture f36376h;

    public i(h hVar) {
        this.f36376h = hVar.a(new o7.h(this, 3));
    }

    @Override // s.AbstractC4395g
    public final void b() {
        ScheduledFuture scheduledFuture = this.f36376h;
        Object obj = this.f37186a;
        scheduledFuture.cancel((obj instanceof C4389a) && ((C4389a) obj).f37167a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f36376h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f36376h.getDelay(timeUnit);
    }
}
