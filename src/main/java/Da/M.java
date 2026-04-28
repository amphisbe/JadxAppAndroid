package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;

/* JADX INFO: loaded from: classes4.dex */
public final class M extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N f1643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q f1644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1645e;

    public static M f() {
        M m3 = new M();
        m3.f1643c = N.INV;
        m3.f1644d = Q.f1674t;
        return m3;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        O oE = e();
        if (oE.isInitialized()) {
            return oE;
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
            Da.a r1 = Da.O.f1653i     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.O r1 = new Da.O     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.O r4 = (Da.O) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.M.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((O) abstractC0507n);
        return this;
    }

    public final Object clone() {
        M mF = f();
        mF.g(e());
        return mF;
    }

    public final O e() {
        O o9 = new O(this);
        int i7 = this.f1642b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        o9.f1656c = this.f1643c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        o9.f1657d = this.f1644d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        o9.f1658e = this.f1645e;
        o9.f1655b = i9;
        return o9;
    }

    public final void g(O o9) {
        Q q10;
        if (o9 == O.f1652h) {
            return;
        }
        if ((o9.f1655b & 1) == 1) {
            N n10 = o9.f1656c;
            n10.getClass();
            this.f1642b = 1 | this.f1642b;
            this.f1643c = n10;
        }
        if ((o9.f1655b & 2) == 2) {
            Q q11 = o9.f1657d;
            if ((this.f1642b & 2) != 2 || (q10 = this.f1644d) == Q.f1674t) {
                this.f1644d = q11;
            } else {
                P p7 = Q.p(q10);
                p7.g(q11);
                this.f1644d = p7.e();
            }
            this.f1642b |= 2;
        }
        if ((o9.f1655b & 4) == 4) {
            int i7 = o9.f1658e;
            this.f1642b = 4 | this.f1642b;
            this.f1645e = i7;
        }
        this.f4552a = this.f4552a.c(o9.f1654a);
    }
}
