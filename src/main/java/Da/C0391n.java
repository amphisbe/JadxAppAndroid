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

/* JADX INFO: renamed from: Da.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0391n extends AbstractC0507n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0391n f1931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0378a f1932f = new C0378a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f1934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f1935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1936d;

    static {
        C0391n c0391n = new C0391n();
        f1931e = c0391n;
        c0391n.f1934b = Collections.emptyList();
    }

    public C0391n() {
        this.f1935c = (byte) -1;
        this.f1936d = -1;
        this.f1933a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1936d;
        if (i7 != -1) {
            return i7;
        }
        int iE = 0;
        for (int i9 = 0; i9 < this.f1934b.size(); i9++) {
            iE += A0.x.e(1, (AbstractC0495b) this.f1934b.get(i9));
        }
        int size = this.f1933a.size() + iE;
        this.f1936d = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        C0390m c0390m = new C0390m(0);
        c0390m.f1930d = Collections.emptyList();
        return c0390m;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0390m c0390m = new C0390m(0);
        c0390m.f1930d = Collections.emptyList();
        c0390m.j(this);
        return c0390m;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        for (int i7 = 0; i7 < this.f1934b.size(); i7++) {
            xVar.u(1, (AbstractC0495b) this.f1934b.get(i7));
        }
        xVar.x(this.f1933a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1935c;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        for (int i7 = 0; i7 < this.f1934b.size(); i7++) {
            if (!((r) this.f1934b.get(i7)).isInitialized()) {
                this.f1935c = (byte) 0;
                return false;
            }
        }
        this.f1935c = (byte) 1;
        return true;
    }

    public C0391n(H0.v vVar, C0500g c0500g) {
        this.f1935c = (byte) -1;
        this.f1936d = -1;
        this.f1934b = Collections.emptyList();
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
                            if (iQ != 10) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                if (!z7) {
                                    this.f1934b = new ArrayList();
                                    z7 = true;
                                }
                                this.f1934b.add(vVar.j(r.j, c0500g));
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
                    this.f1934b = Collections.unmodifiableList(this.f1934b);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1933a = c0497d.h();
                    throw th2;
                }
                this.f1933a = c0497d.h();
                throw th;
            }
        }
        if (z7) {
            this.f1934b = Collections.unmodifiableList(this.f1934b);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1933a = c0497d.h();
            throw th3;
        }
        this.f1933a = c0497d.h();
    }

    public C0391n(C0390m c0390m) {
        this.f1935c = (byte) -1;
        this.f1936d = -1;
        this.f1933a = c0390m.f4552a;
    }
}
