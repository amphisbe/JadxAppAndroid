package dc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f31200d = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f31202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f31203c;

    public L a() {
        this.f31201a = false;
        return this;
    }

    public L b() {
        this.f31203c = 0L;
        return this;
    }

    public long c() {
        if (this.f31201a) {
            return this.f31202b;
        }
        throw new IllegalStateException("No deadline");
    }

    public L d(long j) {
        this.f31201a = true;
        this.f31202b = j;
        return this;
    }

    public boolean e() {
        return this.f31201a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f31201a && this.f31202b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public L g(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "timeout < 0: ").toString());
        }
        this.f31203c = unit.toNanos(j);
        return this;
    }
}
