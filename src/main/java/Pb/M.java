package Pb;

import a5.AbstractC0702b;
import com.ss.ttvideoengine.net.TLSSocketFactory;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class M {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f6437A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public V6.c f6438B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0611t f6439a = new C0611t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public R1.q f6440b = new R1.q(27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6441c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6442d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0615x f6443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0612u f6445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6447i;
    public InterfaceC0610s j;
    public C0599g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0612u f6448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ProxySelector f6449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0612u f6450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SocketFactory f6451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SSLSocketFactory f6452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X509TrustManager f6453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f6454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f6455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public cc.c f6456t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0604l f6457u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbstractC0702b f6458v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6459w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6460x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6461y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f6462z;

    public M() {
        AbstractC0616y abstractC0616y = AbstractC0616y.NONE;
        Intrinsics.checkNotNullParameter(abstractC0616y, "<this>");
        this.f6443e = new F0.r(abstractC0616y, 8);
        this.f6444f = true;
        C0612u c0612u = InterfaceC0594b.f6557a;
        this.f6445g = c0612u;
        this.f6446h = true;
        this.f6447i = true;
        this.j = InterfaceC0610s.f6640b;
        this.f6448l = C0612u.f6645c;
        this.f6450n = c0612u;
        SocketFactory socketFactory = SocketFactory.getDefault();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault()");
        this.f6451o = socketFactory;
        this.f6454r = N.f6464D;
        this.f6455s = N.f6463C;
        this.f6456t = cc.c.f12227a;
        this.f6457u = C0604l.f6601c;
        this.f6460x = 10000;
        this.f6461y = 10000;
        this.f6462z = 10000;
        this.f6437A = 1024L;
    }

    public final void a(H interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f6441c.add(interceptor);
    }

    public final void b(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f6460x = Qb.c.b(j, unit);
    }

    public final void c(List protocols) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        ArrayList arrayListD1 = K9.t.d1(protocols);
        O o9 = O.H2_PRIOR_KNOWLEDGE;
        if (!arrayListD1.contains(o9) && !arrayListD1.contains(O.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayListD1).toString());
        }
        if (arrayListD1.contains(o9) && arrayListD1.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayListD1).toString());
        }
        if (arrayListD1.contains(O.HTTP_1_0)) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayListD1).toString());
        }
        Intrinsics.checkNotNull(arrayListD1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
        if (arrayListD1.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        arrayListD1.remove(O.SPDY_3);
        if (!Intrinsics.areEqual(arrayListD1, this.f6455s)) {
            this.f6438B = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayListD1);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
        this.f6455s = listUnmodifiableList;
    }

    public final void d(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f6461y = Qb.c.b(j, unit);
    }

    public final void e(TLSSocketFactory sslSocketFactory, X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        if (!Intrinsics.areEqual(sslSocketFactory, this.f6452p) || !Intrinsics.areEqual(trustManager, this.f6453q)) {
            this.f6438B = null;
        }
        this.f6452p = sslSocketFactory;
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        Yb.n nVar = Yb.n.f8716a;
        this.f6458v = Yb.n.f8716a.b(trustManager);
        this.f6453q = trustManager;
    }

    public final void f(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f6462z = Qb.c.b(j, unit);
    }
}
