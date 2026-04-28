package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class w2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p2 f23549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p2 f23550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j2 f23551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j2 f23553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f23554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a[] f23555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23556i;
    public boolean j;
    public b[] k;

    public static final class a extends AbstractC3138e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static volatile a[] f23557c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f23559b;

        public a() {
            a();
        }

        public static a[] b() {
            if (f23557c == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f23557c == null) {
                            f23557c = new a[0];
                        }
                    } finally {
                    }
                }
            }
            return f23557c;
        }

        public a a() {
            this.f23558a = "";
            this.f23559b = "";
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 10) {
                    this.f23558a = c3134a.i();
                } else if (iJ == 18) {
                    this.f23559b = c3134a.i();
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class b extends AbstractC3138e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static volatile b[] f23560c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String[] f23561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f23562b;

        public b() {
            a();
        }

        public static b[] b() {
            if (f23560c == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f23560c == null) {
                            f23560c = new b[0];
                        }
                    } finally {
                    }
                }
            }
            return f23560c;
        }

        public b a() {
            this.f23561a = C3140g.f22108c;
            this.f23562b = "";
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 10) {
                    int iA = C3140g.a(c3134a, 10);
                    String[] strArr = this.f23561a;
                    int length = strArr == null ? 0 : strArr.length;
                    int i7 = iA + length;
                    String[] strArr2 = new String[i7];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        strArr2[length] = c3134a.i();
                        c3134a.j();
                        length++;
                    }
                    strArr2[length] = c3134a.i();
                    this.f23561a = strArr2;
                } else if (iJ == 18) {
                    this.f23562b = c3134a.i();
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class c extends AbstractC3138e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static volatile c[] f23563c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f23565b;

        public c() {
            a();
        }

        public static c[] b() {
            if (f23563c == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f23563c == null) {
                            f23563c = new c[0];
                        }
                    } finally {
                    }
                }
            }
            return f23563c;
        }

        public c a() {
            this.f23564a = "";
            this.f23565b = "";
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ == 10) {
                    this.f23564a = c3134a.i();
                } else if (iJ == 18) {
                    this.f23565b = c3134a.i();
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public w2() {
        a();
    }

    public w2 a() {
        this.f23548a = "";
        this.f23549b = null;
        this.f23550c = null;
        this.f23551d = null;
        this.f23552e = 0;
        this.f23553f = null;
        this.f23554g = c.b();
        this.f23555h = a.b();
        this.f23556i = 0;
        this.j = false;
        this.k = b.b();
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        AbstractC3138e abstractC3138e;
        while (true) {
            int iJ = c3134a.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    this.f23548a = c3134a.i();
                    continue;
                case 18:
                    if (this.f23549b == null) {
                        this.f23549b = new p2();
                    }
                    abstractC3138e = this.f23549b;
                    break;
                case 26:
                    if (this.f23550c == null) {
                        this.f23550c = new p2();
                    }
                    abstractC3138e = this.f23550c;
                    break;
                case 34:
                    if (this.f23551d == null) {
                        this.f23551d = new j2();
                    }
                    abstractC3138e = this.f23551d;
                    break;
                case 40:
                    int iG = c3134a.g();
                    if (iG == 0 || iG == 1 || iG == 2) {
                        this.f23552e = iG;
                    } else {
                        continue;
                    }
                    break;
                case 50:
                    if (this.f23553f == null) {
                        this.f23553f = new j2();
                    }
                    c3134a.a(this.f23553f);
                    continue;
                case 58:
                    int iA = C3140g.a(c3134a, 58);
                    c[] cVarArr = this.f23554g;
                    int length = cVarArr == null ? 0 : cVarArr.length;
                    int i7 = iA + length;
                    c[] cVarArr2 = new c[i7];
                    if (length != 0) {
                        System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        c cVar = new c();
                        cVarArr2[length] = cVar;
                        c3134a.a(cVar);
                        c3134a.j();
                        length++;
                    }
                    c cVar2 = new c();
                    cVarArr2[length] = cVar2;
                    c3134a.a(cVar2);
                    this.f23554g = cVarArr2;
                    continue;
                case 66:
                    int iA2 = C3140g.a(c3134a, 66);
                    a[] aVarArr = this.f23555h;
                    int length2 = aVarArr == null ? 0 : aVarArr.length;
                    int i9 = iA2 + length2;
                    a[] aVarArr2 = new a[i9];
                    if (length2 != 0) {
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length2);
                    }
                    while (length2 < i9 - 1) {
                        a aVar = new a();
                        aVarArr2[length2] = aVar;
                        c3134a.a(aVar);
                        c3134a.j();
                        length2++;
                    }
                    a aVar2 = new a();
                    aVarArr2[length2] = aVar2;
                    c3134a.a(aVar2);
                    this.f23555h = aVarArr2;
                    continue;
                case 72:
                    int iG2 = c3134a.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f23556i = iG2;
                            break;
                        default:
                            continue;
                    }
                    break;
                case 80:
                    this.j = c3134a.c();
                    continue;
                case 90:
                    int iA3 = C3140g.a(c3134a, 90);
                    b[] bVarArr = this.k;
                    int length3 = bVarArr == null ? 0 : bVarArr.length;
                    int i10 = iA3 + length3;
                    b[] bVarArr2 = new b[i10];
                    if (length3 != 0) {
                        System.arraycopy(bVarArr, 0, bVarArr2, 0, length3);
                    }
                    while (length3 < i10 - 1) {
                        b bVar = new b();
                        bVarArr2[length3] = bVar;
                        c3134a.a(bVar);
                        c3134a.j();
                        length3++;
                    }
                    b bVar2 = new b();
                    bVarArr2[length3] = bVar2;
                    c3134a.a(bVar2);
                    this.k = bVarArr2;
                    continue;
                default:
                    if (c3134a.f(iJ)) {
                        continue;
                    }
                    break;
            }
            c3134a.a(abstractC3138e);
        }
        return this;
    }
}
