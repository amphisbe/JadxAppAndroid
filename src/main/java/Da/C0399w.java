package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0399w extends AbstractC0507n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0399w f1983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0378a f1984m = new C0378a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EnumC0398v f1989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f1990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1993i;
    public byte j;
    public int k;

    static {
        C0399w c0399w = new C0399w();
        f1983l = c0399w;
        c0399w.f1987c = 0;
        c0399w.f1988d = 0;
        c0399w.f1989e = EnumC0398v.TRUE;
        c0399w.f1990f = Q.f1674t;
        c0399w.f1991g = 0;
        c0399w.f1992h = Collections.emptyList();
        c0399w.f1993i = Collections.emptyList();
    }

    public C0399w() {
        this.j = (byte) -1;
        this.k = -1;
        this.f1985a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.k;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1986b & 1) == 1 ? A0.x.b(1, this.f1987c) : 0;
        if ((this.f1986b & 2) == 2) {
            iB += A0.x.b(2, this.f1988d);
        }
        if ((this.f1986b & 4) == 4) {
            iB += A0.x.a(3, this.f1989e.f1982a);
        }
        if ((this.f1986b & 8) == 8) {
            iB += A0.x.e(4, this.f1990f);
        }
        if ((this.f1986b & 16) == 16) {
            iB += A0.x.b(5, this.f1991g);
        }
        for (int i9 = 0; i9 < this.f1992h.size(); i9++) {
            iB += A0.x.e(6, (AbstractC0495b) this.f1992h.get(i9));
        }
        for (int i10 = 0; i10 < this.f1993i.size(); i10++) {
            iB += A0.x.e(7, (AbstractC0495b) this.f1993i.get(i10));
        }
        int size = this.f1985a.size() + iB;
        this.k = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0397u.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0397u c0397uF = C0397u.f();
        c0397uF.g(this);
        return c0397uF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1986b & 1) == 1) {
            xVar.s(1, this.f1987c);
        }
        if ((this.f1986b & 2) == 2) {
            xVar.s(2, this.f1988d);
        }
        if ((this.f1986b & 4) == 4) {
            xVar.r(3, this.f1989e.f1982a);
        }
        if ((this.f1986b & 8) == 8) {
            xVar.u(4, this.f1990f);
        }
        if ((this.f1986b & 16) == 16) {
            xVar.s(5, this.f1991g);
        }
        for (int i7 = 0; i7 < this.f1992h.size(); i7++) {
            xVar.u(6, (AbstractC0495b) this.f1992h.get(i7));
        }
        for (int i9 = 0; i9 < this.f1993i.size(); i9++) {
            xVar.u(7, (AbstractC0495b) this.f1993i.get(i9));
        }
        xVar.x(this.f1985a);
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
        if ((this.f1986b & 8) == 8 && !this.f1990f.isInitialized()) {
            this.j = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.f1992h.size(); i7++) {
            if (!((C0399w) this.f1992h.get(i7)).isInitialized()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.f1993i.size(); i9++) {
            if (!((C0399w) this.f1993i.get(i9)).isInitialized()) {
                this.j = (byte) 0;
                return false;
            }
        }
        this.j = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0399w(H0.v vVar, C0500g c0500g) {
        EnumC0398v enumC0398v;
        this.j = (byte) -1;
        this.k = -1;
        boolean z3 = false;
        this.f1987c = 0;
        this.f1988d = 0;
        EnumC0398v enumC0398v2 = EnumC0398v.TRUE;
        this.f1989e = enumC0398v2;
        this.f1990f = Q.f1674t;
        this.f1991g = 0;
        this.f1992h = Collections.emptyList();
        this.f1993i = Collections.emptyList();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        int i7 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f1986b |= 1;
                            this.f1987c = vVar.n();
                        } else if (iQ != 16) {
                            Object objP = null;
                            if (iQ == 24) {
                                int iN = vVar.n();
                                if (iN != 0) {
                                    if (iN == 1) {
                                        objP = EnumC0398v.FALSE;
                                    } else if (iN == 2) {
                                        objP = EnumC0398v.NULL;
                                    }
                                    enumC0398v = objP;
                                } else {
                                    enumC0398v = enumC0398v2;
                                }
                                if (enumC0398v == 0) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN);
                                } else {
                                    this.f1986b |= 4;
                                    this.f1989e = enumC0398v;
                                }
                            } else if (iQ == 34) {
                                if ((this.f1986b & 8) == 8) {
                                    Q q10 = this.f1990f;
                                    q10.getClass();
                                    objP = Q.p(q10);
                                }
                                P p7 = objP;
                                Q q11 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1990f = q11;
                                if (p7 != 0) {
                                    p7.g(q11);
                                    this.f1990f = p7.e();
                                }
                                this.f1986b |= 8;
                            } else if (iQ != 40) {
                                C0378a c0378a = f1984m;
                                if (iQ == 50) {
                                    if ((i7 & 32) != 32) {
                                        this.f1992h = new ArrayList();
                                        i7 |= 32;
                                    }
                                    this.f1992h.add(vVar.j(c0378a, c0500g));
                                } else if (iQ != 58) {
                                    if (!vVar.t(iQ, xVarN)) {
                                    }
                                } else {
                                    if ((i7 & 64) != 64) {
                                        this.f1993i = new ArrayList();
                                        i7 |= 64;
                                    }
                                    this.f1993i.add(vVar.j(c0378a, c0500g));
                                }
                            } else {
                                this.f1986b |= 16;
                                this.f1991g = vVar.n();
                            }
                        } else {
                            this.f1986b |= 2;
                            this.f1988d = vVar.n();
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
                if ((i7 & 32) == 32) {
                    this.f1992h = Collections.unmodifiableList(this.f1992h);
                }
                if ((i7 & 64) == 64) {
                    this.f1993i = Collections.unmodifiableList(this.f1993i);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1985a = c0497d.h();
                    throw th2;
                }
                this.f1985a = c0497d.h();
                throw th;
            }
        }
        if ((i7 & 32) == 32) {
            this.f1992h = Collections.unmodifiableList(this.f1992h);
        }
        if ((i7 & 64) == 64) {
            this.f1993i = Collections.unmodifiableList(this.f1993i);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1985a = c0497d.h();
            throw th3;
        }
        this.f1985a = c0497d.h();
    }

    public C0399w(C0397u c0397u) {
        this.j = (byte) -1;
        this.k = -1;
        this.f1985a = c0397u.f4552a;
    }
}
