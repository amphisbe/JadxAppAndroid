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

/* JADX INFO: renamed from: Da.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0384g extends AbstractC0507n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0384g f1845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f1846h = new C0378a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f1851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1852f;

    static {
        C0384g c0384g = new C0384g();
        f1845g = c0384g;
        c0384g.f1849c = 0;
        c0384g.f1850d = Collections.emptyList();
    }

    public C0384g() {
        this.f1851e = (byte) -1;
        this.f1852f = -1;
        this.f1847a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1852f;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1848b & 1) == 1 ? A0.x.b(1, this.f1849c) : 0;
        for (int i9 = 0; i9 < this.f1850d.size(); i9++) {
            iB += A0.x.e(2, (AbstractC0495b) this.f1850d.get(i9));
        }
        int size = this.f1847a.size() + iB;
        this.f1852f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        C0383f c0383f = new C0383f(0);
        c0383f.f1841d = Collections.emptyList();
        return c0383f;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0383f c0383f = new C0383f(0);
        c0383f.f1841d = Collections.emptyList();
        c0383f.k(this);
        return c0383f;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1848b & 1) == 1) {
            xVar.s(1, this.f1849c);
        }
        for (int i7 = 0; i7 < this.f1850d.size(); i7++) {
            xVar.u(2, (AbstractC0495b) this.f1850d.get(i7));
        }
        xVar.x(this.f1847a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1851e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1848b & 1) != 1) {
            this.f1851e = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.f1850d.size(); i7++) {
            if (!((C0382e) this.f1850d.get(i7)).isInitialized()) {
                this.f1851e = (byte) 0;
                return false;
            }
        }
        this.f1851e = (byte) 1;
        return true;
    }

    public C0384g(H0.v vVar, C0500g c0500g) {
        this.f1851e = (byte) -1;
        this.f1852f = -1;
        boolean z3 = false;
        this.f1849c = 0;
        this.f1850d = Collections.emptyList();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        char c5 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f1848b |= 1;
                            this.f1849c = vVar.n();
                        } else if (iQ != 18) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            if ((c5 & 2) != 2) {
                                this.f1850d = new ArrayList();
                                c5 = 2;
                            }
                            this.f1850d.add(vVar.j(C0382e.f1826h, c0500g));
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
                if ((c5 & 2) == 2) {
                    this.f1850d = Collections.unmodifiableList(this.f1850d);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1847a = c0497d.h();
                    throw th2;
                }
                this.f1847a = c0497d.h();
                throw th;
            }
        }
        if ((c5 & 2) == 2) {
            this.f1850d = Collections.unmodifiableList(this.f1850d);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1847a = c0497d.h();
            throw th3;
        }
        this.f1847a = c0497d.h();
    }

    public C0384g(C0383f c0383f) {
        this.f1851e = (byte) -1;
        this.f1852f = -1;
        this.f1847a = c0383f.f4552a;
    }
}
