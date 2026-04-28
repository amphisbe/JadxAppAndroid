package dc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends L {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public L f31242e;

    public q(L delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f31242e = delegate;
    }

    @Override // dc.L
    public final L a() {
        return this.f31242e.a();
    }

    @Override // dc.L
    public final L b() {
        return this.f31242e.b();
    }

    @Override // dc.L
    public final long c() {
        return this.f31242e.c();
    }

    @Override // dc.L
    public final L d(long j) {
        return this.f31242e.d(j);
    }

    @Override // dc.L
    public final boolean e() {
        return this.f31242e.e();
    }

    @Override // dc.L
    public final void f() throws InterruptedIOException {
        this.f31242e.f();
    }

    @Override // dc.L
    public final L g(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f31242e.g(j, unit);
    }
}
