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
public final class C extends AbstractC0504k {
    public static final C k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0378a f1558l = new C0378a(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X f1564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e0 f1565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f1566i;
    public int j;

    static {
        C c5 = new C();
        k = c5;
        c5.f1561d = Collections.emptyList();
        c5.f1562e = Collections.emptyList();
        c5.f1563f = Collections.emptyList();
        c5.f1564g = X.f1735g;
        c5.f1565h = e0.f1833e;
    }

    public C(B b8) {
        super(b8);
        this.f1566i = (byte) -1;
        this.j = -1;
        this.f1559b = b8.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.j;
        if (i7 != -1) {
            return i7;
        }
        int iE = 0;
        for (int i9 = 0; i9 < this.f1561d.size(); i9++) {
            iE += A0.x.e(3, (AbstractC0495b) this.f1561d.get(i9));
        }
        for (int i10 = 0; i10 < this.f1562e.size(); i10++) {
            iE += A0.x.e(4, (AbstractC0495b) this.f1562e.get(i10));
        }
        for (int i11 = 0; i11 < this.f1563f.size(); i11++) {
            iE += A0.x.e(5, (AbstractC0495b) this.f1563f.get(i11));
        }
        if ((this.f1560c & 1) == 1) {
            iE += A0.x.e(30, this.f1564g);
        }
        if ((this.f1560c & 2) == 2) {
            iE += A0.x.e(32, this.f1565h);
        }
        int size = this.f1559b.size() + h() + iE;
        this.j = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return B.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        B bF = B.f();
        bF.g(this);
        return bF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        for (int i7 = 0; i7 < this.f1561d.size(); i7++) {
            xVar.u(3, (AbstractC0495b) this.f1561d.get(i7));
        }
        for (int i9 = 0; i9 < this.f1562e.size(); i9++) {
            xVar.u(4, (AbstractC0495b) this.f1562e.get(i9));
        }
        for (int i10 = 0; i10 < this.f1563f.size(); i10++) {
            xVar.u(5, (AbstractC0495b) this.f1563f.get(i10));
        }
        if ((this.f1560c & 1) == 1) {
            xVar.u(30, this.f1564g);
        }
        if ((this.f1560c & 2) == 2) {
            xVar.u(32, this.f1565h);
        }
        cVar.z(200, xVar);
        xVar.x(this.f1559b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return k;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1566i;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1561d.size(); i7++) {
            if (!((C0401y) this.f1561d.get(i7)).isInitialized()) {
                this.f1566i = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.f1562e.size(); i9++) {
            if (!((G) this.f1562e.get(i9)).isInitialized()) {
                this.f1566i = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.f1563f.size(); i10++) {
            if (!((T) this.f1563f.get(i10)).isInitialized()) {
                this.f1566i = (byte) 0;
                return false;
            }
        }
        if ((this.f1560c & 1) == 1 && !this.f1564g.isInitialized()) {
            this.f1566i = (byte) 0;
            return false;
        }
        if (g()) {
            this.f1566i = (byte) 1;
            return true;
        }
        this.f1566i = (byte) 0;
        return false;
    }

    public C() {
        this.f1566i = (byte) -1;
        this.j = -1;
        this.f1559b = AbstractC0498e.f4544a;
    }

    public C(H0.v vVar, C0500g c0500g) {
        this.f1566i = (byte) -1;
        this.j = -1;
        this.f1561d = Collections.emptyList();
        this.f1562e = Collections.emptyList();
        this.f1563f = Collections.emptyList();
        this.f1564g = X.f1735g;
        this.f1565h = e0.f1833e;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 26) {
                            int i9 = (i7 == true ? 1 : 0) & 1;
                            i7 = i7;
                            if (i9 != 1) {
                                this.f1561d = new ArrayList();
                                i7 = (i7 == true ? 1 : 0) | 1;
                            }
                            this.f1561d.add(vVar.j(C0401y.f2008v, c0500g));
                        } else if (iQ == 34) {
                            int i10 = (i7 == true ? 1 : 0) & 2;
                            i7 = i7;
                            if (i10 != 2) {
                                this.f1562e = new ArrayList();
                                i7 = (i7 == true ? 1 : 0) | 2;
                            }
                            this.f1562e.add(vVar.j(G.f1594v, c0500g));
                        } else if (iQ != 42) {
                            C0390m c0390m = null;
                            C0383f c0383fG = null;
                            if (iQ == 242) {
                                if ((this.f1560c & 1) == 1) {
                                    X x3 = this.f1564g;
                                    x3.getClass();
                                    c0383fG = X.g(x3);
                                }
                                X x7 = (X) vVar.j(X.f1736h, c0500g);
                                this.f1564g = x7;
                                if (c0383fG != null) {
                                    c0383fG.l(x7);
                                    this.f1564g = c0383fG.g();
                                }
                                this.f1560c |= 1;
                            } else if (iQ != 258) {
                                if (!l(vVar, xVarN, c0500g, iQ)) {
                                }
                            } else {
                                if ((this.f1560c & 2) == 2) {
                                    e0 e0Var = this.f1565h;
                                    e0Var.getClass();
                                    c0390m = new C0390m(2);
                                    c0390m.f1930d = Collections.emptyList();
                                    c0390m.m(e0Var);
                                }
                                e0 e0Var2 = (e0) vVar.j(e0.f1834f, c0500g);
                                this.f1565h = e0Var2;
                                if (c0390m != null) {
                                    c0390m.m(e0Var2);
                                    this.f1565h = c0390m.i();
                                }
                                this.f1560c |= 2;
                            }
                        } else {
                            int i11 = (i7 == true ? 1 : 0) & 4;
                            i7 = i7;
                            if (i11 != 4) {
                                this.f1563f = new ArrayList();
                                i7 = (i7 == true ? 1 : 0) | 4;
                            }
                            this.f1563f.add(vVar.j(T.f1701p, c0500g));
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
                if (((i7 == true ? 1 : 0) & 1) == 1) {
                    this.f1561d = Collections.unmodifiableList(this.f1561d);
                }
                if (((i7 == true ? 1 : 0) & 2) == 2) {
                    this.f1562e = Collections.unmodifiableList(this.f1562e);
                }
                if (((i7 == true ? 1 : 0) & 4) == 4) {
                    this.f1563f = Collections.unmodifiableList(this.f1563f);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1559b = c0497d.h();
                    throw th2;
                }
                this.f1559b = c0497d.h();
                k();
                throw th;
            }
        }
        if (((i7 == true ? 1 : 0) & 1) == 1) {
            this.f1561d = Collections.unmodifiableList(this.f1561d);
        }
        if (((i7 == true ? 1 : 0) & 2) == 2) {
            this.f1562e = Collections.unmodifiableList(this.f1562e);
        }
        if (((i7 == true ? 1 : 0) & 4) == 4) {
            this.f1563f = Collections.unmodifiableList(this.f1563f);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1559b = c0497d.h();
            throw th3;
        }
        this.f1559b = c0497d.h();
        k();
    }
}
