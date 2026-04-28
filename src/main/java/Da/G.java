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

/* JADX INFO: loaded from: classes4.dex */
public final class G extends AbstractC0504k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final G f1593u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0378a f1594v = new C0378a(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f1600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1602i;
    public Q j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z f1606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f1609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f1610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1611t;

    static {
        G g10 = new G();
        f1593u = g10;
        g10.o();
    }

    public G(F f5) {
        super(f5);
        this.f1605n = -1;
        this.f1610s = (byte) -1;
        this.f1611t = -1;
        this.f1595b = f5.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1611t;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1596c & 2) == 2 ? A0.x.b(1, this.f1598e) : 0;
        if ((this.f1596c & 4) == 4) {
            iB += A0.x.b(2, this.f1599f);
        }
        if ((this.f1596c & 8) == 8) {
            iB += A0.x.e(3, this.f1600g);
        }
        for (int i9 = 0; i9 < this.f1602i.size(); i9++) {
            iB += A0.x.e(4, (AbstractC0495b) this.f1602i.get(i9));
        }
        if ((this.f1596c & 32) == 32) {
            iB += A0.x.e(5, this.j);
        }
        if ((this.f1596c & 128) == 128) {
            iB += A0.x.e(6, this.f1606o);
        }
        if ((this.f1596c & 256) == 256) {
            iB += A0.x.b(7, this.f1607p);
        }
        if ((this.f1596c & 512) == 512) {
            iB += A0.x.b(8, this.f1608q);
        }
        if ((this.f1596c & 16) == 16) {
            iB += A0.x.b(9, this.f1601h);
        }
        if ((this.f1596c & 64) == 64) {
            iB += A0.x.b(10, this.k);
        }
        if ((this.f1596c & 1) == 1) {
            iB += A0.x.b(11, this.f1597d);
        }
        for (int i10 = 0; i10 < this.f1603l.size(); i10++) {
            iB += A0.x.e(12, (AbstractC0495b) this.f1603l.get(i10));
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.f1604m.size(); i11++) {
            iC += A0.x.c(((Integer) this.f1604m.get(i11)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f1604m.isEmpty()) {
            iC2 = iC2 + 1 + A0.x.c(iC);
        }
        this.f1605n = iC;
        int iC3 = 0;
        for (int i12 = 0; i12 < this.f1609r.size(); i12++) {
            iC3 += A0.x.c(((Integer) this.f1609r.get(i12)).intValue());
        }
        int size = this.f1595b.size() + h() + (this.f1609r.size() * 2) + iC2 + iC3;
        this.f1611t = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return F.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        F f5 = F.f();
        f5.g(this);
        return f5;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1596c & 2) == 2) {
            xVar.s(1, this.f1598e);
        }
        if ((this.f1596c & 4) == 4) {
            xVar.s(2, this.f1599f);
        }
        if ((this.f1596c & 8) == 8) {
            xVar.u(3, this.f1600g);
        }
        for (int i7 = 0; i7 < this.f1602i.size(); i7++) {
            xVar.u(4, (AbstractC0495b) this.f1602i.get(i7));
        }
        if ((this.f1596c & 32) == 32) {
            xVar.u(5, this.j);
        }
        if ((this.f1596c & 128) == 128) {
            xVar.u(6, this.f1606o);
        }
        if ((this.f1596c & 256) == 256) {
            xVar.s(7, this.f1607p);
        }
        if ((this.f1596c & 512) == 512) {
            xVar.s(8, this.f1608q);
        }
        if ((this.f1596c & 16) == 16) {
            xVar.s(9, this.f1601h);
        }
        if ((this.f1596c & 64) == 64) {
            xVar.s(10, this.k);
        }
        if ((this.f1596c & 1) == 1) {
            xVar.s(11, this.f1597d);
        }
        for (int i9 = 0; i9 < this.f1603l.size(); i9++) {
            xVar.u(12, (AbstractC0495b) this.f1603l.get(i9));
        }
        if (this.f1604m.size() > 0) {
            xVar.B(106);
            xVar.B(this.f1605n);
        }
        for (int i10 = 0; i10 < this.f1604m.size(); i10++) {
            xVar.t(((Integer) this.f1604m.get(i10)).intValue());
        }
        for (int i11 = 0; i11 < this.f1609r.size(); i11++) {
            xVar.s(31, ((Integer) this.f1609r.get(i11)).intValue());
        }
        cVar.z(19000, xVar);
        xVar.x(this.f1595b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1593u;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1610s;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        int i7 = this.f1596c;
        if ((i7 & 4) != 4) {
            this.f1610s = (byte) 0;
            return false;
        }
        if ((i7 & 8) == 8 && !this.f1600g.isInitialized()) {
            this.f1610s = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.f1602i.size(); i9++) {
            if (!((W) this.f1602i.get(i9)).isInitialized()) {
                this.f1610s = (byte) 0;
                return false;
            }
        }
        if (n() && !this.j.isInitialized()) {
            this.f1610s = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f1603l.size(); i10++) {
            if (!((Q) this.f1603l.get(i10)).isInitialized()) {
                this.f1610s = (byte) 0;
                return false;
            }
        }
        if ((this.f1596c & 128) == 128 && !this.f1606o.isInitialized()) {
            this.f1610s = (byte) 0;
            return false;
        }
        if (g()) {
            this.f1610s = (byte) 1;
            return true;
        }
        this.f1610s = (byte) 0;
        return false;
    }

    public final boolean n() {
        return (this.f1596c & 32) == 32;
    }

    public final void o() {
        this.f1597d = 518;
        this.f1598e = 2054;
        this.f1599f = 0;
        Q q10 = Q.f1674t;
        this.f1600g = q10;
        this.f1601h = 0;
        this.f1602i = Collections.emptyList();
        this.j = q10;
        this.k = 0;
        this.f1603l = Collections.emptyList();
        this.f1604m = Collections.emptyList();
        this.f1606o = Z.f1749l;
        this.f1607p = 0;
        this.f1608q = 0;
        this.f1609r = Collections.emptyList();
    }

    public G() {
        this.f1605n = -1;
        this.f1610s = (byte) -1;
        this.f1611t = -1;
        this.f1595b = AbstractC0498e.f4544a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public G(H0.v vVar, C0500g c0500g) {
        this.f1605n = -1;
        this.f1610s = (byte) -1;
        this.f1611t = -1;
        o();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (true) {
            ?? L10 = 256;
            if (!z3) {
                try {
                    try {
                        try {
                            int iQ = vVar.q();
                            P p7 = null;
                            Y y10 = null;
                            P p10 = null;
                            switch (iQ) {
                                case 0:
                                    z3 = true;
                                    break;
                                case 8:
                                    this.f1596c |= 2;
                                    this.f1598e = vVar.n();
                                    break;
                                case 16:
                                    this.f1596c |= 4;
                                    this.f1599f = vVar.n();
                                    break;
                                case 26:
                                    if ((this.f1596c & 8) == 8) {
                                        Q q10 = this.f1600g;
                                        q10.getClass();
                                        p7 = Q.p(q10);
                                    }
                                    Q q11 = (Q) vVar.j(Q.f1675u, c0500g);
                                    this.f1600g = q11;
                                    if (p7 != null) {
                                        p7.g(q11);
                                        this.f1600g = p7.e();
                                    }
                                    this.f1596c |= 8;
                                    break;
                                case 34:
                                    int i9 = (i7 == true ? 1 : 0) & 32;
                                    i7 = i7;
                                    if (i9 != 32) {
                                        this.f1602i = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 32;
                                    }
                                    this.f1602i.add(vVar.j(W.f1725n, c0500g));
                                    break;
                                case 42:
                                    if ((this.f1596c & 32) == 32) {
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
                                    this.f1596c |= 32;
                                    break;
                                case 50:
                                    if ((this.f1596c & 128) == 128) {
                                        Z z7 = this.f1606o;
                                        z7.getClass();
                                        y10 = new Y();
                                        Q q14 = Q.f1674t;
                                        y10.f1746g = q14;
                                        y10.f1748i = q14;
                                        y10.f(z7);
                                    }
                                    Z z10 = (Z) vVar.j(Z.f1750m, c0500g);
                                    this.f1606o = z10;
                                    if (y10 != null) {
                                        y10.f(z10);
                                        this.f1606o = y10.e();
                                    }
                                    this.f1596c |= 128;
                                    break;
                                case 56:
                                    this.f1596c |= 256;
                                    this.f1607p = vVar.n();
                                    break;
                                case 64:
                                    this.f1596c |= 512;
                                    this.f1608q = vVar.n();
                                    break;
                                case 72:
                                    this.f1596c |= 16;
                                    this.f1601h = vVar.n();
                                    break;
                                case 80:
                                    this.f1596c |= 64;
                                    this.k = vVar.n();
                                    break;
                                case 88:
                                    this.f1596c |= 1;
                                    this.f1597d = vVar.n();
                                    break;
                                case 98:
                                    int i10 = (i7 == true ? 1 : 0) & 256;
                                    i7 = i7;
                                    if (i10 != 256) {
                                        this.f1603l = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 256;
                                    }
                                    this.f1603l.add(vVar.j(Q.f1675u, c0500g));
                                    break;
                                case 104:
                                    int i11 = (i7 == true ? 1 : 0) & 512;
                                    i7 = i7;
                                    if (i11 != 512) {
                                        this.f1604m = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 512;
                                    }
                                    this.f1604m.add(Integer.valueOf(vVar.n()));
                                    break;
                                case 106:
                                    int iG = vVar.g(vVar.n());
                                    int i12 = (i7 == true ? 1 : 0) & 512;
                                    i7 = i7;
                                    if (i12 != 512) {
                                        i7 = i7;
                                        if (vVar.d() > 0) {
                                            this.f1604m = new ArrayList();
                                            i7 = (i7 == true ? 1 : 0) | 512;
                                        }
                                    }
                                    while (vVar.d() > 0) {
                                        this.f1604m.add(Integer.valueOf(vVar.n()));
                                    }
                                    vVar.f(iG);
                                    break;
                                case 248:
                                    int i13 = (i7 == true ? 1 : 0) & 8192;
                                    i7 = i7;
                                    if (i13 != 8192) {
                                        this.f1609r = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 8192;
                                    }
                                    this.f1609r.add(Integer.valueOf(vVar.n()));
                                    break;
                                case 250:
                                    int iG2 = vVar.g(vVar.n());
                                    int i14 = (i7 == true ? 1 : 0) & 8192;
                                    i7 = i7;
                                    if (i14 != 8192) {
                                        i7 = i7;
                                        if (vVar.d() > 0) {
                                            this.f1609r = new ArrayList();
                                            i7 = (i7 == true ? 1 : 0) | 8192;
                                        }
                                    }
                                    while (vVar.d() > 0) {
                                        this.f1609r.add(Integer.valueOf(vVar.n()));
                                    }
                                    vVar.f(iG2);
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
                        }
                    } catch (IOException e10) {
                        Ja.q qVar = new Ja.q(e10.getMessage());
                        qVar.f4565a = this;
                        throw qVar;
                    }
                } catch (Throwable th) {
                    if (((i7 == true ? 1 : 0) & 32) == 32) {
                        this.f1602i = Collections.unmodifiableList(this.f1602i);
                    }
                    if (((i7 == true ? 1 : 0) & 256) == L10) {
                        this.f1603l = Collections.unmodifiableList(this.f1603l);
                    }
                    if (((i7 == true ? 1 : 0) & 512) == 512) {
                        this.f1604m = Collections.unmodifiableList(this.f1604m);
                    }
                    if (((i7 == true ? 1 : 0) & 8192) == 8192) {
                        this.f1609r = Collections.unmodifiableList(this.f1609r);
                    }
                    try {
                        xVarN.l();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f1595b = c0497d.h();
                        throw th2;
                    }
                    this.f1595b = c0497d.h();
                    k();
                    throw th;
                }
            } else {
                if (((i7 == true ? 1 : 0) & 32) == 32) {
                    this.f1602i = Collections.unmodifiableList(this.f1602i);
                }
                if (((i7 == true ? 1 : 0) & 256) == 256) {
                    this.f1603l = Collections.unmodifiableList(this.f1603l);
                }
                if (((i7 == true ? 1 : 0) & 512) == 512) {
                    this.f1604m = Collections.unmodifiableList(this.f1604m);
                }
                if (((i7 == true ? 1 : 0) & 8192) == 8192) {
                    this.f1609r = Collections.unmodifiableList(this.f1609r);
                }
                try {
                    xVarN.l();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f1595b = c0497d.h();
                    throw th3;
                }
                this.f1595b = c0497d.h();
                k();
                return;
            }
        }
    }
}
