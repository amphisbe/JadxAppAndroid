package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.just.agentweb.AgentWebPermissions;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f28325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.mbridge.msdk.thrid.okhttp.internal.connection.g f28327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f28328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f28329e;

    public j(t tVar, boolean z3) {
        this.f28325a = tVar;
        this.f28326b = z3;
    }

    public void a() {
        this.f28329e = true;
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f28327c;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean b() {
        return this.f28329e;
    }

    public void a(Object obj) {
        this.f28328d = obj;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r
    public y a(r.a aVar) throws IOException {
        y yVarA;
        w wVarD = aVar.d();
        g gVar = (g) aVar;
        com.mbridge.msdk.thrid.okhttp.d dVarE = gVar.e();
        n nVarG = gVar.g();
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar2 = new com.mbridge.msdk.thrid.okhttp.internal.connection.g(this.f28325a.f(), a(wVarD.g()), dVarE, nVarG, this.f28328d);
        this.f28327c = gVar2;
        int i7 = 0;
        y yVar = null;
        while (!this.f28329e) {
            try {
                try {
                    yVarA = gVar.a(wVarD, gVar2, null, null);
                    if (yVar != null) {
                        yVarA = yVarA.o().d(yVar.o().a((z) null).a()).a();
                    }
                } catch (com.mbridge.msdk.thrid.okhttp.internal.connection.e e2) {
                    if (!a(e2.b(), gVar2, false, wVarD)) {
                        throw e2.a();
                    }
                } catch (IOException e10) {
                    if (!a(e10, gVar2, !(e10 instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a), wVarD)) {
                        throw e10;
                    }
                }
                try {
                    w wVarA = a(yVarA, gVar2.h());
                    if (wVarA == null) {
                        gVar2.f();
                        return yVarA;
                    }
                    com.mbridge.msdk.thrid.okhttp.internal.c.a(yVarA.d());
                    int i9 = i7 + 1;
                    if (i9 <= 20) {
                        wVarA.a();
                        if (!a(yVarA, wVarA.g())) {
                            gVar2.f();
                            gVar2 = new com.mbridge.msdk.thrid.okhttp.internal.connection.g(this.f28325a.f(), a(wVarA.g()), dVarE, nVarG, this.f28328d);
                            this.f28327c = gVar2;
                        } else if (gVar2.b() != null) {
                            throw new IllegalStateException("Closing the body of " + yVarA + " didn't close its backing stream. Bad interceptor?");
                        }
                        yVar = yVarA;
                        wVarD = wVarA;
                        i7 = i9;
                    } else {
                        gVar2.f();
                        throw new ProtocolException(AbstractC3879d.k(i9, "Too many follow-up requests: "));
                    }
                } catch (IOException e11) {
                    gVar2.f();
                    throw e11;
                }
            } catch (Throwable th) {
                gVar2.a((IOException) null);
                gVar2.f();
                throw th;
            }
        }
        gVar2.f();
        throw new IOException("Canceled");
    }

    private com.mbridge.msdk.thrid.okhttp.a a(q qVar) {
        SSLSocketFactory sSLSocketFactoryB;
        HostnameVerifier hostnameVerifierO;
        com.mbridge.msdk.thrid.okhttp.e eVarC;
        if (qVar.h()) {
            sSLSocketFactoryB = this.f28325a.B();
            hostnameVerifierO = this.f28325a.o();
            eVarC = this.f28325a.c();
        } else {
            sSLSocketFactoryB = null;
            hostnameVerifierO = null;
            eVarC = null;
        }
        return new com.mbridge.msdk.thrid.okhttp.a(qVar.g(), qVar.j(), this.f28325a.k(), this.f28325a.A(), sSLSocketFactoryB, hostnameVerifierO, eVarC, this.f28325a.w(), this.f28325a.v(), this.f28325a.u(), this.f28325a.g(), this.f28325a.x());
    }

    private boolean a(IOException iOException, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, boolean z3, w wVar) {
        gVar.a(iOException);
        if (this.f28325a.z()) {
            return !(z3 && a(iOException, wVar)) && a(iOException, z3) && gVar.d();
        }
        return false;
    }

    private boolean a(IOException iOException, w wVar) {
        wVar.a();
        return iOException instanceof FileNotFoundException;
    }

    private boolean a(IOException iOException, boolean z3) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z3 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private w a(y yVar, a0 a0Var) throws IOException {
        String strB;
        q qVarE;
        if (yVar != null) {
            int iK = yVar.k();
            String strE = yVar.r().e();
            if (iK == 307 || iK == 308) {
                if (!strE.equals("GET") && !strE.equals("HEAD")) {
                    return null;
                }
            } else {
                if (iK == 401) {
                    return this.f28325a.a().a(a0Var, yVar);
                }
                if (iK == 503) {
                    if ((yVar.p() == null || yVar.p().k() != 503) && a(yVar, Integer.MAX_VALUE) == 0) {
                        return yVar.r();
                    }
                    return null;
                }
                if (iK == 407) {
                    if (a0Var.b().type() == Proxy.Type.HTTP) {
                        return this.f28325a.w().a(a0Var, yVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iK == 408) {
                    if (!this.f28325a.z()) {
                        return null;
                    }
                    yVar.r().a();
                    if ((yVar.p() == null || yVar.p().k() != 408) && a(yVar, 0) <= 0) {
                        return yVar.r();
                    }
                    return null;
                }
                switch (iK) {
                    case 300:
                    case 301:
                    case 302:
                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN /* 303 */:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.f28325a.m() || (strB = yVar.b(AgentWebPermissions.ACTION_LOCATION)) == null || (qVarE = yVar.r().g().e(strB)) == null) {
                return null;
            }
            if (!qVarE.l().equals(yVar.r().g().l()) && !this.f28325a.n()) {
                return null;
            }
            w.a aVarF = yVar.r().f();
            if (f.a(strE)) {
                boolean zC = f.c(strE);
                if (f.b(strE)) {
                    aVarF.a("GET", (x) null);
                } else {
                    aVarF.a(strE, zC ? yVar.r().a() : null);
                }
                if (!zC) {
                    aVarF.a("Transfer-Encoding");
                    aVarF.a("Content-Length");
                    aVarF.a(CommonGatewayClient.HEADER_CONTENT_TYPE);
                }
            }
            if (!a(yVar, qVarE)) {
                aVarF.a("Authorization");
            }
            return aVarF.a(qVarE).a();
        }
        throw new IllegalStateException();
    }

    private int a(y yVar, int i7) {
        String strB = yVar.b(CommonGatewayClient.HEADER_RETRY_AFTER);
        if (strB == null) {
            return i7;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(y yVar, q qVar) {
        q qVarG = yVar.r().g();
        return qVarG.g().equals(qVar.g()) && qVarG.j() == qVar.j() && qVarG.l().equals(qVar.l());
    }
}
