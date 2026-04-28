package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.y;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public class t implements Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final List<u> f28615A = com.mbridge.msdk.thrid.okhttp.internal.c.a(u.HTTP_2, u.HTTP_1_1);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final List<i> f28616B = com.mbridge.msdk.thrid.okhttp.internal.c.a(i.f28217h, i.j);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l f28617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f28618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<u> f28619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<i> f28620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<r> f28621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<r> f28622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final n.c f28623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ProxySelector f28624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final k f28625i;
    final SocketFactory j;
    final SSLSocketFactory k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.tls.c f28626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final HostnameVerifier f28627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final e f28628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f28629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f28630p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final h f28631q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final m f28632r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final boolean f28633s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final boolean f28634t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final boolean f28635u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f28636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f28637w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f28638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f28639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f28640z;

    public static class a extends com.mbridge.msdk.thrid.okhttp.internal.a {
        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(p.a aVar, String str) {
            aVar.a(str);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void b(h hVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            hVar.b(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(p.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(h hVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            return hVar.a(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.c a(h hVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, a0 a0Var) {
            return hVar.a(aVar, gVar, a0Var);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.a aVar2) {
            return aVar.a(aVar2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public Socket a(h hVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar) {
            return hVar.a(aVar, gVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.d a(h hVar) {
            return hVar.f28211e;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public int a(y.a aVar) {
            return aVar.f28709c;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(i iVar, SSLSocket sSLSocket, boolean z3) {
            iVar.a(sSLSocket, z3);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public IOException a(d dVar, IOException iOException) {
            return ((v) dVar).a(iOException);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        l f28641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Proxy f28642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<u> f28643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<i> f28644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<r> f28645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<r> f28646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        n.c f28647g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ProxySelector f28648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        k f28649i;
        SocketFactory j;
        SSLSocketFactory k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.internal.tls.c f28650l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        HostnameVerifier f28651m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        e f28652n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f28653o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f28654p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        h f28655q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        m f28656r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f28657s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f28658t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f28659u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f28660v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f28661w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f28662x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f28663y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f28664z;

        public b() {
            this.f28645e = new ArrayList();
            this.f28646f = new ArrayList();
            this.f28641a = new l();
            this.f28643c = t.f28615A;
            this.f28644d = t.f28616B;
            this.f28647g = n.factory(n.NONE);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f28648h = proxySelector;
            if (proxySelector == null) {
                this.f28648h = new com.mbridge.msdk.thrid.okhttp.internal.proxy.a();
            }
            this.f28649i = k.f28581a;
            this.j = SocketFactory.getDefault();
            this.f28651m = com.mbridge.msdk.thrid.okhttp.internal.tls.d.f28569a;
            this.f28652n = e.f28079c;
            com.mbridge.msdk.thrid.okhttp.b bVar = com.mbridge.msdk.thrid.okhttp.b.f28050a;
            this.f28653o = bVar;
            this.f28654p = bVar;
            this.f28655q = new h();
            this.f28656r = m.f28590a;
            this.f28657s = true;
            this.f28658t = true;
            this.f28659u = true;
            this.f28660v = 0;
            this.f28661w = 10000;
            this.f28662x = 10000;
            this.f28663y = 10000;
            this.f28664z = 0;
        }

        public b a(long j, TimeUnit timeUnit) {
            this.f28660v = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b b(long j, TimeUnit timeUnit) {
            this.f28661w = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b c(long j, TimeUnit timeUnit) {
            this.f28664z = com.mbridge.msdk.thrid.okhttp.internal.c.a("interval", j, timeUnit);
            return this;
        }

        public b d(long j, TimeUnit timeUnit) {
            this.f28662x = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b e(long j, TimeUnit timeUnit) {
            this.f28663y = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b a(m mVar) {
            if (mVar == null) {
                throw new NullPointerException("dns == null");
            }
            this.f28656r = mVar;
            return this;
        }

        public b a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f28651m = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public b a(h hVar) {
            if (hVar != null) {
                this.f28655q = hVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        public b a(boolean z3) {
            this.f28659u = z3;
            return this;
        }

        public b a(l lVar) {
            if (lVar != null) {
                this.f28641a = lVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b a(List<u> list) {
            ArrayList arrayList = new ArrayList(list);
            u uVar = u.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(uVar) && !arrayList.contains(u.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(uVar) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (!arrayList.contains(u.HTTP_1_0)) {
                if (!arrayList.contains(null)) {
                    arrayList.remove(u.SPDY_3);
                    this.f28643c = Collections.unmodifiableList(arrayList);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
        }

        public b a(n nVar) {
            if (nVar != null) {
                this.f28647g = n.factory(nVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public t a() {
            return new t(this);
        }

        public b(t tVar) {
            ArrayList arrayList = new ArrayList();
            this.f28645e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f28646f = arrayList2;
            this.f28641a = tVar.f28617a;
            this.f28642b = tVar.f28618b;
            this.f28643c = tVar.f28619c;
            this.f28644d = tVar.f28620d;
            arrayList.addAll(tVar.f28621e);
            arrayList2.addAll(tVar.f28622f);
            this.f28647g = tVar.f28623g;
            this.f28648h = tVar.f28624h;
            this.f28649i = tVar.f28625i;
            this.j = tVar.j;
            this.k = tVar.k;
            this.f28650l = tVar.f28626l;
            this.f28651m = tVar.f28627m;
            this.f28652n = tVar.f28628n;
            this.f28653o = tVar.f28629o;
            this.f28654p = tVar.f28630p;
            this.f28655q = tVar.f28631q;
            this.f28656r = tVar.f28632r;
            this.f28657s = tVar.f28633s;
            this.f28658t = tVar.f28634t;
            this.f28659u = tVar.f28635u;
            this.f28660v = tVar.f28636v;
            this.f28661w = tVar.f28637w;
            this.f28662x = tVar.f28638x;
            this.f28663y = tVar.f28639y;
            this.f28664z = tVar.f28640z;
        }
    }

    static {
        com.mbridge.msdk.thrid.okhttp.internal.a.f28227a = new a();
    }

    public t() {
        this(new b());
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextE = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().e();
            sSLContextE.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextE.getSocketFactory();
        } catch (GeneralSecurityException e2) {
            throw com.mbridge.msdk.thrid.okhttp.internal.c.a("No System TLS", (Exception) e2);
        }
    }

    public SocketFactory A() {
        return this.j;
    }

    public SSLSocketFactory B() {
        return this.k;
    }

    public int C() {
        return this.f28639y;
    }

    public int b() {
        return this.f28636v;
    }

    public e c() {
        return this.f28628n;
    }

    public int e() {
        return this.f28637w;
    }

    public h f() {
        return this.f28631q;
    }

    public List<i> g() {
        return this.f28620d;
    }

    public k i() {
        return this.f28625i;
    }

    public l j() {
        return this.f28617a;
    }

    public m k() {
        return this.f28632r;
    }

    public n.c l() {
        return this.f28623g;
    }

    public boolean m() {
        return this.f28634t;
    }

    public boolean n() {
        return this.f28633s;
    }

    public HostnameVerifier o() {
        return this.f28627m;
    }

    public List<r> p() {
        return this.f28621e;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.cache.c q() {
        return null;
    }

    public List<r> r() {
        return this.f28622f;
    }

    public b s() {
        return new b(this);
    }

    public int t() {
        return this.f28640z;
    }

    public List<u> u() {
        return this.f28619c;
    }

    public Proxy v() {
        return this.f28618b;
    }

    public com.mbridge.msdk.thrid.okhttp.b w() {
        return this.f28629o;
    }

    public ProxySelector x() {
        return this.f28624h;
    }

    public int y() {
        return this.f28638x;
    }

    public boolean z() {
        return this.f28635u;
    }

    public t(b bVar) {
        boolean z3;
        this.f28617a = bVar.f28641a;
        this.f28618b = bVar.f28642b;
        this.f28619c = bVar.f28643c;
        List<i> list = bVar.f28644d;
        this.f28620d = list;
        this.f28621e = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.f28645e);
        this.f28622f = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.f28646f);
        this.f28623g = bVar.f28647g;
        this.f28624h = bVar.f28648h;
        this.f28625i = bVar.f28649i;
        this.j = bVar.j;
        Iterator<i> it = list.iterator();
        loop0: while (true) {
            z3 = false;
            while (it.hasNext()) {
                z3 = (z3 || it.next().b()) ? true : z3;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.k;
        if (sSLSocketFactory == null && z3) {
            X509TrustManager x509TrustManagerA = com.mbridge.msdk.thrid.okhttp.internal.c.a();
            this.k = a(x509TrustManagerA);
            this.f28626l = com.mbridge.msdk.thrid.okhttp.internal.tls.c.a(x509TrustManagerA);
        } else {
            this.k = sSLSocketFactory;
            this.f28626l = bVar.f28650l;
        }
        if (this.k != null) {
            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(this.k);
        }
        this.f28627m = bVar.f28651m;
        this.f28628n = bVar.f28652n.a(this.f28626l);
        this.f28629o = bVar.f28653o;
        this.f28630p = bVar.f28654p;
        this.f28631q = bVar.f28655q;
        this.f28632r = bVar.f28656r;
        this.f28633s = bVar.f28657s;
        this.f28634t = bVar.f28658t;
        this.f28635u = bVar.f28659u;
        this.f28636v = bVar.f28660v;
        this.f28637w = bVar.f28661w;
        this.f28638x = bVar.f28662x;
        this.f28639y = bVar.f28663y;
        this.f28640z = bVar.f28664z;
        if (this.f28621e.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f28621e);
        }
        if (this.f28622f.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f28622f);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.b a() {
        return this.f28630p;
    }

    public d a(w wVar) {
        return v.a(this, wVar, false);
    }
}
