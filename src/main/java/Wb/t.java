package Wb;

import com.applovin.impl.N;
import dc.C3337h;
import dc.C3340k;
import dc.InterfaceC3339j;
import dc.J;
import dc.L;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3339j f8238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8243f;

    public t(InterfaceC3339j source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f8238a = source;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) throws IOException {
        int i7;
        int i9;
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            int i10 = this.f8242e;
            InterfaceC3339j interfaceC3339j = this.f8238a;
            if (i10 != 0) {
                long j9 = interfaceC3339j.read(sink, Math.min(j, i10));
                if (j9 == -1) {
                    return -1L;
                }
                this.f8242e -= (int) j9;
                return j9;
            }
            interfaceC3339j.skip(this.f8243f);
            this.f8243f = 0;
            if ((this.f8240c & 4) != 0) {
                return -1L;
            }
            i7 = this.f8241d;
            int iS = Qb.c.s(interfaceC3339j);
            this.f8242e = iS;
            this.f8239b = iS;
            int i11 = interfaceC3339j.readByte() & 255;
            this.f8240c = interfaceC3339j.readByte() & 255;
            Logger logger = u.f8244d;
            if (logger.isLoggable(Level.FINE)) {
                C3340k c3340k = g.f8178a;
                logger.fine(g.a(this.f8241d, this.f8239b, i11, this.f8240c, true));
            }
            i9 = interfaceC3339j.readInt() & Integer.MAX_VALUE;
            this.f8241d = i9;
            if (i11 != 9) {
                throw new IOException(N.i(i11, " != TYPE_CONTINUATION"));
            }
        } while (i9 == i7);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // dc.J
    public final L timeout() {
        return this.f8238a.timeout();
    }
}
