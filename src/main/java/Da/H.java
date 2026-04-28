package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;

/* JADX INFO: loaded from: classes4.dex */
public final class H extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f1615e;

    public static H f() {
        H h9 = new H();
        h9.f1613c = -1;
        h9.f1615e = I.PACKAGE;
        return h9;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        J jE = e();
        if (jE.isInitialized()) {
            return jE;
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
            Da.a r0 = Da.J.f1622i     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.J r0 = new Da.J     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.g(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ja.b r0 = r2.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.J r0 = (Da.J) r0     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.H.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((J) abstractC0507n);
        return this;
    }

    public final Object clone() {
        H hF = f();
        hF.g(e());
        return hF;
    }

    public final J e() {
        J j = new J(this);
        int i7 = this.f1612b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        j.f1625c = this.f1613c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        j.f1626d = this.f1614d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        j.f1627e = this.f1615e;
        j.f1624b = i9;
        return j;
    }

    public final void g(J j) {
        if (j == J.f1621h) {
            return;
        }
        int i7 = j.f1624b;
        if ((i7 & 1) == 1) {
            int i9 = j.f1625c;
            this.f1612b = 1 | this.f1612b;
            this.f1613c = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = j.f1626d;
            this.f1612b = 2 | this.f1612b;
            this.f1614d = i10;
        }
        if ((i7 & 4) == 4) {
            I i11 = j.f1627e;
            i11.getClass();
            this.f1612b = 4 | this.f1612b;
            this.f1615e = i11;
        }
        this.f4552a = this.f4552a.c(j.f1623a);
    }
}
