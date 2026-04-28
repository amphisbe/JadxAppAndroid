package dc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f31241a;

    public o(H delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f31241a = delegate;
    }

    @Override // dc.H
    public void S(C3337h source, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f31241a.S(source, j);
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31241a.close();
    }

    @Override // dc.H, java.io.Flushable
    public void flush() {
        this.f31241a.flush();
    }

    @Override // dc.H
    public final L timeout() {
        return this.f31241a.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f31241a + ')';
    }
}
