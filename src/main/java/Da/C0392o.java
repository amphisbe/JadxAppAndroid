package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0392o extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0393p f1938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f1939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0399w f1940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EnumC0394q f1941f;

    public static C0392o f() {
        C0392o c0392o = new C0392o();
        c0392o.f1938c = EnumC0393p.RETURNS_CONSTANT;
        c0392o.f1939d = Collections.emptyList();
        c0392o.f1940e = C0399w.f1983l;
        c0392o.f1941f = EnumC0394q.AT_MOST_ONCE;
        return c0392o;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        r rVarE = e();
        if (rVarE.isInitialized()) {
            return rVarE;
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
            Da.a r1 = Da.r.j     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.r r1 = new Da.r     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.r r4 = (Da.r) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Da.C0392o.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((r) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0392o c0392oF = f();
        c0392oF.g(e());
        return c0392oF;
    }

    public final r e() {
        r rVar = new r(this);
        int i7 = this.f1937b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        rVar.f1955c = this.f1938c;
        if ((i7 & 2) == 2) {
            this.f1939d = Collections.unmodifiableList(this.f1939d);
            this.f1937b &= -3;
        }
        rVar.f1956d = this.f1939d;
        if ((i7 & 4) == 4) {
            i9 |= 2;
        }
        rVar.f1957e = this.f1940e;
        if ((i7 & 8) == 8) {
            i9 |= 4;
        }
        rVar.f1958f = this.f1941f;
        rVar.f1954b = i9;
        return rVar;
    }

    public final void g(r rVar) {
        C0399w c0399w;
        if (rVar == r.f1952i) {
            return;
        }
        if ((rVar.f1954b & 1) == 1) {
            EnumC0393p enumC0393p = rVar.f1955c;
            enumC0393p.getClass();
            this.f1937b |= 1;
            this.f1938c = enumC0393p;
        }
        if (!rVar.f1956d.isEmpty()) {
            if (this.f1939d.isEmpty()) {
                this.f1939d = rVar.f1956d;
                this.f1937b &= -3;
            } else {
                if ((this.f1937b & 2) != 2) {
                    this.f1939d = new ArrayList(this.f1939d);
                    this.f1937b |= 2;
                }
                this.f1939d.addAll(rVar.f1956d);
            }
        }
        if ((rVar.f1954b & 2) == 2) {
            C0399w c0399w2 = rVar.f1957e;
            if ((this.f1937b & 4) != 4 || (c0399w = this.f1940e) == C0399w.f1983l) {
                this.f1940e = c0399w2;
            } else {
                C0397u c0397uF = C0397u.f();
                c0397uF.g(c0399w);
                c0397uF.g(c0399w2);
                this.f1940e = c0397uF.e();
            }
            this.f1937b |= 4;
        }
        if ((rVar.f1954b & 4) == 4) {
            EnumC0394q enumC0394q = rVar.f1958f;
            enumC0394q.getClass();
            this.f1937b |= 8;
            this.f1941f = enumC0394q;
        }
        this.f4552a = this.f4552a.c(rVar.f1953a);
    }
}
