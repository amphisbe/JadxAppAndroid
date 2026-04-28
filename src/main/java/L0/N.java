package L0;

import java.util.concurrent.ExecutorService;
import y0.C4661x;
import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class N extends AbstractC0529a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4663z f5084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4661x f5085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0.i f5086i;
    public final F0.r j;
    public final I0.h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Z5.e f5087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public O0.e f5093r;

    public N(C4663z c4663z, C0.i iVar, F0.r rVar, I0.h hVar, Z5.e eVar, int i7) {
        C4661x c4661x = c4663z.f39223b;
        c4661x.getClass();
        this.f5085h = c4661x;
        this.f5084g = c4663z;
        this.f5086i = iVar;
        this.j = rVar;
        this.k = hVar;
        this.f5087l = eVar;
        this.f5088m = i7;
        this.f5089n = true;
        this.f5090o = -9223372036854775807L;
    }

    @Override // L0.AbstractC0529a
    public final InterfaceC0548u a(C0549v c0549v, O0.c cVar, long j) {
        C0.j jVarCreateDataSource = this.f5086i.createDataSource();
        O0.e eVar = this.f5093r;
        if (eVar != null) {
            jVarCreateDataSource.b(eVar);
        }
        int i7 = 0;
        return new K(this.f5085h.f39218a, jVarCreateDataSource, new com.facebook.applinks.a((R0.l) this.j.f2839b), this.k, new I0.d(this.f5145d.f3885c, i7, c0549v), this.f5087l, new I0.d(this.f5144c.f3885c, i7, c0549v), this, cVar, this.f5088m);
    }

    @Override // L0.AbstractC0529a
    public final C4663z f() {
        return this.f5084g;
    }

    @Override // L0.AbstractC0529a
    public final void g() {
    }

    @Override // L0.AbstractC0529a
    public final void i(O0.e eVar) {
        this.f5093r = eVar;
        this.k.getClass();
        p();
    }

    @Override // L0.AbstractC0529a
    public final void k(InterfaceC0548u interfaceC0548u) {
        K k = (K) interfaceC0548u;
        if (k.f5073u) {
            for (S s3 : k.f5070r) {
                s3.f();
                V6.c cVar = s3.f5117i;
                if (cVar != null) {
                    cVar.D(s3.f5113e);
                    s3.f5117i = null;
                    s3.f5116h = null;
                }
            }
        }
        O0.j jVar = k.j;
        O0.h hVar = jVar.f6042b;
        if (hVar != null) {
            hVar.b(true);
        }
        C1.p pVar = new C1.p(k, 6);
        ExecutorService executorService = jVar.f6041a;
        executorService.execute(pVar);
        executorService.shutdown();
        k.f5067o.removeCallbacksAndMessages(null);
        k.f5068p = null;
        k.f5054K = true;
    }

    @Override // L0.AbstractC0529a
    public final void m() {
        this.k.getClass();
    }

    public final void p() {
        y0.X w9 = new W(this.f5090o, this.f5091p, this.f5092q, this.f5084g);
        if (this.f5089n) {
            w9 = new L(w9);
        }
        j(w9);
    }

    public final void q(long j, boolean z3, boolean z7) {
        if (j == -9223372036854775807L) {
            j = this.f5090o;
        }
        if (!this.f5089n && this.f5090o == j && this.f5091p == z3 && this.f5092q == z7) {
            return;
        }
        this.f5090o = j;
        this.f5091p = z3;
        this.f5092q = z7;
        this.f5089n = false;
        p();
    }
}
