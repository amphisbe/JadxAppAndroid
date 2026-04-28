package L0;

import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0537i {
    public final AbstractC0529a j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y0.W f5207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y0.V f5208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0544p f5209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0543o f5210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5212q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5213r;

    public r(AbstractC0529a abstractC0529a, boolean z3) {
        boolean z7;
        this.j = abstractC0529a;
        if (z3) {
            abstractC0529a.getClass();
            z7 = true;
        } else {
            z7 = false;
        }
        this.k = z7;
        this.f5207l = new y0.W();
        this.f5208m = new y0.V();
        abstractC0529a.getClass();
        this.f5209n = new C0544p(new C0545q(abstractC0529a.f()), y0.W.f39008q, C0544p.f5203e);
    }

    @Override // L0.AbstractC0529a
    public final C4663z f() {
        return this.j.f();
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void g() {
    }

    @Override // L0.AbstractC0529a
    public final void i(O0.e eVar) {
        this.f5178i = eVar;
        this.f5177h = A0.A.l(null);
        if (this.k) {
            return;
        }
        this.f5211p = true;
        r(null, this.j);
    }

    @Override // L0.AbstractC0529a
    public final void k(InterfaceC0548u interfaceC0548u) {
        C0543o c0543o = (C0543o) interfaceC0548u;
        if (c0543o.f5200e != null) {
            AbstractC0529a abstractC0529a = c0543o.f5199d;
            abstractC0529a.getClass();
            abstractC0529a.k(c0543o.f5200e);
        }
        if (interfaceC0548u == this.f5210o) {
            this.f5210o = null;
        }
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void m() {
        this.f5212q = false;
        this.f5211p = false;
        super.m();
    }

    @Override // L0.AbstractC0537i
    public final C0549v p(Object obj, C0549v c0549v) {
        Object obj2 = c0549v.f38968a;
        Object obj3 = this.f5209n.f5205d;
        if (obj3 != null && obj3.equals(obj2)) {
            obj2 = C0544p.f5203e;
        }
        return c0549v.b(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // L0.AbstractC0537i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.lang.Object r16, L0.AbstractC0529a r17, y0.X r18) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.r.q(java.lang.Object, L0.a, y0.X):void");
    }

    @Override // L0.AbstractC0529a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C0543o a(C0549v c0549v, O0.c cVar, long j) {
        C0543o c0543o = new C0543o(c0549v, cVar, j);
        A0.b.g(c0543o.f5199d == null);
        AbstractC0529a abstractC0529a = this.j;
        c0543o.f5199d = abstractC0529a;
        if (this.f5212q) {
            Object obj = this.f5209n.f5205d;
            Object obj2 = c0549v.f38968a;
            if (obj != null && obj2.equals(C0544p.f5203e)) {
                obj2 = this.f5209n.f5205d;
            }
            c0543o.e(c0549v.b(obj2));
        } else {
            this.f5210o = c0543o;
            if (!this.f5211p) {
                this.f5211p = true;
                r(null, abstractC0529a);
            }
        }
        return c0543o;
    }

    public final void t(long j) {
        C0543o c0543o = this.f5210o;
        int iB = this.f5209n.b(c0543o.f5196a.f38968a);
        if (iB == -1) {
            return;
        }
        C0544p c0544p = this.f5209n;
        y0.V v10 = this.f5208m;
        c0544p.f(iB, v10, false);
        long j9 = v10.f39004d;
        if (j9 != -9223372036854775807L && j >= j9) {
            j = Math.max(0L, j9 - 1);
        }
        c0543o.f5202g = j;
    }
}
