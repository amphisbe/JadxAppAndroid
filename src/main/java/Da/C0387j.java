package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0504k;
import Ja.C0497d;
import Ja.C0500g;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0387j extends AbstractC0504k {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0387j f1883J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0378a f1884K = new C0378a(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f1885A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public List f1886B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public List f1887C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f1888D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public X f1889E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public List f1890F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public e0 f1891G;
    public byte H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f1892I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0498e f1893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1900i;
    public int j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f1903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f1905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f1906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f1907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f1908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f1909t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f1910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Q f1913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public List f1915z;

    static {
        C0387j c0387j = new C0387j();
        f1883J = c0387j;
        c0387j.n();
    }

    public C0387j(C0385h c0385h) {
        super(c0385h);
        this.j = -1;
        this.f1901l = -1;
        this.f1904o = -1;
        this.f1911v = -1;
        this.f1885A = -1;
        this.f1888D = -1;
        this.H = (byte) -1;
        this.f1892I = -1;
        this.f1893b = c0385h.f4552a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f1892I;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f1894c & 1) == 1 ? A0.x.b(1, this.f1895d) : 0;
        int iC = 0;
        for (int i9 = 0; i9 < this.f1900i.size(); i9++) {
            iC += A0.x.c(((Integer) this.f1900i.get(i9)).intValue());
        }
        int iE = iB + iC;
        if (!this.f1900i.isEmpty()) {
            iE = iE + 1 + A0.x.c(iC);
        }
        this.j = iC;
        if ((this.f1894c & 2) == 2) {
            iE += A0.x.b(3, this.f1896e);
        }
        if ((this.f1894c & 4) == 4) {
            iE += A0.x.b(4, this.f1897f);
        }
        for (int i10 = 0; i10 < this.f1898g.size(); i10++) {
            iE += A0.x.e(5, (AbstractC0495b) this.f1898g.get(i10));
        }
        for (int i11 = 0; i11 < this.f1899h.size(); i11++) {
            iE += A0.x.e(6, (AbstractC0495b) this.f1899h.get(i11));
        }
        int iC2 = 0;
        for (int i12 = 0; i12 < this.k.size(); i12++) {
            iC2 += A0.x.c(((Integer) this.k.get(i12)).intValue());
        }
        int iE2 = iE + iC2;
        if (!this.k.isEmpty()) {
            iE2 = iE2 + 1 + A0.x.c(iC2);
        }
        this.f1901l = iC2;
        for (int i13 = 0; i13 < this.f1905p.size(); i13++) {
            iE2 += A0.x.e(8, (AbstractC0495b) this.f1905p.get(i13));
        }
        for (int i14 = 0; i14 < this.f1906q.size(); i14++) {
            iE2 += A0.x.e(9, (AbstractC0495b) this.f1906q.get(i14));
        }
        for (int i15 = 0; i15 < this.f1907r.size(); i15++) {
            iE2 += A0.x.e(10, (AbstractC0495b) this.f1907r.get(i15));
        }
        for (int i16 = 0; i16 < this.f1908s.size(); i16++) {
            iE2 += A0.x.e(11, (AbstractC0495b) this.f1908s.get(i16));
        }
        for (int i17 = 0; i17 < this.f1909t.size(); i17++) {
            iE2 += A0.x.e(13, (AbstractC0495b) this.f1909t.get(i17));
        }
        int iC3 = 0;
        for (int i18 = 0; i18 < this.f1910u.size(); i18++) {
            iC3 += A0.x.c(((Integer) this.f1910u.get(i18)).intValue());
        }
        int iE3 = iE2 + iC3;
        if (!this.f1910u.isEmpty()) {
            iE3 = iE3 + 2 + A0.x.c(iC3);
        }
        this.f1911v = iC3;
        if ((this.f1894c & 8) == 8) {
            iE3 += A0.x.b(17, this.f1912w);
        }
        if ((this.f1894c & 16) == 16) {
            iE3 += A0.x.e(18, this.f1913x);
        }
        if ((this.f1894c & 32) == 32) {
            iE3 += A0.x.b(19, this.f1914y);
        }
        for (int i19 = 0; i19 < this.f1902m.size(); i19++) {
            iE3 += A0.x.e(20, (AbstractC0495b) this.f1902m.get(i19));
        }
        int iC4 = 0;
        for (int i20 = 0; i20 < this.f1903n.size(); i20++) {
            iC4 += A0.x.c(((Integer) this.f1903n.get(i20)).intValue());
        }
        int iC5 = iE3 + iC4;
        if (!this.f1903n.isEmpty()) {
            iC5 = iC5 + 2 + A0.x.c(iC4);
        }
        this.f1904o = iC4;
        int iC6 = 0;
        for (int i21 = 0; i21 < this.f1915z.size(); i21++) {
            iC6 += A0.x.c(((Integer) this.f1915z.get(i21)).intValue());
        }
        int iE4 = iC5 + iC6;
        if (!this.f1915z.isEmpty()) {
            iE4 = iE4 + 2 + A0.x.c(iC6);
        }
        this.f1885A = iC6;
        for (int i22 = 0; i22 < this.f1886B.size(); i22++) {
            iE4 += A0.x.e(23, (AbstractC0495b) this.f1886B.get(i22));
        }
        int iC7 = 0;
        for (int i23 = 0; i23 < this.f1887C.size(); i23++) {
            iC7 += A0.x.c(((Integer) this.f1887C.get(i23)).intValue());
        }
        int iE5 = iE4 + iC7;
        if (!this.f1887C.isEmpty()) {
            iE5 = iE5 + 2 + A0.x.c(iC7);
        }
        this.f1888D = iC7;
        if ((this.f1894c & 64) == 64) {
            iE5 += A0.x.e(30, this.f1889E);
        }
        int iC8 = 0;
        for (int i24 = 0; i24 < this.f1890F.size(); i24++) {
            iC8 += A0.x.c(((Integer) this.f1890F.get(i24)).intValue());
        }
        int size = (this.f1890F.size() * 2) + iE5 + iC8;
        if ((this.f1894c & 128) == 128) {
            size += A0.x.e(32, this.f1891G);
        }
        int size2 = this.f1893b.size() + h() + size;
        this.f1892I = size2;
        return size2;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return C0385h.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        C0385h c0385hF = C0385h.f();
        c0385hF.g(this);
        return c0385hF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(A0.x xVar) throws IOException {
        a();
        qc.c cVar = new qc.c((AbstractC0504k) this);
        if ((this.f1894c & 1) == 1) {
            xVar.s(1, this.f1895d);
        }
        if (this.f1900i.size() > 0) {
            xVar.B(18);
            xVar.B(this.j);
        }
        for (int i7 = 0; i7 < this.f1900i.size(); i7++) {
            xVar.t(((Integer) this.f1900i.get(i7)).intValue());
        }
        if ((this.f1894c & 2) == 2) {
            xVar.s(3, this.f1896e);
        }
        if ((this.f1894c & 4) == 4) {
            xVar.s(4, this.f1897f);
        }
        for (int i9 = 0; i9 < this.f1898g.size(); i9++) {
            xVar.u(5, (AbstractC0495b) this.f1898g.get(i9));
        }
        for (int i10 = 0; i10 < this.f1899h.size(); i10++) {
            xVar.u(6, (AbstractC0495b) this.f1899h.get(i10));
        }
        if (this.k.size() > 0) {
            xVar.B(58);
            xVar.B(this.f1901l);
        }
        for (int i11 = 0; i11 < this.k.size(); i11++) {
            xVar.t(((Integer) this.k.get(i11)).intValue());
        }
        for (int i12 = 0; i12 < this.f1905p.size(); i12++) {
            xVar.u(8, (AbstractC0495b) this.f1905p.get(i12));
        }
        for (int i13 = 0; i13 < this.f1906q.size(); i13++) {
            xVar.u(9, (AbstractC0495b) this.f1906q.get(i13));
        }
        for (int i14 = 0; i14 < this.f1907r.size(); i14++) {
            xVar.u(10, (AbstractC0495b) this.f1907r.get(i14));
        }
        for (int i15 = 0; i15 < this.f1908s.size(); i15++) {
            xVar.u(11, (AbstractC0495b) this.f1908s.get(i15));
        }
        for (int i16 = 0; i16 < this.f1909t.size(); i16++) {
            xVar.u(13, (AbstractC0495b) this.f1909t.get(i16));
        }
        if (this.f1910u.size() > 0) {
            xVar.B(130);
            xVar.B(this.f1911v);
        }
        for (int i17 = 0; i17 < this.f1910u.size(); i17++) {
            xVar.t(((Integer) this.f1910u.get(i17)).intValue());
        }
        if ((this.f1894c & 8) == 8) {
            xVar.s(17, this.f1912w);
        }
        if ((this.f1894c & 16) == 16) {
            xVar.u(18, this.f1913x);
        }
        if ((this.f1894c & 32) == 32) {
            xVar.s(19, this.f1914y);
        }
        for (int i18 = 0; i18 < this.f1902m.size(); i18++) {
            xVar.u(20, (AbstractC0495b) this.f1902m.get(i18));
        }
        if (this.f1903n.size() > 0) {
            xVar.B(170);
            xVar.B(this.f1904o);
        }
        for (int i19 = 0; i19 < this.f1903n.size(); i19++) {
            xVar.t(((Integer) this.f1903n.get(i19)).intValue());
        }
        if (this.f1915z.size() > 0) {
            xVar.B(178);
            xVar.B(this.f1885A);
        }
        for (int i20 = 0; i20 < this.f1915z.size(); i20++) {
            xVar.t(((Integer) this.f1915z.get(i20)).intValue());
        }
        for (int i21 = 0; i21 < this.f1886B.size(); i21++) {
            xVar.u(23, (AbstractC0495b) this.f1886B.get(i21));
        }
        if (this.f1887C.size() > 0) {
            xVar.B(MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY);
            xVar.B(this.f1888D);
        }
        for (int i22 = 0; i22 < this.f1887C.size(); i22++) {
            xVar.t(((Integer) this.f1887C.get(i22)).intValue());
        }
        if ((this.f1894c & 64) == 64) {
            xVar.u(30, this.f1889E);
        }
        for (int i23 = 0; i23 < this.f1890F.size(); i23++) {
            xVar.s(31, ((Integer) this.f1890F.get(i23)).intValue());
        }
        if ((this.f1894c & 128) == 128) {
            xVar.u(32, this.f1891G);
        }
        cVar.z(19000, xVar);
        xVar.x(this.f1893b);
    }

    @Override // Ja.v
    public final AbstractC0495b getDefaultInstanceForType() {
        return f1883J;
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.H;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        if ((this.f1894c & 2) != 2) {
            this.H = (byte) 0;
            return false;
        }
        for (int i7 = 0; i7 < this.f1898g.size(); i7++) {
            if (!((W) this.f1898g.get(i7)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.f1899h.size(); i9++) {
            if (!((Q) this.f1899h.get(i9)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.f1902m.size(); i10++) {
            if (!((Q) this.f1902m.get(i10)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f1905p.size(); i11++) {
            if (!((C0389l) this.f1905p.get(i11)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f1906q.size(); i12++) {
            if (!((C0401y) this.f1906q.get(i12)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f1907r.size(); i13++) {
            if (!((G) this.f1907r.get(i13)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f1908s.size(); i14++) {
            if (!((T) this.f1908s.get(i14)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f1909t.size(); i15++) {
            if (!((C0396t) this.f1909t.get(i15)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if ((this.f1894c & 16) == 16 && !this.f1913x.isInitialized()) {
            this.H = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f1886B.size(); i16++) {
            if (!((Q) this.f1886B.get(i16)).isInitialized()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if ((this.f1894c & 64) == 64 && !this.f1889E.isInitialized()) {
            this.H = (byte) 0;
            return false;
        }
        if (g()) {
            this.H = (byte) 1;
            return true;
        }
        this.H = (byte) 0;
        return false;
    }

    public final void n() {
        this.f1895d = 6;
        this.f1896e = 0;
        this.f1897f = 0;
        this.f1898g = Collections.emptyList();
        this.f1899h = Collections.emptyList();
        this.f1900i = Collections.emptyList();
        this.k = Collections.emptyList();
        this.f1902m = Collections.emptyList();
        this.f1903n = Collections.emptyList();
        this.f1905p = Collections.emptyList();
        this.f1906q = Collections.emptyList();
        this.f1907r = Collections.emptyList();
        this.f1908s = Collections.emptyList();
        this.f1909t = Collections.emptyList();
        this.f1910u = Collections.emptyList();
        this.f1912w = 0;
        this.f1913x = Q.f1674t;
        this.f1914y = 0;
        this.f1915z = Collections.emptyList();
        this.f1886B = Collections.emptyList();
        this.f1887C = Collections.emptyList();
        this.f1889E = X.f1735g;
        this.f1890F = Collections.emptyList();
        this.f1891G = e0.f1833e;
    }

    public C0387j() {
        this.j = -1;
        this.f1901l = -1;
        this.f1904o = -1;
        this.f1911v = -1;
        this.f1885A = -1;
        this.f1888D = -1;
        this.H = (byte) -1;
        this.f1892I = -1;
        this.f1893b = AbstractC0498e.f4544a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v23, types: [Da.m] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v51, types: [Da.P] */
    /* JADX WARN: Type inference failed for: r9v82, types: [Da.f] */
    public C0387j(H0.v vVar, C0500g c0500g) {
        boolean z3;
        this.j = -1;
        this.f1901l = -1;
        this.f1904o = -1;
        this.f1911v = -1;
        this.f1885A = -1;
        this.f1888D = -1;
        this.H = (byte) -1;
        this.f1892I = -1;
        n();
        C0497d c0497dL = AbstractC0498e.l();
        A0.x xVarN = A0.x.n(c0497dL, 1);
        boolean z7 = false;
        int i7 = 0;
        while (true) {
            ?? L10 = 64;
            if (!z7) {
                try {
                    try {
                        int iQ = vVar.q();
                        switch (iQ) {
                            case 0:
                                z3 = true;
                                z7 = true;
                                break;
                            case 8:
                                z3 = true;
                                this.f1894c |= 1;
                                this.f1895d = vVar.i();
                                break;
                            case 16:
                                if ((i7 & 32) != 32) {
                                    this.f1900i = new ArrayList();
                                    i7 |= 32;
                                }
                                this.f1900i.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 18:
                                int iG = vVar.g(vVar.n());
                                if ((i7 & 32) != 32 && vVar.d() > 0) {
                                    this.f1900i = new ArrayList();
                                    i7 |= 32;
                                }
                                while (vVar.d() > 0) {
                                    this.f1900i.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG);
                                z3 = true;
                                break;
                            case 24:
                                this.f1894c |= 2;
                                this.f1896e = vVar.i();
                                z3 = true;
                                break;
                            case 32:
                                this.f1894c |= 4;
                                this.f1897f = vVar.i();
                                z3 = true;
                                break;
                            case 42:
                                if ((i7 & 8) != 8) {
                                    this.f1898g = new ArrayList();
                                    i7 |= 8;
                                }
                                this.f1898g.add(vVar.j(W.f1725n, c0500g));
                                z3 = true;
                                break;
                            case 50:
                                if ((i7 & 16) != 16) {
                                    this.f1899h = new ArrayList();
                                    i7 |= 16;
                                }
                                this.f1899h.add(vVar.j(Q.f1675u, c0500g));
                                z3 = true;
                                break;
                            case 56:
                                if ((i7 & 64) != 64) {
                                    this.k = new ArrayList();
                                    i7 |= 64;
                                }
                                this.k.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 58:
                                int iG2 = vVar.g(vVar.n());
                                if ((i7 & 64) != 64 && vVar.d() > 0) {
                                    this.k = new ArrayList();
                                    i7 |= 64;
                                }
                                while (vVar.d() > 0) {
                                    this.k.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG2);
                                z3 = true;
                                break;
                            case 66:
                                if ((i7 & 512) != 512) {
                                    this.f1905p = new ArrayList();
                                    i7 |= 512;
                                }
                                this.f1905p.add(vVar.j(C0389l.j, c0500g));
                                z3 = true;
                                break;
                            case 74:
                                if ((i7 & 1024) != 1024) {
                                    this.f1906q = new ArrayList();
                                    i7 |= 1024;
                                }
                                this.f1906q.add(vVar.j(C0401y.f2008v, c0500g));
                                z3 = true;
                                break;
                            case 82:
                                if ((i7 & 2048) != 2048) {
                                    this.f1907r = new ArrayList();
                                    i7 |= 2048;
                                }
                                this.f1907r.add(vVar.j(G.f1594v, c0500g));
                                z3 = true;
                                break;
                            case 90:
                                if ((i7 & 4096) != 4096) {
                                    this.f1908s = new ArrayList();
                                    i7 |= 4096;
                                }
                                this.f1908s.add(vVar.j(T.f1701p, c0500g));
                                z3 = true;
                                break;
                            case 106:
                                if ((i7 & 8192) != 8192) {
                                    this.f1909t = new ArrayList();
                                    i7 |= 8192;
                                }
                                this.f1909t.add(vVar.j(C0396t.f1964h, c0500g));
                                z3 = true;
                                break;
                            case 128:
                                if ((i7 & 16384) != 16384) {
                                    this.f1910u = new ArrayList();
                                    i7 |= 16384;
                                }
                                this.f1910u.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 130:
                                int iG3 = vVar.g(vVar.n());
                                if ((i7 & 16384) != 16384 && vVar.d() > 0) {
                                    this.f1910u = new ArrayList();
                                    i7 |= 16384;
                                }
                                while (vVar.d() > 0) {
                                    this.f1910u.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG3);
                                z3 = true;
                                break;
                            case 136:
                                this.f1894c |= 8;
                                this.f1912w = vVar.i();
                                z3 = true;
                                break;
                            case 146:
                                ?? C10 = (this.f1894c & 16) == 16 ? this.f1913x.c() : null;
                                Q q10 = (Q) vVar.j(Q.f1675u, c0500g);
                                this.f1913x = q10;
                                if (C10 != 0) {
                                    C10.g(q10);
                                    this.f1913x = C10.e();
                                }
                                this.f1894c |= 16;
                                z3 = true;
                                break;
                            case 152:
                                this.f1894c |= 32;
                                this.f1914y = vVar.i();
                                z3 = true;
                                break;
                            case 162:
                                if ((i7 & 128) != 128) {
                                    this.f1902m = new ArrayList();
                                    i7 |= 128;
                                }
                                this.f1902m.add(vVar.j(Q.f1675u, c0500g));
                                z3 = true;
                                break;
                            case IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION /* 168 */:
                                if ((i7 & 256) != 256) {
                                    this.f1903n = new ArrayList();
                                    i7 |= 256;
                                }
                                this.f1903n.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 170:
                                int iG4 = vVar.g(vVar.n());
                                if ((i7 & 256) != 256 && vVar.d() > 0) {
                                    this.f1903n = new ArrayList();
                                    i7 |= 256;
                                }
                                while (vVar.d() > 0) {
                                    this.f1903n.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG4);
                                z3 = true;
                                break;
                            case 176:
                                if ((i7 & 262144) != 262144) {
                                    this.f1915z = new ArrayList();
                                    i7 |= 262144;
                                }
                                this.f1915z.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 178:
                                int iG5 = vVar.g(vVar.n());
                                if ((i7 & 262144) != 262144 && vVar.d() > 0) {
                                    this.f1915z = new ArrayList();
                                    i7 |= 262144;
                                }
                                while (vVar.d() > 0) {
                                    this.f1915z.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG5);
                                z3 = true;
                                break;
                            case 186:
                                if ((i7 & 524288) != 524288) {
                                    this.f1886B = new ArrayList();
                                    i7 |= 524288;
                                }
                                this.f1886B.add(vVar.j(Q.f1675u, c0500g));
                                z3 = true;
                                break;
                            case 192:
                                if ((i7 & 1048576) != 1048576) {
                                    this.f1887C = new ArrayList();
                                    i7 |= 1048576;
                                }
                                this.f1887C.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY /* 194 */:
                                int iG6 = vVar.g(vVar.n());
                                if ((i7 & 1048576) != 1048576 && vVar.d() > 0) {
                                    this.f1887C = new ArrayList();
                                    i7 |= 1048576;
                                }
                                while (vVar.d() > 0) {
                                    this.f1887C.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG6);
                                z3 = true;
                                break;
                            case 242:
                                ?? H = (this.f1894c & 64) == 64 ? this.f1889E.h() : null;
                                X x3 = (X) vVar.j(X.f1736h, c0500g);
                                this.f1889E = x3;
                                if (H != 0) {
                                    H.l(x3);
                                    this.f1889E = H.g();
                                }
                                this.f1894c |= 64;
                                z3 = true;
                                break;
                            case 248:
                                if ((i7 & 4194304) != 4194304) {
                                    this.f1890F = new ArrayList();
                                    i7 |= 4194304;
                                }
                                this.f1890F.add(Integer.valueOf(vVar.i()));
                                z3 = true;
                                break;
                            case 250:
                                int iG7 = vVar.g(vVar.n());
                                if ((i7 & 4194304) != 4194304 && vVar.d() > 0) {
                                    this.f1890F = new ArrayList();
                                    i7 |= 4194304;
                                }
                                while (vVar.d() > 0) {
                                    this.f1890F.add(Integer.valueOf(vVar.i()));
                                }
                                vVar.f(iG7);
                                z3 = true;
                                break;
                            case 258:
                                ?? G4 = (this.f1894c & 128) == 128 ? this.f1891G.g() : null;
                                e0 e0Var = (e0) vVar.j(e0.f1834f, c0500g);
                                this.f1891G = e0Var;
                                if (G4 != 0) {
                                    G4.m(e0Var);
                                    this.f1891G = G4.i();
                                }
                                this.f1894c |= 128;
                                z3 = true;
                                break;
                            default:
                                L10 = l(vVar, xVarN, c0500g, iQ);
                                if (L10 == 0) {
                                    z7 = true;
                                }
                                z3 = true;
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
                    if ((i7 & 32) == 32) {
                        this.f1900i = Collections.unmodifiableList(this.f1900i);
                    }
                    if ((i7 & 8) == 8) {
                        this.f1898g = Collections.unmodifiableList(this.f1898g);
                    }
                    if ((i7 & 16) == 16) {
                        this.f1899h = Collections.unmodifiableList(this.f1899h);
                    }
                    if ((i7 & 64) == L10) {
                        this.k = Collections.unmodifiableList(this.k);
                    }
                    if ((i7 & 512) == 512) {
                        this.f1905p = Collections.unmodifiableList(this.f1905p);
                    }
                    if ((i7 & 1024) == 1024) {
                        this.f1906q = Collections.unmodifiableList(this.f1906q);
                    }
                    if ((i7 & 2048) == 2048) {
                        this.f1907r = Collections.unmodifiableList(this.f1907r);
                    }
                    if ((i7 & 4096) == 4096) {
                        this.f1908s = Collections.unmodifiableList(this.f1908s);
                    }
                    if ((i7 & 8192) == 8192) {
                        this.f1909t = Collections.unmodifiableList(this.f1909t);
                    }
                    if ((i7 & 16384) == 16384) {
                        this.f1910u = Collections.unmodifiableList(this.f1910u);
                    }
                    if ((i7 & 128) == 128) {
                        this.f1902m = Collections.unmodifiableList(this.f1902m);
                    }
                    if ((i7 & 256) == 256) {
                        this.f1903n = Collections.unmodifiableList(this.f1903n);
                    }
                    if ((i7 & 262144) == 262144) {
                        this.f1915z = Collections.unmodifiableList(this.f1915z);
                    }
                    if ((i7 & 524288) == 524288) {
                        this.f1886B = Collections.unmodifiableList(this.f1886B);
                    }
                    if ((i7 & 1048576) == 1048576) {
                        this.f1887C = Collections.unmodifiableList(this.f1887C);
                    }
                    if ((i7 & 4194304) == 4194304) {
                        this.f1890F = Collections.unmodifiableList(this.f1890F);
                    }
                    try {
                        xVarN.l();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f1893b = c0497dL.h();
                        throw th2;
                    }
                    this.f1893b = c0497dL.h();
                    k();
                    throw th;
                }
            } else {
                if ((i7 & 32) == 32) {
                    this.f1900i = Collections.unmodifiableList(this.f1900i);
                }
                if ((i7 & 8) == 8) {
                    this.f1898g = Collections.unmodifiableList(this.f1898g);
                }
                if ((i7 & 16) == 16) {
                    this.f1899h = Collections.unmodifiableList(this.f1899h);
                }
                if ((i7 & 64) == 64) {
                    this.k = Collections.unmodifiableList(this.k);
                }
                if ((i7 & 512) == 512) {
                    this.f1905p = Collections.unmodifiableList(this.f1905p);
                }
                if ((i7 & 1024) == 1024) {
                    this.f1906q = Collections.unmodifiableList(this.f1906q);
                }
                if ((i7 & 2048) == 2048) {
                    this.f1907r = Collections.unmodifiableList(this.f1907r);
                }
                if ((i7 & 4096) == 4096) {
                    this.f1908s = Collections.unmodifiableList(this.f1908s);
                }
                if ((i7 & 8192) == 8192) {
                    this.f1909t = Collections.unmodifiableList(this.f1909t);
                }
                if ((i7 & 16384) == 16384) {
                    this.f1910u = Collections.unmodifiableList(this.f1910u);
                }
                if ((i7 & 128) == 128) {
                    this.f1902m = Collections.unmodifiableList(this.f1902m);
                }
                if ((i7 & 256) == 256) {
                    this.f1903n = Collections.unmodifiableList(this.f1903n);
                }
                if ((i7 & 262144) == 262144) {
                    this.f1915z = Collections.unmodifiableList(this.f1915z);
                }
                if ((i7 & 524288) == 524288) {
                    this.f1886B = Collections.unmodifiableList(this.f1886B);
                }
                if ((i7 & 1048576) == 1048576) {
                    this.f1887C = Collections.unmodifiableList(this.f1887C);
                }
                if ((i7 & 4194304) == 4194304) {
                    this.f1890F = Collections.unmodifiableList(this.f1890F);
                }
                try {
                    xVarN.l();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f1893b = c0497dL.h();
                    throw th3;
                }
                this.f1893b = c0497dL.h();
                k();
                return;
            }
        }
    }
}
