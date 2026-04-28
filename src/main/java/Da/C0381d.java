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

/* JADX INFO: renamed from: Da.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0381d extends AbstractC0507n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0381d f1800p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0378a f1801q = new C0378a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f1802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0380c f1804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f1807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1810i;
    public C0384g j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f1813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1814o;

    static {
        C0381d c0381d = new C0381d();
        f1800p = c0381d;
        c0381d.g();
    }

    public C0381d() {
        this.f1813n = (byte) -1;
        this.f1814o = -1;
        this.f1802a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1814o;
        if (i7 != -1) {
            return i7;
        }
        int iA = (this.f1803b & 1) == 1 ? A0.x.a(1, this.f1804c.f1794a) : 0;
        if ((this.f1803b & 2) == 2) {
            long j = this.f1805d;
            iA += A0.x.i((j >> 63) ^ (j << 1)) + A0.x.j(2);
        }
        if ((this.f1803b & 4) == 4) {
            iA += A0.x.j(3) + 4;
        }
        if ((this.f1803b & 8) == 8) {
            iA += A0.x.j(4) + 8;
        }
        if ((this.f1803b & 16) == 16) {
            iA += A0.x.b(5, this.f1808g);
        }
        if ((this.f1803b & 32) == 32) {
            iA += A0.x.b(6, this.f1809h);
        }
        if ((this.f1803b & 64) == 64) {
            iA += A0.x.b(7, this.f1810i);
        }
        if ((this.f1803b & 128) == 128) {
            iA += A0.x.e(8, this.j);
        }
        for (int i9 = 0; i9 < this.k.size(); i9++) {
            iA += A0.x.e(9, (AbstractC0495b) this.k.get(i9));
        }
        if ((this.f1803b & 512) == 512) {
            iA += A0.x.b(10, this.f1812m);
        }
        if ((this.f1803b & 256) == 256) {
            iA += A0.x.b(11, this.f1811l);
        }
        int size = this.f1802a.size() + iA;
        this.f1814o = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0379b.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0379b c0379bF = C0379b.f();
        c0379bF.g(this);
        return c0379bF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        if ((this.f1803b & 1) == 1) {
            xVar.r(1, this.f1804c.f1794a);
        }
        if ((this.f1803b & 2) == 2) {
            long j = this.f1805d;
            xVar.D(2, 0);
            xVar.C((j >> 63) ^ (j << 1));
        }
        if ((this.f1803b & 4) == 4) {
            float f5 = this.f1806e;
            xVar.D(3, 5);
            xVar.z(Float.floatToRawIntBits(f5));
        }
        if ((this.f1803b & 8) == 8) {
            double d9 = this.f1807f;
            xVar.D(4, 1);
            xVar.A(Double.doubleToRawLongBits(d9));
        }
        if ((this.f1803b & 16) == 16) {
            xVar.s(5, this.f1808g);
        }
        if ((this.f1803b & 32) == 32) {
            xVar.s(6, this.f1809h);
        }
        if ((this.f1803b & 64) == 64) {
            xVar.s(7, this.f1810i);
        }
        if ((this.f1803b & 128) == 128) {
            xVar.u(8, this.j);
        }
        for (int i7 = 0; i7 < this.k.size(); i7++) {
            xVar.u(9, (AbstractC0495b) this.k.get(i7));
        }
        if ((this.f1803b & 512) == 512) {
            xVar.s(10, this.f1812m);
        }
        if ((this.f1803b & 256) == 256) {
            xVar.s(11, this.f1811l);
        }
        xVar.x(this.f1802a);
    }

    public final void g() {
        this.f1804c = EnumC0380c.BYTE;
        this.f1805d = 0L;
        this.f1806e = 0.0f;
        this.f1807f = 0.0d;
        this.f1808g = 0;
        this.f1809h = 0;
        this.f1810i = 0;
        this.j = C0384g.f1845g;
        this.k = Collections.emptyList();
        this.f1811l = 0;
        this.f1812m = 0;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f1813n;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1803b & 128) == 128 && !this.j.isInitialized()) {
            this.f1813n = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.k.size(); i7++) {
            if (!((C0381d) this.k.get(i7)).isInitialized()) {
                this.f1813n = (byte) 0;
                return false;
            }
        }
        this.f1813n = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C0381d(H0.v vVar, C0500g c0500g) {
        C0383f c0383f;
        this.f1813n = (byte) -1;
        this.f1814o = -1;
        g();
        C0497d c0497d = new C0497d();
        A0.x xVarN = A0.x.n(c0497d, 1);
        boolean z3 = false;
        char c5 = 0;
        while (true) {
            ?? T7 = 256;
            if (!z3) {
                try {
                    try {
                        int iQ = vVar.q();
                        switch (iQ) {
                            case 0:
                                z3 = true;
                                break;
                            case 8:
                                int iN = vVar.n();
                                EnumC0380c enumC0380cA = EnumC0380c.a(iN);
                                if (enumC0380cA == null) {
                                    xVarN.B(iQ);
                                    xVarN.B(iN);
                                } else {
                                    this.f1803b |= 1;
                                    this.f1804c = enumC0380cA;
                                }
                                break;
                            case 16:
                                this.f1803b |= 2;
                                long jO = vVar.o();
                                this.f1805d = (-(jO & 1)) ^ (jO >>> 1);
                                break;
                            case 29:
                                this.f1803b |= 4;
                                this.f1806e = Float.intBitsToFloat(vVar.l());
                                break;
                            case 33:
                                this.f1803b |= 8;
                                this.f1807f = Double.longBitsToDouble(vVar.m());
                                break;
                            case 40:
                                this.f1803b |= 16;
                                this.f1808g = vVar.n();
                                break;
                            case 48:
                                this.f1803b |= 32;
                                this.f1809h = vVar.n();
                                break;
                            case 56:
                                this.f1803b |= 64;
                                this.f1810i = vVar.n();
                                break;
                            case 66:
                                if ((this.f1803b & 128) == 128) {
                                    C0384g c0384g = this.j;
                                    c0384g.getClass();
                                    c0383f = new C0383f(0);
                                    c0383f.f1841d = Collections.emptyList();
                                    c0383f.k(c0384g);
                                } else {
                                    c0383f = null;
                                }
                                C0384g c0384g2 = (C0384g) vVar.j(C0384g.f1846h, c0500g);
                                this.j = c0384g2;
                                if (c0383f != null) {
                                    c0383f.k(c0384g2);
                                    this.j = c0383f.f();
                                }
                                this.f1803b |= 128;
                                break;
                            case 74:
                                if ((c5 & 256) != 256) {
                                    this.k = new ArrayList();
                                    c5 = 256;
                                }
                                this.k.add(vVar.j(f1801q, c0500g));
                                break;
                            case 80:
                                this.f1803b |= 512;
                                this.f1812m = vVar.n();
                                break;
                            case 88:
                                this.f1803b |= 256;
                                this.f1811l = vVar.n();
                                break;
                            default:
                                T7 = vVar.t(iQ, xVarN);
                                if (T7 == 0) {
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
                    if ((c5 & 256) == T7) {
                        this.k = Collections.unmodifiableList(this.k);
                    }
                    try {
                        xVarN.l();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f1802a = c0497d.h();
                        throw th2;
                    }
                    this.f1802a = c0497d.h();
                    throw th;
                }
            } else {
                if ((c5 & 256) == 256) {
                    this.k = Collections.unmodifiableList(this.k);
                }
                try {
                    xVarN.l();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f1802a = c0497d.h();
                    throw th3;
                }
                this.f1802a = c0497d.h();
                return;
            }
        }
    }

    public C0381d(C0379b c0379b) {
        this.f1813n = (byte) -1;
        this.f1814o = -1;
        this.f1802a = c0379b.f4552a;
    }
}
