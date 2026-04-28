package dc;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3336g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3339j f31221b;

    public /* synthetic */ C3336g(InterfaceC3339j interfaceC3339j, int i7) {
        this.f31220a = i7;
        this.f31221b = interfaceC3339j;
    }

    private final void d() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        switch (this.f31220a) {
            case 0:
                return (int) Math.min(((C3337h) this.f31221b).f31223b, Integer.MAX_VALUE);
            default:
                D d9 = (D) this.f31221b;
                if (d9.f31186c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(d9.f31185b.f31223b, Integer.MAX_VALUE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f31220a) {
            case 0:
                break;
            default:
                ((D) this.f31221b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f31220a) {
            case 0:
                C3337h c3337h = (C3337h) this.f31221b;
                if (c3337h.f31223b > 0) {
                    return c3337h.readByte() & 255;
                }
                return -1;
            default:
                D d9 = (D) this.f31221b;
                if (d9.f31186c) {
                    throw new IOException("closed");
                }
                C3337h c3337h2 = d9.f31185b;
                if (c3337h2.f31223b == 0 && d9.f31184a.read(c3337h2, 8192L) == -1) {
                    return -1;
                }
                return c3337h2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.f31220a) {
            case 0:
                return ((C3337h) this.f31221b) + ".inputStream()";
            default:
                return ((D) this.f31221b) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] sink, int i7, int i9) throws IOException {
        switch (this.f31220a) {
            case 0:
                Intrinsics.checkNotNullParameter(sink, "sink");
                return ((C3337h) this.f31221b).read(sink, i7, i9);
            default:
                Intrinsics.checkNotNullParameter(sink, "data");
                D d9 = (D) this.f31221b;
                if (!d9.f31186c) {
                    P4.f.i(sink.length, i7, i9);
                    C3337h c3337h = d9.f31185b;
                    if (c3337h.f31223b == 0 && d9.f31184a.read(c3337h, 8192L) == -1) {
                        return -1;
                    }
                    return c3337h.read(sink, i7, i9);
                }
                throw new IOException("closed");
        }
    }
}
