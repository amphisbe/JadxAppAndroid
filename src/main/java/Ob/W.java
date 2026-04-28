package ob;

import K9.C0525i;
import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class W extends AbstractC4167w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35600d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0525i f35603c;

    public final void l(boolean z3) {
        long j = this.f35601a - (z3 ? 4294967296L : 1L);
        this.f35601a = j;
        if (j <= 0 && this.f35602b) {
            shutdown();
        }
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return str != null ? new tb.u(this, str) : this;
    }

    public final void m(K k) {
        C0525i c0525i = this.f35603c;
        if (c0525i == null) {
            c0525i = new C0525i();
            this.f35603c = c0525i;
        }
        c0525i.addLast(k);
    }

    public abstract Thread n();

    public final void p(boolean z3) {
        this.f35601a = (z3 ? 4294967296L : 1L) + this.f35601a;
        if (z3) {
            return;
        }
        this.f35602b = true;
    }

    public final boolean q() {
        return this.f35601a >= 4294967296L;
    }

    public abstract long s();

    public abstract void shutdown();

    public final boolean u() {
        C0525i c0525i = this.f35603c;
        if (c0525i == null) {
            return false;
        }
        K k = (K) (c0525i.isEmpty() ? null : c0525i.removeFirst());
        if (k == null) {
            return false;
        }
        k.run();
        return true;
    }

    public void w(long j, T t10) {
        RunnableC4134D.f35569h.P(j, t10);
    }
}
