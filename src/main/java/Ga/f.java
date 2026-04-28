package Ga;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC0502i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f3356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3357d;

    public static f f() {
        f fVar = new f();
        fVar.f3356c = Collections.emptyList();
        fVar.f3357d = Collections.emptyList();
        return fVar;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        j jVarE = e();
        if (jVarE.isInitialized()) {
            return jVarE;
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
            Da.a r1 = Ga.j.f3383h     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Ga.j r1 = new Ga.j     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Ga.j r4 = (Ga.j) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Ga.f.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((j) abstractC0507n);
        return this;
    }

    public final Object clone() {
        f fVarF = f();
        fVarF.g(e());
        return fVarF;
    }

    public final j e() {
        j jVar = new j(this);
        if ((this.f3355b & 1) == 1) {
            this.f3356c = Collections.unmodifiableList(this.f3356c);
            this.f3355b &= -2;
        }
        jVar.f3385b = this.f3356c;
        if ((this.f3355b & 2) == 2) {
            this.f3357d = Collections.unmodifiableList(this.f3357d);
            this.f3355b &= -3;
        }
        jVar.f3386c = this.f3357d;
        return jVar;
    }

    public final void g(j jVar) {
        if (jVar == j.f3382g) {
            return;
        }
        if (!jVar.f3385b.isEmpty()) {
            if (this.f3356c.isEmpty()) {
                this.f3356c = jVar.f3385b;
                this.f3355b &= -2;
            } else {
                if ((this.f3355b & 1) != 1) {
                    this.f3356c = new ArrayList(this.f3356c);
                    this.f3355b |= 1;
                }
                this.f3356c.addAll(jVar.f3385b);
            }
        }
        if (!jVar.f3386c.isEmpty()) {
            if (this.f3357d.isEmpty()) {
                this.f3357d = jVar.f3386c;
                this.f3355b &= -3;
            } else {
                if ((this.f3355b & 2) != 2) {
                    this.f3357d = new ArrayList(this.f3357d);
                    this.f3355b |= 2;
                }
                this.f3357d.addAll(jVar.f3386c);
            }
        }
        this.f4552a = this.f4552a.c(jVar.f3384a);
    }
}
