package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class v2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f23457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p2 f23460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p2 f23461h;

    public static final class a extends AbstractC3138e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f23462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f23463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f23464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f23465d;

        public a() {
            a();
        }

        public a a() {
            this.f23462a = 0.0f;
            this.f23463b = 0.0f;
            this.f23464c = 0.0f;
            this.f23465d = 0.0f;
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 13) {
                    this.f23462a = Float.intBitsToFloat(c3134a.e());
                } else if (iJ == 21) {
                    this.f23463b = Float.intBitsToFloat(c3134a.e());
                } else if (iJ == 29) {
                    this.f23464c = Float.intBitsToFloat(c3134a.e());
                } else if (iJ == 37) {
                    this.f23465d = Float.intBitsToFloat(c3134a.e());
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public v2() {
        a();
    }

    public v2 a() {
        this.f23454a = 0;
        this.f23455b = 0;
        this.f23456c = null;
        this.f23457d = null;
        this.f23458e = 0.0f;
        this.f23459f = 0.0f;
        this.f23460g = null;
        this.f23461h = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        a aVar;
        p2 p2Var;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.f23454a = c3134a.g();
            } else if (iJ != 16) {
                if (iJ == 26) {
                    if (this.f23456c == null) {
                        this.f23456c = new a();
                    }
                    aVar = this.f23456c;
                } else if (iJ == 34) {
                    if (this.f23457d == null) {
                        this.f23457d = new a();
                    }
                    aVar = this.f23457d;
                } else if (iJ == 45) {
                    this.f23458e = Float.intBitsToFloat(c3134a.e());
                } else if (iJ != 53) {
                    if (iJ == 58) {
                        if (this.f23460g == null) {
                            this.f23460g = new p2();
                        }
                        p2Var = this.f23460g;
                    } else if (iJ == 66) {
                        if (this.f23461h == null) {
                            this.f23461h = new p2();
                        }
                        p2Var = this.f23461h;
                    } else if (!c3134a.f(iJ)) {
                        break;
                    }
                    c3134a.a(p2Var);
                } else {
                    this.f23459f = Float.intBitsToFloat(c3134a.e());
                }
                c3134a.a(aVar);
            } else {
                this.f23455b = c3134a.g();
            }
        }
        return this;
    }
}
