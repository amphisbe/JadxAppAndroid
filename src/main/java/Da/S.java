package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class S extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f1696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1697i;
    public Q j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1699m;

    public static S f() {
        S s3 = new S();
        s3.f1693e = 6;
        s3.f1695g = Collections.emptyList();
        Q q10 = Q.f1674t;
        s3.f1696h = q10;
        s3.j = q10;
        s3.f1698l = Collections.emptyList();
        s3.f1699m = Collections.emptyList();
        return s3;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        T tE = e();
        if (tE.isInitialized()) {
            return tE;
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
            Da.a r1 = Da.T.f1701p     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.T r1 = new Da.T     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.T r4 = (Da.T) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.S.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((T) abstractC0507n);
        return this;
    }

    public final Object clone() {
        S sF = f();
        sF.g(e());
        return sF;
    }

    public final T e() {
        T t10 = new T(this);
        int i7 = this.f1692d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        t10.f1704d = this.f1693e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        t10.f1705e = this.f1694f;
        if ((i7 & 4) == 4) {
            this.f1695g = Collections.unmodifiableList(this.f1695g);
            this.f1692d &= -5;
        }
        t10.f1706f = this.f1695g;
        if ((i7 & 8) == 8) {
            i9 |= 4;
        }
        t10.f1707g = this.f1696h;
        if ((i7 & 16) == 16) {
            i9 |= 8;
        }
        t10.f1708h = this.f1697i;
        if ((i7 & 32) == 32) {
            i9 |= 16;
        }
        t10.f1709i = this.j;
        if ((i7 & 64) == 64) {
            i9 |= 32;
        }
        t10.j = this.k;
        if ((this.f1692d & 128) == 128) {
            this.f1698l = Collections.unmodifiableList(this.f1698l);
            this.f1692d &= -129;
        }
        t10.k = this.f1698l;
        if ((this.f1692d & 256) == 256) {
            this.f1699m = Collections.unmodifiableList(this.f1699m);
            this.f1692d &= -257;
        }
        t10.f1710l = this.f1699m;
        t10.f1703c = i9;
        return t10;
    }

    public final void g(T t10) {
        Q q10;
        Q q11;
        if (t10 == T.f1700o) {
            return;
        }
        int i7 = t10.f1703c;
        if ((i7 & 1) == 1) {
            int i9 = t10.f1704d;
            this.f1692d = 1 | this.f1692d;
            this.f1693e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = t10.f1705e;
            this.f1692d = 2 | this.f1692d;
            this.f1694f = i10;
        }
        if (!t10.f1706f.isEmpty()) {
            if (this.f1695g.isEmpty()) {
                this.f1695g = t10.f1706f;
                this.f1692d &= -5;
            } else {
                if ((this.f1692d & 4) != 4) {
                    this.f1695g = new ArrayList(this.f1695g);
                    this.f1692d |= 4;
                }
                this.f1695g.addAll(t10.f1706f);
            }
        }
        if ((t10.f1703c & 4) == 4) {
            Q q12 = t10.f1707g;
            if ((this.f1692d & 8) != 8 || (q11 = this.f1696h) == Q.f1674t) {
                this.f1696h = q12;
            } else {
                P p7 = Q.p(q11);
                p7.g(q12);
                this.f1696h = p7.e();
            }
            this.f1692d |= 8;
        }
        int i11 = t10.f1703c;
        if ((i11 & 8) == 8) {
            int i12 = t10.f1708h;
            this.f1692d |= 16;
            this.f1697i = i12;
        }
        if ((i11 & 16) == 16) {
            Q q13 = t10.f1709i;
            if ((this.f1692d & 32) != 32 || (q10 = this.j) == Q.f1674t) {
                this.j = q13;
            } else {
                P p10 = Q.p(q10);
                p10.g(q13);
                this.j = p10.e();
            }
            this.f1692d |= 32;
        }
        if ((t10.f1703c & 32) == 32) {
            int i13 = t10.j;
            this.f1692d |= 64;
            this.k = i13;
        }
        if (!t10.k.isEmpty()) {
            if (this.f1698l.isEmpty()) {
                this.f1698l = t10.k;
                this.f1692d &= -129;
            } else {
                if ((this.f1692d & 128) != 128) {
                    this.f1698l = new ArrayList(this.f1698l);
                    this.f1692d |= 128;
                }
                this.f1698l.addAll(t10.k);
            }
        }
        if (!t10.f1710l.isEmpty()) {
            if (this.f1699m.isEmpty()) {
                this.f1699m = t10.f1710l;
                this.f1692d &= -257;
            } else {
                if ((this.f1692d & 256) != 256) {
                    this.f1699m = new ArrayList(this.f1699m);
                    this.f1692d |= 256;
                }
                this.f1699m.addAll(t10.f1710l);
            }
        }
        d(t10);
        this.f4552a = this.f4552a.c(t10.f1702b);
    }
}
