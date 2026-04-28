package dc;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3333d implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31211a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31213c;

    public C3333d(InputStream input, L timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f31212b = input;
        this.f31213c = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f31211a) {
            case 0:
                C3333d c3333d = (C3333d) this.f31213c;
                I i7 = (I) this.f31212b;
                i7.h();
                try {
                    c3333d.close();
                    if (i7.i()) {
                        throw i7.k(null);
                    }
                    return;
                } catch (IOException e2) {
                    if (!i7.i()) {
                        throw e2;
                    }
                    throw i7.k(e2);
                } finally {
                    i7.i();
                }
            default:
                ((InputStream) this.f31212b).close();
                return;
        }
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) throws IOException {
        switch (this.f31211a) {
            case 0:
                Intrinsics.checkNotNullParameter(sink, "sink");
                C3333d c3333d = (C3333d) this.f31213c;
                I i7 = (I) this.f31212b;
                i7.h();
                try {
                    long j9 = c3333d.read(sink, j);
                    if (i7.i()) {
                        throw i7.k(null);
                    }
                    return j9;
                } catch (IOException e2) {
                    if (i7.i()) {
                        throw i7.k(e2);
                    }
                    throw e2;
                } finally {
                    i7.i();
                }
            default:
                Intrinsics.checkNotNullParameter(sink, "sink");
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
                }
                try {
                    ((L) this.f31213c).f();
                    E eK = sink.K(1);
                    int i9 = ((InputStream) this.f31212b).read(eK.f31187a, eK.f31189c, (int) Math.min(j, 8192 - eK.f31189c));
                    if (i9 == -1) {
                        if (eK.f31188b == eK.f31189c) {
                            sink.f31222a = eK.a();
                            F.a(eK);
                        }
                        return -1L;
                    }
                    eK.f31189c += i9;
                    long j10 = i9;
                    sink.f31223b += j10;
                    return j10;
                } catch (AssertionError e10) {
                    if (U8.b.x(e10)) {
                        throw new IOException(e10);
                    }
                    throw e10;
                }
        }
    }

    @Override // dc.J
    public final L timeout() {
        switch (this.f31211a) {
            case 0:
                return (I) this.f31212b;
            default:
                return (L) this.f31213c;
        }
    }

    public final String toString() {
        switch (this.f31211a) {
            case 0:
                return "AsyncTimeout.source(" + ((C3333d) this.f31213c) + ')';
            default:
                return "source(" + ((InputStream) this.f31212b) + ')';
        }
    }

    public C3333d(I i7, C3333d c3333d) {
        this.f31212b = i7;
        this.f31213c = c3333d;
    }
}
