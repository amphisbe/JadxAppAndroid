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

/* JADX INFO: renamed from: Da.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0389l extends AbstractC0504k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0389l f1920i;
    public static final C0378a j = new C0378a(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f1926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1927h;

    static {
        C0389l c0389l = new C0389l();
        f1920i = c0389l;
        c0389l.f1923d = 6;
        c0389l.f1924e = Collections.emptyList();
        c0389l.f1925f = Collections.emptyList();
    }

    public C0389l(C0388k c0388k) {
        super(c0388k);
        this.f1926g = (byte) -1;
        this.f1927h = -1;
        this.f1921b = c0388k.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1927h;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1922c & 1) == 1 ? A0.x.b(1, this.f1923d) : 0;
        for (int i9 = 0; i9 < this.f1924e.size(); i9++) {
            iB += A0.x.e(2, (AbstractC0495b) this.f1924e.get(i9));
        }
        int iC = 0;
        for (int i10 = 0; i10 < this.f1925f.size(); i10++) {
            iC += A0.x.c(((Integer) this.f1925f.get(i10)).intValue());
        }
        int size = this.f1921b.size() + h() + (this.f1925f.size() * 2) + iB + iC;
        this.f1927h = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0388k.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0388k c0388kF = C0388k.f();
        c0388kF.g(this);
        return c0388kF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1922c & 1) == 1) {
            xVar.s(1, this.f1923d);
        }
        for (int i7 = 0; i7 < this.f1924e.size(); i7++) {
            xVar.u(2, (AbstractC0495b) this.f1924e.get(i7));
        }
        for (int i9 = 0; i9 < this.f1925f.size(); i9++) {
            xVar.s(31, ((Integer) this.f1925f.get(i9)).intValue());
        }
        cVar.z(19000, xVar);
        xVar.x(this.f1921b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1920i;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1926g;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1924e.size(); i7++) {
            if (!((Z) this.f1924e.get(i7)).isInitialized()) {
                this.f1926g = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f1926g = (byte) 1;
            return true;
        }
        this.f1926g = (byte) 0;
        return false;
    }

    public C0389l() {
        this.f1926g = (byte) -1;
        this.f1927h = -1;
        this.f1921b = AbstractC0498e.f4544a;
    }

    public C0389l(H0.v vVar, C0500g c0500g) {
        this.f1926g = (byte) -1;
        this.f1927h = -1;
        this.f1923d = 6;
        this.f1924e = Collections.emptyList();
        this.f1925f = Collections.emptyList();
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
                            this.f1922c |= 1;
                            this.f1923d = vVar.n();
                        } else if (iQ == 18) {
                            if ((i7 & 2) != 2) {
                                this.f1924e = new ArrayList();
                                i7 |= 2;
                            }
                            this.f1924e.add(vVar.j(Z.f1750m, c0500g));
                        } else if (iQ == 248) {
                            if ((i7 & 4) != 4) {
                                this.f1925f = new ArrayList();
                                i7 |= 4;
                            }
                            this.f1925f.add(Integer.valueOf(vVar.n()));
                        } else if (iQ != 250) {
                            if (!l(vVar, xVarN, c0500g, iQ)) {
                            }
                        } else {
                            int iG = vVar.g(vVar.n());
                            if ((i7 & 4) != 4 && vVar.d() > 0) {
                                this.f1925f = new ArrayList();
                                i7 |= 4;
                            }
                            while (vVar.d() > 0) {
                                this.f1925f.add(Integer.valueOf(vVar.n()));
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
                if ((i7 & 2) == 2) {
                    this.f1924e = Collections.unmodifiableList(this.f1924e);
                }
                if ((i7 & 4) == 4) {
                    this.f1925f = Collections.unmodifiableList(this.f1925f);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1921b = c0497d.h();
                    throw th2;
                }
                this.f1921b = c0497d.h();
                k();
                throw th;
            }
        }
        if ((i7 & 2) == 2) {
            this.f1924e = Collections.unmodifiableList(this.f1924e);
        }
        if ((i7 & 4) == 4) {
            this.f1925f = Collections.unmodifiableList(this.f1925f);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1921b = c0497d.h();
            throw th3;
        }
        this.f1921b = c0497d.h();
        k();
    }
}
