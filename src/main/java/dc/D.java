package dc;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes4.dex */
public final class D implements InterfaceC3339j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f31184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f31185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31186c;

    public D(J source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f31184a = source;
        this.f31185b = new C3337h();
    }

    @Override // dc.InterfaceC3339j
    public final byte[] D() {
        J j = this.f31184a;
        C3337h c3337h = this.f31185b;
        c3337h.B(j);
        return c3337h.s(c3337h.f31223b);
    }

    @Override // dc.InterfaceC3339j
    public final String J(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        J j = this.f31184a;
        C3337h c3337h = this.f31185b;
        c3337h.B(j);
        return c3337h.J(charset);
    }

    @Override // dc.InterfaceC3339j
    public final int L(y options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            C3337h c3337h = this.f31185b;
            int iB = ec.a.b(c3337h, options, true);
            if (iB != -2) {
                if (iB != -1) {
                    c3337h.skip(options.f31262a[iB].d());
                    return iB;
                }
            } else if (this.f31184a.read(c3337h, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // dc.InterfaceC3339j
    public final C3340k M() {
        J j = this.f31184a;
        C3337h c3337h = this.f31185b;
        c3337h.B(j);
        return c3337h.x(c3337h.f31223b);
    }

    @Override // dc.InterfaceC3339j
    public final boolean N(long j, C3340k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int length = bytes.f31225a.length;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || length < 0 || bytes.f31225a.length < length) {
            return false;
        }
        for (int i7 = 0; i7 < length; i7++) {
            long j9 = ((long) i7) + j;
            if (!r(1 + j9) || this.f31185b.o(j9) != bytes.f31225a[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // dc.InterfaceC3339j
    public final InputStream V() {
        return new C3336g(this, 1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f31186c) {
            return;
        }
        this.f31186c = true;
        this.f31184a.close();
        this.f31185b.k();
    }

    public final boolean d() {
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        C3337h c3337h = this.f31185b;
        return c3337h.n() && this.f31184a.read(c3337h, 8192L) == -1;
    }

    public final long e(byte b8, long j, long j9) {
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (0 > j9) {
            throw new IllegalArgumentException(Z1.a.f(j9, "fromIndex=0 toIndex=").toString());
        }
        while (jMax < j9) {
            C3337h c3337h = this.f31185b;
            long jP = c3337h.p(b8, jMax, j9);
            if (jP != -1) {
                return jP;
            }
            long j10 = c3337h.f31223b;
            if (j10 >= j9 || this.f31184a.read(c3337h, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j10);
        }
        return -1L;
    }

    public final long h() {
        C3337h c3337h;
        boolean z3;
        byte bO;
        v(1L);
        long j = 0;
        while (true) {
            long j9 = j + 1;
            boolean zR = r(j9);
            c3337h = this.f31185b;
            if (!zR) {
                break;
            }
            bO = c3337h.o(j);
            if ((bO < 48 || bO > 57) && !(j == 0 && bO == 45)) {
                break;
            }
            j = j9;
        }
        if (j == 0) {
            StringBuilder sb2 = new StringBuilder("Expected a digit or '-' but was 0x");
            AbstractC3777b.g(16);
            AbstractC3777b.g(16);
            String string = Integer.toString(bO, 16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        if (c3337h.f31223b == 0) {
            throw new EOFException();
        }
        int i7 = 0;
        boolean z7 = false;
        long j10 = 0;
        long j11 = -7;
        boolean z10 = false;
        do {
            E e2 = c3337h.f31222a;
            Intrinsics.checkNotNull(e2);
            byte[] bArr = e2.f31187a;
            int i9 = e2.f31188b;
            int i10 = e2.f31189c;
            while (i9 < i10) {
                byte b8 = bArr[i9];
                if (b8 >= 48 && b8 <= 57) {
                    int i11 = 48 - b8;
                    if (j10 >= -922337203685477580L) {
                        z3 = z10;
                        if (j10 != -922337203685477580L || i11 >= j11) {
                            j10 = (j10 * 10) + ((long) i11);
                        }
                    }
                    C3337h c3337h2 = new C3337h();
                    c3337h2.W(j10);
                    c3337h2.U(b8);
                    if (!z7) {
                        c3337h2.readByte();
                    }
                    throw new NumberFormatException("Number too large: ".concat(c3337h2.y()));
                }
                z3 = z10;
                if (b8 != 45 || i7 != 0) {
                    z10 = true;
                    break;
                }
                j11--;
                z7 = true;
                i9++;
                i7++;
                z10 = z3;
            }
            if (i9 == i10) {
                c3337h.f31222a = e2.a();
                F.a(e2);
            } else {
                e2.f31188b = i9;
            }
            if (z10) {
                break;
            }
        } while (c3337h.f31222a != null);
        long j12 = c3337h.f31223b - ((long) i7);
        c3337h.f31223b = j12;
        if (i7 >= (z7 ? 2 : 1)) {
            return z7 ? j10 : -j10;
        }
        if (j12 == 0) {
            throw new EOFException();
        }
        StringBuilder sbC = AbstractC4428f.c(z7 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
        sbC.append(P4.f.K(c3337h.o(0L)));
        throw new NumberFormatException(sbC.toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f31186c;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e6 A[EDGE_INSN: B:70:0x00e6->B:58:0x00e6 BREAK  A[LOOP:1: B:26:0x0064->B:72:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long k() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.D.k():long");
    }

    public final int l() throws EOFException {
        v(4L);
        return P4.f.E(this.f31185b.readInt());
    }

    public final long m() throws EOFException {
        long j;
        v(8L);
        C3337h c3337h = this.f31185b;
        if (c3337h.f31223b < 8) {
            throw new EOFException();
        }
        E e2 = c3337h.f31222a;
        Intrinsics.checkNotNull(e2);
        int i7 = e2.f31188b;
        int i9 = e2.f31189c;
        if (i9 - i7 < 8) {
            j = ((((long) c3337h.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) c3337h.readInt()));
        } else {
            byte[] bArr = e2.f31187a;
            int i10 = i7 + 7;
            long j9 = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
            int i11 = i7 + 8;
            long j10 = j9 | (((long) bArr[i10]) & 255);
            c3337h.f31223b -= 8;
            if (i11 == i9) {
                c3337h.f31222a = e2.a();
                F.a(e2);
            } else {
                e2.f31188b = i11;
            }
            j = j10;
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short n() throws EOFException {
        v(2L);
        return this.f31185b.u();
    }

    public final String o(long j) throws EOFException {
        v(j);
        C3337h c3337h = this.f31185b;
        c3337h.getClass();
        return c3337h.w(j, AbstractC3930a.f34522a);
    }

    public final String p(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "limit < 0: ").toString());
        }
        long j9 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jE = e((byte) 10, 0L, j9);
        C3337h c3337h = this.f31185b;
        if (jE != -1) {
            return ec.a.a(c3337h, jE);
        }
        if (j9 < Long.MAX_VALUE && r(j9) && c3337h.o(j9 - 1) == 13 && r(1 + j9) && c3337h.o(j9) == 10) {
            return ec.a.a(c3337h, j9);
        }
        C3337h c3337h2 = new C3337h();
        c3337h.m(c3337h2, 0L, Math.min(32, c3337h.f31223b));
        throw new EOFException("\\n not found: limit=" + Math.min(c3337h.f31223b, j) + " content=" + c3337h2.x(c3337h2.f31223b).e() + (char) 8230);
    }

    @Override // dc.InterfaceC3339j
    public final boolean r(long j) {
        C3337h c3337h;
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        do {
            c3337h = this.f31185b;
            if (c3337h.f31223b >= j) {
                return true;
            }
        } while (this.f31184a.read(c3337h, 8192L) != -1);
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C3337h c3337h = this.f31185b;
        if (c3337h.f31223b == 0 && this.f31184a.read(c3337h, 8192L) == -1) {
            return -1;
        }
        return c3337h.read(sink);
    }

    @Override // dc.InterfaceC3339j
    public final byte readByte() throws EOFException {
        v(1L);
        return this.f31185b.readByte();
    }

    @Override // dc.InterfaceC3339j
    public final int readInt() throws EOFException {
        v(4L);
        return this.f31185b.readInt();
    }

    @Override // dc.InterfaceC3339j
    public final short readShort() throws EOFException {
        v(2L);
        return this.f31185b.readShort();
    }

    @Override // dc.InterfaceC3339j
    public final void skip(long j) throws EOFException {
        if (this.f31186c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            C3337h c3337h = this.f31185b;
            if (c3337h.f31223b == 0 && this.f31184a.read(c3337h, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c3337h.f31223b);
            c3337h.skip(jMin);
            j -= jMin;
        }
    }

    @Override // dc.InterfaceC3339j
    public final long t(InterfaceC3338i sink) {
        C3337h c3337h;
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j = 0;
        while (true) {
            c3337h = this.f31185b;
            if (this.f31184a.read(c3337h, 8192L) == -1) {
                break;
            }
            long jL = c3337h.l();
            if (jL > 0) {
                j += jL;
                sink.S(c3337h, jL);
            }
        }
        long j9 = c3337h.f31223b;
        if (j9 <= 0) {
            return j;
        }
        long j10 = j + j9;
        sink.S(c3337h, j9);
        return j10;
    }

    @Override // dc.J
    public final L timeout() {
        return this.f31184a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f31184a + ')';
    }

    @Override // dc.InterfaceC3339j
    public final void v(long j) throws EOFException {
        if (!r(j)) {
            throw new EOFException();
        }
    }

    @Override // dc.InterfaceC3339j
    public final C3340k x(long j) throws EOFException {
        v(j);
        return this.f31185b.x(j);
    }

    @Override // dc.InterfaceC3339j
    public final C3337h z() {
        return this.f31185b;
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j >= 0) {
            if (!this.f31186c) {
                C3337h c3337h = this.f31185b;
                if (c3337h.f31223b == 0 && this.f31184a.read(c3337h, 8192L) == -1) {
                    return -1L;
                }
                return c3337h.read(sink, Math.min(j, c3337h.f31223b));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
    }
}
