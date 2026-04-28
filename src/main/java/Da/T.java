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

/* JADX INFO: loaded from: classes4.dex */
public final class T extends AbstractC0504k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final T f1700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0378a f1701p = new C0378a(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f1707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Q f1709i;
    public int j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f1711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1712n;

    static {
        T t10 = new T();
        f1700o = t10;
        t10.n();
    }

    public T(S s3) {
        super(s3);
        this.f1711m = (byte) -1;
        this.f1712n = -1;
        this.f1702b = s3.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1712n;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1703c & 1) == 1 ? A0.x.b(1, this.f1704d) : 0;
        if ((this.f1703c & 2) == 2) {
            iB += A0.x.b(2, this.f1705e);
        }
        for (int i9 = 0; i9 < this.f1706f.size(); i9++) {
            iB += A0.x.e(3, (AbstractC0495b) this.f1706f.get(i9));
        }
        if ((this.f1703c & 4) == 4) {
            iB += A0.x.e(4, this.f1707g);
        }
        if ((this.f1703c & 8) == 8) {
            iB += A0.x.b(5, this.f1708h);
        }
        if ((this.f1703c & 16) == 16) {
            iB += A0.x.e(6, this.f1709i);
        }
        if ((this.f1703c & 32) == 32) {
            iB += A0.x.b(7, this.j);
        }
        for (int i10 = 0; i10 < this.k.size(); i10++) {
            iB += A0.x.e(8, (AbstractC0495b) this.k.get(i10));
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.f1710l.size(); i11++) {
            iC += A0.x.c(((Integer) this.f1710l.get(i11)).intValue());
        }
        int size = this.f1702b.size() + h() + (this.f1710l.size() * 2) + iB + iC;
        this.f1712n = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return S.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        S sF = S.f();
        sF.g(this);
        return sF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1703c & 1) == 1) {
            xVar.s(1, this.f1704d);
        }
        if ((this.f1703c & 2) == 2) {
            xVar.s(2, this.f1705e);
        }
        for (int i7 = 0; i7 < this.f1706f.size(); i7++) {
            xVar.u(3, (AbstractC0495b) this.f1706f.get(i7));
        }
        if ((this.f1703c & 4) == 4) {
            xVar.u(4, this.f1707g);
        }
        if ((this.f1703c & 8) == 8) {
            xVar.s(5, this.f1708h);
        }
        if ((this.f1703c & 16) == 16) {
            xVar.u(6, this.f1709i);
        }
        if ((this.f1703c & 32) == 32) {
            xVar.s(7, this.j);
        }
        for (int i9 = 0; i9 < this.k.size(); i9++) {
            xVar.u(8, (AbstractC0495b) this.k.get(i9));
        }
        for (int i10 = 0; i10 < this.f1710l.size(); i10++) {
            xVar.s(31, ((Integer) this.f1710l.get(i10)).intValue());
        }
        cVar.z(200, xVar);
        xVar.x(this.f1702b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1700o;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1711m;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1703c & 2) != 2) {
            this.f1711m = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.f1706f.size(); i7++) {
            if (!((W) this.f1706f.get(i7)).isInitialized()) {
                this.f1711m = (byte) 0;
                return false;
            }
        }
        if ((this.f1703c & 4) == 4 && !this.f1707g.isInitialized()) {
            this.f1711m = (byte) 0;
            return false;
        }
        if ((this.f1703c & 16) == 16 && !this.f1709i.isInitialized()) {
            this.f1711m = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.k.size(); i9++) {
            if (!((C0384g) this.k.get(i9)).isInitialized()) {
                this.f1711m = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f1711m = (byte) 1;
            return true;
        }
        this.f1711m = (byte) 0;
        return false;
    }

    public final void n() {
        this.f1704d = 6;
        this.f1705e = 0;
        this.f1706f = Collections.emptyList();
        Q q10 = Q.f1674t;
        this.f1707g = q10;
        this.f1708h = 0;
        this.f1709i = q10;
        this.j = 0;
        this.k = Collections.emptyList();
        this.f1710l = Collections.emptyList();
    }

    public T() {
        this.f1711m = (byte) -1;
        this.f1712n = -1;
        this.f1702b = AbstractC0498e.f4544a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public T(H0.v vVar, C0500g c0500g) {
        this.f1711m = (byte) -1;
        this.f1712n = -1;
        n();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        int i7 = 0;
        while (true) {
            ?? L10 = 128;
            if (!z3) {
                try {
                    try {
                        int iQ = vVar.q();
                        P p7 = null;
                        switch (iQ) {
                            case 0:
                                z3 = true;
                                break;
                            case 8:
                                this.f1703c |= 1;
                                this.f1704d = vVar.n();
                                break;
                            case 16:
                                this.f1703c |= 2;
                                this.f1705e = vVar.n();
                                break;
                            case 26:
                                if ((i7 & 4) != 4) {
                                    this.f1706f = new ArrayList();
                                    i7 |= 4;
                                }
                                this.f1706f.add(vVar.j(W.f1725n, c0500g));
                                break;
                            case 34:
                                if ((this.f1703c & 4) == 4) {
                                    Q q10 = this.f1707g;
                                    q10.getClass();
                                    p7 = Q.p(q10);
                                }
                                Q q11 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1707g = q11;
                                if (p7 != null) {
                                    p7.g(q11);
                                    this.f1707g = p7.e();
                                }
                                this.f1703c |= 4;
                                break;
                            case 40:
                                this.f1703c |= 8;
                                this.f1708h = vVar.n();
                                break;
                            case 50:
                                if ((this.f1703c & 16) == 16) {
                                    Q q12 = this.f1709i;
                                    q12.getClass();
                                    p7 = Q.p(q12);
                                }
                                Q q13 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1709i = q13;
                                if (p7 != null) {
                                    p7.g(q13);
                                    this.f1709i = p7.e();
                                }
                                this.f1703c |= 16;
                                break;
                            case 56:
                                this.f1703c |= 32;
                                this.j = vVar.n();
                                break;
                            case 66:
                                if ((i7 & 128) != 128) {
                                    this.k = new ArrayList();
                                    i7 |= 128;
                                }
                                this.k.add(vVar.j(C0384g.f1846h, c0500g));
                                break;
                            case 248:
                                if ((i7 & 256) != 256) {
                                    this.f1710l = new ArrayList();
                                    i7 |= 256;
                                }
                                this.f1710l.add(Integer.valueOf(vVar.n()));
                                break;
                            case 250:
                                int iG = vVar.g(vVar.n());
                                if ((i7 & 256) != 256 && vVar.d() > 0) {
                                    this.f1710l = new ArrayList();
                                    i7 |= 256;
                                }
                                while (vVar.d() > 0) {
                                    this.f1710l.add(Integer.valueOf(vVar.n()));
                                }
                                vVar.f(iG);
                                break;
                            default:
                                L10 = l(vVar, xVarN, c0500g, iQ);
                                if (L10 == 0) {
                                    z3 = true;
                                }
                                break;
                        }
                    } catch (Ja.q e2) {
                        e2.f4565a = this;
                        throw e2;
                    } catch (IOException e10) {
                        Ja.q qVar = new Ja.q(e10.getMessage());
                        qVar.f4565a = this;
                        throw qVar;
                    }
                } catch (Throwable th) {
                    if ((i7 & 4) == 4) {
                        this.f1706f = Collections.unmodifiableList(this.f1706f);
                    }
                    if ((i7 & 128) == L10) {
                        this.k = Collections.unmodifiableList(this.k);
                    }
                    if ((i7 & 256) == 256) {
                        this.f1710l = Collections.unmodifiableList(this.f1710l);
                    }
                    try {
                        xVarN.l();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f1702b = c0497d.h();
                        throw th2;
                    }
                    this.f1702b = c0497d.h();
                    k();
                    throw th;
                }
            } else {
                if ((i7 & 4) == 4) {
                    this.f1706f = Collections.unmodifiableList(this.f1706f);
                }
                if ((i7 & 128) == 128) {
                    this.k = Collections.unmodifiableList(this.k);
                }
                if ((i7 & 256) == 256) {
                    this.f1710l = Collections.unmodifiableList(this.f1710l);
                }
                try {
                    xVarN.l();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f1702b = c0497d.h();
                    throw th3;
                }
                this.f1702b = c0497d.h();
                k();
                return;
            }
        }
    }
}
