package Da;

import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class O extends AbstractC0507n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O f1652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0378a f1653i = new C0378a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N f1656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q f1657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f1659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1660g;

    static {
        O o9 = new O();
        f1652h = o9;
        o9.f1656c = N.INV;
        o9.f1657d = Q.f1674t;
        o9.f1658e = 0;
    }

    public O() {
        this.f1659f = (byte) -1;
        this.f1660g = -1;
        this.f1654a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1660g;
        if (i7 != -1) {
            return i7;
        }
        int iA = (this.f1655b & 1) == 1 ? A0.x.a(1, this.f1656c.f1651a) : 0;
        if ((this.f1655b & 2) == 2) {
            iA += A0.x.e(2, this.f1657d);
        }
        if ((this.f1655b & 4) == 4) {
            iA += A0.x.b(3, this.f1658e);
        }
        int size = this.f1654a.size() + iA;
        this.f1660g = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return M.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        M mF = M.f();
        mF.g(this);
        return mF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1655b & 1) == 1) {
            xVar.r(1, this.f1656c.f1651a);
        }
        if ((this.f1655b & 2) == 2) {
            xVar.u(2, this.f1657d);
        }
        if ((this.f1655b & 4) == 4) {
            xVar.s(3, this.f1658e);
        }
        xVar.x(this.f1654a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1659f;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1655b & 2) != 2 || this.f1657d.isInitialized()) {
            this.f1659f = (byte) 1;
            return true;
        }
        this.f1659f = (byte) 0;
        return false;
    }

    public O(H0.v vVar, C0500g c0500g) {
        this.f1659f = (byte) -1;
        this.f1660g = -1;
        N n10 = N.INV;
        this.f1656c = n10;
        this.f1657d = Q.f1674t;
        boolean z3 = false;
        this.f1658e = 0;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            P p7 = null;
                            N n11 = null;
                            if (iQ == 8) {
                                int iN = vVar.n();
                                if (iN == 0) {
                                    n11 = N.IN;
                                } else if (iN == 1) {
                                    n11 = N.OUT;
                                } else if (iN == 2) {
                                    n11 = n10;
                                } else if (iN == 3) {
                                    n11 = N.STAR;
                                }
                                if (n11 == null) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN);
                                } else {
                                    this.f1655b |= 1;
                                    this.f1656c = n11;
                                }
                            } else if (iQ == 18) {
                                if ((this.f1655b & 2) == 2) {
                                    Q q10 = this.f1657d;
                                    q10.getClass();
                                    p7 = Q.p(q10);
                                }
                                Q q11 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1657d = q11;
                                if (p7 != null) {
                                    p7.g(q11);
                                    this.f1657d = p7.e();
                                }
                                this.f1655b |= 2;
                            } else if (iQ != 24) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                this.f1655b |= 4;
                                this.f1658e = vVar.n();
                            }
                        }
                        z3 = true;
                    } catch (IOException e2) {
                        Ja.q qVar = new Ja.q(e2.getMessage());
                        qVar.f4565a = this;
                        throw qVar;
                    }
                } catch (Ja.q e10) {
                    e10.f4565a = this;
                    throw e10;
                }
            } catch (Throwable th) {
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1654a = c0497d.h();
                    throw th2;
                }
                this.f1654a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1654a = c0497d.h();
            throw th3;
        }
        this.f1654a = c0497d.h();
    }

    public O(M m3) {
        this.f1659f = (byte) -1;
        this.f1660g = -1;
        this.f1654a = m3.f4552a;
    }
}
