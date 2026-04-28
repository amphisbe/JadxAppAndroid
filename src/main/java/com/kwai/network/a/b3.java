package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class b3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o0 f21762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m1[] f21763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n1[] f21764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y1[] f21765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u0[] f21766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h2[] f21767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b1[] f21768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f21769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21770i;

    public b3() {
        a();
    }

    public b3 a() {
        this.f21762a = null;
        this.f21763b = m1.b();
        this.f21764c = n1.b();
        this.f21765d = y1.b();
        this.f21766e = u0.b();
        this.f21767f = h2.b();
        this.f21768g = b1.b();
        this.f21769h = C3140g.f22106a;
        this.f21770i = "";
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) {
        while (true) {
            int iJ = c3134a.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    if (this.f21762a == null) {
                        this.f21762a = new o0();
                    }
                    c3134a.a(this.f21762a);
                    break;
                case 18:
                    int iA = C3140g.a(c3134a, 18);
                    m1[] m1VarArr = this.f21763b;
                    int length = m1VarArr == null ? 0 : m1VarArr.length;
                    int i7 = iA + length;
                    m1[] m1VarArr2 = new m1[i7];
                    if (length != 0) {
                        System.arraycopy(m1VarArr, 0, m1VarArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        m1 m1Var = new m1();
                        m1VarArr2[length] = m1Var;
                        c3134a.a(m1Var);
                        c3134a.j();
                        length++;
                    }
                    m1 m1Var2 = new m1();
                    m1VarArr2[length] = m1Var2;
                    c3134a.a(m1Var2);
                    this.f21763b = m1VarArr2;
                    break;
                case 26:
                    int iA2 = C3140g.a(c3134a, 26);
                    n1[] n1VarArr = this.f21764c;
                    int length2 = n1VarArr == null ? 0 : n1VarArr.length;
                    int i9 = iA2 + length2;
                    n1[] n1VarArr2 = new n1[i9];
                    if (length2 != 0) {
                        System.arraycopy(n1VarArr, 0, n1VarArr2, 0, length2);
                    }
                    while (length2 < i9 - 1) {
                        n1 n1Var = new n1();
                        n1VarArr2[length2] = n1Var;
                        c3134a.a(n1Var);
                        c3134a.j();
                        length2++;
                    }
                    n1 n1Var2 = new n1();
                    n1VarArr2[length2] = n1Var2;
                    c3134a.a(n1Var2);
                    this.f21764c = n1VarArr2;
                    break;
                case 34:
                    int iA3 = C3140g.a(c3134a, 34);
                    y1[] y1VarArr = this.f21765d;
                    int length3 = y1VarArr == null ? 0 : y1VarArr.length;
                    int i10 = iA3 + length3;
                    y1[] y1VarArr2 = new y1[i10];
                    if (length3 != 0) {
                        System.arraycopy(y1VarArr, 0, y1VarArr2, 0, length3);
                    }
                    while (length3 < i10 - 1) {
                        y1 y1Var = new y1();
                        y1VarArr2[length3] = y1Var;
                        c3134a.a(y1Var);
                        c3134a.j();
                        length3++;
                    }
                    y1 y1Var2 = new y1();
                    y1VarArr2[length3] = y1Var2;
                    c3134a.a(y1Var2);
                    this.f21765d = y1VarArr2;
                    break;
                case 42:
                    int iA4 = C3140g.a(c3134a, 42);
                    u0[] u0VarArr = this.f21766e;
                    int length4 = u0VarArr == null ? 0 : u0VarArr.length;
                    int i11 = iA4 + length4;
                    u0[] u0VarArr2 = new u0[i11];
                    if (length4 != 0) {
                        System.arraycopy(u0VarArr, 0, u0VarArr2, 0, length4);
                    }
                    while (length4 < i11 - 1) {
                        u0 u0Var = new u0();
                        u0VarArr2[length4] = u0Var;
                        c3134a.a(u0Var);
                        c3134a.j();
                        length4++;
                    }
                    u0 u0Var2 = new u0();
                    u0VarArr2[length4] = u0Var2;
                    c3134a.a(u0Var2);
                    this.f21766e = u0VarArr2;
                    break;
                case 50:
                    int iA5 = C3140g.a(c3134a, 50);
                    h2[] h2VarArr = this.f21767f;
                    int length5 = h2VarArr == null ? 0 : h2VarArr.length;
                    int i12 = iA5 + length5;
                    h2[] h2VarArr2 = new h2[i12];
                    if (length5 != 0) {
                        System.arraycopy(h2VarArr, 0, h2VarArr2, 0, length5);
                    }
                    while (length5 < i12 - 1) {
                        h2 h2Var = new h2();
                        h2VarArr2[length5] = h2Var;
                        c3134a.a(h2Var);
                        c3134a.j();
                        length5++;
                    }
                    h2 h2Var2 = new h2();
                    h2VarArr2[length5] = h2Var2;
                    c3134a.a(h2Var2);
                    this.f21767f = h2VarArr2;
                    break;
                case 58:
                    int iA6 = C3140g.a(c3134a, 58);
                    b1[] b1VarArr = this.f21768g;
                    int length6 = b1VarArr == null ? 0 : b1VarArr.length;
                    int i13 = iA6 + length6;
                    b1[] b1VarArr2 = new b1[i13];
                    if (length6 != 0) {
                        System.arraycopy(b1VarArr, 0, b1VarArr2, 0, length6);
                    }
                    while (length6 < i13 - 1) {
                        b1 b1Var = new b1();
                        b1VarArr2[length6] = b1Var;
                        c3134a.a(b1Var);
                        c3134a.j();
                        length6++;
                    }
                    b1 b1Var2 = new b1();
                    b1VarArr2[length6] = b1Var2;
                    c3134a.a(b1Var2);
                    this.f21768g = b1VarArr2;
                    break;
                case 64:
                    int iA7 = C3140g.a(c3134a, 64);
                    int[] iArr = this.f21769h;
                    int length7 = iArr == null ? 0 : iArr.length;
                    int i14 = iA7 + length7;
                    int[] iArr2 = new int[i14];
                    if (length7 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length7);
                    }
                    while (length7 < i14 - 1) {
                        iArr2[length7] = c3134a.g();
                        c3134a.j();
                        length7++;
                    }
                    iArr2[length7] = c3134a.g();
                    this.f21769h = iArr2;
                    break;
                case 66:
                    int iB = c3134a.b(c3134a.g());
                    int iB2 = c3134a.b();
                    int i15 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i15++;
                    }
                    c3134a.e(iB2);
                    int[] iArr3 = this.f21769h;
                    int length8 = iArr3 == null ? 0 : iArr3.length;
                    int i16 = i15 + length8;
                    int[] iArr4 = new int[i16];
                    if (length8 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length8);
                    }
                    while (length8 < i16) {
                        iArr4[length8] = c3134a.g();
                        length8++;
                    }
                    this.f21769h = iArr4;
                    c3134a.f21705g = iB;
                    c3134a.k();
                    break;
                case 74:
                    this.f21770i = c3134a.i();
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
