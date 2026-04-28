package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0397u extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EnumC0398v f1973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f1974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1977i;

    public static C0397u f() {
        C0397u c0397u = new C0397u();
        c0397u.f1973e = EnumC0398v.TRUE;
        c0397u.f1974f = Q.f1674t;
        c0397u.f1976h = Collections.emptyList();
        c0397u.f1977i = Collections.emptyList();
        return c0397u;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0399w c0399wE = e();
        if (c0399wE.isInitialized()) {
            return c0399wE;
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
            Da.a r1 = Da.C0399w.f1984m     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.w r1 = new Da.w     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.w r4 = (Da.C0399w) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.C0397u.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C0399w) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0397u c0397uF = f();
        c0397uF.g(e());
        return c0397uF;
    }

    public final C0399w e() {
        C0399w c0399w = new C0399w(this);
        int i7 = this.f1970b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0399w.f1987c = this.f1971c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        c0399w.f1988d = this.f1972d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        c0399w.f1989e = this.f1973e;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        c0399w.f1990f = this.f1974f;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        c0399w.f1991g = this.f1975g;
        if ((i7 & 32) == 32) {
            this.f1976h = Collections.unmodifiableList(this.f1976h);
            this.f1970b &= -33;
        }
        c0399w.f1992h = this.f1976h;
        if ((this.f1970b & 64) == 64) {
            this.f1977i = Collections.unmodifiableList(this.f1977i);
            this.f1970b &= -65;
        }
        c0399w.f1993i = this.f1977i;
        c0399w.f1986b = i9;
        return c0399w;
    }

    public final void g(C0399w c0399w) {
        Q q10;
        if (c0399w == C0399w.f1983l) {
            return;
        }
        int i7 = c0399w.f1986b;
        if ((i7 & 1) == 1) {
            int i9 = c0399w.f1987c;
            this.f1970b = 1 | this.f1970b;
            this.f1971c = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = c0399w.f1988d;
            this.f1970b = 2 | this.f1970b;
            this.f1972d = i10;
        }
        if ((i7 & 4) == 4) {
            EnumC0398v enumC0398v = c0399w.f1989e;
            enumC0398v.getClass();
            this.f1970b = 4 | this.f1970b;
            this.f1973e = enumC0398v;
        }
        if ((c0399w.f1986b & 8) == 8) {
            Q q11 = c0399w.f1990f;
            if ((this.f1970b & 8) != 8 || (q10 = this.f1974f) == Q.f1674t) {
                this.f1974f = q11;
            } else {
                P p7 = Q.p(q10);
                p7.g(q11);
                this.f1974f = p7.e();
            }
            this.f1970b |= 8;
        }
        if ((c0399w.f1986b & 16) == 16) {
            int i11 = c0399w.f1991g;
            this.f1970b = 16 | this.f1970b;
            this.f1975g = i11;
        }
        if (!c0399w.f1992h.isEmpty()) {
            if (this.f1976h.isEmpty()) {
                this.f1976h = c0399w.f1992h;
                this.f1970b &= -33;
            } else {
                if ((this.f1970b & 32) != 32) {
                    this.f1976h = new ArrayList(this.f1976h);
                    this.f1970b |= 32;
                }
                this.f1976h.addAll(c0399w.f1992h);
            }
        }
        if (!c0399w.f1993i.isEmpty()) {
            if (this.f1977i.isEmpty()) {
                this.f1977i = c0399w.f1993i;
                this.f1970b &= -65;
            } else {
                if ((this.f1970b & 64) != 64) {
                    this.f1977i = new ArrayList(this.f1977i);
                    this.f1970b |= 64;
                }
                this.f1977i.addAll(c0399w.f1993i);
            }
        }
        this.f4552a = this.f4552a.c(c0399w.f1985a);
    }
}
