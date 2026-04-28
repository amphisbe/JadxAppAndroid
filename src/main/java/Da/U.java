package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class U extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V f1717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1718i;
    public List j;

    public static U f() {
        U u10 = new U();
        u10.f1717h = V.INV;
        u10.f1718i = Collections.emptyList();
        u10.j = Collections.emptyList();
        return u10;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        W wE = e();
        if (wE.isInitialized()) {
            return wE;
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
            Da.a r1 = Da.W.f1725n     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.W r1 = new Da.W     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.W r4 = (Da.W) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.U.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((W) abstractC0507n);
        return this;
    }

    public final Object clone() {
        U uF = f();
        uF.g(e());
        return uF;
    }

    public final W e() {
        W w9 = new W(this);
        int i7 = this.f1713d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        w9.f1728d = this.f1714e;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        w9.f1729e = this.f1715f;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        w9.f1730f = this.f1716g;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        w9.f1731g = this.f1717h;
        if ((i7 & 16) == 16) {
            this.f1718i = Collections.unmodifiableList(this.f1718i);
            this.f1713d &= -17;
        }
        w9.f1732h = this.f1718i;
        if ((this.f1713d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f1713d &= -33;
        }
        w9.f1733i = this.j;
        w9.f1727c = i9;
        return w9;
    }

    public final void g(W w9) {
        if (w9 == W.f1724m) {
            return;
        }
        int i7 = w9.f1727c;
        if ((i7 & 1) == 1) {
            int i9 = w9.f1728d;
            this.f1713d = 1 | this.f1713d;
            this.f1714e = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = w9.f1729e;
            this.f1713d = 2 | this.f1713d;
            this.f1715f = i10;
        }
        if ((i7 & 4) == 4) {
            boolean z3 = w9.f1730f;
            this.f1713d = 4 | this.f1713d;
            this.f1716g = z3;
        }
        if ((i7 & 8) == 8) {
            V v10 = w9.f1731g;
            v10.getClass();
            this.f1713d = 8 | this.f1713d;
            this.f1717h = v10;
        }
        if (!w9.f1732h.isEmpty()) {
            if (this.f1718i.isEmpty()) {
                this.f1718i = w9.f1732h;
                this.f1713d &= -17;
            } else {
                if ((this.f1713d & 16) != 16) {
                    this.f1718i = new ArrayList(this.f1718i);
                    this.f1713d |= 16;
                }
                this.f1718i.addAll(w9.f1732h);
            }
        }
        if (!w9.f1733i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = w9.f1733i;
                this.f1713d &= -33;
            } else {
                if ((this.f1713d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f1713d |= 32;
                }
                this.j.addAll(w9.f1733i);
            }
        }
        d(w9);
        this.f4552a = this.f4552a.c(w9.f1726b);
    }
}
