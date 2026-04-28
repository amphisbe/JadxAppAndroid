package Ga;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.v;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends AbstractC0502i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f3341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f3345g;

    public static d f() {
        d dVar = new d();
        dVar.f3341c = b.f3324g;
        c cVar = c.f3332g;
        dVar.f3342d = cVar;
        dVar.f3343e = cVar;
        dVar.f3344f = cVar;
        dVar.f3345g = cVar;
        return dVar;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        e eVarE = e();
        if (eVarE.isInitialized()) {
            return eVarE;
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
            Da.a r1 = Ga.e.k     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Ga.e r1 = new Ga.e     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Ga.e r4 = (Ga.e) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: Ga.d.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((e) abstractC0507n);
        return this;
    }

    public final Object clone() {
        d dVarF = f();
        dVarF.g(e());
        return dVarF;
    }

    public final e e() {
        e eVar = new e(this);
        int i7 = this.f3340b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        eVar.f3348c = this.f3341c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        eVar.f3349d = this.f3342d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        eVar.f3350e = this.f3343e;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        eVar.f3351f = this.f3344f;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        eVar.f3352g = this.f3345g;
        eVar.f3347b = i9;
        return eVar;
    }

    public final void g(e eVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        b bVar;
        if (eVar == e.j) {
            return;
        }
        if ((eVar.f3347b & 1) == 1) {
            b bVar2 = eVar.f3348c;
            if ((this.f3340b & 1) != 1 || (bVar = this.f3341c) == b.f3324g) {
                this.f3341c = bVar2;
            } else {
                a aVar = new a(0);
                aVar.g(bVar);
                aVar.g(bVar2);
                this.f3341c = aVar.e();
            }
            this.f3340b |= 1;
        }
        if ((eVar.f3347b & 2) == 2) {
            c cVar5 = eVar.f3349d;
            if ((this.f3340b & 2) != 2 || (cVar4 = this.f3342d) == c.f3332g) {
                this.f3342d = cVar5;
            } else {
                a aVarG = c.g(cVar4);
                aVarG.h(cVar5);
                this.f3342d = aVarG.f();
            }
            this.f3340b |= 2;
        }
        if ((eVar.f3347b & 4) == 4) {
            c cVar6 = eVar.f3350e;
            if ((this.f3340b & 4) != 4 || (cVar3 = this.f3343e) == c.f3332g) {
                this.f3343e = cVar6;
            } else {
                a aVarG2 = c.g(cVar3);
                aVarG2.h(cVar6);
                this.f3343e = aVarG2.f();
            }
            this.f3340b |= 4;
        }
        if ((eVar.f3347b & 8) == 8) {
            c cVar7 = eVar.f3351f;
            if ((this.f3340b & 8) != 8 || (cVar2 = this.f3344f) == c.f3332g) {
                this.f3344f = cVar7;
            } else {
                a aVarG3 = c.g(cVar2);
                aVarG3.h(cVar7);
                this.f3344f = aVarG3.f();
            }
            this.f3340b |= 8;
        }
        if ((eVar.f3347b & 16) == 16) {
            c cVar8 = eVar.f3352g;
            if ((this.f3340b & 16) != 16 || (cVar = this.f3345g) == c.f3332g) {
                this.f3345g = cVar8;
            } else {
                a aVarG4 = c.g(cVar);
                aVarG4.h(cVar8);
                this.f3345g = aVarG4.f();
            }
            this.f3340b |= 16;
        }
        this.f4552a = this.f4552a.c(eVar.f3346a);
    }
}
