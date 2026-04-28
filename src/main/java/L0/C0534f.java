package L0;

import java.util.ArrayList;
import y0.C4663z;

/* JADX INFO: renamed from: L0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0534f extends AbstractC0537i {
    public final AbstractC0529a j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f5165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0.W f5166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0532d f5167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0533e f5168s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5170u;

    public C0534f(AbstractC0529a abstractC0529a, long j, long j9, boolean z3, boolean z7, boolean z10) {
        A0.b.e(j >= 0);
        abstractC0529a.getClass();
        this.j = abstractC0529a;
        this.k = j;
        this.f5161l = j9;
        this.f5162m = z3;
        this.f5163n = z7;
        this.f5164o = z10;
        this.f5165p = new ArrayList();
        this.f5166q = new y0.W();
    }

    @Override // L0.AbstractC0529a
    public final InterfaceC0548u a(C0549v c0549v, O0.c cVar, long j) {
        C0531c c0531c = new C0531c(this.j.a(c0549v, cVar, j), this.f5162m, this.f5169t, this.f5170u);
        this.f5165p.add(c0531c);
        return c0531c;
    }

    @Override // L0.AbstractC0529a
    public final C4663z f() {
        return this.j.f();
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void g() throws C0533e {
        C0533e c0533e = this.f5168s;
        if (c0533e != null) {
            throw c0533e;
        }
        super.g();
    }

    @Override // L0.AbstractC0529a
    public final void i(O0.e eVar) {
        this.f5178i = eVar;
        this.f5177h = A0.A.l(null);
        r(null, this.j);
    }

    @Override // L0.AbstractC0529a
    public final void k(InterfaceC0548u interfaceC0548u) {
        ArrayList arrayList = this.f5165p;
        A0.b.g(arrayList.remove(interfaceC0548u));
        this.j.k(((C0531c) interfaceC0548u).f5151a);
        if (!arrayList.isEmpty() || this.f5163n) {
            return;
        }
        C0532d c0532d = this.f5167r;
        c0532d.getClass();
        s(c0532d.f5189b);
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void m() {
        super.m();
        this.f5168s = null;
        this.f5167r = null;
    }

    @Override // L0.AbstractC0537i
    public final void q(Object obj, AbstractC0529a abstractC0529a, y0.X x3) {
        if (this.f5168s != null) {
            return;
        }
        s(x3);
    }

    public final void s(y0.X x3) {
        long j;
        long j9;
        long j10;
        y0.W w9 = this.f5166q;
        x3.m(0, w9, 0L);
        long j11 = w9.f39024p;
        C0532d c0532d = this.f5167r;
        ArrayList arrayList = this.f5165p;
        long j12 = this.f5161l;
        if (c0532d == null || arrayList.isEmpty() || this.f5163n) {
            boolean z3 = this.f5164o;
            long j13 = this.k;
            if (z3) {
                long j14 = w9.f39020l;
                j13 += j14;
                j = j14 + j12;
            } else {
                j = j12;
            }
            this.f5169t = j11 + j13;
            this.f5170u = j12 != Long.MIN_VALUE ? j11 + j : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                C0531c c0531c = (C0531c) arrayList.get(i7);
                long j15 = this.f5169t;
                long j16 = this.f5170u;
                c0531c.f5155e = j15;
                c0531c.f5156f = j16;
            }
            j9 = j;
            j10 = j13;
        } else {
            j10 = this.f5169t - j11;
            j9 = j12 != Long.MIN_VALUE ? this.f5170u - j11 : Long.MIN_VALUE;
        }
        try {
            C0532d c0532d2 = new C0532d(x3, j10, j9);
            this.f5167r = c0532d2;
            j(c0532d2);
        } catch (C0533e e2) {
            this.f5168s = e2;
        }
    }
}
