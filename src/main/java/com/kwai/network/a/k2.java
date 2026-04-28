package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class k2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y2 f22475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a[] f22476b;

    public static final class a extends AbstractC3138e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static volatile a[] f22477c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g2 f22479b;

        public a() {
            a();
        }

        public static a[] b() {
            if (f22477c == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f22477c == null) {
                            f22477c = new a[0];
                        }
                    } finally {
                    }
                }
            }
            return f22477c;
        }

        public a a() {
            this.f22478a = 0;
            this.f22479b = null;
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
                    this.f22478a = c3134a.g();
                } else if (iJ == 18) {
                    if (this.f22479b == null) {
                        this.f22479b = new g2();
                    }
                    c3134a.a(this.f22479b);
                } else if (!c3134a.f(iJ)) {
                    break;
                }
            }
            return this;
        }
    }

    public k2() {
        a();
    }

    public k2 a() {
        this.f22475a = null;
        this.f22476b = a.b();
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
                if (this.f22475a == null) {
                    this.f22475a = new y2();
                }
                c3134a.a(this.f22475a);
            } else if (iJ == 18) {
                int iA = C3140g.a(c3134a, 18);
                a[] aVarArr = this.f22476b;
                int length = aVarArr == null ? 0 : aVarArr.length;
                int i7 = iA + length;
                a[] aVarArr2 = new a[i7];
                if (length != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    a aVar = new a();
                    aVarArr2[length] = aVar;
                    c3134a.a(aVar);
                    c3134a.j();
                    length++;
                }
                a aVar2 = new a();
                aVarArr2[length] = aVar2;
                c3134a.a(aVar2);
                this.f22476b = aVarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
