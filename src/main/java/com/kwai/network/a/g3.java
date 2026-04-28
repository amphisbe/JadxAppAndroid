package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class g3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p2 f22121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u2 f22124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f22126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j2 f22127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j2 f22128i;
    public int j;
    public p2 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f22129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b[] f22130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p2 f22131n;

    public static final class a extends AbstractC3138e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22133b;

        public a() {
            a();
        }

        public a a() {
            this.f22132a = 0;
            this.f22133b = 0;
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 8) {
                    int iG = c3134a.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.f22132a = iG;
                    }
                } else if (iJ == 16) {
                    int iG2 = c3134a.g();
                    if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3) {
                        this.f22133b = iG2;
                    }
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class b extends AbstractC3138e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static volatile b[] f22134e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public y2 f22136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s2 f22137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22138d;

        public b() {
            a();
        }

        public static b[] b() {
            if (f22134e == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f22134e == null) {
                            f22134e = new b[0];
                        }
                    } finally {
                    }
                }
            }
            return f22134e;
        }

        public b a() {
            this.f22135a = "";
            this.f22136b = null;
            this.f22137c = null;
            this.f22138d = 0;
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
                if (iJ != 10) {
                    if (iJ == 18) {
                        if (this.f22136b == null) {
                            this.f22136b = new y2();
                        }
                        abstractC3138e = this.f22136b;
                    } else if (iJ == 26) {
                        if (this.f22137c == null) {
                            this.f22137c = new s2();
                        }
                        abstractC3138e = this.f22137c;
                    } else if (iJ == 32) {
                        int iG = c3134a.g();
                        if (iG == 0 || iG == 1 || iG == 2) {
                            this.f22138d = iG;
                        }
                    } else if (!c3134a.f(iJ)) {
                        break;
                    }
                    c3134a.a(abstractC3138e);
                } else {
                    this.f22135a = c3134a.i();
                }
            }
            return this;
        }
    }

    public g3() {
        a();
    }

    public g3 a() {
        this.f22120a = "";
        this.f22121b = null;
        this.f22122c = "";
        this.f22123d = "";
        this.f22124e = null;
        this.f22125f = 0;
        this.f22126g = null;
        this.f22127h = null;
        this.f22128i = null;
        this.j = 0;
        this.k = null;
        this.f22129l = "";
        this.f22130m = b.b();
        this.f22131n = null;
        return this;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        AbstractC3138e abstractC3138e;
        AbstractC3138e abstractC3138e2;
        p2 p2Var;
        while (true) {
            int iJ = c3134a.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    this.f22120a = c3134a.i();
                    break;
                case 18:
                    if (this.f22121b == null) {
                        this.f22121b = new p2();
                    }
                    abstractC3138e = this.f22121b;
                    c3134a.a(abstractC3138e);
                    break;
                case 26:
                    this.f22122c = c3134a.i();
                    break;
                case 34:
                    this.f22123d = c3134a.i();
                    break;
                case 42:
                    if (this.f22124e == null) {
                        this.f22124e = new u2();
                    }
                    abstractC3138e = this.f22124e;
                    c3134a.a(abstractC3138e);
                    break;
                case 48:
                    int iG = c3134a.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.f22125f = iG;
                    }
                    break;
                case 58:
                    if (this.f22126g == null) {
                        this.f22126g = new a();
                    }
                    abstractC3138e2 = this.f22126g;
                    c3134a.a(abstractC3138e2);
                    break;
                case 66:
                    if (this.f22127h == null) {
                        this.f22127h = new j2();
                    }
                    abstractC3138e2 = this.f22127h;
                    c3134a.a(abstractC3138e2);
                    break;
                case 74:
                    if (this.f22128i == null) {
                        this.f22128i = new j2();
                    }
                    abstractC3138e2 = this.f22128i;
                    c3134a.a(abstractC3138e2);
                    break;
                case 80:
                    int iG2 = c3134a.g();
                    if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3) {
                        this.j = iG2;
                    }
                    break;
                case 90:
                    if (this.k == null) {
                        this.k = new p2();
                    }
                    p2Var = this.k;
                    c3134a.a(p2Var);
                    break;
                case 98:
                    this.f22129l = c3134a.i();
                    break;
                case 106:
                    int iA = C3140g.a(c3134a, 106);
                    b[] bVarArr = this.f22130m;
                    int length = bVarArr == null ? 0 : bVarArr.length;
                    int i7 = iA + length;
                    b[] bVarArr2 = new b[i7];
                    if (length != 0) {
                        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        b bVar = new b();
                        bVarArr2[length] = bVar;
                        c3134a.a(bVar);
                        c3134a.j();
                        length++;
                    }
                    b bVar2 = new b();
                    bVarArr2[length] = bVar2;
                    c3134a.a(bVar2);
                    this.f22130m = bVarArr2;
                    break;
                case 114:
                    if (this.f22131n == null) {
                        this.f22131n = new p2();
                    }
                    p2Var = this.f22131n;
                    c3134a.a(p2Var);
                    break;
                default:
                    if (!c3134a.f(iJ)) {
                    }
                    break;
            }
        }
        return this;
    }
}
