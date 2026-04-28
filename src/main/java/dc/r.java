package dc;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f31243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Deflater f31244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vb.e f31245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f31247e;

    public r(C3337h sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C c5 = new C(sink);
        this.f31243a = c5;
        Deflater deflater = new Deflater(-1, true);
        this.f31244b = deflater;
        this.f31245c = new Vb.e(c5, deflater);
        this.f31247e = new CRC32();
        C3337h c3337h = c5.f31182b;
        c3337h.Z(8075);
        c3337h.U(8);
        c3337h.U(0);
        c3337h.Y(0);
        c3337h.U(0);
        c3337h.U(0);
    }

    @Override // dc.H
    public final void S(C3337h source, long j) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return;
        }
        E e2 = source.f31222a;
        Intrinsics.checkNotNull(e2);
        long j9 = j;
        while (j9 > 0) {
            int iMin = (int) Math.min(j9, e2.f31189c - e2.f31188b);
            this.f31247e.update(e2.f31187a, e2.f31188b, iMin);
            j9 -= (long) iMin;
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
        }
        this.f31245c.S(source, j);
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int value;
        Deflater deflater = this.f31244b;
        C c5 = this.f31243a;
        if (this.f31246d) {
            return;
        }
        try {
            Vb.e eVar = this.f31245c;
            ((Deflater) eVar.f8074d).finish();
            eVar.a(false);
            value = (int) this.f31247e.getValue();
        } catch (Throwable th) {
            th = th;
        }
        if (c5.f31183c) {
            throw new IllegalStateException("closed");
        }
        int iE = P4.f.E(value);
        C3337h c3337h = c5.f31182b;
        c3337h.Y(iE);
        c5.h();
        int bytesRead = (int) deflater.getBytesRead();
        if (c5.f31183c) {
            throw new IllegalStateException("closed");
        }
        c3337h.Y(P4.f.E(bytesRead));
        c5.h();
        th = null;
        try {
            deflater.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            c5.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f31246d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() throws IOException {
        this.f31245c.flush();
    }

    @Override // dc.H
    public final L timeout() {
        return this.f31243a.f31181a.timeout();
    }
}
