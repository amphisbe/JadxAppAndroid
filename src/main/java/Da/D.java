package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public L f1568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f1569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C f1570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1571h;

    public static D f() {
        D d9 = new D();
        d9.f1568e = L.f1636e;
        d9.f1569f = K.f1630e;
        d9.f1570g = C.k;
        d9.f1571h = Collections.emptyList();
        return d9;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        E e2 = e();
        if (e2.isInitialized()) {
            return e2;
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
            Da.a r1 = Da.E.k     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.E r1 = new Da.E     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.E r4 = (Da.E) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.D.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((E) abstractC0507n);
        return this;
    }

    public final Object clone() {
        D dF = f();
        dF.g(e());
        return dF;
    }

    public final E e() {
        E e2 = new E(this);
        int i7 = this.f1567d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        e2.f1574d = this.f1568e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        e2.f1575e = this.f1569f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        e2.f1576f = this.f1570g;
        if ((i7 & 8) == 8) {
            this.f1571h = Collections.unmodifiableList(this.f1571h);
            this.f1567d &= -9;
        }
        e2.f1577g = this.f1571h;
        e2.f1573c = i9;
        return e2;
    }

    public final void g(E e2) {
        C c5;
        K k;
        L l9;
        if (e2 == E.j) {
            return;
        }
        if ((e2.f1573c & 1) == 1) {
            L l10 = e2.f1574d;
            if ((this.f1567d & 1) != 1 || (l9 = this.f1568e) == L.f1636e) {
                this.f1568e = l10;
            } else {
                C0390m c0390m = new C0390m(3);
                c0390m.f1930d = Ja.r.f4566b;
                c0390m.l(l9);
                c0390m.l(l10);
                this.f1568e = c0390m.g();
            }
            this.f1567d |= 1;
        }
        if ((e2.f1573c & 2) == 2) {
            K k9 = e2.f1575e;
            if ((this.f1567d & 2) != 2 || (k = this.f1569f) == K.f1630e) {
                this.f1569f = k9;
            } else {
                C0390m c0390m2 = new C0390m(1);
                c0390m2.f1930d = Collections.emptyList();
                c0390m2.k(k);
                c0390m2.k(k9);
                this.f1569f = c0390m2.f();
            }
            this.f1567d |= 2;
        }
        if ((e2.f1573c & 4) == 4) {
            C c8 = e2.f1576f;
            if ((this.f1567d & 4) != 4 || (c5 = this.f1570g) == C.k) {
                this.f1570g = c8;
            } else {
                B bF = B.f();
                bF.g(c5);
                bF.g(c8);
                this.f1570g = bF.e();
            }
            this.f1567d |= 4;
        }
        if (!e2.f1577g.isEmpty()) {
            if (this.f1571h.isEmpty()) {
                this.f1571h = e2.f1577g;
                this.f1567d &= -9;
            } else {
                if ((this.f1567d & 8) != 8) {
                    this.f1571h = new ArrayList(this.f1571h);
                    this.f1567d |= 8;
                }
                this.f1571h.addAll(e2.f1577g);
            }
        }
        d(e2);
        this.f4552a = this.f4552a.c(e2.f1572b);
    }
}
