package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class F extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f1584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1585i;
    public List j;
    public Q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f1588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z f1589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f1592r;

    public static F f() {
        F f5 = new F();
        f5.f1581e = 518;
        f5.f1582f = 2054;
        Q q10 = Q.f1674t;
        f5.f1584h = q10;
        f5.j = Collections.emptyList();
        f5.k = q10;
        f5.f1587m = Collections.emptyList();
        f5.f1588n = Collections.emptyList();
        f5.f1589o = Z.f1749l;
        f5.f1592r = Collections.emptyList();
        return f5;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        G gE = e();
        if (gE.isInitialized()) {
            return gE;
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
            Da.a r1 = Da.G.f1594v     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.G r1 = new Da.G     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.G r4 = (Da.G) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.F.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((G) abstractC0507n);
        return this;
    }

    public final Object clone() {
        F f5 = f();
        f5.g(e());
        return f5;
    }

    public final G e() {
        G g10 = new G(this);
        int i7 = this.f1580d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        g10.f1597d = this.f1581e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        g10.f1598e = this.f1582f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        g10.f1599f = this.f1583g;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        g10.f1600g = this.f1584h;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        g10.f1601h = this.f1585i;
        if ((i7 & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f1580d &= -33;
        }
        g10.f1602i = this.j;
        if ((i7 & 64) == 64) {
            i9 |= 32;
        }
        g10.j = this.k;
        if ((i7 & 128) == 128) {
            i9 |= 64;
        }
        g10.k = this.f1586l;
        if ((this.f1580d & 256) == 256) {
            this.f1587m = Collections.unmodifiableList(this.f1587m);
            this.f1580d &= -257;
        }
        g10.f1603l = this.f1587m;
        if ((this.f1580d & 512) == 512) {
            this.f1588n = Collections.unmodifiableList(this.f1588n);
            this.f1580d &= -513;
        }
        g10.f1604m = this.f1588n;
        if ((i7 & 1024) == 1024) {
            i9 |= 128;
        }
        g10.f1606o = this.f1589o;
        if ((i7 & 2048) == 2048) {
            i9 |= 256;
        }
        g10.f1607p = this.f1590p;
        if ((i7 & 4096) == 4096) {
            i9 |= 512;
        }
        g10.f1608q = this.f1591q;
        if ((this.f1580d & 8192) == 8192) {
            this.f1592r = Collections.unmodifiableList(this.f1592r);
            this.f1580d &= -8193;
        }
        g10.f1609r = this.f1592r;
        g10.f1596c = i9;
        return g10;
    }

    public final void g(G g10) {
        Z z3;
        Q q10;
        Q q11;
        if (g10 == G.f1593u) {
            return;
        }
        int i7 = g10.f1596c;
        if ((i7 & 1) == 1) {
            int i9 = g10.f1597d;
            this.f1580d = 1 | this.f1580d;
            this.f1581e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = g10.f1598e;
            this.f1580d = 2 | this.f1580d;
            this.f1582f = i10;
        }
        if ((i7 & 4) == 4) {
            int i11 = g10.f1599f;
            this.f1580d = 4 | this.f1580d;
            this.f1583g = i11;
        }
        if ((i7 & 8) == 8) {
            Q q12 = g10.f1600g;
            if ((this.f1580d & 8) != 8 || (q11 = this.f1584h) == Q.f1674t) {
                this.f1584h = q12;
            } else {
                P p7 = Q.p(q11);
                p7.g(q12);
                this.f1584h = p7.e();
            }
            this.f1580d |= 8;
        }
        if ((g10.f1596c & 16) == 16) {
            int i12 = g10.f1601h;
            this.f1580d = 16 | this.f1580d;
            this.f1585i = i12;
        }
        if (!g10.f1602i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = g10.f1602i;
                this.f1580d &= -33;
            } else {
                if ((this.f1580d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f1580d |= 32;
                }
                this.j.addAll(g10.f1602i);
            }
        }
        if (g10.n()) {
            Q q13 = g10.j;
            if ((this.f1580d & 64) != 64 || (q10 = this.k) == Q.f1674t) {
                this.k = q13;
            } else {
                P p10 = Q.p(q10);
                p10.g(q13);
                this.k = p10.e();
            }
            this.f1580d |= 64;
        }
        if ((g10.f1596c & 64) == 64) {
            int i13 = g10.k;
            this.f1580d |= 128;
            this.f1586l = i13;
        }
        if (!g10.f1603l.isEmpty()) {
            if (this.f1587m.isEmpty()) {
                this.f1587m = g10.f1603l;
                this.f1580d &= -257;
            } else {
                if ((this.f1580d & 256) != 256) {
                    this.f1587m = new ArrayList(this.f1587m);
                    this.f1580d |= 256;
                }
                this.f1587m.addAll(g10.f1603l);
            }
        }
        if (!g10.f1604m.isEmpty()) {
            if (this.f1588n.isEmpty()) {
                this.f1588n = g10.f1604m;
                this.f1580d &= -513;
            } else {
                if ((this.f1580d & 512) != 512) {
                    this.f1588n = new ArrayList(this.f1588n);
                    this.f1580d |= 512;
                }
                this.f1588n.addAll(g10.f1604m);
            }
        }
        if ((g10.f1596c & 128) == 128) {
            Z z7 = g10.f1606o;
            if ((this.f1580d & 1024) != 1024 || (z3 = this.f1589o) == Z.f1749l) {
                this.f1589o = z7;
            } else {
                Y y10 = new Y();
                Q q14 = Q.f1674t;
                y10.f1746g = q14;
                y10.f1748i = q14;
                y10.f(z3);
                y10.f(z7);
                this.f1589o = y10.e();
            }
            this.f1580d |= 1024;
        }
        int i14 = g10.f1596c;
        if ((i14 & 256) == 256) {
            int i15 = g10.f1607p;
            this.f1580d |= 2048;
            this.f1590p = i15;
        }
        if ((i14 & 512) == 512) {
            int i16 = g10.f1608q;
            this.f1580d |= 4096;
            this.f1591q = i16;
        }
        if (!g10.f1609r.isEmpty()) {
            if (this.f1592r.isEmpty()) {
                this.f1592r = g10.f1609r;
                this.f1580d &= -8193;
            } else {
                if ((this.f1580d & 8192) != 8192) {
                    this.f1592r = new ArrayList(this.f1592r);
                    this.f1580d |= 8192;
                }
                this.f1592r.addAll(g10.f1609r);
            }
        }
        d(g10);
        this.f4552a = this.f4552a.c(g10.f1595b);
    }
}
