package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import com.ss.ttvideoengine.log.VideoEventOnePlay;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0400x extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f1998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1999i;
    public List j;
    public Q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f2001m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f2002n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f2003o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public X f2004p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f2005q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0391n f2006r;

    public static C0400x f() {
        C0400x c0400x = new C0400x();
        c0400x.f1995e = 6;
        c0400x.f1996f = 6;
        Q q10 = Q.f1674t;
        c0400x.f1998h = q10;
        c0400x.j = Collections.emptyList();
        c0400x.k = q10;
        c0400x.f2001m = Collections.emptyList();
        c0400x.f2002n = Collections.emptyList();
        c0400x.f2003o = Collections.emptyList();
        c0400x.f2004p = X.f1735g;
        c0400x.f2005q = Collections.emptyList();
        c0400x.f2006r = C0391n.f1931e;
        return c0400x;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0401y c0401yE = e();
        if (c0401yE.isInitialized()) {
            return c0401yE;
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
            Da.a r1 = Da.C0401y.f2008v     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.y r1 = new Da.y     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.y r4 = (Da.C0401y) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.C0400x.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C0401y) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0400x c0400xF = f();
        c0400xF.g(e());
        return c0400xF;
    }

    public final C0401y e() {
        C0401y c0401y = new C0401y(this);
        int i7 = this.f1994d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0401y.f2011d = this.f1995e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        c0401y.f2012e = this.f1996f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        c0401y.f2013f = this.f1997g;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        c0401y.f2014g = this.f1998h;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        c0401y.f2015h = this.f1999i;
        if ((i7 & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f1994d &= -33;
        }
        c0401y.f2016i = this.j;
        if ((i7 & 64) == 64) {
            i9 |= 32;
        }
        c0401y.j = this.k;
        if ((i7 & 128) == 128) {
            i9 |= 64;
        }
        c0401y.k = this.f2000l;
        if ((this.f1994d & 256) == 256) {
            this.f2001m = Collections.unmodifiableList(this.f2001m);
            this.f1994d &= -257;
        }
        c0401y.f2017l = this.f2001m;
        if ((this.f1994d & 512) == 512) {
            this.f2002n = Collections.unmodifiableList(this.f2002n);
            this.f1994d &= -513;
        }
        c0401y.f2018m = this.f2002n;
        if ((this.f1994d & 1024) == 1024) {
            this.f2003o = Collections.unmodifiableList(this.f2003o);
            this.f1994d &= VideoEventOnePlay.EXIT_CODE_BEFORE_SURFACE_NOT_SET;
        }
        c0401y.f2020o = this.f2003o;
        if ((i7 & 2048) == 2048) {
            i9 |= 128;
        }
        c0401y.f2021p = this.f2004p;
        if ((this.f1994d & 4096) == 4096) {
            this.f2005q = Collections.unmodifiableList(this.f2005q);
            this.f1994d &= -4097;
        }
        c0401y.f2022q = this.f2005q;
        if ((i7 & 8192) == 8192) {
            i9 |= 256;
        }
        c0401y.f2023r = this.f2006r;
        c0401y.f2010c = i9;
        return c0401y;
    }

    public final void g(C0401y c0401y) {
        C0391n c0391n;
        X x3;
        Q q10;
        Q q11;
        if (c0401y == C0401y.f2007u) {
            return;
        }
        int i7 = c0401y.f2010c;
        if ((i7 & 1) == 1) {
            int i9 = c0401y.f2011d;
            this.f1994d = 1 | this.f1994d;
            this.f1995e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = c0401y.f2012e;
            this.f1994d = 2 | this.f1994d;
            this.f1996f = i10;
        }
        if ((i7 & 4) == 4) {
            int i11 = c0401y.f2013f;
            this.f1994d = 4 | this.f1994d;
            this.f1997g = i11;
        }
        if ((i7 & 8) == 8) {
            Q q12 = c0401y.f2014g;
            if ((this.f1994d & 8) != 8 || (q11 = this.f1998h) == Q.f1674t) {
                this.f1998h = q12;
            } else {
                P p7 = Q.p(q11);
                p7.g(q12);
                this.f1998h = p7.e();
            }
            this.f1994d |= 8;
        }
        if ((c0401y.f2010c & 16) == 16) {
            int i12 = c0401y.f2015h;
            this.f1994d = 16 | this.f1994d;
            this.f1999i = i12;
        }
        if (!c0401y.f2016i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = c0401y.f2016i;
                this.f1994d &= -33;
            } else {
                if ((this.f1994d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f1994d |= 32;
                }
                this.j.addAll(c0401y.f2016i);
            }
        }
        if (c0401y.n()) {
            Q q13 = c0401y.j;
            if ((this.f1994d & 64) != 64 || (q10 = this.k) == Q.f1674t) {
                this.k = q13;
            } else {
                P p10 = Q.p(q10);
                p10.g(q13);
                this.k = p10.e();
            }
            this.f1994d |= 64;
        }
        if ((c0401y.f2010c & 64) == 64) {
            int i13 = c0401y.k;
            this.f1994d |= 128;
            this.f2000l = i13;
        }
        if (!c0401y.f2017l.isEmpty()) {
            if (this.f2001m.isEmpty()) {
                this.f2001m = c0401y.f2017l;
                this.f1994d &= -257;
            } else {
                if ((this.f1994d & 256) != 256) {
                    this.f2001m = new ArrayList(this.f2001m);
                    this.f1994d |= 256;
                }
                this.f2001m.addAll(c0401y.f2017l);
            }
        }
        if (!c0401y.f2018m.isEmpty()) {
            if (this.f2002n.isEmpty()) {
                this.f2002n = c0401y.f2018m;
                this.f1994d &= -513;
            } else {
                if ((this.f1994d & 512) != 512) {
                    this.f2002n = new ArrayList(this.f2002n);
                    this.f1994d |= 512;
                }
                this.f2002n.addAll(c0401y.f2018m);
            }
        }
        if (!c0401y.f2020o.isEmpty()) {
            if (this.f2003o.isEmpty()) {
                this.f2003o = c0401y.f2020o;
                this.f1994d &= VideoEventOnePlay.EXIT_CODE_BEFORE_SURFACE_NOT_SET;
            } else {
                if ((this.f1994d & 1024) != 1024) {
                    this.f2003o = new ArrayList(this.f2003o);
                    this.f1994d |= 1024;
                }
                this.f2003o.addAll(c0401y.f2020o);
            }
        }
        if ((c0401y.f2010c & 128) == 128) {
            X x7 = c0401y.f2021p;
            if ((this.f1994d & 2048) != 2048 || (x3 = this.f2004p) == X.f1735g) {
                this.f2004p = x7;
            } else {
                C0383f c0383fG = X.g(x3);
                c0383fG.l(x7);
                this.f2004p = c0383fG.g();
            }
            this.f1994d |= 2048;
        }
        if (!c0401y.f2022q.isEmpty()) {
            if (this.f2005q.isEmpty()) {
                this.f2005q = c0401y.f2022q;
                this.f1994d &= -4097;
            } else {
                if ((this.f1994d & 4096) != 4096) {
                    this.f2005q = new ArrayList(this.f2005q);
                    this.f1994d |= 4096;
                }
                this.f2005q.addAll(c0401y.f2022q);
            }
        }
        if ((c0401y.f2010c & 256) == 256) {
            C0391n c0391n2 = c0401y.f2023r;
            if ((this.f1994d & 8192) != 8192 || (c0391n = this.f2006r) == C0391n.f1931e) {
                this.f2006r = c0391n2;
            } else {
                C0390m c0390m = new C0390m(0);
                c0390m.f1930d = Collections.emptyList();
                c0390m.j(c0391n);
                c0390m.j(c0391n2);
                this.f2006r = c0390m.e();
            }
            this.f1994d |= 8192;
        }
        d(c0401y);
        this.f4552a = this.f4552a.c(c0401y.f2009b);
    }
}
