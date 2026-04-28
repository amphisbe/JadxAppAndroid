package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0504k;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0401y extends AbstractC0504k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0401y f2007u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0378a f2008v = new C0378a(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f2009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f2014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2016i;
    public Q j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f2017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f2018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2019n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f2020o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public X f2021p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f2022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0391n f2023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f2024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2025t;

    static {
        C0401y c0401y = new C0401y();
        f2007u = c0401y;
        c0401y.o();
    }

    public C0401y(C0400x c0400x) {
        super(c0400x);
        this.f2019n = -1;
        this.f2024s = (byte) -1;
        this.f2025t = -1;
        this.f2009b = c0400x.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f2025t;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f2010c & 2) == 2 ? A0.x.b(1, this.f2012e) : 0;
        if ((this.f2010c & 4) == 4) {
            iB += A0.x.b(2, this.f2013f);
        }
        if ((this.f2010c & 8) == 8) {
            iB += A0.x.e(3, this.f2014g);
        }
        for (int i9 = 0; i9 < this.f2016i.size(); i9++) {
            iB += A0.x.e(4, (AbstractC0495b) this.f2016i.get(i9));
        }
        if ((this.f2010c & 32) == 32) {
            iB += A0.x.e(5, this.j);
        }
        for (int i10 = 0; i10 < this.f2020o.size(); i10++) {
            iB += A0.x.e(6, (AbstractC0495b) this.f2020o.get(i10));
        }
        if ((this.f2010c & 16) == 16) {
            iB += A0.x.b(7, this.f2015h);
        }
        if ((this.f2010c & 64) == 64) {
            iB += A0.x.b(8, this.k);
        }
        if ((this.f2010c & 1) == 1) {
            iB += A0.x.b(9, this.f2011d);
        }
        for (int i11 = 0; i11 < this.f2017l.size(); i11++) {
            iB += A0.x.e(10, (AbstractC0495b) this.f2017l.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f2018m.size(); i12++) {
            iC += A0.x.c(((Integer) this.f2018m.get(i12)).intValue());
        }
        int iE = iB + iC;
        if (!this.f2018m.isEmpty()) {
            iE = iE + 1 + A0.x.c(iC);
        }
        this.f2019n = iC;
        if ((this.f2010c & 128) == 128) {
            iE += A0.x.e(30, this.f2021p);
        }
        int iC2 = 0;
        for (int i13 = 0; i13 < this.f2022q.size(); i13++) {
            iC2 += A0.x.c(((Integer) this.f2022q.get(i13)).intValue());
        }
        int size = (this.f2022q.size() * 2) + iE + iC2;
        if ((this.f2010c & 256) == 256) {
            size += A0.x.e(32, this.f2023r);
        }
        int size2 = this.f2009b.size() + h() + size;
        this.f2025t = size2;
        return size2;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0400x.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0400x c0400xF = C0400x.f();
        c0400xF.g(this);
        return c0400xF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f2010c & 2) == 2) {
            xVar.s(1, this.f2012e);
        }
        if ((this.f2010c & 4) == 4) {
            xVar.s(2, this.f2013f);
        }
        if ((this.f2010c & 8) == 8) {
            xVar.u(3, this.f2014g);
        }
        for (int i7 = 0; i7 < this.f2016i.size(); i7++) {
            xVar.u(4, (AbstractC0495b) this.f2016i.get(i7));
        }
        if ((this.f2010c & 32) == 32) {
            xVar.u(5, this.j);
        }
        for (int i9 = 0; i9 < this.f2020o.size(); i9++) {
            xVar.u(6, (AbstractC0495b) this.f2020o.get(i9));
        }
        if ((this.f2010c & 16) == 16) {
            xVar.s(7, this.f2015h);
        }
        if ((this.f2010c & 64) == 64) {
            xVar.s(8, this.k);
        }
        if ((this.f2010c & 1) == 1) {
            xVar.s(9, this.f2011d);
        }
        for (int i10 = 0; i10 < this.f2017l.size(); i10++) {
            xVar.u(10, (AbstractC0495b) this.f2017l.get(i10));
        }
        if (this.f2018m.size() > 0) {
            xVar.B(90);
            xVar.B(this.f2019n);
        }
        for (int i11 = 0; i11 < this.f2018m.size(); i11++) {
            xVar.t(((Integer) this.f2018m.get(i11)).intValue());
        }
        if ((this.f2010c & 128) == 128) {
            xVar.u(30, this.f2021p);
        }
        for (int i12 = 0; i12 < this.f2022q.size(); i12++) {
            xVar.s(31, ((Integer) this.f2022q.get(i12)).intValue());
        }
        if ((this.f2010c & 256) == 256) {
            xVar.u(32, this.f2023r);
        }
        cVar.z(19000, xVar);
        xVar.x(this.f2009b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f2007u;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f2024s;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        int i7 = this.f2010c;
        if ((i7 & 4) != 4) {
            this.f2024s = (byte) 0;
            return false;
        }
        if ((i7 & 8) == 8 && !this.f2014g.isInitialized()) {
            this.f2024s = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.f2016i.size(); i9++) {
            if (!((W) this.f2016i.get(i9)).isInitialized()) {
                this.f2024s = (byte) 0;
                return false;
            }
        }
        if (n() && !this.j.isInitialized()) {
            this.f2024s = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f2017l.size(); i10++) {
            if (!((Q) this.f2017l.get(i10)).isInitialized()) {
                this.f2024s = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f2020o.size(); i11++) {
            if (!((Z) this.f2020o.get(i11)).isInitialized()) {
                this.f2024s = (byte) 0;
                return false;
            }
        }
        if ((this.f2010c & 128) == 128 && !this.f2021p.isInitialized()) {
            this.f2024s = (byte) 0;
            return false;
        }
        if ((this.f2010c & 256) == 256 && !this.f2023r.isInitialized()) {
            this.f2024s = (byte) 0;
            return false;
        }
        if (g()) {
            this.f2024s = (byte) 1;
            return true;
        }
        this.f2024s = (byte) 0;
        return false;
    }

    public final boolean n() {
        return (this.f2010c & 32) == 32;
    }

    public final void o() {
        this.f2011d = 6;
        this.f2012e = 6;
        this.f2013f = 0;
        Q q10 = Q.f1674t;
        this.f2014g = q10;
        this.f2015h = 0;
        this.f2016i = Collections.emptyList();
        this.j = q10;
        this.k = 0;
        this.f2017l = Collections.emptyList();
        this.f2018m = Collections.emptyList();
        this.f2020o = Collections.emptyList();
        this.f2021p = X.f1735g;
        this.f2022q = Collections.emptyList();
        this.f2023r = C0391n.f1931e;
    }

    public C0401y() {
        this.f2019n = -1;
        this.f2024s = (byte) -1;
        this.f2025t = -1;
        this.f2009b = AbstractC0498e.f4544a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C0401y(H0.v vVar, C0500g c0500g) {
        this.f2019n = -1;
        this.f2024s = (byte) -1;
        this.f2025t = -1;
        o();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (true) {
            ?? L10 = 1024;
            if (!z3) {
                try {
                    try {
                        int iQ = vVar.q();
                        P p7 = null;
                        C0390m c0390m = null;
                        C0383f c0383fG = null;
                        P p10 = null;
                        switch (iQ) {
                            case 0:
                                z3 = true;
                                break;
                            case 8:
                                this.f2010c |= 2;
                                this.f2012e = vVar.n();
                                break;
                            case 16:
                                this.f2010c |= 4;
                                this.f2013f = vVar.n();
                                break;
                            case 26:
                                if ((this.f2010c & 8) == 8) {
                                    Q q10 = this.f2014g;
                                    q10.getClass();
                                    p7 = Q.p(q10);
                                }
                                Q q11 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f2014g = q11;
                                if (p7 != null) {
                                    p7.g(q11);
                                    this.f2014g = p7.e();
                                }
                                this.f2010c |= 8;
                                break;
                            case 34:
                                int i9 = (i7 == true ? 1 : 0) & 32;
                                i7 = i7;
                                if (i9 != 32) {
                                    this.f2016i = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 32;
                                }
                                this.f2016i.add(vVar.j(W.f1725n, c0500g));
                                break;
                            case 42:
                                if ((this.f2010c & 32) == 32) {
                                    Q q12 = this.j;
                                    q12.getClass();
                                    p10 = Q.p(q12);
                                }
                                Q q13 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.j = q13;
                                if (p10 != null) {
                                    p10.g(q13);
                                    this.j = p10.e();
                                }
                                this.f2010c |= 32;
                                break;
                            case 50:
                                int i10 = (i7 == true ? 1 : 0) & 1024;
                                i7 = i7;
                                if (i10 != 1024) {
                                    this.f2020o = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 1024;
                                }
                                this.f2020o.add(vVar.j(Z.f1750m, c0500g));
                                break;
                            case 56:
                                this.f2010c |= 16;
                                this.f2015h = vVar.n();
                                break;
                            case 64:
                                this.f2010c |= 64;
                                this.k = vVar.n();
                                break;
                            case 72:
                                this.f2010c |= 1;
                                this.f2011d = vVar.n();
                                break;
                            case 82:
                                int i11 = (i7 == true ? 1 : 0) & 256;
                                i7 = i7;
                                if (i11 != 256) {
                                    this.f2017l = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 256;
                                }
                                this.f2017l.add(vVar.j(Q.f1675u, c0500g));
                                break;
                            case 88:
                                int i12 = (i7 == true ? 1 : 0) & 512;
                                i7 = i7;
                                if (i12 != 512) {
                                    this.f2018m = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 512;
                                }
                                this.f2018m.add(Integer.valueOf(vVar.n()));
                                break;
                            case 90:
                                int iG = vVar.g(vVar.n());
                                int i13 = (i7 == true ? 1 : 0) & 512;
                                i7 = i7;
                                if (i13 != 512) {
                                    i7 = i7;
                                    if (vVar.d() > 0) {
                                        this.f2018m = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (vVar.d() > 0) {
                                    this.f2018m.add(Integer.valueOf(vVar.n()));
                                }
                                vVar.f(iG);
                                break;
                            case 242:
                                if ((this.f2010c & 128) == 128) {
                                    X x3 = this.f2021p;
                                    x3.getClass();
                                    c0383fG = X.g(x3);
                                }
                                X x7 = (X) vVar.j(X.f1736h, c0500g);
                                this.f2021p = x7;
                                if (c0383fG != null) {
                                    c0383fG.l(x7);
                                    this.f2021p = c0383fG.g();
                                }
                                this.f2010c |= 128;
                                break;
                            case 248:
                                int i14 = (i7 == true ? 1 : 0) & 4096;
                                i7 = i7;
                                if (i14 != 4096) {
                                    this.f2022q = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 4096;
                                }
                                this.f2022q.add(Integer.valueOf(vVar.n()));
                                break;
                            case 250:
                                int iG2 = vVar.g(vVar.n());
                                int i15 = (i7 == true ? 1 : 0) & 4096;
                                i7 = i7;
                                if (i15 != 4096) {
                                    i7 = i7;
                                    if (vVar.d() > 0) {
                                        this.f2022q = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 4096;
                                    }
                                }
                                while (vVar.d() > 0) {
                                    this.f2022q.add(Integer.valueOf(vVar.n()));
                                }
                                vVar.f(iG2);
                                break;
                            case 258:
                                if ((this.f2010c & 256) == 256) {
                                    C0391n c0391n = this.f2023r;
                                    c0391n.getClass();
                                    c0390m = new C0390m(0);
                                    c0390m.f1930d = Collections.emptyList();
                                    c0390m.j(c0391n);
                                }
                                C0391n c0391n2 = (C0391n) vVar.j(C0391n.f1932f, c0500g);
                                this.f2023r = c0391n2;
                                if (c0390m != null) {
                                    c0390m.j(c0391n2);
                                    this.f2023r = c0390m.e();
                                }
                                this.f2010c |= 256;
                                break;
                            default:
                                L10 = l(vVar, xVarN, c0500g, iQ);
                                if (L10 == 0) {
                                    z3 = true;
                                }
                                break;
                        }
                    } catch (Ja.q e2) {
                        e2.f4565a = this;
                        throw e2;
                    } catch (IOException e10) {
                        Ja.q qVar = new Ja.q(e10.getMessage());
                        qVar.f4565a = this;
                        throw qVar;
                    }
                } catch (Throwable th) {
                    if (((i7 == true ? 1 : 0) & 32) == 32) {
                        this.f2016i = Collections.unmodifiableList(this.f2016i);
                    }
                    if (((i7 == true ? 1 : 0) & 1024) == L10) {
                        this.f2020o = Collections.unmodifiableList(this.f2020o);
                    }
                    if (((i7 == true ? 1 : 0) & 256) == 256) {
                        this.f2017l = Collections.unmodifiableList(this.f2017l);
                    }
                    if (((i7 == true ? 1 : 0) & 512) == 512) {
                        this.f2018m = Collections.unmodifiableList(this.f2018m);
                    }
                    if (((i7 == true ? 1 : 0) & 4096) == 4096) {
                        this.f2022q = Collections.unmodifiableList(this.f2022q);
                    }
                    try {
                        xVarN.l();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f2009b = c0497d.h();
                        throw th2;
                    }
                    this.f2009b = c0497d.h();
                    k();
                    throw th;
                }
            } else {
                if (((i7 == true ? 1 : 0) & 32) == 32) {
                    this.f2016i = Collections.unmodifiableList(this.f2016i);
                }
                if (((i7 == true ? 1 : 0) & 1024) == 1024) {
                    this.f2020o = Collections.unmodifiableList(this.f2020o);
                }
                if (((i7 == true ? 1 : 0) & 256) == 256) {
                    this.f2017l = Collections.unmodifiableList(this.f2017l);
                }
                if (((i7 == true ? 1 : 0) & 512) == 512) {
                    this.f2018m = Collections.unmodifiableList(this.f2018m);
                }
                if (((i7 == true ? 1 : 0) & 4096) == 4096) {
                    this.f2022q = Collections.unmodifiableList(this.f2022q);
                }
                try {
                    xVarN.l();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f2009b = c0497d.h();
                    throw th3;
                }
                this.f2009b = c0497d.h();
                k();
                return;
            }
        }
    }
}
