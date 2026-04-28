package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class y2 extends AbstractC3138e {
    public static volatile y2[] j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v2 f23732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s2 f23733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g2 f23734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y2[] f23735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i3 f23736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x2 f23737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q2[] f23738i;

    public y2() {
        a();
    }

    public static y2[] b() {
        if (j == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (j == null) {
                        j = new y2[0];
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public y2 a() {
        this.f23730a = 0;
        this.f23731b = 0;
        this.f23732c = null;
        this.f23733d = null;
        this.f23734e = null;
        this.f23735f = b();
        this.f23736g = null;
        this.f23737h = null;
        this.f23738i = q2.b();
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
                case 8:
                    int iG = c3134a.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            this.f23730a = iG;
                            break;
                        default:
                            continue;
                    }
                    break;
                case 16:
                    this.f23731b = c3134a.g();
                    continue;
                case 26:
                    if (this.f23732c == null) {
                        this.f23732c = new v2();
                    }
                    abstractC3138e = this.f23732c;
                    break;
                case 34:
                    if (this.f23733d == null) {
                        this.f23733d = new s2();
                    }
                    abstractC3138e = this.f23733d;
                    break;
                case 42:
                    if (this.f23734e == null) {
                        this.f23734e = new g2();
                    }
                    abstractC3138e = this.f23734e;
                    break;
                case 50:
                    int iA = C3140g.a(c3134a, 50);
                    y2[] y2VarArr = this.f23735f;
                    int length = y2VarArr == null ? 0 : y2VarArr.length;
                    int i7 = iA + length;
                    y2[] y2VarArr2 = new y2[i7];
                    if (length != 0) {
                        System.arraycopy(y2VarArr, 0, y2VarArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        y2 y2Var = new y2();
                        y2VarArr2[length] = y2Var;
                        c3134a.a(y2Var);
                        c3134a.j();
                        length++;
                    }
                    y2 y2Var2 = new y2();
                    y2VarArr2[length] = y2Var2;
                    c3134a.a(y2Var2);
                    this.f23735f = y2VarArr2;
                    continue;
                case 58:
                    c3134a.i();
                    continue;
                case 66:
                    if (this.f23736g == null) {
                        this.f23736g = new i3();
                    }
                    abstractC3138e = this.f23736g;
                    break;
                case 74:
                    if (this.f23737h == null) {
                        this.f23737h = new x2();
                    }
                    abstractC3138e = this.f23737h;
                    break;
                case 82:
                    int iA2 = C3140g.a(c3134a, 82);
                    q2[] q2VarArr = this.f23738i;
                    int length2 = q2VarArr == null ? 0 : q2VarArr.length;
                    int i9 = iA2 + length2;
                    q2[] q2VarArr2 = new q2[i9];
                    if (length2 != 0) {
                        System.arraycopy(q2VarArr, 0, q2VarArr2, 0, length2);
                    }
                    while (length2 < i9 - 1) {
                        q2 q2Var = new q2();
                        q2VarArr2[length2] = q2Var;
                        c3134a.a(q2Var);
                        c3134a.j();
                        length2++;
                    }
                    q2 q2Var2 = new q2();
                    q2VarArr2[length2] = q2Var2;
                    c3134a.a(q2Var2);
                    this.f23738i = q2VarArr2;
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
