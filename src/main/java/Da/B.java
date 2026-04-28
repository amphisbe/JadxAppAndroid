package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class B extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X f1556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e0 f1557i;

    public static B f() {
        B b8 = new B();
        b8.f1553e = Collections.emptyList();
        b8.f1554f = Collections.emptyList();
        b8.f1555g = Collections.emptyList();
        b8.f1556h = X.f1735g;
        b8.f1557i = e0.f1833e;
        return b8;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C cE = e();
        if (cE.isInitialized()) {
            return cE;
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
            Da.a r1 = Da.C.f1558l     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.C r1 = new Da.C     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.C r4 = (Da.C) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.B.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C) abstractC0507n);
        return this;
    }

    public final Object clone() {
        B bF = f();
        bF.g(e());
        return bF;
    }

    public final C e() {
        C c5 = new C(this);
        int i7 = this.f1552d;
        if ((i7 & 1) == 1) {
            this.f1553e = Collections.unmodifiableList(this.f1553e);
            this.f1552d &= -2;
        }
        c5.f1561d = this.f1553e;
        if ((this.f1552d & 2) == 2) {
            this.f1554f = Collections.unmodifiableList(this.f1554f);
            this.f1552d &= -3;
        }
        c5.f1562e = this.f1554f;
        if ((this.f1552d & 4) == 4) {
            this.f1555g = Collections.unmodifiableList(this.f1555g);
            this.f1552d &= -5;
        }
        c5.f1563f = this.f1555g;
        int i9 = (i7 & 8) != 8 ? 0 : 1;
        c5.f1564g = this.f1556h;
        if ((i7 & 16) == 16) {
            i9 |= 2;
        }
        c5.f1565h = this.f1557i;
        c5.f1560c = i9;
        return c5;
    }

    public final void g(C c5) {
        e0 e0Var;
        X x3;
        if (c5 == C.k) {
            return;
        }
        if (!c5.f1561d.isEmpty()) {
            if (this.f1553e.isEmpty()) {
                this.f1553e = c5.f1561d;
                this.f1552d &= -2;
            } else {
                if ((this.f1552d & 1) != 1) {
                    this.f1553e = new ArrayList(this.f1553e);
                    this.f1552d |= 1;
                }
                this.f1553e.addAll(c5.f1561d);
            }
        }
        if (!c5.f1562e.isEmpty()) {
            if (this.f1554f.isEmpty()) {
                this.f1554f = c5.f1562e;
                this.f1552d &= -3;
            } else {
                if ((this.f1552d & 2) != 2) {
                    this.f1554f = new ArrayList(this.f1554f);
                    this.f1552d |= 2;
                }
                this.f1554f.addAll(c5.f1562e);
            }
        }
        if (!c5.f1563f.isEmpty()) {
            if (this.f1555g.isEmpty()) {
                this.f1555g = c5.f1563f;
                this.f1552d &= -5;
            } else {
                if ((this.f1552d & 4) != 4) {
                    this.f1555g = new ArrayList(this.f1555g);
                    this.f1552d |= 4;
                }
                this.f1555g.addAll(c5.f1563f);
            }
        }
        if ((c5.f1560c & 1) == 1) {
            X x7 = c5.f1564g;
            if ((this.f1552d & 8) != 8 || (x3 = this.f1556h) == X.f1735g) {
                this.f1556h = x7;
            } else {
                C0383f c0383fG = X.g(x3);
                c0383fG.l(x7);
                this.f1556h = c0383fG.g();
            }
            this.f1552d |= 8;
        }
        if ((c5.f1560c & 2) == 2) {
            e0 e0Var2 = c5.f1565h;
            if ((this.f1552d & 16) != 16 || (e0Var = this.f1557i) == e0.f1833e) {
                this.f1557i = e0Var2;
            } else {
                C0390m c0390m = new C0390m(2);
                c0390m.f1930d = Collections.emptyList();
                c0390m.m(e0Var);
                c0390m.m(e0Var2);
                this.f1557i = c0390m.i();
            }
            this.f1552d |= 16;
        }
        d(c5);
        this.f4552a = this.f4552a.c(c5.f1559b);
    }
}
