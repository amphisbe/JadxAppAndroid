package Tb;

import K9.t;
import Pb.AbstractC0616y;
import Pb.B;
import Pb.C0593a;
import Pb.C0604l;
import Pb.C0608p;
import Pb.F;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0607o;
import Pb.N;
import Pb.O;
import Pb.P;
import Pb.Q;
import Pb.W;
import Pb.X;
import Pb.Z;
import Pb.c0;
import Wb.EnumC0635b;
import Wb.q;
import Wb.r;
import Wb.y;
import Wb.z;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.Command;
import dc.C;
import dc.D;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Wb.i implements InterfaceC0607o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f7664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f7665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f7666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B f7667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O f7668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f7669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f7670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C f7671i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f7676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7677q;

    public l(m connectionPool, c0 route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.f7664b = route;
        this.f7675o = 1;
        this.f7676p = new ArrayList();
        this.f7677q = Long.MAX_VALUE;
    }

    public static void d(N client, c0 failedRoute, IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.f6561b.type() != Proxy.Type.DIRECT) {
            C0593a c0593a = failedRoute.f6560a;
            c0593a.f6554g.connectFailed(c0593a.f6555h.i(), failedRoute.f6561b.address(), failure);
        }
        V6.c cVar = client.f6466B;
        synchronized (cVar) {
            Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
            ((LinkedHashSet) cVar.f7952b).add(failedRoute);
        }
    }

    @Override // Wb.i
    public final synchronized void a(q connection, Wb.C settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.f7675o = (settings.f8140a & 16) != 0 ? settings.f8141b[4] : Integer.MAX_VALUE;
    }

    @Override // Wb.i
    public final void b(y stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.c(EnumC0635b.REFUSED_STREAM, null);
    }

    public final void c(int i7, int i9, int i10, boolean z3, InterfaceC0602j call, AbstractC0616y eventListener) throws Throwable {
        c0 c0Var;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        if (this.f7668f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f7664b.f6560a.j;
        b bVar = new b(list);
        C0593a c0593a = this.f7664b.f6560a;
        if (c0593a.f6550c == null) {
            if (!list.contains(C0608p.f6624g)) {
                throw new n(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f7664b.f6560a.f6555h.f6416d;
            Yb.n nVar = Yb.n.f8716a;
            if (!Yb.n.f8716a.h(str)) {
                throw new n(new UnknownServiceException(AbstractC4549a.g("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c0593a.f6556i.contains(O.H2_PRIOR_KNOWLEDGE)) {
            throw new n(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        n nVar2 = null;
        do {
            try {
                c0 c0Var2 = this.f7664b;
                if (c0Var2.f6560a.f6550c != null && c0Var2.f6561b.type() == Proxy.Type.HTTP) {
                    f(i7, i9, i10, call, eventListener);
                    if (this.f7665c == null) {
                        c0Var = this.f7664b;
                        if (c0Var.f6560a.f6550c == null && c0Var.f6561b.type() == Proxy.Type.HTTP && this.f7665c == null) {
                            throw new n(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.f7677q = System.nanoTime();
                        return;
                    }
                } else {
                    try {
                        e(i7, i9, call, eventListener);
                    } catch (IOException e2) {
                        e = e2;
                        Socket socket = this.f7666d;
                        if (socket != null) {
                            Qb.c.d(socket);
                        }
                        Socket socket2 = this.f7665c;
                        if (socket2 != null) {
                            Qb.c.d(socket2);
                        }
                        this.f7666d = null;
                        this.f7665c = null;
                        this.f7670h = null;
                        this.f7671i = null;
                        this.f7667e = null;
                        this.f7668f = null;
                        this.f7669g = null;
                        this.f7675o = 1;
                        c0 c0Var3 = this.f7664b;
                        eventListener.connectFailed(call, c0Var3.f6562c, c0Var3.f6561b, null, e);
                        if (nVar2 == null) {
                            nVar2 = new n(e);
                        } else {
                            Intrinsics.checkNotNullParameter(e, "e");
                            u0.b(nVar2.f7682a, e);
                            nVar2.f7683b = e;
                        }
                        if (!z3) {
                            throw nVar2;
                        }
                        Intrinsics.checkNotNullParameter(e, "e");
                        bVar.f7615d = true;
                        if (!bVar.f7614c) {
                            throw nVar2;
                        }
                        if (e instanceof ProtocolException) {
                            throw nVar2;
                        }
                        if (e instanceof InterruptedIOException) {
                            throw nVar2;
                        }
                        if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                            throw nVar2;
                        }
                        if (e instanceof SSLPeerUnverifiedException) {
                            throw nVar2;
                        }
                    }
                }
                g(bVar, call, eventListener);
                c0 c0Var4 = this.f7664b;
                eventListener.connectEnd(call, c0Var4.f6562c, c0Var4.f6561b, this.f7668f);
                c0Var = this.f7664b;
                if (c0Var.f6560a.f6550c == null) {
                }
                this.f7677q = System.nanoTime();
                return;
            } catch (IOException e10) {
                e = e10;
            }
        } while (e instanceof SSLException);
        throw nVar2;
    }

    public final void e(int i7, int i9, InterfaceC0602j interfaceC0602j, AbstractC0616y abstractC0616y) throws IOException {
        Socket socketCreateSocket;
        c0 c0Var = this.f7664b;
        Proxy proxy = c0Var.f6561b;
        C0593a c0593a = c0Var.f6560a;
        Proxy.Type type = proxy.type();
        int i10 = type == null ? -1 : k.f7663a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            socketCreateSocket = c0593a.f6549b.createSocket();
            Intrinsics.checkNotNull(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f7665c = socketCreateSocket;
        abstractC0616y.connectStart(interfaceC0602j, this.f7664b.f6562c, proxy);
        socketCreateSocket.setSoTimeout(i9);
        try {
            Yb.n nVar = Yb.n.f8716a;
            Yb.n.f8716a.e(socketCreateSocket, this.f7664b.f6562c, i7);
            try {
                this.f7670h = U8.b.d(U8.b.Q(socketCreateSocket));
                this.f7671i = U8.b.c(U8.b.L(socketCreateSocket));
            } catch (NullPointerException e2) {
                if (Intrinsics.areEqual(e2.getMessage(), "throw with null exception")) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e10) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f7664b.f6562c);
            connectException.initCause(e10);
            throw connectException;
        }
    }

    public final void f(int i7, int i9, int i10, InterfaceC0602j interfaceC0602j, AbstractC0616y abstractC0616y) throws IOException {
        P p7 = new P();
        c0 c0Var = this.f7664b;
        F url = c0Var.f6560a.f6555h;
        Intrinsics.checkNotNullParameter(url, "url");
        p7.f6499a = url;
        p7.f("CONNECT", null);
        C0593a c0593a = c0Var.f6560a;
        p7.d("Host", Qb.c.v(c0593a.f6555h, true));
        p7.d("Proxy-Connection", "Keep-Alive");
        p7.d(Command.HTTP_HEADER_USER_AGENT, Qb.c.userAgent);
        Q request = p7.b();
        Pb.C c5 = new Pb.C(0);
        Intrinsics.checkNotNullParameter(request, "request");
        O protocol = O.HTTP_1_1;
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter("Preemptive Authenticate", PglCryptUtils.KEY_MESSAGE);
        Z z3 = Qb.c.f6780c;
        Intrinsics.checkNotNullParameter("Proxy-Authenticate", "name");
        Intrinsics.checkNotNullParameter("OkHttp-Preemptive", AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Intrinsics.checkNotNullParameter("Proxy-Authenticate", "name");
        Intrinsics.checkNotNullParameter("OkHttp-Preemptive", AppMeasurementSdk.ConditionalUserProperty.VALUE);
        M4.l.c("Proxy-Authenticate");
        M4.l.d("OkHttp-Preemptive", "Proxy-Authenticate");
        c5.h("Proxy-Authenticate");
        c5.c("Proxy-Authenticate", "OkHttp-Preemptive");
        X response = new X(request, protocol, "Preemptive Authenticate", 407, null, c5.e(), z3, null, null, null, -1L, -1L, null);
        c0593a.f6553f.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        e(i7, i9, interfaceC0602j, abstractC0616y);
        String str = "CONNECT " + Qb.c.v(request.f6504a, true) + " HTTP/1.1";
        D d9 = this.f7670h;
        Intrinsics.checkNotNull(d9);
        C c8 = this.f7671i;
        Intrinsics.checkNotNull(c8);
        Ca.b bVar = new Ca.b(null, this, d9, c8);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d9.f31184a.timeout().g(i9, timeUnit);
        c8.f31181a.timeout().g(i10, timeUnit);
        bVar.l(request.f6506c, str);
        bVar.a();
        W wF = bVar.f(false);
        Intrinsics.checkNotNull(wF);
        wF.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        wF.f6517a = request;
        X response2 = wF.a();
        Intrinsics.checkNotNullParameter(response2, "response");
        long j = Qb.c.j(response2);
        if (j != -1) {
            Vb.d dVarK = bVar.k(j);
            Qb.c.t(dVarK, Integer.MAX_VALUE, timeUnit);
            dVarK.close();
        }
        int i11 = response2.f6531d;
        if (i11 == 200) {
            if (!d9.f31185b.n() || !c8.f31182b.n()) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        } else {
            if (i11 != 407) {
                throw new IOException(AbstractC3879d.k(i11, "Unexpected response code for CONNECT: "));
            }
            c0593a.f6553f.getClass();
            Intrinsics.checkNotNullParameter(response2, "response");
            throw new IOException("Failed to authenticate with proxy");
        }
    }

    public final void g(b bVar, InterfaceC0602j interfaceC0602j, AbstractC0616y abstractC0616y) throws Throwable {
        SSLSocket sSLSocket;
        SSLSocket sSLSocket2;
        String strF;
        int i7 = 2;
        int i9 = 7;
        C0593a c0593a = this.f7664b.f6560a;
        SSLSocketFactory sSLSocketFactory = c0593a.f6550c;
        O oQ = O.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = c0593a.f6556i;
            O o9 = O.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(o9)) {
                this.f7666d = this.f7665c;
                this.f7668f = oQ;
                return;
            } else {
                this.f7666d = this.f7665c;
                this.f7668f = o9;
                l();
                return;
            }
        }
        abstractC0616y.secureConnectStart(interfaceC0602j);
        C0593a c0593a2 = this.f7664b.f6560a;
        SSLSocketFactory sSLSocketFactory2 = c0593a2.f6550c;
        try {
            Intrinsics.checkNotNull(sSLSocketFactory2);
            Socket socket = this.f7665c;
            F f5 = c0593a2.f6555h;
            Socket socketCreateSocket = sSLSocketFactory2.createSocket(socket, f5.f6416d, f5.f6417e, true);
            Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sSLSocket2 = (SSLSocket) socketCreateSocket;
        } catch (Throwable th) {
            th = th;
            sSLSocket = null;
        }
        try {
            C0608p c0608pA = bVar.a(sSLSocket2);
            if (c0608pA.f6626b) {
                Yb.n nVar = Yb.n.f8716a;
                Yb.n.f8716a.d(sSLSocket2, c0593a2.f6555h.f6416d, c0593a2.f6556i);
            }
            sSLSocket2.startHandshake();
            SSLSession sslSocketSession = sSLSocket2.getSession();
            Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
            B bG = J4.i.g(sslSocketSession);
            HostnameVerifier hostnameVerifier = c0593a2.f6551d;
            Intrinsics.checkNotNull(hostnameVerifier);
            if (hostnameVerifier.verify(c0593a2.f6555h.f6416d, sslSocketSession)) {
                C0604l c0604l = c0593a2.f6552e;
                Intrinsics.checkNotNull(c0604l);
                this.f7667e = new B(bG.f6399a, bG.f6400b, bG.f6401c, new D3.e(i7, c0604l, bG, c0593a2));
                c0604l.a(c0593a2.f6555h.f6416d, new Ab.f(this, i9));
                if (c0608pA.f6626b) {
                    Yb.n nVar2 = Yb.n.f8716a;
                    strF = Yb.n.f8716a.f(sSLSocket2);
                } else {
                    strF = null;
                }
                this.f7666d = sSLSocket2;
                this.f7670h = U8.b.d(U8.b.Q(sSLSocket2));
                this.f7671i = U8.b.c(U8.b.L(sSLSocket2));
                if (strF != null) {
                    oQ = U8.b.q(strF);
                }
                this.f7668f = oQ;
                Yb.n nVar3 = Yb.n.f8716a;
                Yb.n.f8716a.a(sSLSocket2);
                abstractC0616y.secureConnectEnd(interfaceC0602j, this.f7667e);
                if (this.f7668f == O.HTTP_2) {
                    l();
                    return;
                }
                return;
            }
            List listA = bG.a();
            if (listA.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + c0593a2.f6555h.f6416d + " not verified (no certificates)");
            }
            Object obj = listA.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate certificate = (X509Certificate) obj;
            StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
            sb2.append(c0593a2.f6555h.f6416d);
            sb2.append(" not verified:\n              |    certificate: ");
            C0604l c0604l2 = C0604l.f6601c;
            sb2.append(I4.d.o(certificate));
            sb2.append("\n              |    DN: ");
            sb2.append(certificate.getSubjectDN().getName());
            sb2.append("\n              |    subjectAltNames: ");
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            sb2.append(t.Q0(cc.c.a(certificate, 2), cc.c.a(certificate, 7)));
            sb2.append("\n              ");
            throw new SSLPeerUnverifiedException(mb.m.E(sb2.toString()));
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = sSLSocket2;
            if (sSLSocket != null) {
                Yb.n nVar4 = Yb.n.f8716a;
                Yb.n.f8716a.a(sSLSocket);
            }
            if (sSLSocket != null) {
                Qb.c.d(sSLSocket);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(Pb.C0593a r9, java.util.ArrayList r10) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Tb.l.h(Pb.a, java.util.ArrayList):boolean");
    }

    public final boolean i(boolean z3) {
        long j;
        byte[] bArr = Qb.c.f6778a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f7665c;
        Intrinsics.checkNotNull(socket);
        Socket socket2 = this.f7666d;
        Intrinsics.checkNotNull(socket2);
        D source = this.f7670h;
        Intrinsics.checkNotNull(source);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        q qVar = this.f7669g;
        if (qVar != null) {
            synchronized (qVar) {
                if (qVar.f8212f) {
                    return false;
                }
                if (qVar.f8218n < qVar.f8217m) {
                    if (jNanoTime >= qVar.f8219o) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.f7677q;
        }
        if (j < 10000000000L || !z3) {
            return true;
        }
        Intrinsics.checkNotNullParameter(socket2, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z7 = !source.d();
                socket2.setSoTimeout(soTimeout);
                return z7;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final Ub.e j(N client, Ub.g chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Socket socket = this.f7666d;
        Intrinsics.checkNotNull(socket);
        D d9 = this.f7670h;
        Intrinsics.checkNotNull(d9);
        C c5 = this.f7671i;
        Intrinsics.checkNotNull(c5);
        q qVar = this.f7669g;
        if (qVar != null) {
            return new r(client, this, chain, qVar);
        }
        int i7 = chain.f7893g;
        socket.setSoTimeout(i7);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d9.f31184a.timeout().g(i7, timeUnit);
        c5.f31181a.timeout().g(chain.f7894h, timeUnit);
        return new Ca.b(client, this, d9, c5);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        Socket socket = this.f7666d;
        Intrinsics.checkNotNull(socket);
        D source = this.f7670h;
        Intrinsics.checkNotNull(source);
        C sink = this.f7671i;
        Intrinsics.checkNotNull(sink);
        socket.setSoTimeout(0);
        Sb.c taskRunner = Sb.c.f7393h;
        Ba.d dVar = new Ba.d(taskRunner);
        String peerName = this.f7664b.f6560a.f6555h.f6416d;
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(peerName, "peerName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(socket, "<set-?>");
        dVar.f593b = socket;
        String str = Qb.c.f6784g + ' ' + peerName;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dVar.f594c = str;
        Intrinsics.checkNotNullParameter(source, "<set-?>");
        dVar.f595d = source;
        Intrinsics.checkNotNullParameter(sink, "<set-?>");
        dVar.f596e = sink;
        Intrinsics.checkNotNullParameter(this, "listener");
        dVar.f597f = this;
        q qVar = new q(dVar);
        this.f7669g = qVar;
        Wb.C c5 = q.f8206z;
        this.f7675o = (c5.f8140a & 16) != 0 ? c5.f8141b[4] : Integer.MAX_VALUE;
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        z zVar = qVar.f8227w;
        synchronized (zVar) {
            try {
                if (zVar.f8275d) {
                    throw new IOException("closed");
                }
                Logger logger = z.f8271f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Qb.c.h(">> CONNECTION " + Wb.g.f8178a.e(), new Object[0]));
                }
                zVar.f8272a.F(Wb.g.f8178a);
                zVar.f8272a.flush();
            } finally {
            }
        }
        z zVar2 = qVar.f8227w;
        Wb.C settings = qVar.f8220p;
        synchronized (zVar2) {
            try {
                Intrinsics.checkNotNullParameter(settings, "settings");
                if (zVar2.f8275d) {
                    throw new IOException("closed");
                }
                zVar2.d(0, Integer.bitCount(settings.f8140a) * 6, 4, 0);
                int i7 = 0;
                while (i7 < 10) {
                    boolean z3 = true;
                    if (((1 << i7) & settings.f8140a) == 0) {
                        z3 = false;
                    }
                    if (z3) {
                        zVar2.f8272a.writeShort(i7 != 4 ? i7 != 7 ? i7 : 4 : 3);
                        zVar2.f8272a.writeInt(settings.f8141b[i7]);
                    }
                    i7++;
                }
                zVar2.f8272a.flush();
            } finally {
            }
        }
        if (qVar.f8220p.a() != 65535) {
            qVar.f8227w.j(0, r1 - ExifInterface.COLOR_SPACE_UNCALIBRATED);
        }
        taskRunner.e().c(new Rb.g(qVar.f8209c, qVar.f8228x, 1), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        c0 c0Var = this.f7664b;
        sb2.append(c0Var.f6560a.f6555h.f6416d);
        sb2.append(':');
        sb2.append(c0Var.f6560a.f6555h.f6417e);
        sb2.append(", proxy=");
        sb2.append(c0Var.f6561b);
        sb2.append(" hostAddress=");
        sb2.append(c0Var.f6562c);
        sb2.append(" cipherSuite=");
        B b8 = this.f7667e;
        if (b8 == null || (obj = b8.f6400b) == null) {
            obj = DevicePublicKeyStringDef.NONE;
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f7668f);
        sb2.append('}');
        return sb2.toString();
    }
}
