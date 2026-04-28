package Da;

import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC0507n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J f1621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0378a f1622i = new C0378a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f1627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f1628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1629g;

    static {
        J j = new J();
        f1621h = j;
        j.f1625c = -1;
        j.f1626d = 0;
        j.f1627e = I.PACKAGE;
    }

    public J() {
        this.f1628f = (byte) -1;
        this.f1629g = -1;
        this.f1623a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1629g;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1624b & 1) == 1 ? A0.x.b(1, this.f1625c) : 0;
        if ((this.f1624b & 2) == 2) {
            iB += A0.x.b(2, this.f1626d);
        }
        if ((this.f1624b & 4) == 4) {
            iB += A0.x.a(3, this.f1627e.f1620a);
        }
        int size = this.f1623a.size() + iB;
        this.f1629g = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return H.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        H hF = H.f();
        hF.g(this);
        return hF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1624b & 1) == 1) {
            xVar.s(1, this.f1625c);
        }
        if ((this.f1624b & 2) == 2) {
            xVar.s(2, this.f1626d);
        }
        if ((this.f1624b & 4) == 4) {
            xVar.r(3, this.f1627e.f1620a);
        }
        xVar.x(this.f1623a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1628f;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1624b & 2) == 2) {
            this.f1628f = (byte) 1;
            return true;
        }
        this.f1628f = (byte) 0;
        return false;
    }

    public J(H0.v vVar) {
        I i7;
        this.f1628f = (byte) -1;
        this.f1629g = -1;
        this.f1625c = -1;
        boolean z3 = false;
        this.f1626d = 0;
        I i9 = I.PACKAGE;
        this.f1627e = i9;
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    try {
                        int iQ = vVar.q();
                        if (iQ != 0) {
                            if (iQ == 8) {
                                this.f1624b |= 1;
                                this.f1625c = vVar.n();
                            } else if (iQ == 16) {
                                this.f1624b |= 2;
                                this.f1626d = vVar.n();
                            } else if (iQ != 24) {
                                if (!vVar.t(iQ, xVarN)) {
                                }
                            } else {
                                int iN = vVar.n();
                                if (iN == 0) {
                                    i7 = I.CLASS;
                                } else if (iN != 1) {
                                    i7 = iN != 2 ? null : I.LOCAL;
                                } else {
                                    i7 = i9;
                                }
                                if (i7 == null) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN);
                                } else {
                                    this.f1624b |= 4;
                                    this.f1627e = i7;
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
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f1623a = c0497d.h();
                    throw th2;
                }
                this.f1623a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1623a = c0497d.h();
            throw th3;
        }
        this.f1623a = c0497d.h();
    }

    public J(H h9) {
        this.f1628f = (byte) -1;
        this.f1629g = -1;
        this.f1623a = h9.f4552a;
    }
}
