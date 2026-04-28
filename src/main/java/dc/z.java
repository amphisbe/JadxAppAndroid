package dc;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f31264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f31265b;

    public z(OutputStream out, L timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f31264a = out;
        this.f31265b = timeout;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        P4.f.i(source.f31223b, 0L, j);
        while (j > 0) {
            this.f31265b.f();
            E e2 = source.f31222a;
            Intrinsics.checkNotNull(e2);
            int iMin = (int) Math.min(j, e2.f31189c - e2.f31188b);
            this.f31264a.write(e2.f31187a, e2.f31188b, iMin);
            int i7 = e2.f31188b + iMin;
            e2.f31188b = i7;
            long j9 = iMin;
            j -= j9;
            source.f31223b -= j9;
            if (i7 == e2.f31189c) {
                source.f31222a = e2.a();
                F.a(e2);
            }
        }
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f31264a.close();
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() throws IOException {
        this.f31264a.flush();
    }

    @Override // dc.H
    public final L timeout() {
        return this.f31265b;
    }

    public final String toString() {
        return "sink(" + this.f31264a + ')';
    }
}
