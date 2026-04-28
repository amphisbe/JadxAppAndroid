package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a[] f22050a;

    public static final class a extends AbstractC3138e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static volatile a[] f22051c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y2 f22052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public y2 f22053b;

        public a() {
            a();
        }

        public static a[] b() {
            if (f22051c == null) {
                synchronized (C3135b.f21758b) {
                    try {
                        if (f22051c == null) {
                            f22051c = new a[0];
                        }
                    } finally {
                    }
                }
            }
            return f22051c;
        }

        public a a() {
            this.f22052a = null;
            this.f22053b = null;
            return this;
        }

        @Override // com.kwai.network.a.AbstractC3138e
        public AbstractC3138e a(C3134a c3134a) throws C3136c {
            while (true) {
                int iJ = c3134a.j();
                if (iJ == 0) {
                    break;
                }
                if (iJ != 10) {
                    if (iJ != 16 && iJ != 24) {
                        if (iJ == 34) {
                            if (this.f22053b == null) {
                                this.f22053b = new y2();
                            }
                            c3134a.a(this.f22053b);
                        } else if (iJ == 45 || iJ == 53) {
                            Float.intBitsToFloat(c3134a.e());
                        } else if (iJ != 56) {
                            if (!c3134a.f(iJ)) {
                                break;
                            }
                        }
                    }
                    c3134a.g();
                } else {
                    if (this.f22052a == null) {
                        this.f22052a = new y2();
                    }
                    c3134a.a(this.f22052a);
                }
            }
            return this;
        }
    }

    public f2() {
        a();
    }

    public f2 a() {
        this.f22050a = a.b();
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
                a[] aVarArr = this.f22050a;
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
                this.f22050a = aVarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
