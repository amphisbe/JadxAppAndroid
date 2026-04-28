package Ga;

import A0.x;
import Da.C0378a;
import H0.v;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.q;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC0507n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f3332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0378a f3333h = new C0378a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f3334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3339f;

    static {
        c cVar = new c();
        f3332g = cVar;
        cVar.f3336c = 0;
        cVar.f3337d = 0;
    }

    public c() {
        this.f3338e = (byte) -1;
        this.f3339f = -1;
        this.f3334a = AbstractC0498e.f4544a;
    }

    public static a g(c cVar) {
        a aVar = new a(1);
        aVar.h(cVar);
        return aVar;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f3339f;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f3335b & 1) == 1 ? x.b(1, this.f3336c) : 0;
        if ((this.f3335b & 2) == 2) {
            iB += x.b(2, this.f3337d);
        }
        int size = this.f3334a.size() + iB;
        this.f3339f = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return new a(1);
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        return g(this);
    }

    @Override // Ja.AbstractC0495b
    public final void d(x xVar) throws IOException {
        a();
        if ((this.f3335b & 1) == 1) {
            xVar.s(1, this.f3336c);
        }
        if ((this.f3335b & 2) == 2) {
            xVar.s(2, this.f3337d);
        }
        xVar.x(this.f3334a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f3338e;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.f3338e = (byte) 1;
        return true;
    }

    public c(v vVar) {
        this.f3338e = (byte) -1;
        this.f3339f = -1;
        boolean z3 = false;
        this.f3336c = 0;
        this.f3337d = 0;
        C0497d c0497d = new C0497d();
        x xVarN = x.n(c0497d, 1);
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f3335b |= 1;
                            this.f3336c = vVar.n();
                        } else if (iQ != 16) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            this.f3335b |= 2;
                            this.f3337d = vVar.n();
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
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f3334a = c0497d.h();
                    throw th2;
                }
                this.f3334a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f3334a = c0497d.h();
            throw th3;
        }
        this.f3334a = c0497d.h();
    }

    public c(a aVar) {
        this.f3338e = (byte) -1;
        this.f3339f = -1;
        this.f3334a = aVar.f4552a;
    }
}
