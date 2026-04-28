package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0390m extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1930d;

    public /* synthetic */ C0390m(int i7) {
        this.f1928b = i7;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        switch (this.f1928b) {
            case 0:
                C0391n c0391nE = e();
                if (c0391nE.isInitialized()) {
                    return c0391nE;
                }
                throw new A0.f();
            case 1:
                K kF = f();
                if (kF.isInitialized()) {
                    return kF;
                }
                throw new A0.f();
            case 2:
                e0 e0VarI = i();
                if (e0VarI.isInitialized()) {
                    return e0VarI;
                }
                throw new A0.f();
            default:
                L lG = g();
                if (lG.isInitialized()) {
                    return lG;
                }
                throw new A0.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007d  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r3, Ja.C0500g r4) throws java.lang.Throwable {
        /*
            r2 = this;
            int r0 = r2.f1928b
            switch(r0) {
                case 0: goto L62;
                case 1: goto L43;
                case 2: goto L24;
                default: goto L5;
            }
        L5:
            r4 = 0
            Da.a r0 = Da.L.f1637f     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            Da.L r0 = new Da.L     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r2.l(r0)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            Ja.b r0 = r3.f4565a     // Catch: java.lang.Throwable -> L14
            Da.L r0 = (Da.L) r0     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r4 = r0
        L1e:
            if (r4 == 0) goto L23
            r2.l(r4)
        L23:
            throw r3
        L24:
            r0 = 0
            Da.a r1 = Da.e0.f1834f     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            Da.e0 r1 = new Da.e0     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r2.m(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L33
            Da.e0 r4 = (Da.e0) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.m(r0)
        L42:
            throw r3
        L43:
            r0 = 0
            Da.a r1 = Da.K.f1631f     // Catch: java.lang.Throwable -> L52 Ja.q -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L52 Ja.q -> L54
            Da.K r1 = new Da.K     // Catch: java.lang.Throwable -> L52 Ja.q -> L54
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L52 Ja.q -> L54
            r2.k(r1)
            return r2
        L52:
            r3 = move-exception
            goto L5c
        L54:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L52
            Da.K r4 = (Da.K) r4     // Catch: java.lang.Throwable -> L52
            throw r3     // Catch: java.lang.Throwable -> L5a
        L5a:
            r3 = move-exception
            r0 = r4
        L5c:
            if (r0 == 0) goto L61
            r2.k(r0)
        L61:
            throw r3
        L62:
            r0 = 0
            Da.a r1 = Da.C0391n.f1932f     // Catch: java.lang.Throwable -> L71 Ja.q -> L73
            r1.getClass()     // Catch: java.lang.Throwable -> L71 Ja.q -> L73
            Da.n r1 = new Da.n     // Catch: java.lang.Throwable -> L71 Ja.q -> L73
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L71 Ja.q -> L73
            r2.j(r1)
            return r2
        L71:
            r3 = move-exception
            goto L7b
        L73:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> L71
            Da.n r4 = (Da.C0391n) r4     // Catch: java.lang.Throwable -> L71
            throw r3     // Catch: java.lang.Throwable -> L79
        L79:
            r3 = move-exception
            r0 = r4
        L7b:
            if (r0 == 0) goto L80
            r2.j(r0)
        L80:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.C0390m.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        switch (this.f1928b) {
            case 0:
                j((C0391n) abstractC0507n);
                break;
            case 1:
                k((K) abstractC0507n);
                break;
            case 2:
                m((e0) abstractC0507n);
                break;
            default:
                l((L) abstractC0507n);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f1928b) {
            case 0:
                C0390m c0390m = new C0390m(0);
                c0390m.f1930d = Collections.emptyList();
                c0390m.j(e());
                return c0390m;
            case 1:
                C0390m c0390m2 = new C0390m(1);
                c0390m2.f1930d = Collections.emptyList();
                c0390m2.k(f());
                return c0390m2;
            case 2:
                C0390m c0390m3 = new C0390m(2);
                c0390m3.f1930d = Collections.emptyList();
                c0390m3.m(i());
                return c0390m3;
            default:
                C0390m c0390m4 = new C0390m(3);
                c0390m4.f1930d = Ja.r.f4566b;
                c0390m4.l(g());
                return c0390m4;
        }
    }

    public C0391n e() {
        C0391n c0391n = new C0391n(this);
        if ((this.f1929c & 1) == 1) {
            this.f1930d = Collections.unmodifiableList(this.f1930d);
            this.f1929c &= -2;
        }
        c0391n.f1934b = this.f1930d;
        return c0391n;
    }

    public K f() {
        K k = new K(this);
        if ((this.f1929c & 1) == 1) {
            this.f1930d = Collections.unmodifiableList(this.f1930d);
            this.f1929c &= -2;
        }
        k.f1633b = this.f1930d;
        return k;
    }

    public L g() {
        L l9 = new L(this);
        if ((this.f1929c & 1) == 1) {
            this.f1930d = ((Ja.s) this.f1930d).getUnmodifiableView();
            this.f1929c &= -2;
        }
        l9.f1639b = (Ja.s) this.f1930d;
        return l9;
    }

    public e0 i() {
        e0 e0Var = new e0(this);
        if ((this.f1929c & 1) == 1) {
            this.f1930d = Collections.unmodifiableList(this.f1930d);
            this.f1929c &= -2;
        }
        e0Var.f1836b = this.f1930d;
        return e0Var;
    }

    public void j(C0391n c0391n) {
        if (c0391n == C0391n.f1931e) {
            return;
        }
        if (!c0391n.f1934b.isEmpty()) {
            if (this.f1930d.isEmpty()) {
                this.f1930d = c0391n.f1934b;
                this.f1929c &= -2;
            } else {
                if ((this.f1929c & 1) != 1) {
                    this.f1930d = new ArrayList(this.f1930d);
                    this.f1929c |= 1;
                }
                this.f1930d.addAll(c0391n.f1934b);
            }
        }
        this.f4552a = this.f4552a.c(c0391n.f1933a);
    }

    public void k(K k) {
        if (k == K.f1630e) {
            return;
        }
        if (!k.f1633b.isEmpty()) {
            if (this.f1930d.isEmpty()) {
                this.f1930d = k.f1633b;
                this.f1929c &= -2;
            } else {
                if ((this.f1929c & 1) != 1) {
                    this.f1930d = new ArrayList(this.f1930d);
                    this.f1929c |= 1;
                }
                this.f1930d.addAll(k.f1633b);
            }
        }
        this.f4552a = this.f4552a.c(k.f1632a);
    }

    public void l(L l9) {
        if (l9 == L.f1636e) {
            return;
        }
        if (!l9.f1639b.isEmpty()) {
            if (((Ja.s) this.f1930d).isEmpty()) {
                this.f1930d = l9.f1639b;
                this.f1929c &= -2;
            } else {
                if ((this.f1929c & 1) != 1) {
                    this.f1930d = new Ja.r((Ja.s) this.f1930d);
                    this.f1929c |= 1;
                }
                ((Ja.s) this.f1930d).addAll(l9.f1639b);
            }
        }
        this.f4552a = this.f4552a.c(l9.f1638a);
    }

    public void m(e0 e0Var) {
        if (e0Var == e0.f1833e) {
            return;
        }
        if (!e0Var.f1836b.isEmpty()) {
            if (this.f1930d.isEmpty()) {
                this.f1930d = e0Var.f1836b;
                this.f1929c &= -2;
            } else {
                if ((this.f1929c & 1) != 1) {
                    this.f1930d = new ArrayList(this.f1930d);
                    this.f1929c |= 1;
                }
                this.f1930d.addAll(e0Var.f1836b);
            }
        }
        this.f4552a = this.f4552a.c(e0Var.f1835a);
    }
}
