package Ga;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.v;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC0502i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3323e;

    public /* synthetic */ a(int i7) {
        this.f3320b = i7;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        switch (this.f3320b) {
            case 0:
                b bVarE = e();
                if (bVarE.isInitialized()) {
                    return bVarE;
                }
                throw new A0.f();
            default:
                c cVarF = f();
                if (cVarF.isInitialized()) {
                    return cVarF;
                }
                throw new A0.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r2, Ja.C0500g r3) throws java.lang.Throwable {
        /*
            r1 = this;
            int r3 = r1.f3320b
            switch(r3) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r3 = 0
            Da.a r0 = Ga.c.f3333h     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            Ga.c r0 = new Ga.c     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L14 Ja.q -> L16
            r1.h(r0)
            return r1
        L14:
            r2 = move-exception
            goto L1e
        L16:
            r2 = move-exception
            Ja.b r0 = r2.f4565a     // Catch: java.lang.Throwable -> L14
            Ga.c r0 = (Ga.c) r0     // Catch: java.lang.Throwable -> L14
            throw r2     // Catch: java.lang.Throwable -> L1c
        L1c:
            r2 = move-exception
            r3 = r0
        L1e:
            if (r3 == 0) goto L23
            r1.h(r3)
        L23:
            throw r2
        L24:
            r3 = 0
            Da.a r0 = Ga.b.f3325h     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r0.getClass()     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            Ga.b r0 = new Ga.b     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            r1.g(r0)
            return r1
        L33:
            r2 = move-exception
            goto L3d
        L35:
            r2 = move-exception
            Ja.b r0 = r2.f4565a     // Catch: java.lang.Throwable -> L33
            Ga.b r0 = (Ga.b) r0     // Catch: java.lang.Throwable -> L33
            throw r2     // Catch: java.lang.Throwable -> L3b
        L3b:
            r2 = move-exception
            r3 = r0
        L3d:
            if (r3 == 0) goto L42
            r1.g(r3)
        L42:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Ga.a.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        switch (this.f3320b) {
            case 0:
                g((b) abstractC0507n);
                break;
            default:
                h((c) abstractC0507n);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f3320b) {
            case 0:
                a aVar = new a(0);
                aVar.g(e());
                return aVar;
            default:
                a aVar2 = new a(1);
                aVar2.h(f());
                return aVar2;
        }
    }

    public b e() {
        b bVar = new b(this);
        int i7 = this.f3321c;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        bVar.f3328c = this.f3322d;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        bVar.f3329d = this.f3323e;
        bVar.f3327b = i9;
        return bVar;
    }

    public c f() {
        c cVar = new c(this);
        int i7 = this.f3321c;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        cVar.f3336c = this.f3322d;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        cVar.f3337d = this.f3323e;
        cVar.f3335b = i9;
        return cVar;
    }

    public void g(b bVar) {
        if (bVar == b.f3324g) {
            return;
        }
        int i7 = bVar.f3327b;
        if ((i7 & 1) == 1) {
            int i9 = bVar.f3328c;
            this.f3321c = 1 | this.f3321c;
            this.f3322d = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = bVar.f3329d;
            this.f3321c = 2 | this.f3321c;
            this.f3323e = i10;
        }
        this.f4552a = this.f4552a.c(bVar.f3326a);
    }

    public void h(c cVar) {
        if (cVar == c.f3332g) {
            return;
        }
        int i7 = cVar.f3335b;
        if ((i7 & 1) == 1) {
            int i9 = cVar.f3336c;
            this.f3321c = 1 | this.f3321c;
            this.f3322d = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = cVar.f3337d;
            this.f3321c = 2 | this.f3321c;
            this.f3323e = i10;
        }
        this.f4552a = this.f4552a.c(cVar.f3334a);
    }
}
