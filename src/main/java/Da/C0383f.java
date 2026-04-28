package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0383f extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1842e;

    public /* synthetic */ C0383f(int i7) {
        this.f1839b = i7;
    }

    public static C0383f i() {
        C0383f c0383f = new C0383f(1);
        c0383f.f1841d = Collections.emptyList();
        c0383f.f1842e = -1;
        return c0383f;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        switch (this.f1839b) {
            case 0:
                C0384g c0384gF = f();
                if (c0384gF.isInitialized()) {
                    return c0384gF;
                }
                throw new A0.f();
            case 1:
                X xG = g();
                if (xG.isInitialized()) {
                    return xG;
                }
                throw new A0.f();
            default:
                C0382e c0382eE = e();
                if (c0382eE.isInitialized()) {
                    return c0382eE;
                }
                throw new A0.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005c  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r3, Ja.C0500g r4) throws java.lang.Throwable {
        /*
            r2 = this;
            int r0 = r2.f1839b
            switch(r0) {
                case 0: goto L43;
                case 1: goto L24;
                default: goto L5;
            }
        L5:
            r0 = 0
            Da.a r1 = Da.C0382e.f1826h     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            Da.e r1 = new Da.e     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r2.j(r1)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L14
            Da.e r4 = (Da.C0382e) r4     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r0 = r4
        L1e:
            if (r0 == 0) goto L23
            r2.j(r0)
        L23:
            throw r3
        L24:
            r0 = 0
            Da.a r1 = Da.X.f1736h     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            Da.X r1 = new Da.X     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r2.l(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L33
            Da.X r4 = (Da.X) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.l(r0)
        L42:
            throw r3
        L43:
            r0 = 0
            Da.a r1 = Da.C0384g.f1846h     // Catch: java.lang.Throwable -> L50 Ja.q -> L52
            java.lang.Object r3 = r1.a(r3, r4)     // Catch: java.lang.Throwable -> L50 Ja.q -> L52
            Da.g r3 = (Da.C0384g) r3     // Catch: java.lang.Throwable -> L50 Ja.q -> L52
            r2.k(r3)
            return r2
        L50:
            r3 = move-exception
            goto L5a
        L52:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L50
            Da.g r4 = (Da.C0384g) r4     // Catch: java.lang.Throwable -> L50
            throw r3     // Catch: java.lang.Throwable -> L58
        L58:
            r3 = move-exception
            r0 = r4
        L5a:
            if (r0 == 0) goto L5f
            r2.k(r0)
        L5f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.C0383f.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        switch (this.f1839b) {
            case 0:
                k((C0384g) abstractC0507n);
                break;
            case 1:
                l((X) abstractC0507n);
                break;
            default:
                j((C0382e) abstractC0507n);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f1839b) {
            case 0:
                C0383f c0383f = new C0383f(0);
                c0383f.f1841d = Collections.emptyList();
                c0383f.k(f());
                return c0383f;
            case 1:
                C0383f c0383fI = i();
                c0383fI.l(g());
                return c0383fI;
            default:
                C0383f c0383f2 = new C0383f(2);
                c0383f2.f1841d = C0381d.f1800p;
                c0383f2.j(e());
                return c0383f2;
        }
    }

    public C0382e e() {
        C0382e c0382e = new C0382e(this);
        int i7 = this.f1840c;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0382e.f1829c = this.f1842e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        c0382e.f1830d = (C0381d) this.f1841d;
        c0382e.f1828b = i9;
        return c0382e;
    }

    public C0384g f() {
        C0384g c0384g = new C0384g(this);
        int i7 = this.f1840c;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0384g.f1849c = this.f1842e;
        if ((i7 & 2) == 2) {
            this.f1841d = Collections.unmodifiableList((List) this.f1841d);
            this.f1840c &= -3;
        }
        c0384g.f1850d = (List) this.f1841d;
        c0384g.f1848b = i9;
        return c0384g;
    }

    public X g() {
        X x3 = new X(this);
        int i7 = this.f1840c;
        if ((i7 & 1) == 1) {
            this.f1841d = Collections.unmodifiableList((List) this.f1841d);
            this.f1840c &= -2;
        }
        x3.f1739c = (List) this.f1841d;
        int i9 = (i7 & 2) != 2 ? 0 : 1;
        x3.f1740d = this.f1842e;
        x3.f1738b = i9;
        return x3;
    }

    public void j(C0382e c0382e) {
        C0381d c0381d;
        if (c0382e == C0382e.f1825g) {
            return;
        }
        int i7 = c0382e.f1828b;
        if ((i7 & 1) == 1) {
            int i9 = c0382e.f1829c;
            this.f1840c = 1 | this.f1840c;
            this.f1842e = i9;
        }
        if ((i7 & 2) == 2) {
            C0381d c0381d2 = c0382e.f1830d;
            if ((this.f1840c & 2) != 2 || (c0381d = (C0381d) this.f1841d) == C0381d.f1800p) {
                this.f1841d = c0381d2;
            } else {
                C0379b c0379bF = C0379b.f();
                c0379bF.g(c0381d);
                c0379bF.g(c0381d2);
                this.f1841d = c0379bF.e();
            }
            this.f1840c |= 2;
        }
        this.f4552a = this.f4552a.c(c0382e.f1827a);
    }

    public void k(C0384g c0384g) {
        if (c0384g == C0384g.f1845g) {
            return;
        }
        if ((c0384g.f1848b & 1) == 1) {
            int i7 = c0384g.f1849c;
            this.f1840c = 1 | this.f1840c;
            this.f1842e = i7;
        }
        if (!c0384g.f1850d.isEmpty()) {
            if (((List) this.f1841d).isEmpty()) {
                this.f1841d = c0384g.f1850d;
                this.f1840c &= -3;
            } else {
                if ((this.f1840c & 2) != 2) {
                    this.f1841d = new ArrayList((List) this.f1841d);
                    this.f1840c |= 2;
                }
                ((List) this.f1841d).addAll(c0384g.f1850d);
            }
        }
        this.f4552a = this.f4552a.c(c0384g.f1847a);
    }

    public void l(X x3) {
        if (x3 == X.f1735g) {
            return;
        }
        if (!x3.f1739c.isEmpty()) {
            if (((List) this.f1841d).isEmpty()) {
                this.f1841d = x3.f1739c;
                this.f1840c &= -2;
            } else {
                if ((this.f1840c & 1) != 1) {
                    this.f1841d = new ArrayList((List) this.f1841d);
                    this.f1840c |= 1;
                }
                ((List) this.f1841d).addAll(x3.f1739c);
            }
        }
        if ((x3.f1738b & 1) == 1) {
            int i7 = x3.f1740d;
            this.f1840c |= 2;
            this.f1842e = i7;
        }
        this.f4552a = this.f4552a.c(x3.f1737a);
    }
}
