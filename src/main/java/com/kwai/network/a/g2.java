package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l2 f22112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g3 f22113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t2 f22114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w2 f22115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c3 f22116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k2 f22117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h3 f22118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f2 f22119h;

    public g2() {
        a();
    }

    public g2 a() {
        this.f22112a = null;
        this.f22113b = null;
        this.f22114c = null;
        this.f22115d = null;
        this.f22116e = null;
        this.f22117f = null;
        this.f22118g = null;
        this.f22119h = null;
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
            if (iJ == 10) {
                if (this.f22112a == null) {
                    this.f22112a = new l2();
                }
                abstractC3138e = this.f22112a;
            } else if (iJ == 18) {
                if (this.f22113b == null) {
                    this.f22113b = new g3();
                }
                abstractC3138e = this.f22113b;
            } else if (iJ == 26) {
                if (this.f22114c == null) {
                    this.f22114c = new t2();
                }
                abstractC3138e = this.f22114c;
            } else if (iJ == 34) {
                if (this.f22115d == null) {
                    this.f22115d = new w2();
                }
                abstractC3138e = this.f22115d;
            } else if (iJ == 42) {
                if (this.f22116e == null) {
                    this.f22116e = new c3();
                }
                abstractC3138e = this.f22116e;
            } else if (iJ == 50) {
                if (this.f22117f == null) {
                    this.f22117f = new k2();
                }
                abstractC3138e = this.f22117f;
            } else if (iJ == 58) {
                if (this.f22118g == null) {
                    this.f22118g = new h3();
                }
                abstractC3138e = this.f22118g;
            } else if (iJ == 66) {
                if (this.f22119h == null) {
                    this.f22119h = new f2();
                }
                abstractC3138e = this.f22119h;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(abstractC3138e);
        }
        return this;
    }
}
