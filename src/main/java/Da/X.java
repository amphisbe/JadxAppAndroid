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
public final class X extends AbstractC0507n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final X f1735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f1736h = new C0378a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f1739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f1741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1742f;

    static {
        X x3 = new X();
        f1735g = x3;
        x3.f1739c = Collections.emptyList();
        x3.f1740d = -1;
    }

    public X() {
        this.f1741e = (byte) -1;
        this.f1742f = -1;
        this.f1737a = AbstractC0498e.f4544a;
    }

    public static C0383f g(X x3) {
        C0383f c0383fI = C0383f.i();
        c0383fI.l(x3);
        return c0383fI;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1742f;
        if (i7 != -1) {
            return i7;
        }
        int iB = 0;
        for (int i9 = 0; i9 < this.f1739c.size(); i9++) {
            iB += A0.x.e(1, (AbstractC0495b) this.f1739c.get(i9));
        }
        if ((this.f1738b & 1) == 1) {
            iB += A0.x.b(2, this.f1740d);
        }
        int size = this.f1737a.size() + iB;
        this.f1742f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0383f.i();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        return g(this);
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        for (int i7 = 0; i7 < this.f1739c.size(); i7++) {
            xVar.u(1, (AbstractC0495b) this.f1739c.get(i7));
        }
        if ((this.f1738b & 1) == 1) {
            xVar.s(2, this.f1740d);
        }
        xVar.x(this.f1737a);
    }

    public final C0383f h() {
        return g(this);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1741e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1739c.size(); i7++) {
            if (!((Q) this.f1739c.get(i7)).isInitialized()) {
                this.f1741e = (byte) 0;
                return false;
            }
        }
        this.f1741e = (byte) 1;
        return true;
    }

    public X(H0.v vVar, C0500g c0500g) {
        this.f1741e = (byte) -1;
        this.f1742f = -1;
        this.f1739c = Collections.emptyList();
        this.f1740d = -1;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        boolean z7 = false;
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            if (iQ == 10) {
                                if (!z7) {
                                    this.f1739c = new ArrayList();
                                    z7 = true;
                                }
                                this.f1739c.add(vVar.j(Q.f1675u, c0500g));
                            } else if (iQ != 16) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                this.f1738b |= 1;
                                this.f1740d = vVar.n();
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
                if (z7) {
                    this.f1739c = Collections.unmodifiableList(this.f1739c);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1737a = c0497d.h();
                    throw th2;
                }
                this.f1737a = c0497d.h();
                throw th;
            }
        }
        if (z7) {
            this.f1739c = Collections.unmodifiableList(this.f1739c);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1737a = c0497d.h();
            throw th3;
        }
        this.f1737a = c0497d.h();
    }

    public X(C0383f c0383f) {
        this.f1741e = (byte) -1;
        this.f1742f = -1;
        this.f1737a = c0383f.f4552a;
    }
}
