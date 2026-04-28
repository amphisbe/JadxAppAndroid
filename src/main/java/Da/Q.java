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
public final class Q extends AbstractC0504k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Q f1674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0378a f1675u = new C0378a(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f1681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1683i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Q f1685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Q f1687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1688p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte f1690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1691s;

    static {
        Q q10 = new Q();
        f1674t = q10;
        q10.o();
    }

    public Q(P p7) {
        super(p7);
        this.f1690r = (byte) -1;
        this.f1691s = -1;
        this.f1676b = p7.f4552a;
    }

    public static P p(Q q10) {
        P pF = P.f();
        pF.g(q10);
        return pF;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1691s;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1677c & 4096) == 4096 ? A0.x.b(1, this.f1689q) : 0;
        for (int i9 = 0; i9 < this.f1678d.size(); i9++) {
            iB += A0.x.e(2, (AbstractC0495b) this.f1678d.get(i9));
        }
        if ((this.f1677c & 1) == 1) {
            iB += A0.x.j(3) + 1;
        }
        if ((this.f1677c & 2) == 2) {
            iB += A0.x.b(4, this.f1680f);
        }
        if ((this.f1677c & 4) == 4) {
            iB += A0.x.e(5, this.f1681g);
        }
        if ((this.f1677c & 16) == 16) {
            iB += A0.x.b(6, this.f1683i);
        }
        if ((this.f1677c & 32) == 32) {
            iB += A0.x.b(7, this.j);
        }
        if ((this.f1677c & 8) == 8) {
            iB += A0.x.b(8, this.f1682h);
        }
        if ((this.f1677c & 64) == 64) {
            iB += A0.x.b(9, this.k);
        }
        if ((this.f1677c & 256) == 256) {
            iB += A0.x.e(10, this.f1685m);
        }
        if ((this.f1677c & 512) == 512) {
            iB += A0.x.b(11, this.f1686n);
        }
        if ((this.f1677c & 128) == 128) {
            iB += A0.x.b(12, this.f1684l);
        }
        if ((this.f1677c & 1024) == 1024) {
            iB += A0.x.e(13, this.f1687o);
        }
        if ((this.f1677c & 2048) == 2048) {
            iB += A0.x.b(14, this.f1688p);
        }
        int size = this.f1676b.size() + h() + iB;
        this.f1691s = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return P.f();
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1677c & 4096) == 4096) {
            xVar.s(1, this.f1689q);
        }
        for (int i7 = 0; i7 < this.f1678d.size(); i7++) {
            xVar.u(2, (AbstractC0495b) this.f1678d.get(i7));
        }
        if ((this.f1677c & 1) == 1) {
            boolean z3 = this.f1679e;
            xVar.D(3, 0);
            xVar.w(z3 ? 1 : 0);
        }
        if ((this.f1677c & 2) == 2) {
            xVar.s(4, this.f1680f);
        }
        if ((this.f1677c & 4) == 4) {
            xVar.u(5, this.f1681g);
        }
        if ((this.f1677c & 16) == 16) {
            xVar.s(6, this.f1683i);
        }
        if ((this.f1677c & 32) == 32) {
            xVar.s(7, this.j);
        }
        if ((this.f1677c & 8) == 8) {
            xVar.s(8, this.f1682h);
        }
        if ((this.f1677c & 64) == 64) {
            xVar.s(9, this.k);
        }
        if ((this.f1677c & 256) == 256) {
            xVar.u(10, this.f1685m);
        }
        if ((this.f1677c & 512) == 512) {
            xVar.s(11, this.f1686n);
        }
        if ((this.f1677c & 128) == 128) {
            xVar.s(12, this.f1684l);
        }
        if ((this.f1677c & 1024) == 1024) {
            xVar.u(13, this.f1687o);
        }
        if ((this.f1677c & 2048) == 2048) {
            xVar.s(14, this.f1688p);
        }
        cVar.z(200, xVar);
        xVar.x(this.f1676b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1674t;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1690r;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1678d.size(); i7++) {
            if (!((O) this.f1678d.get(i7)).isInitialized()) {
                this.f1690r = (byte) 0;
                return false;
            }
        }
        if ((this.f1677c & 4) == 4 && !this.f1681g.isInitialized()) {
            this.f1690r = (byte) 0;
            return false;
        }
        if ((this.f1677c & 256) == 256 && !this.f1685m.isInitialized()) {
            this.f1690r = (byte) 0;
            return false;
        }
        if ((this.f1677c & 1024) == 1024 && !this.f1687o.isInitialized()) {
            this.f1690r = (byte) 0;
            return false;
        }
        if (g()) {
            this.f1690r = (byte) 1;
            return true;
        }
        this.f1690r = (byte) 0;
        return false;
    }

    public final boolean n() {
        return (this.f1677c & 16) == 16;
    }

    public final void o() {
        this.f1678d = Collections.emptyList();
        this.f1679e = false;
        this.f1680f = 0;
        Q q10 = f1674t;
        this.f1681g = q10;
        this.f1682h = 0;
        this.f1683i = 0;
        this.j = 0;
        this.k = 0;
        this.f1684l = 0;
        this.f1685m = q10;
        this.f1686n = 0;
        this.f1687o = q10;
        this.f1688p = 0;
        this.f1689q = 0;
    }

    @Override // Ja.AbstractC0495b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final P c() {
        return p(this);
    }

    public Q() {
        this.f1690r = (byte) -1;
        this.f1691s = -1;
        this.f1676b = AbstractC0498e.f4544a;
    }

    public Q(H0.v vVar, C0500g c0500g) {
        this.f1690r = (byte) -1;
        this.f1691s = -1;
        o();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        boolean z7 = false;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    C0378a c0378a = f1675u;
                    P p7 = null;
                    switch (iQ) {
                        case 0:
                            break;
                        case 8:
                            this.f1677c |= 4096;
                            this.f1689q = vVar.n();
                            continue;
                        case 18:
                            if (!z7) {
                                this.f1678d = new ArrayList();
                                z7 = true;
                            }
                            this.f1678d.add(vVar.j(O.f1653i, c0500g));
                            continue;
                        case 24:
                            this.f1677c |= 1;
                            this.f1679e = vVar.o() != 0;
                            continue;
                        case 32:
                            this.f1677c |= 2;
                            this.f1680f = vVar.n();
                            continue;
                        case 42:
                            if ((this.f1677c & 4) == 4) {
                                Q q10 = this.f1681g;
                                q10.getClass();
                                p7 = p(q10);
                            }
                            Q q11 = (Q) vVar.j(c0378a, c0500g);
                            this.f1681g = q11;
                            if (p7 != null) {
                                p7.g(q11);
                                this.f1681g = p7.e();
                            }
                            this.f1677c |= 4;
                            continue;
                        case 48:
                            this.f1677c |= 16;
                            this.f1683i = vVar.n();
                            continue;
                        case 56:
                            this.f1677c |= 32;
                            this.j = vVar.n();
                            continue;
                        case 64:
                            this.f1677c |= 8;
                            this.f1682h = vVar.n();
                            continue;
                        case 72:
                            this.f1677c |= 64;
                            this.k = vVar.n();
                            continue;
                        case 82:
                            if ((this.f1677c & 256) == 256) {
                                Q q12 = this.f1685m;
                                q12.getClass();
                                p7 = p(q12);
                            }
                            Q q13 = (Q) vVar.j(c0378a, c0500g);
                            this.f1685m = q13;
                            if (p7 != null) {
                                p7.g(q13);
                                this.f1685m = p7.e();
                            }
                            this.f1677c |= 256;
                            continue;
                        case 88:
                            this.f1677c |= 512;
                            this.f1686n = vVar.n();
                            continue;
                        case 96:
                            this.f1677c |= 128;
                            this.f1684l = vVar.n();
                            continue;
                        case 106:
                            if ((this.f1677c & 1024) == 1024) {
                                Q q14 = this.f1687o;
                                q14.getClass();
                                p7 = p(q14);
                            }
                            Q q15 = (Q) vVar.j(c0378a, c0500g);
                            this.f1687o = q15;
                            if (p7 != null) {
                                p7.g(q15);
                                this.f1687o = p7.e();
                            }
                            this.f1677c |= 1024;
                            continue;
                        case 112:
                            this.f1677c |= 2048;
                            this.f1688p = vVar.n();
                            continue;
                        default:
                            if (!l(vVar, xVarN, c0500g, iQ)) {
                            }
                            break;
                    }
                    z3 = true;
                } catch (Ja.q e2) {
                    e2.f4565a = this;
                    throw e2;
                } catch (IOException e10) {
                    Ja.q qVar = new Ja.q(e10.getMessage());
                    qVar.f4565a = this;
                    throw qVar;
                }
            } catch (Throwable th) {
                if (z7) {
                    this.f1678d = Collections.unmodifiableList(this.f1678d);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1676b = c0497d.h();
                    throw th2;
                }
                this.f1676b = c0497d.h();
                k();
                throw th;
            }
        }
        if (z7) {
            this.f1678d = Collections.unmodifiableList(this.f1678d);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1676b = c0497d.h();
            throw th3;
        }
        this.f1676b = c0497d.h();
        k();
    }
}
