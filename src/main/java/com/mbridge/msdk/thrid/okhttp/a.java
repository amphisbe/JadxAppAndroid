package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.q;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f28038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f28039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SocketFactory f28040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f28041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<u> f28042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<i> f28043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ProxySelector f28044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Proxy f28045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final SSLSocketFactory f28046i;
    final HostnameVerifier j;
    final e k;

    public a(String str, int i7, m mVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, e eVar, b bVar, Proxy proxy, List<u> list, List<i> list2, ProxySelector proxySelector) {
        this.f28038a = new q.a().e(sSLSocketFactory != null ? "https" : "http").b(str).a(i7).a();
        if (mVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.f28039b = mVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f28040c = socketFactory;
        if (bVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f28041d = bVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f28042e = com.mbridge.msdk.thrid.okhttp.internal.c.a(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f28043f = com.mbridge.msdk.thrid.okhttp.internal.c.a(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f28044g = proxySelector;
        this.f28045h = proxy;
        this.f28046i = sSLSocketFactory;
        this.j = hostnameVerifier;
        this.k = eVar;
    }

    public e a() {
        return this.k;
    }

    public List<i> b() {
        return this.f28043f;
    }

    public m c() {
        return this.f28039b;
    }

    public HostnameVerifier d() {
        return this.j;
    }

    public List<u> e() {
        return this.f28042e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f28038a.equals(aVar.f28038a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public Proxy f() {
        return this.f28045h;
    }

    public b g() {
        return this.f28041d;
    }

    public ProxySelector h() {
        return this.f28044g;
    }

    public int hashCode() {
        int iHashCode = (this.f28044g.hashCode() + ((this.f28043f.hashCode() + ((this.f28042e.hashCode() + ((this.f28041d.hashCode() + ((this.f28039b.hashCode() + ((this.f28038a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.f28045h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f28046i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        e eVar = this.k;
        return iHashCode4 + (eVar != null ? eVar.hashCode() : 0);
    }

    public SocketFactory i() {
        return this.f28040c;
    }

    public SSLSocketFactory j() {
        return this.f28046i;
    }

    public q k() {
        return this.f28038a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        sb2.append(this.f28038a.g());
        sb2.append(":");
        sb2.append(this.f28038a.j());
        if (this.f28045h != null) {
            sb2.append(", proxy=");
            sb2.append(this.f28045h);
        } else {
            sb2.append(", proxySelector=");
            sb2.append(this.f28044g);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public boolean a(a aVar) {
        return this.f28039b.equals(aVar.f28039b) && this.f28041d.equals(aVar.f28041d) && this.f28042e.equals(aVar.f28042e) && this.f28043f.equals(aVar.f28043f) && this.f28044g.equals(aVar.f28044g) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28045h, aVar.f28045h) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28046i, aVar.f28046i) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.j, aVar.j) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.k, aVar.k) && k().j() == aVar.k().j();
    }
}
