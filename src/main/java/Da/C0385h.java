package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import com.ss.ttvideoengine.log.VideoEventOnePlay;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0385h extends AbstractC0503j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public List f1853A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public e0 f1854B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1860i;
    public List j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f1863n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f1864o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f1865p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f1866q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f1867r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f1868s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1869t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Q f1870u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1871v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List f1872w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List f1873x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f1874y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public X f1875z;

    public static C0385h f() {
        C0385h c0385h = new C0385h();
        c0385h.f1856e = 6;
        c0385h.f1859h = Collections.emptyList();
        c0385h.f1860i = Collections.emptyList();
        c0385h.j = Collections.emptyList();
        c0385h.k = Collections.emptyList();
        c0385h.f1861l = Collections.emptyList();
        c0385h.f1862m = Collections.emptyList();
        c0385h.f1863n = Collections.emptyList();
        c0385h.f1864o = Collections.emptyList();
        c0385h.f1865p = Collections.emptyList();
        c0385h.f1866q = Collections.emptyList();
        c0385h.f1867r = Collections.emptyList();
        c0385h.f1868s = Collections.emptyList();
        c0385h.f1870u = Q.f1674t;
        c0385h.f1872w = Collections.emptyList();
        c0385h.f1873x = Collections.emptyList();
        c0385h.f1874y = Collections.emptyList();
        c0385h.f1875z = X.f1735g;
        c0385h.f1853A = Collections.emptyList();
        c0385h.f1854B = e0.f1833e;
        return c0385h;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0387j c0387jE = e();
        if (c0387jE.isInitialized()) {
            return c0387jE;
        }
        throw new A0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r3, Ja.C0500g r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            Da.a r1 = Da.C0387j.f1884K     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.j r1 = new Da.j     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.j r4 = (Da.C0387j) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.C0385h.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C0387j) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0385h c0385hF = f();
        c0385hF.g(e());
        return c0385hF;
    }

    public final C0387j e() {
        C0387j c0387j = new C0387j(this);
        int i7 = this.f1855d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0387j.f1895d = this.f1856e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        c0387j.f1896e = this.f1857f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        c0387j.f1897f = this.f1858g;
        if ((i7 & 8) == 8) {
            this.f1859h = Collections.unmodifiableList(this.f1859h);
            this.f1855d &= -9;
        }
        c0387j.f1898g = this.f1859h;
        if ((this.f1855d & 16) == 16) {
            this.f1860i = Collections.unmodifiableList(this.f1860i);
            this.f1855d &= -17;
        }
        c0387j.f1899h = this.f1860i;
        if ((this.f1855d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f1855d &= -33;
        }
        c0387j.f1900i = this.j;
        if ((this.f1855d & 64) == 64) {
            this.k = Collections.unmodifiableList(this.k);
            this.f1855d &= -65;
        }
        c0387j.k = this.k;
        if ((this.f1855d & 128) == 128) {
            this.f1861l = Collections.unmodifiableList(this.f1861l);
            this.f1855d &= -129;
        }
        c0387j.f1902m = this.f1861l;
        if ((this.f1855d & 256) == 256) {
            this.f1862m = Collections.unmodifiableList(this.f1862m);
            this.f1855d &= -257;
        }
        c0387j.f1903n = this.f1862m;
        if ((this.f1855d & 512) == 512) {
            this.f1863n = Collections.unmodifiableList(this.f1863n);
            this.f1855d &= -513;
        }
        c0387j.f1905p = this.f1863n;
        if ((this.f1855d & 1024) == 1024) {
            this.f1864o = Collections.unmodifiableList(this.f1864o);
            this.f1855d &= VideoEventOnePlay.EXIT_CODE_BEFORE_SURFACE_NOT_SET;
        }
        c0387j.f1906q = this.f1864o;
        if ((this.f1855d & 2048) == 2048) {
            this.f1865p = Collections.unmodifiableList(this.f1865p);
            this.f1855d &= -2049;
        }
        c0387j.f1907r = this.f1865p;
        if ((this.f1855d & 4096) == 4096) {
            this.f1866q = Collections.unmodifiableList(this.f1866q);
            this.f1855d &= -4097;
        }
        c0387j.f1908s = this.f1866q;
        if ((this.f1855d & 8192) == 8192) {
            this.f1867r = Collections.unmodifiableList(this.f1867r);
            this.f1855d &= -8193;
        }
        c0387j.f1909t = this.f1867r;
        if ((this.f1855d & 16384) == 16384) {
            this.f1868s = Collections.unmodifiableList(this.f1868s);
            this.f1855d &= -16385;
        }
        c0387j.f1910u = this.f1868s;
        if ((i7 & 32768) == 32768) {
            i9 |= 8;
        }
        c0387j.f1912w = this.f1869t;
        if ((i7 & 65536) == 65536) {
            i9 |= 16;
        }
        c0387j.f1913x = this.f1870u;
        if ((i7 & 131072) == 131072) {
            i9 |= 32;
        }
        c0387j.f1914y = this.f1871v;
        if ((this.f1855d & 262144) == 262144) {
            this.f1872w = Collections.unmodifiableList(this.f1872w);
            this.f1855d &= -262145;
        }
        c0387j.f1915z = this.f1872w;
        if ((this.f1855d & 524288) == 524288) {
            this.f1873x = Collections.unmodifiableList(this.f1873x);
            this.f1855d &= -524289;
        }
        c0387j.f1886B = this.f1873x;
        if ((this.f1855d & 1048576) == 1048576) {
            this.f1874y = Collections.unmodifiableList(this.f1874y);
            this.f1855d &= -1048577;
        }
        c0387j.f1887C = this.f1874y;
        if ((i7 & 2097152) == 2097152) {
            i9 |= 64;
        }
        c0387j.f1889E = this.f1875z;
        if ((this.f1855d & 4194304) == 4194304) {
            this.f1853A = Collections.unmodifiableList(this.f1853A);
            this.f1855d &= -4194305;
        }
        c0387j.f1890F = this.f1853A;
        if ((i7 & 8388608) == 8388608) {
            i9 |= 128;
        }
        c0387j.f1891G = this.f1854B;
        c0387j.f1894c = i9;
        return c0387j;
    }

    public final void g(C0387j c0387j) {
        e0 e0Var;
        X x3;
        Q q10;
        if (c0387j == C0387j.f1883J) {
            return;
        }
        int i7 = c0387j.f1894c;
        if ((i7 & 1) == 1) {
            int i9 = c0387j.f1895d;
            this.f1855d = 1 | this.f1855d;
            this.f1856e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = c0387j.f1896e;
            this.f1855d = 2 | this.f1855d;
            this.f1857f = i10;
        }
        if ((i7 & 4) == 4) {
            int i11 = c0387j.f1897f;
            this.f1855d = 4 | this.f1855d;
            this.f1858g = i11;
        }
        if (!c0387j.f1898g.isEmpty()) {
            if (this.f1859h.isEmpty()) {
                this.f1859h = c0387j.f1898g;
                this.f1855d &= -9;
            } else {
                if ((this.f1855d & 8) != 8) {
                    this.f1859h = new ArrayList(this.f1859h);
                    this.f1855d |= 8;
                }
                this.f1859h.addAll(c0387j.f1898g);
            }
        }
        if (!c0387j.f1899h.isEmpty()) {
            if (this.f1860i.isEmpty()) {
                this.f1860i = c0387j.f1899h;
                this.f1855d &= -17;
            } else {
                if ((this.f1855d & 16) != 16) {
                    this.f1860i = new ArrayList(this.f1860i);
                    this.f1855d |= 16;
                }
                this.f1860i.addAll(c0387j.f1899h);
            }
        }
        if (!c0387j.f1900i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = c0387j.f1900i;
                this.f1855d &= -33;
            } else {
                if ((this.f1855d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f1855d |= 32;
                }
                this.j.addAll(c0387j.f1900i);
            }
        }
        if (!c0387j.k.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = c0387j.k;
                this.f1855d &= -65;
            } else {
                if ((this.f1855d & 64) != 64) {
                    this.k = new ArrayList(this.k);
                    this.f1855d |= 64;
                }
                this.k.addAll(c0387j.k);
            }
        }
        if (!c0387j.f1902m.isEmpty()) {
            if (this.f1861l.isEmpty()) {
                this.f1861l = c0387j.f1902m;
                this.f1855d &= -129;
            } else {
                if ((this.f1855d & 128) != 128) {
                    this.f1861l = new ArrayList(this.f1861l);
                    this.f1855d |= 128;
                }
                this.f1861l.addAll(c0387j.f1902m);
            }
        }
        if (!c0387j.f1903n.isEmpty()) {
            if (this.f1862m.isEmpty()) {
                this.f1862m = c0387j.f1903n;
                this.f1855d &= -257;
            } else {
                if ((this.f1855d & 256) != 256) {
                    this.f1862m = new ArrayList(this.f1862m);
                    this.f1855d |= 256;
                }
                this.f1862m.addAll(c0387j.f1903n);
            }
        }
        if (!c0387j.f1905p.isEmpty()) {
            if (this.f1863n.isEmpty()) {
                this.f1863n = c0387j.f1905p;
                this.f1855d &= -513;
            } else {
                if ((this.f1855d & 512) != 512) {
                    this.f1863n = new ArrayList(this.f1863n);
                    this.f1855d |= 512;
                }
                this.f1863n.addAll(c0387j.f1905p);
            }
        }
        if (!c0387j.f1906q.isEmpty()) {
            if (this.f1864o.isEmpty()) {
                this.f1864o = c0387j.f1906q;
                this.f1855d &= VideoEventOnePlay.EXIT_CODE_BEFORE_SURFACE_NOT_SET;
            } else {
                if ((this.f1855d & 1024) != 1024) {
                    this.f1864o = new ArrayList(this.f1864o);
                    this.f1855d |= 1024;
                }
                this.f1864o.addAll(c0387j.f1906q);
            }
        }
        if (!c0387j.f1907r.isEmpty()) {
            if (this.f1865p.isEmpty()) {
                this.f1865p = c0387j.f1907r;
                this.f1855d &= -2049;
            } else {
                if ((this.f1855d & 2048) != 2048) {
                    this.f1865p = new ArrayList(this.f1865p);
                    this.f1855d |= 2048;
                }
                this.f1865p.addAll(c0387j.f1907r);
            }
        }
        if (!c0387j.f1908s.isEmpty()) {
            if (this.f1866q.isEmpty()) {
                this.f1866q = c0387j.f1908s;
                this.f1855d &= -4097;
            } else {
                if ((this.f1855d & 4096) != 4096) {
                    this.f1866q = new ArrayList(this.f1866q);
                    this.f1855d |= 4096;
                }
                this.f1866q.addAll(c0387j.f1908s);
            }
        }
        if (!c0387j.f1909t.isEmpty()) {
            if (this.f1867r.isEmpty()) {
                this.f1867r = c0387j.f1909t;
                this.f1855d &= -8193;
            } else {
                if ((this.f1855d & 8192) != 8192) {
                    this.f1867r = new ArrayList(this.f1867r);
                    this.f1855d |= 8192;
                }
                this.f1867r.addAll(c0387j.f1909t);
            }
        }
        if (!c0387j.f1910u.isEmpty()) {
            if (this.f1868s.isEmpty()) {
                this.f1868s = c0387j.f1910u;
                this.f1855d &= -16385;
            } else {
                if ((this.f1855d & 16384) != 16384) {
                    this.f1868s = new ArrayList(this.f1868s);
                    this.f1855d |= 16384;
                }
                this.f1868s.addAll(c0387j.f1910u);
            }
        }
        int i12 = c0387j.f1894c;
        if ((i12 & 8) == 8) {
            int i13 = c0387j.f1912w;
            this.f1855d |= 32768;
            this.f1869t = i13;
        }
        if ((i12 & 16) == 16) {
            Q q11 = c0387j.f1913x;
            if ((this.f1855d & 65536) != 65536 || (q10 = this.f1870u) == Q.f1674t) {
                this.f1870u = q11;
            } else {
                P p7 = Q.p(q10);
                p7.g(q11);
                this.f1870u = p7.e();
            }
            this.f1855d |= 65536;
        }
        if ((c0387j.f1894c & 32) == 32) {
            int i14 = c0387j.f1914y;
            this.f1855d |= 131072;
            this.f1871v = i14;
        }
        if (!c0387j.f1915z.isEmpty()) {
            if (this.f1872w.isEmpty()) {
                this.f1872w = c0387j.f1915z;
                this.f1855d &= -262145;
            } else {
                if ((this.f1855d & 262144) != 262144) {
                    this.f1872w = new ArrayList(this.f1872w);
                    this.f1855d |= 262144;
                }
                this.f1872w.addAll(c0387j.f1915z);
            }
        }
        if (!c0387j.f1886B.isEmpty()) {
            if (this.f1873x.isEmpty()) {
                this.f1873x = c0387j.f1886B;
                this.f1855d &= -524289;
            } else {
                if ((this.f1855d & 524288) != 524288) {
                    this.f1873x = new ArrayList(this.f1873x);
                    this.f1855d |= 524288;
                }
                this.f1873x.addAll(c0387j.f1886B);
            }
        }
        if (!c0387j.f1887C.isEmpty()) {
            if (this.f1874y.isEmpty()) {
                this.f1874y = c0387j.f1887C;
                this.f1855d &= -1048577;
            } else {
                if ((this.f1855d & 1048576) != 1048576) {
                    this.f1874y = new ArrayList(this.f1874y);
                    this.f1855d |= 1048576;
                }
                this.f1874y.addAll(c0387j.f1887C);
            }
        }
        if ((c0387j.f1894c & 64) == 64) {
            X x7 = c0387j.f1889E;
            if ((this.f1855d & 2097152) != 2097152 || (x3 = this.f1875z) == X.f1735g) {
                this.f1875z = x7;
            } else {
                C0383f c0383fG = X.g(x3);
                c0383fG.l(x7);
                this.f1875z = c0383fG.g();
            }
            this.f1855d |= 2097152;
        }
        if (!c0387j.f1890F.isEmpty()) {
            if (this.f1853A.isEmpty()) {
                this.f1853A = c0387j.f1890F;
                this.f1855d &= -4194305;
            } else {
                if ((this.f1855d & 4194304) != 4194304) {
                    this.f1853A = new ArrayList(this.f1853A);
                    this.f1855d |= 4194304;
                }
                this.f1853A.addAll(c0387j.f1890F);
            }
        }
        if ((c0387j.f1894c & 128) == 128) {
            e0 e0Var2 = c0387j.f1891G;
            if ((this.f1855d & 8388608) != 8388608 || (e0Var = this.f1854B) == e0.f1833e) {
                this.f1854B = e0Var2;
            } else {
                C0390m c0390m = new C0390m(2);
                c0390m.f1930d = Collections.emptyList();
                c0390m.m(e0Var);
                c0390m.m(e0Var2);
                this.f1854B = c0390m.i();
            }
            this.f1855d |= 8388608;
        }
        d(c0387j);
        this.f4552a = this.f4552a.c(c0387j.f1893b);
    }
}
