package Pb;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: Pb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0593a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0612u f6548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketFactory f6549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f6550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f6551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0604l f6552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0612u f6553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f6554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F f6555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f6556i;
    public final List j;

    public C0593a(String host, int i7, C0612u dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0604l c0604l, C0612u proxyAuthenticator, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        Intrinsics.checkNotNullParameter(host, "uriHost");
        Intrinsics.checkNotNullParameter(dns, "dns");
        Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
        Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
        this.f6548a = dns;
        this.f6549b = socketFactory;
        this.f6550c = sSLSocketFactory;
        this.f6551d = hostnameVerifier;
        this.f6552e = c0604l;
        this.f6553f = proxyAuthenticator;
        this.f6554g = proxySelector;
        E e2 = new E();
        String scheme = sSLSocketFactory != null ? "https" : "http";
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (scheme.equalsIgnoreCase("http")) {
            e2.f6405a = "http";
        } else {
            if (!scheme.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(scheme));
            }
            e2.f6405a = "https";
        }
        Intrinsics.checkNotNullParameter(host, "host");
        String strB = Qb.a.b(C0612u.g(0, 0, host, 7, false));
        if (strB == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(host));
        }
        e2.f6408d = strB;
        if (1 > i7 || i7 >= 65536) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "unexpected port: ").toString());
        }
        e2.f6409e = i7;
        this.f6555h = e2.a();
        this.f6556i = Qb.c.w(protocols);
        this.j = Qb.c.w(connectionSpecs);
    }

    public final boolean a(C0593a that) {
        Intrinsics.checkNotNullParameter(that, "that");
        return Intrinsics.areEqual(this.f6548a, that.f6548a) && Intrinsics.areEqual(this.f6553f, that.f6553f) && Intrinsics.areEqual(this.f6556i, that.f6556i) && Intrinsics.areEqual(this.j, that.j) && Intrinsics.areEqual(this.f6554g, that.f6554g) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f6550c, that.f6550c) && Intrinsics.areEqual(this.f6551d, that.f6551d) && Intrinsics.areEqual(this.f6552e, that.f6552e) && this.f6555h.f6417e == that.f6555h.f6417e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0593a) {
            C0593a c0593a = (C0593a) obj;
            if (Intrinsics.areEqual(this.f6555h, c0593a.f6555h) && a(c0593a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f6552e) + ((Objects.hashCode(this.f6551d) + ((Objects.hashCode(this.f6550c) + ((this.f6554g.hashCode() + AbstractC4549a.d(this.j, AbstractC4549a.d(this.f6556i, (this.f6553f.hashCode() + ((this.f6548a.hashCode() + AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f6555h.f6421i)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        F f5 = this.f6555h;
        sb2.append(f5.f6416d);
        sb2.append(':');
        sb2.append(f5.f6417e);
        sb2.append(", ");
        sb2.append("proxySelector=" + this.f6554g);
        sb2.append('}');
        return sb2.toString();
    }
}
