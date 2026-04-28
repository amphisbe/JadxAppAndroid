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
public final class E extends AbstractC0504k {
    public static final E j;
    public static final C0378a k = new C0378a(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L f1574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K f1575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C f1576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f1578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1579i;

    static {
        E e2 = new E();
        j = e2;
        e2.f1574d = L.f1636e;
        e2.f1575e = K.f1630e;
        e2.f1576f = C.k;
        e2.f1577g = Collections.emptyList();
    }

    public E(D d9) {
        super(d9);
        this.f1578h = (byte) -1;
        this.f1579i = -1;
        this.f1572b = d9.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1579i;
        if (i7 != -1) {
            return i7;
        }
        int iE = (this.f1573c & 1) == 1 ? A0.x.e(1, this.f1574d) : 0;
        if ((this.f1573c & 2) == 2) {
            iE += A0.x.e(2, this.f1575e);
        }
        if ((this.f1573c & 4) == 4) {
            iE += A0.x.e(3, this.f1576f);
        }
        for (int i9 = 0; i9 < this.f1577g.size(); i9++) {
            iE += A0.x.e(4, (AbstractC0495b) this.f1577g.get(i9));
        }
        int size = this.f1572b.size() + h() + iE;
        this.f1579i = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return D.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        D dF = D.f();
        dF.g(this);
        return dF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1573c & 1) == 1) {
            xVar.u(1, this.f1574d);
        }
        if ((this.f1573c & 2) == 2) {
            xVar.u(2, this.f1575e);
        }
        if ((this.f1573c & 4) == 4) {
            xVar.u(3, this.f1576f);
        }
        for (int i7 = 0; i7 < this.f1577g.size(); i7++) {
            xVar.u(4, (AbstractC0495b) this.f1577g.get(i7));
        }
        cVar.z(200, xVar);
        xVar.x(this.f1572b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return j;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1578h;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1573c & 2) == 2 && !this.f1575e.isInitialized()) {
            this.f1578h = (byte) 0;
            return false;
        }
        if ((this.f1573c & 4) == 4 && !this.f1576f.isInitialized()) {
            this.f1578h = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.f1577g.size(); i7++) {
            if (!((C0387j) this.f1577g.get(i7)).isInitialized()) {
                this.f1578h = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f1578h = (byte) 1;
            return true;
        }
        this.f1578h = (byte) 0;
        return false;
    }

    public E() {
        this.f1578h = (byte) -1;
        this.f1579i = -1;
        this.f1572b = AbstractC0498e.f4544a;
    }

    public E(H0.v vVar, C0500g c0500g) {
        this.f1578h = (byte) -1;
        this.f1579i = -1;
        this.f1574d = L.f1636e;
        this.f1575e = K.f1630e;
        this.f1576f = C.k;
        this.f1577g = Collections.emptyList();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        char c5 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        B bF = null;
                        C0390m c0390m = null;
                        C0390m c0390m2 = null;
                        if (iQ == 10) {
                            if ((this.f1573c & 1) == 1) {
                                L l9 = this.f1574d;
                                l9.getClass();
                                c0390m = new C0390m(3);
                                c0390m.f1930d = Ja.r.f4566b;
                                c0390m.l(l9);
                            }
                            L l10 = (L) vVar.j(L.f1637f, c0500g);
                            this.f1574d = l10;
                            if (c0390m != null) {
                                c0390m.l(l10);
                                this.f1574d = c0390m.g();
                            }
                            this.f1573c |= 1;
                        } else if (iQ == 18) {
                            if ((this.f1573c & 2) == 2) {
                                K k9 = this.f1575e;
                                k9.getClass();
                                c0390m2 = new C0390m(1);
                                c0390m2.f1930d = Collections.emptyList();
                                c0390m2.k(k9);
                            }
                            K k10 = (K) vVar.j(K.f1631f, c0500g);
                            this.f1575e = k10;
                            if (c0390m2 != null) {
                                c0390m2.k(k10);
                                this.f1575e = c0390m2.f();
                            }
                            this.f1573c |= 2;
                        } else if (iQ == 26) {
                            if ((this.f1573c & 4) == 4) {
                                C c8 = this.f1576f;
                                c8.getClass();
                                bF = B.f();
                                bF.g(c8);
                            }
                            C c10 = (C) vVar.j(C.f1558l, c0500g);
                            this.f1576f = c10;
                            if (bF != null) {
                                bF.g(c10);
                                this.f1576f = bF.e();
                            }
                            this.f1573c |= 4;
                        } else if (iQ != 34) {
                            if (!l(vVar, xVarN, c0500g, iQ)) {
                            }
                        } else {
                            int i7 = (c5 == true ? 1 : 0) & '\b';
                            c5 = c5;
                            if (i7 != 8) {
                                this.f1577g = new ArrayList();
                                c5 = '\b';
                            }
                            this.f1577g.add(vVar.j(C0387j.f1884K, c0500g));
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
                if (((c5 == true ? 1 : 0) & '\b') == 8) {
                    this.f1577g = Collections.unmodifiableList(this.f1577g);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1572b = c0497d.h();
                    throw th2;
                }
                this.f1572b = c0497d.h();
                k();
                throw th;
            }
        }
        if (((c5 == true ? 1 : 0) & '\b') == 8) {
            this.f1577g = Collections.unmodifiableList(this.f1577g);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1572b = c0497d.h();
            throw th3;
        }
        this.f1572b = c0497d.h();
        k();
    }
}
