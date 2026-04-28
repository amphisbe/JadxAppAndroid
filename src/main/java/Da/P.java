package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class P extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f1665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1666i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Q f1669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Q f1671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1673r;

    public static P f() {
        P p7 = new P();
        p7.f1662e = Collections.emptyList();
        Q q10 = Q.f1674t;
        p7.f1665h = q10;
        p7.f1669n = q10;
        p7.f1671p = q10;
        return p7;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        Q qE = e();
        if (qE.isInitialized()) {
            return qE;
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
            Da.a r1 = Da.Q.f1675u     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.Q r1 = new Da.Q     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.Q r4 = (Da.Q) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.P.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((Q) abstractC0507n);
        return this;
    }

    public final Object clone() {
        P pF = f();
        pF.g(e());
        return pF;
    }

    public final Q e() {
        Q q10 = new Q(this);
        int i7 = this.f1661d;
        if ((i7 & 1) == 1) {
            this.f1662e = Collections.unmodifiableList(this.f1662e);
            this.f1661d &= -2;
        }
        q10.f1678d = this.f1662e;
        int i9 = (i7 & 2) != 2 ? 0 : 1;
        q10.f1679e = this.f1663f;
        if ((i7 & 4) == 4) {
            i9 |= 2;
        }
        q10.f1680f = this.f1664g;
        if ((i7 & 8) == 8) {
            i9 |= 4;
        }
        q10.f1681g = this.f1665h;
        if ((i7 & 16) == 16) {
            i9 |= 8;
        }
        q10.f1682h = this.f1666i;
        if ((i7 & 32) == 32) {
            i9 |= 16;
        }
        q10.f1683i = this.j;
        if ((i7 & 64) == 64) {
            i9 |= 32;
        }
        q10.j = this.k;
        if ((i7 & 128) == 128) {
            i9 |= 64;
        }
        q10.k = this.f1667l;
        if ((i7 & 256) == 256) {
            i9 |= 128;
        }
        q10.f1684l = this.f1668m;
        if ((i7 & 512) == 512) {
            i9 |= 256;
        }
        q10.f1685m = this.f1669n;
        if ((i7 & 1024) == 1024) {
            i9 |= 512;
        }
        q10.f1686n = this.f1670o;
        if ((i7 & 2048) == 2048) {
            i9 |= 1024;
        }
        q10.f1687o = this.f1671p;
        if ((i7 & 4096) == 4096) {
            i9 |= 2048;
        }
        q10.f1688p = this.f1672q;
        if ((i7 & 8192) == 8192) {
            i9 |= 4096;
        }
        q10.f1689q = this.f1673r;
        q10.f1677c = i9;
        return q10;
    }

    public final P g(Q q10) {
        Q q11;
        Q q12;
        Q q13;
        Q q14 = Q.f1674t;
        if (q10 == q14) {
            return this;
        }
        if (!q10.f1678d.isEmpty()) {
            if (this.f1662e.isEmpty()) {
                this.f1662e = q10.f1678d;
                this.f1661d &= -2;
            } else {
                if ((this.f1661d & 1) != 1) {
                    this.f1662e = new ArrayList(this.f1662e);
                    this.f1661d |= 1;
                }
                this.f1662e.addAll(q10.f1678d);
            }
        }
        int i7 = q10.f1677c;
        if ((i7 & 1) == 1) {
            boolean z3 = q10.f1679e;
            this.f1661d |= 2;
            this.f1663f = z3;
        }
        if ((i7 & 2) == 2) {
            int i9 = q10.f1680f;
            this.f1661d |= 4;
            this.f1664g = i9;
        }
        if ((i7 & 4) == 4) {
            Q q15 = q10.f1681g;
            if ((this.f1661d & 8) != 8 || (q13 = this.f1665h) == q14) {
                this.f1665h = q15;
            } else {
                P p7 = Q.p(q13);
                p7.g(q15);
                this.f1665h = p7.e();
            }
            this.f1661d |= 8;
        }
        if ((q10.f1677c & 8) == 8) {
            int i10 = q10.f1682h;
            this.f1661d |= 16;
            this.f1666i = i10;
        }
        if (q10.n()) {
            int i11 = q10.f1683i;
            this.f1661d |= 32;
            this.j = i11;
        }
        int i12 = q10.f1677c;
        if ((i12 & 32) == 32) {
            int i13 = q10.j;
            this.f1661d |= 64;
            this.k = i13;
        }
        if ((i12 & 64) == 64) {
            int i14 = q10.k;
            this.f1661d |= 128;
            this.f1667l = i14;
        }
        if ((i12 & 128) == 128) {
            int i15 = q10.f1684l;
            this.f1661d |= 256;
            this.f1668m = i15;
        }
        if ((i12 & 256) == 256) {
            Q q16 = q10.f1685m;
            if ((this.f1661d & 512) != 512 || (q12 = this.f1669n) == q14) {
                this.f1669n = q16;
            } else {
                P p10 = Q.p(q12);
                p10.g(q16);
                this.f1669n = p10.e();
            }
            this.f1661d |= 512;
        }
        int i16 = q10.f1677c;
        if ((i16 & 512) == 512) {
            int i17 = q10.f1686n;
            this.f1661d |= 1024;
            this.f1670o = i17;
        }
        if ((i16 & 1024) == 1024) {
            Q q17 = q10.f1687o;
            if ((this.f1661d & 2048) != 2048 || (q11 = this.f1671p) == q14) {
                this.f1671p = q17;
            } else {
                P p11 = Q.p(q11);
                p11.g(q17);
                this.f1671p = p11.e();
            }
            this.f1661d |= 2048;
        }
        int i18 = q10.f1677c;
        if ((i18 & 2048) == 2048) {
            int i19 = q10.f1688p;
            this.f1661d |= 4096;
            this.f1672q = i19;
        }
        if ((i18 & 4096) == 4096) {
            int i20 = q10.f1689q;
            this.f1661d |= 8192;
            this.f1673r = i20;
        }
        d(q10);
        this.f4552a = this.f4552a.c(q10.f1676b);
        return this;
    }
}
