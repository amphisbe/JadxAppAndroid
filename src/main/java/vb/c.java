package Vb;

import H0.x;
import Pb.C;
import Pb.F;
import Pb.InterfaceC0610s;
import Pb.N;
import Tb.l;
import dc.C3337h;
import dc.D;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f8065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ca.b f8068g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Ca.b bVar, F url) {
        super(bVar);
        Intrinsics.checkNotNullParameter(url, "url");
        this.f8068g = bVar;
        this.f8065d = url;
        this.f8066e = -1L;
        this.f8067f = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8060b) {
            return;
        }
        if (this.f8067f && !Qb.c.g(this, TimeUnit.MILLISECONDS)) {
            ((l) this.f8068g.f1042e).k();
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
        if (!this.f8067f) {
            return -1L;
        }
        long j9 = this.f8066e;
        Ca.b bVar = this.f8068g;
        if (j9 == 0 || j9 == -1) {
            if (j9 != -1) {
                ((D) bVar.f1043f).p(Long.MAX_VALUE);
            }
            try {
                this.f8066e = ((D) bVar.f1043f).k();
                String string = u.s0(((D) bVar.f1043f).p(Long.MAX_VALUE)).toString();
                if (this.f8066e < 0 || (string.length() > 0 && !u.g0(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f8066e + string + '\"');
                }
                if (this.f8066e == 0) {
                    this.f8067f = false;
                    x xVar = (x) bVar.f1045h;
                    xVar.getClass();
                    C c5 = new C(0);
                    while (true) {
                        String strP = ((D) xVar.f3697b).p(xVar.f3696a);
                        xVar.f3696a -= (long) strP.length();
                        if (strP.length() == 0) {
                            break;
                        }
                        c5.b(strP);
                    }
                    bVar.f1039b = c5.e();
                    N n10 = (N) bVar.f1041d;
                    Intrinsics.checkNotNull(n10);
                    InterfaceC0610s interfaceC0610s = n10.j;
                    Pb.D d9 = (Pb.D) bVar.f1039b;
                    Intrinsics.checkNotNull(d9);
                    Ub.f.b(interfaceC0610s, this.f8065d, d9);
                    d();
                }
                if (!this.f8067f) {
                    return -1L;
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }
        long j10 = super.read(sink, Math.min(j, this.f8066e));
        if (j10 != -1) {
            this.f8066e -= j10;
            return j10;
        }
        ((l) bVar.f1042e).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        d();
        throw protocolException;
    }
}
