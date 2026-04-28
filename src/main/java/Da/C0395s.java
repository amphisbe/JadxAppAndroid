package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;

/* JADX INFO: renamed from: Da.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0395s extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1962e;

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0396t c0396t = new C0396t(this);
        int i7 = (this.f1961d & 1) != 1 ? 0 : 1;
        c0396t.f1967d = this.f1962e;
        c0396t.f1966c = i7;
        if (c0396t.isInitialized()) {
            return c0396t;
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
            Da.a r1 = Da.C0396t.f1964h     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.t r1 = new Da.t     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.e(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.t r4 = (Da.C0396t) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.e(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.C0395s.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        e((C0396t) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0395s c0395s = new C0395s();
        C0396t c0396t = new C0396t(this);
        int i7 = (this.f1961d & 1) != 1 ? 0 : 1;
        c0396t.f1967d = this.f1962e;
        c0396t.f1966c = i7;
        c0395s.e(c0396t);
        return c0395s;
    }

    public final void e(C0396t c0396t) {
        if (c0396t == C0396t.f1963g) {
            return;
        }
        if ((c0396t.f1966c & 1) == 1) {
            int i7 = c0396t.f1967d;
            this.f1961d = 1 | this.f1961d;
            this.f1962e = i7;
        }
        d(c0396t);
        this.f4552a = this.f4552a.c(c0396t.f1965b);
    }
}
