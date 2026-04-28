package dc;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3335f implements H {
    @Override // dc.H
    public final void S(C3337h source, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j);
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() {
    }

    @Override // dc.H
    public final L timeout() {
        return L.f31200d;
    }
}
