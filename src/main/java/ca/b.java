package Ca;

import H0.x;
import Pb.F;
import Pb.N;
import Pb.O;
import Pb.Q;
import Pb.V;
import Pb.W;
import Pb.X;
import Tb.l;
import Ub.f;
import Ub.h;
import dc.C;
import dc.D;
import dc.H;
import dc.J;
import dc.K;
import dc.L;
import dc.q;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Ub.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1038a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1045h;

    public /* synthetic */ b() {
    }

    public static final void i(b bVar, q qVar) {
        bVar.getClass();
        L l9 = qVar.f31242e;
        K delegate = L.f31200d;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        qVar.f31242e = delegate;
        l9.a();
        l9.b();
    }

    @Override // Ub.e
    public void a() {
        ((C) this.f1044g).flush();
    }

    @Override // Ub.e
    public l b() {
        return (l) this.f1042e;
    }

    @Override // Ub.e
    public void c(Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Proxy.Type proxyType = ((l) this.f1042e).f7664b.f6561b.type();
        Intrinsics.checkNotNullExpressionValue(proxyType, "connection.route().proxy.type()");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f6505b);
        sb2.append(' ');
        F url = request.f6504a;
        if (url.j || proxyType != Proxy.Type.HTTP) {
            Intrinsics.checkNotNullParameter(url, "url");
            String strB = url.b();
            String strD = url.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb2.append(strB);
        } else {
            sb2.append(url);
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        l(request.f6506c, string);
    }

    @Override // Ub.e
    public void cancel() {
        Socket socket = ((l) this.f1042e).f7665c;
        if (socket != null) {
            Qb.c.d(socket);
        }
    }

    @Override // Ub.e
    public long d(X response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!f.a(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(X.f(response, "Transfer-Encoding"))) {
            return -1L;
        }
        return Qb.c.j(response);
    }

    @Override // Ub.e
    public J e(X response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!f.a(response)) {
            return k(0L);
        }
        if ("chunked".equalsIgnoreCase(X.f(response, "Transfer-Encoding"))) {
            F f5 = response.f6528a.f6504a;
            if (this.f1040c == 4) {
                this.f1040c = 5;
                return new Vb.c(this, f5);
            }
            throw new IllegalStateException(("state: " + this.f1040c).toString());
        }
        long j = Qb.c.j(response);
        if (j != -1) {
            return k(j);
        }
        if (this.f1040c == 4) {
            this.f1040c = 5;
            ((l) this.f1042e).k();
            return new Vb.f(this);
        }
        throw new IllegalStateException(("state: " + this.f1040c).toString());
    }

    @Override // Ub.e
    public W f(boolean z3) throws IOException {
        x xVar = (x) this.f1045h;
        int i7 = this.f1040c;
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new IllegalStateException(("state: " + this.f1040c).toString());
        }
        try {
            String strP = ((D) xVar.f3697b).p(xVar.f3696a);
            xVar.f3696a -= (long) strP.length();
            h hVarX = M4.l.x(strP);
            int i9 = hVarX.f7897b;
            W w9 = new W();
            O protocol = hVarX.f7896a;
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            w9.f6518b = protocol;
            w9.f6519c = i9;
            String message = hVarX.f7898c;
            Intrinsics.checkNotNullParameter(message, "message");
            w9.f6520d = message;
            Pb.C c5 = new Pb.C(0);
            while (true) {
                String strP2 = ((D) xVar.f3697b).p(xVar.f3696a);
                xVar.f3696a -= (long) strP2.length();
                if (strP2.length() == 0) {
                    break;
                }
                c5.b(strP2);
            }
            w9.c(c5.e());
            if (z3 && i9 == 100) {
                return null;
            }
            if (i9 == 100) {
                this.f1040c = 3;
                return w9;
            }
            if (102 > i9 || i9 >= 200) {
                this.f1040c = 4;
                return w9;
            }
            this.f1040c = 3;
            return w9;
        } catch (EOFException e2) {
            throw new IOException(Z1.a.l("unexpected end of stream on ", ((l) this.f1042e).f7664b.f6560a.f6555h.h()), e2);
        }
    }

    @Override // Ub.e
    public void g() {
        ((C) this.f1044g).flush();
    }

    @Override // Ub.e
    public H h(Q request, long j) throws ProtocolException {
        Intrinsics.checkNotNullParameter(request, "request");
        V v10 = request.f6507d;
        if (v10 != null && v10.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(request.b("Transfer-Encoding"))) {
            if (this.f1040c == 1) {
                this.f1040c = 2;
                return new Vb.b(this);
            }
            throw new IllegalStateException(("state: " + this.f1040c).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f1040c == 1) {
            this.f1040c = 2;
            return new Vb.e(this);
        }
        throw new IllegalStateException(("state: " + this.f1040c).toString());
    }

    public Q6.a j() {
        String strM = this.f1040c == 0 ? " registrationStatus" : "";
        if (((Long) this.f1043f) == null) {
            strM = strM.concat(" expiresInSecs");
        }
        if (((Long) this.f1044g) == null) {
            strM = AbstractC3879d.m(strM, " tokenCreationEpochInSecs");
        }
        if (!strM.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }
        return new Q6.a((String) this.f1039b, this.f1040c, ((Long) this.f1043f).longValue(), (String) this.f1041d, (String) this.f1042e, (String) this.f1045h, ((Long) this.f1044g).longValue());
    }

    public Vb.d k(long j) {
        if (this.f1040c == 4) {
            this.f1040c = 5;
            return new Vb.d(this, j);
        }
        throw new IllegalStateException(("state: " + this.f1040c).toString());
    }

    public void l(Pb.D headers, String requestLine) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        if (this.f1040c != 0) {
            throw new IllegalStateException(("state: " + this.f1040c).toString());
        }
        C c5 = (C) this.f1044g;
        c5.A(requestLine);
        c5.A("\r\n");
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            c5.A(headers.g(i7));
            c5.A(": ");
            c5.A(headers.j(i7));
            c5.A("\r\n");
        }
        c5.A("\r\n");
        this.f1040c = 1;
    }

    public String toString() {
        switch (this.f1038a) {
            case 0:
                return ((a) this.f1041d) + " version=" + ((Ha.f) this.f1042e);
            default:
                return super.toString();
        }
    }

    public b(a kind, Ha.f metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i7) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f1041d = kind;
        this.f1042e = metadataVersion;
        this.f1043f = strArr;
        this.f1044g = strArr2;
        this.f1045h = strArr3;
        this.f1039b = str;
        this.f1040c = i7;
    }

    public b(N n10, l connection, D source, C sink) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f1041d = n10;
        this.f1042e = connection;
        this.f1043f = source;
        this.f1044g = sink;
        Intrinsics.checkNotNullParameter(source, "source");
        x xVar = new x();
        xVar.f3697b = source;
        xVar.f3696a = 262144L;
        this.f1045h = xVar;
    }
}
