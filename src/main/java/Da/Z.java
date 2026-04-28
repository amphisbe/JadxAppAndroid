package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0504k;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class Z extends AbstractC0504k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Z f1749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0378a f1750m = new C0378a(21);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f1755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f1757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1758i;
    public byte j;
    public int k;

    static {
        Z z3 = new Z();
        f1749l = z3;
        z3.f1753d = 0;
        z3.f1754e = 0;
        Q q10 = Q.f1674t;
        z3.f1755f = q10;
        z3.f1756g = 0;
        z3.f1757h = q10;
        z3.f1758i = 0;
    }

    public Z(Y y10) {
        super(y10);
        this.j = (byte) -1;
        this.k = -1;
        this.f1751b = y10.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.k;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1752c & 1) == 1 ? A0.x.b(1, this.f1753d) : 0;
        if ((this.f1752c & 2) == 2) {
            iB += A0.x.b(2, this.f1754e);
        }
        if ((this.f1752c & 4) == 4) {
            iB += A0.x.e(3, this.f1755f);
        }
        if ((this.f1752c & 16) == 16) {
            iB += A0.x.e(4, this.f1757h);
        }
        if ((this.f1752c & 8) == 8) {
            iB += A0.x.b(5, this.f1756g);
        }
        if ((this.f1752c & 32) == 32) {
            iB += A0.x.b(6, this.f1758i);
        }
        int size = this.f1751b.size() + h() + iB;
        this.k = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        Y y10 = new Y();
        Q q10 = Q.f1674t;
        y10.f1746g = q10;
        y10.f1748i = q10;
        return y10;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        Y y10 = new Y();
        Q q10 = Q.f1674t;
        y10.f1746g = q10;
        y10.f1748i = q10;
        y10.f(this);
        return y10;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1752c & 1) == 1) {
            xVar.s(1, this.f1753d);
        }
        if ((this.f1752c & 2) == 2) {
            xVar.s(2, this.f1754e);
        }
        if ((this.f1752c & 4) == 4) {
            xVar.u(3, this.f1755f);
        }
        if ((this.f1752c & 16) == 16) {
            xVar.u(4, this.f1757h);
        }
        if ((this.f1752c & 8) == 8) {
            xVar.s(5, this.f1756g);
        }
        if ((this.f1752c & 32) == 32) {
            xVar.s(6, this.f1758i);
        }
        cVar.z(200, xVar);
        xVar.x(this.f1751b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1749l;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.j;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        int i7 = this.f1752c;
        if ((i7 & 2) != 2) {
            this.j = (byte) 0;
            return false;
        }
        if ((i7 & 4) == 4 && !this.f1755f.isInitialized()) {
            this.j = (byte) 0;
            return false;
        }
        if ((this.f1752c & 16) == 16 && !this.f1757h.isInitialized()) {
            this.j = (byte) 0;
            return false;
        }
        if (g()) {
            this.j = (byte) 1;
            return true;
        }
        this.j = (byte) 0;
        return false;
    }

    public Z() {
        this.j = (byte) -1;
        this.k = -1;
        this.f1751b = AbstractC0498e.f4544a;
    }

    public Z(H0.v vVar, C0500g c0500g) {
        this.j = (byte) -1;
        this.k = -1;
        boolean z3 = false;
        this.f1753d = 0;
        this.f1754e = 0;
        Q q10 = Q.f1674t;
        this.f1755f = q10;
        this.f1756g = 0;
        this.f1757h = q10;
        this.f1758i = 0;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f1752c |= 1;
                            this.f1753d = vVar.n();
                        } else if (iQ != 16) {
                            P p7 = null;
                            if (iQ == 26) {
                                if ((this.f1752c & 4) == 4) {
                                    Q q11 = this.f1755f;
                                    q11.getClass();
                                    p7 = Q.p(q11);
                                }
                                Q q12 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1755f = q12;
                                if (p7 != null) {
                                    p7.g(q12);
                                    this.f1755f = p7.e();
                                }
                                this.f1752c |= 4;
                            } else if (iQ == 34) {
                                if ((this.f1752c & 16) == 16) {
                                    Q q13 = this.f1757h;
                                    q13.getClass();
                                    p7 = Q.p(q13);
                                }
                                Q q14 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1757h = q14;
                                if (p7 != null) {
                                    p7.g(q14);
                                    this.f1757h = p7.e();
                                }
                                this.f1752c |= 16;
                            } else if (iQ == 40) {
                                this.f1752c |= 8;
                                this.f1756g = vVar.n();
                            } else if (iQ != 48) {
                                if (!l(vVar, xVarN, c0500g, iQ)) {
                                }
                            } else {
                                this.f1752c |= 32;
                                this.f1758i = vVar.n();
                            }
                        } else {
                            this.f1752c |= 2;
                            this.f1754e = vVar.n();
                        }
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
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1751b = c0497d.h();
                    throw th2;
                }
                this.f1751b = c0497d.h();
                k();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1751b = c0497d.h();
            throw th3;
        }
        this.f1751b = c0497d.h();
        k();
    }
}
