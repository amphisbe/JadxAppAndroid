package Vb;

import Tb.l;
import dc.C3337h;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ca.b f8070e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ca.b bVar, long j) {
        super(bVar);
        this.f8070e = bVar;
        this.f8069d = j;
        if (j == 0) {
            d();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8060b) {
            return;
        }
        if (this.f8069d != 0 && !Qb.c.g(this, TimeUnit.MILLISECONDS)) {
            ((l) this.f8070e.f1042e).k();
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
        long j9 = this.f8069d;
        if (j9 == 0) {
            return -1L;
        }
        long j10 = super.read(sink, Math.min(j9, j));
        if (j10 == -1) {
            ((l) this.f8070e.f1042e).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            d();
            throw protocolException;
        }
        long j11 = this.f8069d - j10;
        this.f8069d = j11;
        if (j11 == 0) {
            d();
        }
        return j10;
    }
}
