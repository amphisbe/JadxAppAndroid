package L0;

import a1.C0694b;
import android.net.Uri;
import f1.C3423d;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.C f5028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.facebook.applinks.a f5029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f5030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.e f5031e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f5033g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5035i;
    public C0.m j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public S f5036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5037m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ K f5038n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R0.q f5032f = new R0.q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5034h = true;
    public long k = -1;

    public H(K k, Uri uri, C0.j jVar, com.facebook.applinks.a aVar, K k9, A0.e eVar) {
        this.f5038n = k;
        this.f5027a = uri;
        this.f5028b = new C0.C(jVar);
        this.f5029c = aVar;
        this.f5030d = k9;
        this.f5031e = eVar;
        C0542n.f5195a.getAndIncrement();
        this.j = a(0L);
    }

    public final C0.m a(long j) {
        Collections.emptyMap();
        this.f5038n.getClass();
        Map map = K.f5043L;
        Uri uri = this.f5027a;
        A0.b.i(uri, "The uri must be set.");
        return new C0.m(uri, 0L, 1, null, map, j, -1L, null, 6);
    }

    public final void b() {
        C0.j c0541m;
        int i7;
        int iB = 0;
        while (iB == 0 && !this.f5033g) {
            try {
                long j = this.f5032f.f6876a;
                C0.m mVarA = a(j);
                this.j = mVarA;
                long jA = this.f5028b.a(mVarA);
                this.k = jA;
                if (jA != -1) {
                    this.k = jA + j;
                }
                this.f5038n.f5069q = C0694b.a(this.f5028b.f644a.getResponseHeaders());
                C0.C c5 = this.f5028b;
                C0694b c0694b = this.f5038n.f5069q;
                if (c0694b == null || (i7 = c0694b.f9062f) == -1) {
                    c0541m = c5;
                } else {
                    c0541m = new C0541m(c5, i7, this);
                    K k = this.f5038n;
                    k.getClass();
                    S sO = k.o(new J(0, true));
                    this.f5036l = sO;
                    sO.a(K.f5044M);
                }
                long jG = j;
                this.f5029c.K(c0541m, this.f5027a, this.f5028b.f644a.getResponseHeaders(), j, this.k, this.f5030d);
                if (this.f5038n.f5069q != null) {
                    R0.n nVar = (R0.n) this.f5029c.f19558c;
                    if (nVar instanceof C3423d) {
                        ((C3423d) nVar).f31724q = true;
                    }
                }
                if (this.f5034h) {
                    com.facebook.applinks.a aVar = this.f5029c;
                    long j9 = this.f5035i;
                    R0.n nVar2 = (R0.n) aVar.f19558c;
                    nVar2.getClass();
                    nVar2.seek(jG, j9);
                    this.f5034h = false;
                }
                while (true) {
                    long j10 = jG;
                    while (iB == 0 && !this.f5033g) {
                        try {
                            A0.e eVar = this.f5031e;
                            synchronized (eVar) {
                                while (!eVar.f27a) {
                                    eVar.wait();
                                }
                            }
                            com.facebook.applinks.a aVar2 = this.f5029c;
                            R0.q qVar = this.f5032f;
                            R0.n nVar3 = (R0.n) aVar2.f19558c;
                            nVar3.getClass();
                            R0.k kVar = (R0.k) aVar2.f19559d;
                            kVar.getClass();
                            iB = nVar3.b(kVar, qVar);
                            jG = this.f5029c.G();
                            if (jG > this.f5038n.f5063i + j10) {
                                A0.e eVar2 = this.f5031e;
                                synchronized (eVar2) {
                                    eVar2.f27a = false;
                                }
                                K k9 = this.f5038n;
                                k9.f5067o.post(k9.f5066n);
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    break;
                }
                if (iB == 1) {
                    iB = 0;
                } else if (this.f5029c.G() != -1) {
                    this.f5032f.f6876a = this.f5029c.G();
                }
                I4.d.a(this.f5028b);
            } catch (Throwable th) {
                if (iB != 1 && this.f5029c.G() != -1) {
                    this.f5032f.f6876a = this.f5029c.G();
                }
                I4.d.a(this.f5028b);
                throw th;
            }
        }
    }
}
