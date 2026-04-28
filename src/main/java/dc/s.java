package dc;

import com.applovin.impl.N;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f31248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f31249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f31250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f31251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f31252e;

    public s(J source) {
        Intrinsics.checkNotNullParameter(source, "source");
        D d9 = new D(source);
        this.f31249b = d9;
        Inflater inflater = new Inflater(true);
        this.f31250c = inflater;
        this.f31251d = new t(d9, inflater);
        this.f31252e = new CRC32();
    }

    public static void a(int i7, int i9, String str) throws IOException {
        if (i9 != i7) {
            throw new IOException(N.m("%s: actual 0x%08x != expected 0x%08x", "format(this, *args)", 3, new Object[]{str, Integer.valueOf(i9), Integer.valueOf(i7)}));
        }
    }

    public final void c(C3337h c3337h, long j, long j9) {
        E e2 = c3337h.f31222a;
        Intrinsics.checkNotNull(e2);
        while (true) {
            int i7 = e2.f31189c;
            int i9 = e2.f31188b;
            if (j < i7 - i9) {
                break;
            }
            j -= (long) (i7 - i9);
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
        }
        while (j9 > 0) {
            int i10 = (int) (((long) e2.f31188b) + j);
            int iMin = (int) Math.min(e2.f31189c - i10, j9);
            this.f31252e.update(e2.f31187a, i10, iMin);
            j9 -= (long) iMin;
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f31251d.close();
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) throws IOException {
        D d9;
        C3337h c3337h;
        long j9;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b8 = this.f31248a;
        CRC32 crc32 = this.f31252e;
        D d10 = this.f31249b;
        if (b8 == 0) {
            d10.v(10L);
            C3337h c3337h2 = d10.f31185b;
            byte bO = c3337h2.o(3L);
            boolean z3 = ((bO >> 1) & 1) == 1;
            if (z3) {
                c(c3337h2, 0L, 10L);
            }
            a(8075, d10.readShort(), "ID1ID2");
            d10.skip(8L);
            if (((bO >> 2) & 1) == 1) {
                d10.v(2L);
                if (z3) {
                    c(c3337h2, 0L, 2L);
                }
                long jU = c3337h2.u() & 65535;
                d10.v(jU);
                if (z3) {
                    c(c3337h2, 0L, jU);
                    j9 = jU;
                } else {
                    j9 = jU;
                }
                d10.skip(j9);
            }
            if (((bO >> 3) & 1) == 1) {
                c3337h = c3337h2;
                long jE = d10.e((byte) 0, 0L, Long.MAX_VALUE);
                if (jE == -1) {
                    throw new EOFException();
                }
                if (z3) {
                    d9 = d10;
                    c(c3337h, 0L, jE + 1);
                } else {
                    d9 = d10;
                }
                d9.skip(jE + 1);
            } else {
                c3337h = c3337h2;
                d9 = d10;
            }
            if (((bO >> 4) & 1) == 1) {
                long jE2 = d9.e((byte) 0, 0L, Long.MAX_VALUE);
                if (jE2 == -1) {
                    throw new EOFException();
                }
                if (z3) {
                    c(c3337h, 0L, jE2 + 1);
                }
                d9.skip(jE2 + 1);
            }
            if (z3) {
                a(d9.n(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.f31248a = (byte) 1;
        } else {
            d9 = d10;
        }
        if (this.f31248a == 1) {
            long j10 = sink.f31223b;
            long j11 = this.f31251d.read(sink, j);
            if (j11 != -1) {
                c(sink, j10, j11);
                return j11;
            }
            this.f31248a = (byte) 2;
        }
        if (this.f31248a != 2) {
            return -1L;
        }
        a(d9.l(), (int) crc32.getValue(), "CRC");
        a(d9.l(), (int) this.f31250c.getBytesWritten(), "ISIZE");
        this.f31248a = (byte) 3;
        if (d9.d()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    @Override // dc.J
    public final L timeout() {
        return this.f31249b.f31184a.timeout();
    }
}
