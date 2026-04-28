package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f1763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c0 f1766h;

    public static a0 f() {
        a0 a0Var = new a0();
        a0Var.f1763e = b0.ERROR;
        a0Var.f1766h = c0.LANGUAGE_VERSION;
        return a0Var;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        d0 d0VarE = e();
        if (d0VarE.isInitialized()) {
            return d0VarE;
        }
        throw new A0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r2, Ja.C0500g r3) throws java.lang.Throwable {
        /*
            r1 = this;
            r3 = 0
            Da.a r0 = Da.d0.f1815l     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.d0 r0 = new Da.d0     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.g(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ja.b r0 = r2.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.d0 r0 = (Da.d0) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.g(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.a0.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((d0) abstractC0507n);
        return this;
    }

    public final Object clone() {
        a0 a0VarF = f();
        a0VarF.g(e());
        return a0VarF;
    }

    public final d0 e() {
        d0 d0Var = new d0(this);
        int i7 = this.f1760b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        d0Var.f1818c = this.f1761c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        d0Var.f1819d = this.f1762d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        d0Var.f1820e = this.f1763e;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        d0Var.f1821f = this.f1764f;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        d0Var.f1822g = this.f1765g;
        if ((i7 & 32) == 32) {
            i9 |= 32;
        }
        d0Var.f1823h = this.f1766h;
        d0Var.f1817b = i9;
        return d0Var;
    }

    public final void g(d0 d0Var) {
        if (d0Var == d0.k) {
            return;
        }
        int i7 = d0Var.f1817b;
        if ((i7 & 1) == 1) {
            int i9 = d0Var.f1818c;
            this.f1760b = 1 | this.f1760b;
            this.f1761c = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = d0Var.f1819d;
            this.f1760b = 2 | this.f1760b;
            this.f1762d = i10;
        }
        if ((i7 & 4) == 4) {
            b0 b0Var = d0Var.f1820e;
            b0Var.getClass();
            this.f1760b = 4 | this.f1760b;
            this.f1763e = b0Var;
        }
        int i11 = d0Var.f1817b;
        if ((i11 & 8) == 8) {
            int i12 = d0Var.f1821f;
            this.f1760b = 8 | this.f1760b;
            this.f1764f = i12;
        }
        if ((i11 & 16) == 16) {
            int i13 = d0Var.f1822g;
            this.f1760b = 16 | this.f1760b;
            this.f1765g = i13;
        }
        if ((i11 & 32) == 32) {
            c0 c0Var = d0Var.f1823h;
            c0Var.getClass();
            this.f1760b = 32 | this.f1760b;
            this.f1766h = c0Var;
        }
        this.f4552a = this.f4552a.c(d0Var.f1816a);
    }
}
