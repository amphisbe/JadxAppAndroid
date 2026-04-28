package vb;

import com.applovin.impl.N;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f38385c;

    public j(Runnable runnable, long j, boolean z3) {
        super(j, z3);
        this.f38385c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38385c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f38385c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(AbstractC4133C.p(runnable));
        sb2.append(", ");
        sb2.append(this.f38383a);
        sb2.append(", ");
        return N.n(sb2, this.f38384b ? "Blocking" : "Non-blocking", ']');
    }
}
