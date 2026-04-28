package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class l2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m2 f22565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r2 f22567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e3 f22568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d3 f22569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p2 f22570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j2 f22571h;

    public l2() {
        a();
    }

    public l2 a() {
        this.f22564a = 0;
        this.f22565b = null;
        this.f22566c = "";
        this.f22567d = null;
        this.f22568e = null;
        this.f22569f = null;
        this.f22570g = null;
        this.f22571h = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        AbstractC3138e abstractC3138e;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 18) {
                    if (this.f22565b == null) {
                        this.f22565b = new m2();
                    }
                    abstractC3138e = this.f22565b;
                } else if (iJ == 26) {
                    this.f22566c = c3134a.i();
                } else if (iJ == 34) {
                    if (this.f22567d == null) {
                        this.f22567d = new r2();
                    }
                    abstractC3138e = this.f22567d;
                } else if (iJ == 42) {
                    if (this.f22568e == null) {
                        this.f22568e = new e3();
                    }
                    abstractC3138e = this.f22568e;
                } else if (iJ == 50) {
                    if (this.f22569f == null) {
                        this.f22569f = new d3();
                    }
                    abstractC3138e = this.f22569f;
                } else if (iJ == 58) {
                    if (this.f22570g == null) {
                        this.f22570g = new p2();
                    }
                    abstractC3138e = this.f22570g;
                } else if (iJ == 66) {
                    if (this.f22571h == null) {
                        this.f22571h = new j2();
                    }
                    abstractC3138e = this.f22571h;
                } else if (!c3134a.f(iJ)) {
                    break;
                }
                c3134a.a(abstractC3138e);
            } else {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1) {
                    this.f22564a = iG;
                }
            }
        }
        return this;
    }
}
