package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0503j;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0388k extends AbstractC0503j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1919g;

    public static C0388k f() {
        C0388k c0388k = new C0388k();
        c0388k.f1917e = 6;
        c0388k.f1918f = Collections.emptyList();
        c0388k.f1919g = Collections.emptyList();
        return c0388k;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0389l c0389lE = e();
        if (c0389lE.isInitialized()) {
            return c0389lE;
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
            Da.a r1 = Da.C0389l.j     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.l r1 = new Da.l     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.l r4 = (Da.C0389l) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.C0388k.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C0389l) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0388k c0388kF = f();
        c0388kF.g(e());
        return c0388kF;
    }

    public final C0389l e() {
        C0389l c0389l = new C0389l(this);
        int i7 = this.f1916d;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0389l.f1923d = this.f1917e;
        if ((i7 & 2) == 2) {
            this.f1918f = Collections.unmodifiableList(this.f1918f);
            this.f1916d &= -3;
        }
        c0389l.f1924e = this.f1918f;
        if ((this.f1916d & 4) == 4) {
            this.f1919g = Collections.unmodifiableList(this.f1919g);
            this.f1916d &= -5;
        }
        c0389l.f1925f = this.f1919g;
        c0389l.f1922c = i9;
        return c0389l;
    }

    public final void g(C0389l c0389l) {
        if (c0389l == C0389l.f1920i) {
            return;
        }
        if ((c0389l.f1922c & 1) == 1) {
            int i7 = c0389l.f1923d;
            this.f1916d = 1 | this.f1916d;
            this.f1917e = i7;
        }
        if (!c0389l.f1924e.isEmpty()) {
            if (this.f1918f.isEmpty()) {
                this.f1918f = c0389l.f1924e;
                this.f1916d &= -3;
            } else {
                if ((this.f1916d & 2) != 2) {
                    this.f1918f = new ArrayList(this.f1918f);
                    this.f1916d |= 2;
                }
                this.f1918f.addAll(c0389l.f1924e);
            }
        }
        if (!c0389l.f1925f.isEmpty()) {
            if (this.f1919g.isEmpty()) {
                this.f1919g = c0389l.f1925f;
                this.f1916d &= -5;
            } else {
                if ((this.f1916d & 4) != 4) {
                    this.f1919g = new ArrayList(this.f1919g);
                    this.f1916d |= 4;
                }
                this.f1919g.addAll(c0389l.f1925f);
            }
        }
        d(c0389l);
        this.f4552a = this.f4552a.c(c0389l.f1921b);
    }
}
