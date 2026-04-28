package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0504k;
import Ja.C0497d;
import Ja.C0500g;
import java.io.IOException;

/* JADX INFO: renamed from: Da.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0396t extends AbstractC0504k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0396t f1963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f1964h = new C0378a(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f1968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1969f;

    static {
        C0396t c0396t = new C0396t();
        f1963g = c0396t;
        c0396t.f1967d = 0;
    }

    public C0396t(C0395s c0395s) {
        super(c0395s);
        this.f1968e = (byte) -1;
        this.f1969f = -1;
        this.f1965b = c0395s.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1969f;
        if (i7 != -1) {
            return i7;
        }
        int size = this.f1965b.size() + h() + ((this.f1966c & 1) == 1 ? A0.x.b(1, this.f1967d) : 0);
        this.f1969f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return new C0395s();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0395s c0395s = new C0395s();
        c0395s.e(this);
        return c0395s;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1966c & 1) == 1) {
            xVar.s(1, this.f1967d);
        }
        cVar.z(200, xVar);
        xVar.x(this.f1965b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1963g;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1968e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if (g()) {
            this.f1968e = (byte) 1;
            return true;
        }
        this.f1968e = (byte) 0;
        return false;
    }

    public C0396t() {
        this.f1968e = (byte) -1;
        this.f1969f = -1;
        this.f1965b = AbstractC0498e.f4544a;
    }

    public C0396t(H0.v vVar, C0500g c0500g) {
        this.f1968e = (byte) -1;
        this.f1969f = -1;
        boolean z3 = false;
        this.f1967d = 0;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            if (iQ != 8) {
                                if (!l(vVar, xVarN, c0500g, iQ)) {
                                }
                            } else {
                                this.f1966c |= 1;
                                this.f1967d = vVar.n();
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
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1965b = c0497d.h();
                    throw th2;
                }
                this.f1965b = c0497d.h();
                k();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1965b = c0497d.h();
            throw th3;
        }
        this.f1965b = c0497d.h();
        k();
    }
}
