package Da;

import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends AbstractC0507n {
    public static final d0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0378a f1815l = new C0378a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f1820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c0 f1823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f1824i;
    public int j;

    static {
        d0 d0Var = new d0();
        k = d0Var;
        d0Var.f1818c = 0;
        d0Var.f1819d = 0;
        d0Var.f1820e = b0.ERROR;
        d0Var.f1821f = 0;
        d0Var.f1822g = 0;
        d0Var.f1823h = c0.LANGUAGE_VERSION;
    }

    public d0() {
        this.f1824i = (byte) -1;
        this.j = -1;
        this.f1816a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.j;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1817b & 1) == 1 ? A0.x.b(1, this.f1818c) : 0;
        if ((this.f1817b & 2) == 2) {
            iB += A0.x.b(2, this.f1819d);
        }
        if ((this.f1817b & 4) == 4) {
            iB += A0.x.a(3, this.f1820e.f1781a);
        }
        if ((this.f1817b & 8) == 8) {
            iB += A0.x.b(4, this.f1821f);
        }
        if ((this.f1817b & 16) == 16) {
            iB += A0.x.b(5, this.f1822g);
        }
        if ((this.f1817b & 32) == 32) {
            iB += A0.x.a(6, this.f1823h.f1799a);
        }
        int size = this.f1816a.size() + iB;
        this.j = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return a0.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        a0 a0VarF = a0.f();
        a0VarF.g(this);
        return a0VarF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1817b & 1) == 1) {
            xVar.s(1, this.f1818c);
        }
        if ((this.f1817b & 2) == 2) {
            xVar.s(2, this.f1819d);
        }
        if ((this.f1817b & 4) == 4) {
            xVar.r(3, this.f1820e.f1781a);
        }
        if ((this.f1817b & 8) == 8) {
            xVar.s(4, this.f1821f);
        }
        if ((this.f1817b & 16) == 16) {
            xVar.s(5, this.f1822g);
        }
        if ((this.f1817b & 32) == 32) {
            xVar.r(6, this.f1823h.f1799a);
        }
        xVar.x(this.f1816a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1824i;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.f1824i = (byte) 1;
        return true;
    }

    public d0(H0.v vVar) {
        this.f1824i = (byte) -1;
        this.j = -1;
        boolean z3 = false;
        this.f1818c = 0;
        this.f1819d = 0;
        b0 b0Var = b0.ERROR;
        this.f1820e = b0Var;
        this.f1821f = 0;
        this.f1822g = 0;
        c0 c0Var = c0.LANGUAGE_VERSION;
        this.f1823h = c0Var;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            if (iQ == 8) {
                                this.f1817b |= 1;
                                this.f1818c = vVar.n();
                            } else if (iQ != 16) {
                                c0 c0Var2 = null;
                                b0 b0Var2 = null;
                                if (iQ == 24) {
                                    int iN = vVar.n();
                                    if (iN == 0) {
                                        b0Var2 = b0.WARNING;
                                    } else if (iN == 1) {
                                        b0Var2 = b0Var;
                                    } else if (iN == 2) {
                                        b0Var2 = b0.HIDDEN;
                                    }
                                    if (b0Var2 == null) {
                                        xVarN.B(iQ);
                                        xVarN.B(iN);
                                    } else {
                                        this.f1817b |= 4;
                                        this.f1820e = b0Var2;
                                    }
                                } else if (iQ == 32) {
                                    this.f1817b |= 8;
                                    this.f1821f = vVar.n();
                                } else if (iQ == 40) {
                                    this.f1817b |= 16;
                                    this.f1822g = vVar.n();
                                } else if (iQ != 48) {
                                    if (!vVar.t(iQ, xVarN)) {
                                    }
                                } else {
                                    int iN2 = vVar.n();
                                    if (iN2 == 0) {
                                        c0Var2 = c0Var;
                                    } else if (iN2 == 1) {
                                        c0Var2 = c0.COMPILER_VERSION;
                                    } else if (iN2 == 2) {
                                        c0Var2 = c0.API_VERSION;
                                    }
                                    if (c0Var2 == null) {
                                        xVarN.B(iQ);
                                        xVarN.B(iN2);
                                    } else {
                                        this.f1817b |= 32;
                                        this.f1823h = c0Var2;
                                    }
                                }
                            } else {
                                this.f1817b |= 2;
                                this.f1819d = vVar.n();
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
                    this.f1816a = c0497d.h();
                    throw th2;
                }
                this.f1816a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1816a = c0497d.h();
            throw th3;
        }
        this.f1816a = c0497d.h();
    }

    public d0(a0 a0Var) {
        this.f1824i = (byte) -1;
        this.j = -1;
        this.f1816a = a0Var.f4552a;
    }
}
