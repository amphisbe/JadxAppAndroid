package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;

/* JADX INFO: loaded from: classes4.dex */
public final class Y extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f1746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Q f1748i;
    public int j;

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        Z zE = e();
        if (zE.isInitialized()) {
            return zE;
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
            Da.a r1 = Da.Z.f1750m     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.Z r1 = new Da.Z     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.Z r4 = (Da.Z) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.Y.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        f((Z) abstractC0507n);
        return this;
    }

    public final Object clone() {
        Y y10 = new Y();
        Q q10 = Q.f1674t;
        y10.f1746g = q10;
        y10.f1748i = q10;
        y10.f(e());
        return y10;
    }

    public final Z e() {
        Z z3 = new Z(this);
        int i7 = this.f1743d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        z3.f1753d = this.f1744e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        z3.f1754e = this.f1745f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        z3.f1755f = this.f1746g;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        z3.f1756g = this.f1747h;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        z3.f1757h = this.f1748i;
        if ((i7 & 32) == 32) {
            i9 |= 32;
        }
        z3.f1758i = this.j;
        z3.f1752c = i9;
        return z3;
    }

    public final void f(Z z3) {
        Q q10;
        Q q11;
        if (z3 == Z.f1749l) {
            return;
        }
        int i7 = z3.f1752c;
        if ((i7 & 1) == 1) {
            int i9 = z3.f1753d;
            this.f1743d = 1 | this.f1743d;
            this.f1744e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = z3.f1754e;
            this.f1743d = 2 | this.f1743d;
            this.f1745f = i10;
        }
        if ((i7 & 4) == 4) {
            Q q12 = z3.f1755f;
            if ((this.f1743d & 4) != 4 || (q11 = this.f1746g) == Q.f1674t) {
                this.f1746g = q12;
            } else {
                P p7 = Q.p(q11);
                p7.g(q12);
                this.f1746g = p7.e();
            }
            this.f1743d |= 4;
        }
        int i11 = z3.f1752c;
        if ((i11 & 8) == 8) {
            int i12 = z3.f1756g;
            this.f1743d = 8 | this.f1743d;
            this.f1747h = i12;
        }
        if ((i11 & 16) == 16) {
            Q q13 = z3.f1757h;
            if ((this.f1743d & 16) != 16 || (q10 = this.f1748i) == Q.f1674t) {
                this.f1748i = q13;
            } else {
                P p10 = Q.p(q10);
                p10.g(q13);
                this.f1748i = p10.e();
            }
            this.f1743d |= 16;
        }
        if ((z3.f1752c & 32) == 32) {
            int i13 = z3.f1758i;
            this.f1743d = 32 | this.f1743d;
            this.j = i13;
        }
        d(z3);
        this.f4552a = this.f4552a.c(z3.f1751b);
    }
}
