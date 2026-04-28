package Pb;

import a5.AbstractC0702b;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class N implements Cloneable, InterfaceC0601i {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final List f6463C = Qb.c.k(O.HTTP_2, O.HTTP_1_1);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final List f6464D = Qb.c.k(C0608p.f6622e, C0608p.f6624g);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final long f6465A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final V6.c f6466B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0611t f6467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R1.q f6468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f6469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f6470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0615x f6471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0612u f6473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6475i;
    public final InterfaceC0610s j;
    public final C0599g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0612u f6476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ProxySelector f6477m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0612u f6478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SocketFactory f6479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SSLSocketFactory f6480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final X509TrustManager f6481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f6482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f6483s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final cc.c f6484t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0604l f6485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AbstractC0702b f6486v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6487w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f6488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f6489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f6490z;

    public N(M builder) throws NoSuchAlgorithmException, KeyStoreException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f6467a = builder.f6439a;
        this.f6468b = builder.f6440b;
        this.f6469c = Qb.c.w(builder.f6441c);
        this.f6470d = Qb.c.w(builder.f6442d);
        this.f6471e = builder.f6443e;
        this.f6472f = builder.f6444f;
        this.f6473g = builder.f6445g;
        this.f6474h = builder.f6446h;
        this.f6475i = builder.f6447i;
        this.j = builder.j;
        this.k = builder.k;
        this.f6476l = builder.f6448l;
        ProxySelector proxySelector = builder.f6449m;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.f6477m = proxySelector == null ? ac.a.f9166a : proxySelector;
        this.f6478n = builder.f6450n;
        this.f6479o = builder.f6451o;
        List list = builder.f6454r;
        this.f6482r = list;
        this.f6483s = builder.f6455s;
        this.f6484t = builder.f6456t;
        this.f6487w = builder.f6459w;
        this.f6488x = builder.f6460x;
        this.f6489y = builder.f6461y;
        this.f6490z = builder.f6462z;
        this.f6465A = builder.f6437A;
        V6.c cVar = builder.f6438B;
        this.f6466B = cVar == null ? new V6.c(20) : cVar;
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            this.f6480p = null;
            this.f6486v = null;
            this.f6481q = null;
            this.f6485u = C0604l.f6601c;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((C0608p) it.next()).f6625a) {
                    SSLSocketFactory sSLSocketFactory = builder.f6452p;
                    if (sSLSocketFactory != null) {
                        this.f6480p = sSLSocketFactory;
                        AbstractC0702b certificateChainCleaner = builder.f6458v;
                        Intrinsics.checkNotNull(certificateChainCleaner);
                        this.f6486v = certificateChainCleaner;
                        X509TrustManager x509TrustManager = builder.f6453q;
                        Intrinsics.checkNotNull(x509TrustManager);
                        this.f6481q = x509TrustManager;
                        C0604l c0604l = builder.f6457u;
                        Intrinsics.checkNotNull(certificateChainCleaner);
                        c0604l.getClass();
                        Intrinsics.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
                        this.f6485u = Intrinsics.areEqual(c0604l.f6603b, certificateChainCleaner) ? c0604l : new C0604l(c0604l.f6602a, certificateChainCleaner);
                    } else {
                        Yb.n nVar = Yb.n.f8716a;
                        X509TrustManager trustManager = Yb.n.f8716a.m();
                        this.f6481q = trustManager;
                        Yb.n nVar2 = Yb.n.f8716a;
                        Intrinsics.checkNotNull(trustManager);
                        this.f6480p = nVar2.l(trustManager);
                        Intrinsics.checkNotNull(trustManager);
                        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
                        AbstractC0702b certificateChainCleaner2 = Yb.n.f8716a.b(trustManager);
                        this.f6486v = certificateChainCleaner2;
                        C0604l c0604l2 = builder.f6457u;
                        Intrinsics.checkNotNull(certificateChainCleaner2);
                        c0604l2.getClass();
                        Intrinsics.checkNotNullParameter(certificateChainCleaner2, "certificateChainCleaner");
                        this.f6485u = Intrinsics.areEqual(c0604l2.f6603b, certificateChainCleaner2) ? c0604l2 : new C0604l(c0604l2.f6602a, certificateChainCleaner2);
                    }
                }
            }
            this.f6480p = null;
            this.f6486v = null;
            this.f6481q = null;
            this.f6485u = C0604l.f6601c;
        }
        List list3 = this.f6469c;
        Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        List list4 = this.f6470d;
        Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list4.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list4).toString());
        }
        List list5 = this.f6482r;
        boolean z3 = list5 instanceof Collection;
        X509TrustManager x509TrustManager2 = this.f6481q;
        AbstractC0702b abstractC0702b = this.f6486v;
        SSLSocketFactory sSLSocketFactory2 = this.f6480p;
        if (!z3 || !list5.isEmpty()) {
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                if (((C0608p) it2.next()).f6625a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (abstractC0702b == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (abstractC0702b != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!Intrinsics.areEqual(this.f6485u, C0604l.f6601c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final M a() {
        Intrinsics.checkNotNullParameter(this, "okHttpClient");
        M m3 = new M();
        m3.f6439a = this.f6467a;
        m3.f6440b = this.f6468b;
        K9.r.o0(this.f6469c, m3.f6441c);
        K9.r.o0(this.f6470d, m3.f6442d);
        m3.f6443e = this.f6471e;
        m3.f6444f = this.f6472f;
        m3.f6445g = this.f6473g;
        m3.f6446h = this.f6474h;
        m3.f6447i = this.f6475i;
        m3.j = this.j;
        m3.k = this.k;
        m3.f6448l = this.f6476l;
        m3.f6449m = this.f6477m;
        m3.f6450n = this.f6478n;
        m3.f6451o = this.f6479o;
        m3.f6452p = this.f6480p;
        m3.f6453q = this.f6481q;
        m3.f6454r = this.f6482r;
        m3.f6455s = this.f6483s;
        m3.f6456t = this.f6484t;
        m3.f6457u = this.f6485u;
        m3.f6458v = this.f6486v;
        m3.f6459w = this.f6487w;
        m3.f6460x = this.f6488x;
        m3.f6461y = this.f6489y;
        m3.f6462z = this.f6490z;
        m3.f6437A = this.f6465A;
        m3.f6438B = this.f6466B;
        return m3;
    }

    public final Tb.j b(Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new Tb.j(this, request);
    }

    public final Object clone() {
        return super.clone();
    }

    public N() {
        this(new M());
    }
}
