package Da;

import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class L extends AbstractC0507n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f1636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0378a f1637f = new C0378a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ja.s f1639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f1640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1641d;

    static {
        L l9 = new L();
        f1636e = l9;
        l9.f1639b = Ja.r.f4566b;
    }

    public L() {
        this.f1640c = (byte) -1;
        this.f1641d = -1;
        this.f1638a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1641d;
        if (i7 != -1) {
            return i7;
        }
        int size = 0;
        for (int i9 = 0; i9 < this.f1639b.size(); i9++) {
            AbstractC0498e byteString = this.f1639b.getByteString(i9);
            size += byteString.size() + A0.x.h(byteString.size());
        }
        int size2 = this.f1638a.size() + this.f1639b.size() + size;
        this.f1641d = size2;
        return size2;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        C0390m c0390m = new C0390m(3);
        c0390m.f1930d = Ja.r.f4566b;
        return c0390m;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0390m c0390m = new C0390m(3);
        c0390m.f1930d = Ja.r.f4566b;
        c0390m.l(this);
        return c0390m;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        for (int i7 = 0; i7 < this.f1639b.size(); i7++) {
            AbstractC0498e byteString = this.f1639b.getByteString(i7);
            xVar.D(1, 2);
            xVar.B(byteString.size());
            xVar.x(byteString);
        }
        xVar.x(this.f1638a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1640c;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.f1640c = (byte) 1;
        return true;
    }

    public L(H0.v vVar) {
        this.f1640c = (byte) -1;
        this.f1641d = -1;
        this.f1639b = Ja.r.f4566b;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        boolean z7 = false;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ != 10) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            Ja.u uVarH = vVar.h();
                            if (!z7) {
                                this.f1639b = new Ja.r();
                                z7 = true;
                            }
                            this.f1639b.a(uVarH);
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
                if (z7) {
                    this.f1639b = this.f1639b.getUnmodifiableView();
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1638a = c0497d.h();
                    throw th2;
                }
                this.f1638a = c0497d.h();
                throw th;
            }
        }
        if (z7) {
            this.f1639b = this.f1639b.getUnmodifiableView();
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1638a = c0497d.h();
            throw th3;
        }
        this.f1638a = c0497d.h();
    }

    public L(C0390m c0390m) {
        this.f1640c = (byte) -1;
        this.f1641d = -1;
        this.f1638a = c0390m.f4552a;
    }
}
