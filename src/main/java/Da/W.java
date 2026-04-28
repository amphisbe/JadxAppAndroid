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
public final class W extends AbstractC0504k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final W f1724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0378a f1725n = new C0378a(19);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V f1731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1733i;
    public int j;
    public byte k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1734l;

    static {
        W w9 = new W();
        f1724m = w9;
        w9.f1728d = 0;
        w9.f1729e = 0;
        w9.f1730f = false;
        w9.f1731g = V.INV;
        w9.f1732h = Collections.emptyList();
        w9.f1733i = Collections.emptyList();
    }

    public W(U u10) {
        super(u10);
        this.j = -1;
        this.k = (byte) -1;
        this.f1734l = -1;
        this.f1726b = u10.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1734l;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1727c & 1) == 1 ? A0.x.b(1, this.f1728d) : 0;
        if ((this.f1727c & 2) == 2) {
            iB += A0.x.b(2, this.f1729e);
        }
        if ((this.f1727c & 4) == 4) {
            iB += A0.x.j(3) + 1;
        }
        if ((this.f1727c & 8) == 8) {
            iB += A0.x.a(4, this.f1731g.f1723a);
        }
        for (int i9 = 0; i9 < this.f1732h.size(); i9++) {
            iB += A0.x.e(5, (AbstractC0495b) this.f1732h.get(i9));
        }
        int iC = 0;
        for (int i10 = 0; i10 < this.f1733i.size(); i10++) {
            iC += A0.x.c(((Integer) this.f1733i.get(i10)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f1733i.isEmpty()) {
            iC2 = iC2 + 1 + A0.x.c(iC);
        }
        this.j = iC;
        int size = this.f1726b.size() + h() + iC2;
        this.f1734l = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return U.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        U uF = U.f();
        uF.g(this);
        return uF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1727c & 1) == 1) {
            xVar.s(1, this.f1728d);
        }
        if ((this.f1727c & 2) == 2) {
            xVar.s(2, this.f1729e);
        }
        if ((this.f1727c & 4) == 4) {
            boolean z3 = this.f1730f;
            xVar.D(3, 0);
            xVar.w(z3 ? 1 : 0);
        }
        if ((this.f1727c & 8) == 8) {
            xVar.r(4, this.f1731g.f1723a);
        }
        for (int i7 = 0; i7 < this.f1732h.size(); i7++) {
            xVar.u(5, (AbstractC0495b) this.f1732h.get(i7));
        }
        if (this.f1733i.size() > 0) {
            xVar.B(50);
            xVar.B(this.j);
        }
        for (int i9 = 0; i9 < this.f1733i.size(); i9++) {
            xVar.t(((Integer) this.f1733i.get(i9)).intValue());
        }
        cVar.z(1000, xVar);
        xVar.x(this.f1726b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1724m;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.k;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        int i7 = this.f1727c;
        if ((i7 & 1) != 1) {
            this.k = (byte) 0;
            return false;
        }
        if ((i7 & 2) != 2) {
            this.k = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.f1732h.size(); i9++) {
            if (!((Q) this.f1732h.get(i9)).isInitialized()) {
                this.k = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.k = (byte) 1;
            return true;
        }
        this.k = (byte) 0;
        return false;
    }

    public W() {
        this.j = -1;
        this.k = (byte) -1;
        this.f1734l = -1;
        this.f1726b = AbstractC0498e.f4544a;
    }

    public W(H0.v vVar, C0500g c0500g) {
        V v10;
        this.j = -1;
        this.k = (byte) -1;
        this.f1734l = -1;
        this.f1728d = 0;
        this.f1729e = 0;
        this.f1730f = false;
        V v11 = V.INV;
        this.f1731g = v11;
        this.f1732h = Collections.emptyList();
        this.f1733i = Collections.emptyList();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f1727c |= 1;
                            this.f1728d = vVar.n();
                        } else if (iQ == 16) {
                            this.f1727c |= 2;
                            this.f1729e = vVar.n();
                        } else if (iQ == 24) {
                            this.f1727c |= 4;
                            this.f1730f = vVar.o() != 0;
                        } else if (iQ == 32) {
                            int iN = vVar.n();
                            if (iN == 0) {
                                v10 = V.IN;
                            } else if (iN != 1) {
                                v10 = iN != 2 ? null : v11;
                            } else {
                                v10 = V.OUT;
                            }
                            if (v10 == null) {
                                xVarN.B(iQ);
                                xVarN.B(iN);
                            } else {
                                this.f1727c |= 8;
                                this.f1731g = v10;
                            }
                        } else if (iQ == 42) {
                            if ((i7 & 16) != 16) {
                                this.f1732h = new ArrayList();
                                i7 |= 16;
                            }
                            this.f1732h.add(vVar.j(Q.f1675u, c0500g));
                        } else if (iQ == 48) {
                            if ((i7 & 32) != 32) {
                                this.f1733i = new ArrayList();
                                i7 |= 32;
                            }
                            this.f1733i.add(Integer.valueOf(vVar.n()));
                        } else if (iQ != 50) {
                            if (!l(vVar, xVarN, c0500g, iQ)) {
                            }
                        } else {
                            int iG = vVar.g(vVar.n());
                            if ((i7 & 32) != 32 && vVar.d() > 0) {
                                this.f1733i = new ArrayList();
                                i7 |= 32;
                            }
                            while (vVar.d() > 0) {
                                this.f1733i.add(Integer.valueOf(vVar.n()));
                            }
                            vVar.f(iG);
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
                if ((i7 & 16) == 16) {
                    this.f1732h = Collections.unmodifiableList(this.f1732h);
                }
                if ((i7 & 32) == 32) {
                    this.f1733i = Collections.unmodifiableList(this.f1733i);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1726b = c0497d.h();
                    throw th2;
                }
                this.f1726b = c0497d.h();
                k();
                throw th;
            }
        }
        if ((i7 & 16) == 16) {
            this.f1732h = Collections.unmodifiableList(this.f1732h);
        }
        if ((i7 & 32) == 32) {
            this.f1733i = Collections.unmodifiableList(this.f1733i);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1726b = c0497d.h();
            throw th3;
        }
        this.f1726b = c0497d.h();
        k();
    }
}
