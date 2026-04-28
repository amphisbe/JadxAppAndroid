package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class h3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j2 f22232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j2 f22233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j2 f22235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j2 f22240i;

    public h3() {
        a();
    }

    public h3 a() {
        this.f22232a = null;
        this.f22233b = null;
        this.f22234c = 0L;
        this.f22235d = null;
        this.f22236e = "";
        this.f22237f = "";
        this.f22238g = "";
        this.f22239h = 0;
        this.f22240i = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        j2 j2Var;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.f22232a == null) {
                    this.f22232a = new j2();
                }
                j2Var = this.f22232a;
            } else if (iJ == 18) {
                if (this.f22233b == null) {
                    this.f22233b = new j2();
                }
                j2Var = this.f22233b;
            } else if (iJ == 24) {
                this.f22234c = c3134a.h();
            } else if (iJ == 34) {
                if (this.f22235d == null) {
                    this.f22235d = new j2();
                }
                c3134a.a(this.f22235d);
            } else if (iJ == 42) {
                this.f22236e = c3134a.i();
            } else if (iJ == 50) {
                this.f22237f = c3134a.i();
            } else if (iJ == 58) {
                this.f22238g = c3134a.i();
            } else if (iJ == 64) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.f22239h = iG;
                }
            } else if (iJ == 74) {
                if (this.f22240i == null) {
                    this.f22240i = new j2();
                }
                c3134a.a(this.f22240i);
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(j2Var);
        }
        return this;
    }
}
