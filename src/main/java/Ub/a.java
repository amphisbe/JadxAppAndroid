package Ub;

import J4.i;
import Pb.E;
import Pb.F;
import Pb.H;
import Pb.InterfaceC0610s;
import Pb.N;
import Pb.P;
import Pb.Q;
import Pb.V;
import Pb.X;
import Pb.c0;
import Tb.j;
import Tb.l;
import Tb.o;
import Tb.p;
import com.just.agentweb.AgentWebPermissions;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7881a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7882b;

    public a(InterfaceC0610s cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.f7882b = cookieJar;
    }

    public static int c(X x3, int i7) {
        String input = X.f(x3, CommonGatewayClient.HEADER_RETRY_AFTER);
        if (input == null) {
            return i7;
        }
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("\\d+", "pattern", "\\d+", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        if (!patternM.matcher(input).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(input);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    public Q a(X response, Tb.e eVar) throws ProtocolException {
        String link;
        E e2;
        l lVar;
        c0 c0Var = (eVar == null || (lVar = eVar.f7633g) == null) ? null : lVar.f7664b;
        int i7 = response.f6531d;
        Q q10 = response.f6528a;
        String method = q10.f6505b;
        if (i7 != 307 && i7 != 308) {
            if (i7 == 401) {
                ((N) this.f7882b).f6473g.getClass();
                Intrinsics.checkNotNullParameter(response, "response");
                return null;
            }
            if (i7 == 421) {
                V v10 = q10.f6507d;
                if ((v10 != null && v10.isOneShot()) || eVar == null || Intrinsics.areEqual(eVar.f7629c.f7635b.f6555h.f6416d, eVar.f7633g.f7664b.f6560a.f6555h.f6416d)) {
                    return null;
                }
                l lVar2 = eVar.f7633g;
                synchronized (lVar2) {
                    lVar2.k = true;
                }
                return response.f6528a;
            }
            if (i7 == 503) {
                X x3 = response.j;
                if ((x3 == null || x3.f6531d != 503) && c(response, Integer.MAX_VALUE) == 0) {
                    return response.f6528a;
                }
                return null;
            }
            if (i7 == 407) {
                Intrinsics.checkNotNull(c0Var);
                if (c0Var.f6561b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((N) this.f7882b).f6478n.getClass();
                Intrinsics.checkNotNullParameter(response, "response");
                return null;
            }
            if (i7 == 408) {
                if (!((N) this.f7882b).f6472f) {
                    return null;
                }
                V v11 = q10.f6507d;
                if (v11 != null && v11.isOneShot()) {
                    return null;
                }
                X x7 = response.j;
                if ((x7 == null || x7.f6531d != 408) && c(response, 0) <= 0) {
                    return response.f6528a;
                }
                return null;
            }
            switch (i7) {
                case 300:
                case 301:
                case 302:
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        N n10 = (N) this.f7882b;
        if (!n10.f6474h || (link = X.f(response, AgentWebPermissions.ACTION_LOCATION)) == null) {
            return null;
        }
        Q q11 = response.f6528a;
        F f5 = q11.f6504a;
        f5.getClass();
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(link, "link");
        try {
            e2 = new E();
            e2.d(link, f5);
        } catch (IllegalArgumentException unused) {
            e2 = null;
        }
        F url = e2 != null ? e2.a() : null;
        if (url == null) {
            return null;
        }
        if (!Intrinsics.areEqual(url.f6413a, q11.f6504a.f6413a) && !n10.f6475i) {
            return null;
        }
        P pC = q11.c();
        if (i.v(method)) {
            Intrinsics.checkNotNullParameter(method, "method");
            boolean zAreEqual = Intrinsics.areEqual(method, "PROPFIND");
            int i9 = response.f6531d;
            boolean z3 = zAreEqual || i9 == 308 || i9 == 307;
            Intrinsics.checkNotNullParameter(method, "method");
            if (Intrinsics.areEqual(method, "PROPFIND") || i9 == 308 || i9 == 307) {
                pC.f(method, z3 ? q11.f6507d : null);
            } else {
                pC.f("GET", null);
            }
            if (!z3) {
                pC.h("Transfer-Encoding");
                pC.h("Content-Length");
                pC.h(CommonGatewayClient.HEADER_CONTENT_TYPE);
            }
        }
        if (!Qb.c.a(q11.f6504a, url)) {
            pC.h("Authorization");
        }
        Intrinsics.checkNotNullParameter(url, "url");
        pC.f6499a = url;
        return pC.b();
    }

    public boolean b(IOException iOException, j jVar, Q q10, boolean z3) {
        p pVar;
        boolean zA;
        l lVar;
        V v10;
        if (!((N) this.f7882b).f6472f) {
            return false;
        }
        if ((z3 && (((v10 = q10.f6507d) != null && v10.isOneShot()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z3)) {
            return false;
        }
        Tb.f fVar = jVar.f7655h;
        Intrinsics.checkNotNull(fVar);
        int i7 = fVar.f7640g;
        if (i7 == 0 && fVar.f7641h == 0 && fVar.f7642i == 0) {
            zA = false;
        } else if (fVar.j != null) {
            zA = true;
        } else {
            c0 c0Var = null;
            if (i7 <= 1 && fVar.f7641h <= 1 && fVar.f7642i <= 0 && (lVar = fVar.f7636c.f7656i) != null) {
                synchronized (lVar) {
                    if (lVar.f7672l == 0 && Qb.c.a(lVar.f7664b.f6560a.f6555h, fVar.f7635b.f6555h)) {
                        c0Var = lVar.f7664b;
                    }
                }
            }
            if (c0Var != null) {
                fVar.j = c0Var;
            } else {
                o oVar = fVar.f7638e;
                if ((oVar == null || !oVar.a()) && (pVar = fVar.f7639f) != null) {
                    zA = pVar.a();
                }
            }
            zA = true;
        }
        return zA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        r3.f(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f4, code lost:
    
        return r9;
     */
    @Override // Pb.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Pb.X intercept(Pb.G r26) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ub.a.intercept(Pb.G):Pb.X");
    }

    public a(N client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f7882b = client;
    }
}
