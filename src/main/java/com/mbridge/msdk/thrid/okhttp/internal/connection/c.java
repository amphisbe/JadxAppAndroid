package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.i;
import com.mbridge.msdk.thrid.okhttp.internal.http2.g;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends g.j implements com.mbridge.msdk.thrid.okhttp.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f28265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f28266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f28267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f28268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o f28269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u f28270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.thrid.okhttp.internal.http2.g f28271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.thrid.okio.e f28272i;
    private com.mbridge.msdk.thrid.okio.d j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28274m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<Reference<g>> f28275n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f28276o = Long.MAX_VALUE;

    public c(h hVar, a0 a0Var) {
        this.f28265b = hVar;
        this.f28266c = a0Var;
    }

    private w e() throws IOException {
        w wVarA = new w.a().a(this.f28266c.a().k()).a("CONNECT", (x) null).b("Host", com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28266c.a().k(), true)).b("Proxy-Connection", "Keep-Alive").b(Command.HTTP_HEADER_USER_AGENT, com.mbridge.msdk.thrid.okhttp.internal.d.a()).a();
        w wVarA2 = this.f28266c.a().g().a(this.f28266c, new y.a().a(wVarA).a(u.HTTP_1_1).a(407).a("Preemptive Authenticate").a(com.mbridge.msdk.thrid.okhttp.internal.c.f28231c).b(-1L).a(-1L).b("Proxy-Authenticate", "OkHttp-Preemptive").a());
        return wVarA2 != null ? wVarA2 : wVarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r17, int r18, int r19, int r20, boolean r21, com.mbridge.msdk.thrid.okhttp.d r22, com.mbridge.msdk.thrid.okhttp.n r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.c.a(int, int, int, int, boolean, com.mbridge.msdk.thrid.okhttp.d, com.mbridge.msdk.thrid.okhttp.n):void");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.g
    public o b() {
        return this.f28269f;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.g
    public a0 c() {
        return this.f28266c;
    }

    public void d() {
        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28267d);
    }

    public boolean f() {
        return this.f28271h != null;
    }

    public Socket g() {
        return this.f28268e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Connection{");
        sb2.append(this.f28266c.a().k().g());
        sb2.append(":");
        sb2.append(this.f28266c.a().k().j());
        sb2.append(", proxy=");
        sb2.append(this.f28266c.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f28266c.d());
        sb2.append(" cipherSuite=");
        o oVar = this.f28269f;
        sb2.append(oVar != null ? oVar.a() : DevicePublicKeyStringDef.NONE);
        sb2.append(" protocol=");
        sb2.append(this.f28270g);
        sb2.append('}');
        return sb2.toString();
    }

    private void a(int i7, int i9, int i10, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws IOException {
        w wVarE = e();
        q qVarG = wVarE.g();
        for (int i11 = 0; i11 < 21; i11++) {
            a(i7, i9, dVar, nVar);
            wVarE = a(i9, i10, wVarE, qVarG);
            if (wVarE == null) {
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28267d);
            this.f28267d = null;
            this.j = null;
            this.f28272i = null;
            nVar.connectEnd(dVar, this.f28266c.d(), this.f28266c.b(), null);
        }
    }

    private void a(int i7, int i9, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws IOException {
        Proxy proxyB = this.f28266c.b();
        this.f28267d = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.f28266c.a().i().createSocket() : new Socket(proxyB);
        nVar.connectStart(dVar, this.f28266c.d(), proxyB);
        this.f28267d.setSoTimeout(i9);
        try {
            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(this.f28267d, this.f28266c.d(), i7);
            try {
                this.f28272i = l.a(l.b(this.f28267d));
                this.j = l.a(l.a(this.f28267d));
            } catch (NullPointerException e2) {
                if ("throw with null exception".equals(e2.getMessage())) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e10) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f28266c.d());
            connectException.initCause(e10);
            throw connectException;
        }
    }

    private void a(b bVar, int i7, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws Throwable {
        if (this.f28266c.a().j() == null) {
            List<u> listE = this.f28266c.a().e();
            u uVar = u.H2_PRIOR_KNOWLEDGE;
            if (listE.contains(uVar)) {
                this.f28268e = this.f28267d;
                this.f28270g = uVar;
                a(i7);
                return;
            } else {
                this.f28268e = this.f28267d;
                this.f28270g = u.HTTP_1_1;
                return;
            }
        }
        nVar.secureConnectStart(dVar);
        a(bVar);
        nVar.secureConnectEnd(dVar, this.f28269f);
        if (this.f28270g == u.HTTP_2) {
            a(i7);
        }
    }

    private void a(int i7) throws IOException {
        this.f28268e.setSoTimeout(0);
        com.mbridge.msdk.thrid.okhttp.internal.http2.g gVarA = new g.h(true).a(this.f28268e, this.f28266c.a().k().g(), this.f28272i, this.j).a(this).a(i7).a();
        this.f28271h = gVarA;
        gVarA.m();
    }

    private void a(b bVar) throws Throwable {
        com.mbridge.msdk.thrid.okhttp.a aVarA = this.f28266c.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) aVarA.j().createSocket(this.f28267d, aVarA.k().g(), aVarA.k().j(), true);
                try {
                    i iVarA = bVar.a(sSLSocket2);
                    if (iVarA.c()) {
                        com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(sSLSocket2, aVarA.k().g(), aVarA.e());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    o oVarA = o.a(session);
                    if (!aVarA.d().verify(aVarA.k().g(), session)) {
                        List<Certificate> listB = oVarA.b();
                        if (!listB.isEmpty()) {
                            X509Certificate x509Certificate = (X509Certificate) listB.get(0);
                            throw new SSLPeerUnverifiedException("Hostname " + aVarA.k().g() + " not verified:\n    certificate: " + com.mbridge.msdk.thrid.okhttp.e.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.mbridge.msdk.thrid.okhttp.internal.tls.d.a(x509Certificate));
                        }
                        throw new SSLPeerUnverifiedException("Hostname " + aVarA.k().g() + " not verified (no certificates)");
                    }
                    aVarA.a().a(aVarA.k().g(), oVarA.b());
                    String strB = iVarA.c() ? com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().b(sSLSocket2) : null;
                    this.f28268e = sSLSocket2;
                    this.f28272i = l.a(l.b(sSLSocket2));
                    this.j = l.a(l.a(this.f28268e));
                    this.f28269f = oVarA;
                    this.f28270g = strB != null ? u.a(strB) : u.HTTP_1_1;
                    com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(sSLSocket2);
                } catch (AssertionError e2) {
                    e = e2;
                    if (!com.mbridge.msdk.thrid.okhttp.internal.c.a(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(sSLSocket);
                    }
                    com.mbridge.msdk.thrid.okhttp.internal.c.a((Socket) sSLSocket);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AssertionError e10) {
            e = e10;
        }
    }

    private w a(int i7, int i9, w wVar, q qVar) throws IOException {
        String str = "CONNECT " + com.mbridge.msdk.thrid.okhttp.internal.c.a(qVar, true) + " HTTP/1.1";
        while (true) {
            com.mbridge.msdk.thrid.okhttp.internal.http1.a aVar = new com.mbridge.msdk.thrid.okhttp.internal.http1.a(null, null, this.f28272i, this.j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f28272i.b().a(i7, timeUnit);
            this.j.b().a(i9, timeUnit);
            aVar.a(wVar.c(), str);
            aVar.a();
            y yVarA = aVar.a(false).a(wVar).a();
            long jA = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(yVarA);
            if (jA == -1) {
                jA = 0;
            }
            s sVarB = aVar.b(jA);
            com.mbridge.msdk.thrid.okhttp.internal.c.b(sVarB, Integer.MAX_VALUE, timeUnit);
            sVarB.close();
            int iK = yVarA.k();
            if (iK == 200) {
                if (this.f28272i.a().f() && this.j.a().f()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iK == 407) {
                w wVarA = this.f28266c.a().g().a(this.f28266c, yVarA);
                if (wVarA != null) {
                    if ("close".equalsIgnoreCase(yVarA.b("Connection"))) {
                        return wVarA;
                    }
                    wVar = wVarA;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + yVarA.k());
            }
        }
    }

    public boolean a(com.mbridge.msdk.thrid.okhttp.a aVar, a0 a0Var) {
        if (this.f28275n.size() >= this.f28274m || this.k || !com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28266c.a(), aVar)) {
            return false;
        }
        if (aVar.k().g().equals(c().a().k().g())) {
            return true;
        }
        if (this.f28271h == null || a0Var == null) {
            return false;
        }
        Proxy.Type type = a0Var.b().type();
        Proxy.Type type2 = Proxy.Type.DIRECT;
        if (type != type2 || this.f28266c.b().type() != type2 || !this.f28266c.d().equals(a0Var.d()) || a0Var.a().d() != com.mbridge.msdk.thrid.okhttp.internal.tls.d.f28569a || !a(aVar.k())) {
            return false;
        }
        try {
            aVar.a().a(aVar.k().g(), b().b());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(q qVar) {
        if (qVar.j() != this.f28266c.a().k().j()) {
            return false;
        }
        if (qVar.g().equals(this.f28266c.a().k().g())) {
            return true;
        }
        return this.f28269f != null && com.mbridge.msdk.thrid.okhttp.internal.tls.d.f28569a.a(qVar.g(), (X509Certificate) this.f28269f.b().get(0));
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(t tVar, r.a aVar, g gVar) throws SocketException {
        if (this.f28271h != null) {
            return new com.mbridge.msdk.thrid.okhttp.internal.http2.f(tVar, aVar, gVar, this.f28271h);
        }
        this.f28268e.setSoTimeout(aVar.b());
        com.mbridge.msdk.thrid.okio.t tVarB = this.f28272i.b();
        long jB = aVar.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        tVarB.a(jB, timeUnit);
        this.j.b().a(aVar.c(), timeUnit);
        return new com.mbridge.msdk.thrid.okhttp.internal.http1.a(tVar, gVar, this.f28272i, this.j);
    }

    public boolean a(boolean z3) {
        if (this.f28268e.isClosed() || this.f28268e.isInputShutdown() || this.f28268e.isOutputShutdown()) {
            return false;
        }
        com.mbridge.msdk.thrid.okhttp.internal.http2.g gVar = this.f28271h;
        if (gVar != null) {
            return gVar.f(System.nanoTime());
        }
        if (z3) {
            try {
                int soTimeout = this.f28268e.getSoTimeout();
                try {
                    this.f28268e.setSoTimeout(1);
                    return !this.f28272i.f();
                } finally {
                    this.f28268e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.g.j
    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) throws IOException {
        iVar.a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.g.j
    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.g gVar) {
        synchronized (this.f28265b) {
            this.f28274m = gVar.k();
        }
    }

    @Override // com.mbridge.msdk.thrid.okhttp.g
    public u a() {
        return this.f28270g;
    }
}
