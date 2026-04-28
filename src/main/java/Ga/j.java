package Ga;

import A0.x;
import Da.C0378a;
import H0.v;
import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.C0500g;
import Ja.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends AbstractC0507n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f3382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f3383h = new C0378a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f3384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f3386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3389f;

    static {
        j jVar = new j();
        f3382g = jVar;
        jVar.f3385b = Collections.emptyList();
        jVar.f3386c = Collections.emptyList();
    }

    public j() {
        this.f3387d = -1;
        this.f3388e = (byte) -1;
        this.f3389f = -1;
        this.f3384a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f3389f;
        if (i7 != -1) {
            return i7;
        }
        int iE = 0;
        for (int i9 = 0; i9 < this.f3385b.size(); i9++) {
            iE += x.e(1, (AbstractC0495b) this.f3385b.get(i9));
        }
        int iC = 0;
        for (int i10 = 0; i10 < this.f3386c.size(); i10++) {
            iC += x.c(((Integer) this.f3386c.get(i10)).intValue());
        }
        int iC2 = iE + iC;
        if (!this.f3386c.isEmpty()) {
            iC2 = iC2 + 1 + x.c(iC);
        }
        this.f3387d = iC;
        int size = this.f3384a.size() + iC2;
        this.f3389f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return f.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        f fVarF = f.f();
        fVarF.g(this);
        return fVarF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(x xVar) throws IOException {
        a();
        for (int i7 = 0; i7 < this.f3385b.size(); i7++) {
            xVar.u(1, (AbstractC0495b) this.f3385b.get(i7));
        }
        if (this.f3386c.size() > 0) {
            xVar.B(42);
            xVar.B(this.f3387d);
        }
        for (int i9 = 0; i9 < this.f3386c.size(); i9++) {
            xVar.t(((Integer) this.f3386c.get(i9)).intValue());
        }
        xVar.x(this.f3384a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f3388e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.f3388e = (byte) 1;
        return true;
    }

    public j(v vVar, C0500g c0500g) {
        this.f3387d = -1;
        this.f3388e = (byte) -1;
        this.f3389f = -1;
        this.f3385b = Collections.emptyList();
        this.f3386c = Collections.emptyList();
        C0497d c0497d = new C0497d();
        x xVarN = x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 10) {
                            if ((i7 & 1) != 1) {
                                this.f3385b = new ArrayList();
                                i7 |= 1;
                            }
                            this.f3385b.add(vVar.j(i.f3371n, c0500g));
                        } else if (iQ == 40) {
                            if ((i7 & 2) != 2) {
                                this.f3386c = new ArrayList();
                                i7 |= 2;
                            }
                            this.f3386c.add(Integer.valueOf(vVar.n()));
                        } else if (iQ != 42) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            int iG = vVar.g(vVar.n());
                            if ((i7 & 2) != 2 && vVar.d() > 0) {
                                this.f3386c = new ArrayList();
                                i7 |= 2;
                            }
                            while (vVar.d() > 0) {
                                this.f3386c.add(Integer.valueOf(vVar.n()));
                            }
                            vVar.f(iG);
                        }
                    }
                    z3 = true;
                } catch (q e2) {
                    e2.f4565a = this;
                    throw e2;
                } catch (IOException e10) {
                    q qVar = new q(e10.getMessage());
                    qVar.f4565a = this;
                    throw qVar;
                }
            } catch (Throwable th) {
                if ((i7 & 1) == 1) {
                    this.f3385b = Collections.unmodifiableList(this.f3385b);
                }
                if ((i7 & 2) == 2) {
                    this.f3386c = Collections.unmodifiableList(this.f3386c);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f3384a = c0497d.h();
                    throw th2;
                }
                this.f3384a = c0497d.h();
                throw th;
            }
        }
        if ((i7 & 1) == 1) {
            this.f3385b = Collections.unmodifiableList(this.f3385b);
        }
        if ((i7 & 2) == 2) {
            this.f3386c = Collections.unmodifiableList(this.f3386c);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f3384a = c0497d.h();
            throw th3;
        }
        this.f3384a = c0497d.h();
    }

    public j(f fVar) {
        this.f3387d = -1;
        this.f3388e = (byte) -1;
        this.f3389f = -1;
        this.f3384a = fVar.f4552a;
    }
}
