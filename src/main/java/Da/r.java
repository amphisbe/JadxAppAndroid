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

/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractC0507n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f1952i;
    public static final C0378a j = new C0378a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0393p f1955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0399w f1957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EnumC0394q f1958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f1959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1960h;

    static {
        r rVar = new r();
        f1952i = rVar;
        rVar.f1955c = EnumC0393p.RETURNS_CONSTANT;
        rVar.f1956d = Collections.emptyList();
        rVar.f1957e = C0399w.f1983l;
        rVar.f1958f = EnumC0394q.AT_MOST_ONCE;
    }

    public r() {
        this.f1959g = (byte) -1;
        this.f1960h = -1;
        this.f1953a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1960h;
        if (i7 != -1) {
            return i7;
        }
        int iA = (this.f1954b & 1) == 1 ? A0.x.a(1, this.f1955c.f1946a) : 0;
        for (int i9 = 0; i9 < this.f1956d.size(); i9++) {
            iA += A0.x.e(2, (AbstractC0495b) this.f1956d.get(i9));
        }
        if ((this.f1954b & 2) == 2) {
            iA += A0.x.e(3, this.f1957e);
        }
        if ((this.f1954b & 4) == 4) {
            iA += A0.x.a(4, this.f1958f.f1951a);
        }
        int size = this.f1953a.size() + iA;
        this.f1960h = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0392o.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0392o c0392oF = C0392o.f();
        c0392oF.g(this);
        return c0392oF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1954b & 1) == 1) {
            xVar.r(1, this.f1955c.f1946a);
        }
        for (int i7 = 0; i7 < this.f1956d.size(); i7++) {
            xVar.u(2, (AbstractC0495b) this.f1956d.get(i7));
        }
        if ((this.f1954b & 2) == 2) {
            xVar.u(3, this.f1957e);
        }
        if ((this.f1954b & 4) == 4) {
            xVar.r(4, this.f1958f.f1951a);
        }
        xVar.x(this.f1953a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1959g;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1956d.size(); i7++) {
            if (!((C0399w) this.f1956d.get(i7)).isInitialized()) {
                this.f1959g = (byte) 0;
                return false;
            }
        }
        if ((this.f1954b & 2) != 2 || this.f1957e.isInitialized()) {
            this.f1959g = (byte) 1;
            return true;
        }
        this.f1959g = (byte) 0;
        return false;
    }

    public r(H0.v vVar, C0500g c0500g) {
        this.f1959g = (byte) -1;
        this.f1960h = -1;
        EnumC0393p enumC0393p = EnumC0393p.RETURNS_CONSTANT;
        this.f1955c = enumC0393p;
        this.f1956d = Collections.emptyList();
        this.f1957e = C0399w.f1983l;
        EnumC0394q enumC0394q = EnumC0394q.AT_MOST_ONCE;
        this.f1958f = enumC0394q;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        char c5 = 0;
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            EnumC0394q enumC0394q2 = null;
                            EnumC0393p enumC0393p2 = null;
                            C0397u c0397uF = null;
                            if (iQ == 8) {
                                int iN = vVar.n();
                                if (iN == 0) {
                                    enumC0393p2 = enumC0393p;
                                } else if (iN == 1) {
                                    enumC0393p2 = EnumC0393p.CALLS;
                                } else if (iN == 2) {
                                    enumC0393p2 = EnumC0393p.RETURNS_NOT_NULL;
                                }
                                if (enumC0393p2 == null) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN);
                                } else {
                                    this.f1954b |= 1;
                                    this.f1955c = enumC0393p2;
                                }
                            } else if (iQ == 18) {
                                int i7 = (c5 == true ? 1 : 0) & 2;
                                c5 = c5;
                                if (i7 != 2) {
                                    this.f1956d = new ArrayList();
                                    c5 = 2;
                                }
                                this.f1956d.add(vVar.j(C0399w.f1984m, c0500g));
                            } else if (iQ == 26) {
                                if ((this.f1954b & 2) == 2) {
                                    C0399w c0399w = this.f1957e;
                                    c0399w.getClass();
                                    c0397uF = C0397u.f();
                                    c0397uF.g(c0399w);
                                }
                                C0399w c0399w2 = (C0399w) vVar.j(C0399w.f1984m, c0500g);
                                this.f1957e = c0399w2;
                                if (c0397uF != null) {
                                    c0397uF.g(c0399w2);
                                    this.f1957e = c0397uF.e();
                                }
                                this.f1954b |= 2;
                            } else if (iQ != 32) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                int iN2 = vVar.n();
                                if (iN2 == 0) {
                                    enumC0394q2 = enumC0394q;
                                } else if (iN2 == 1) {
                                    enumC0394q2 = EnumC0394q.EXACTLY_ONCE;
                                } else if (iN2 == 2) {
                                    enumC0394q2 = EnumC0394q.AT_LEAST_ONCE;
                                }
                                if (enumC0394q2 == null) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN2);
                                } else {
                                    this.f1954b |= 4;
                                    this.f1958f = enumC0394q2;
                                }
                            }
                        }
                        z3 = true;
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
                if (((c5 == true ? 1 : 0) & 2) == 2) {
                    this.f1956d = Collections.unmodifiableList(this.f1956d);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1953a = c0497d.h();
                    throw th2;
                }
                this.f1953a = c0497d.h();
                throw th;
            }
        }
        if (((c5 == true ? 1 : 0) & 2) == 2) {
            this.f1956d = Collections.unmodifiableList(this.f1956d);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1953a = c0497d.h();
            throw th3;
        }
        this.f1953a = c0497d.h();
    }

    public r(C0392o c0392o) {
        this.f1959g = (byte) -1;
        this.f1960h = -1;
        this.f1953a = c0392o.f4552a;
    }
}
