package Da;

import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;

/* JADX INFO: renamed from: Da.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0382e extends AbstractC0507n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0382e f1825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f1826h = new C0378a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0381d f1830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f1831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1832f;

    static {
        C0382e c0382e = new C0382e();
        f1825g = c0382e;
        c0382e.f1829c = 0;
        c0382e.f1830d = C0381d.f1800p;
    }

    public C0382e() {
        this.f1831e = (byte) -1;
        this.f1832f = -1;
        this.f1827a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1832f;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1828b & 1) == 1 ? A0.x.b(1, this.f1829c) : 0;
        if ((this.f1828b & 2) == 2) {
            iB += A0.x.e(2, this.f1830d);
        }
        int size = this.f1827a.size() + iB;
        this.f1832f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        C0383f c0383f = new C0383f(2);
        c0383f.f1841d = C0381d.f1800p;
        return c0383f;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0383f c0383f = new C0383f(2);
        c0383f.f1841d = C0381d.f1800p;
        c0383f.j(this);
        return c0383f;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1828b & 1) == 1) {
            xVar.s(1, this.f1829c);
        }
        if ((this.f1828b & 2) == 2) {
            xVar.u(2, this.f1830d);
        }
        xVar.x(this.f1827a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1831e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        int i7 = this.f1828b;
        if ((i7 & 1) != 1) {
            this.f1831e = (byte) 0;
            return false;
        }
        if ((i7 & 2) != 2) {
            this.f1831e = (byte) 0;
            return false;
        }
        if (this.f1830d.isInitialized()) {
            this.f1831e = (byte) 1;
            return true;
        }
        this.f1831e = (byte) 0;
        return false;
    }

    public C0382e(H0.v vVar, C0500g c0500g) {
        C0379b c0379bF;
        this.f1831e = (byte) -1;
        this.f1832f = -1;
        boolean z3 = false;
        this.f1829c = 0;
        this.f1830d = C0381d.f1800p;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            if (iQ == 8) {
                                this.f1828b |= 1;
                                this.f1829c = vVar.n();
                            } else if (iQ != 18) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                if ((this.f1828b & 2) == 2) {
                                    C0381d c0381d = this.f1830d;
                                    c0381d.getClass();
                                    c0379bF = C0379b.f();
                                    c0379bF.g(c0381d);
                                } else {
                                    c0379bF = null;
                                }
                                C0381d c0381d2 = (C0381d) vVar.j(C0381d.f1801q, c0500g);
                                this.f1830d = c0381d2;
                                if (c0379bF != null) {
                                    c0379bF.g(c0381d2);
                                    this.f1830d = c0379bF.e();
                                }
                                this.f1828b |= 2;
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
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1827a = c0497d.h();
                    throw th2;
                }
                this.f1827a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1827a = c0497d.h();
            throw th3;
        }
        this.f1827a = c0497d.h();
    }

    public C0382e(C0383f c0383f) {
        this.f1831e = (byte) -1;
        this.f1832f = -1;
        this.f1827a = c0383f.f4552a;
    }
}
