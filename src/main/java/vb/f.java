package Vb;

import dc.C3337h;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8075d;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8060b) {
            return;
        }
        if (!this.f8075d) {
            d();
        }
        this.f8060b = true;
    }

    @Override // Vb.a, dc.J
    public final long read(C3337h sink, long j) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        if (this.f8060b) {
            throw new IllegalStateException("closed");
        }
        if (this.f8075d) {
            return -1L;
        }
        long j9 = super.read(sink, j);
        if (j9 != -1) {
            return j9;
        }
        this.f8075d = true;
        d();
        return -1L;
    }
}
