package w;

import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v.d f38430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f38431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f38433e = new f(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38434f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38435g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f38436h = new e(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f38437i = new e(this);
    public int j = 1;

    public n(v.d dVar) {
        this.f38430b = dVar;
    }

    public static void b(e eVar, e eVar2, int i7) {
        eVar.f38417l.add(eVar2);
        eVar.f38413f = i7;
        eVar2.k.add(eVar);
    }

    public static e h(v.c cVar) {
        v.c cVar2 = cVar.f37918f;
        if (cVar2 == null) {
            return null;
        }
        int iD = AbstractC4428f.d(cVar2.f37917e);
        v.d dVar = cVar2.f37916d;
        if (iD == 1) {
            return dVar.f37953d.f38436h;
        }
        if (iD == 2) {
            return dVar.f37955e.f38436h;
        }
        if (iD == 3) {
            return dVar.f37953d.f38437i;
        }
        if (iD == 4) {
            return dVar.f37955e.f38437i;
        }
        if (iD != 5) {
            return null;
        }
        return dVar.f37955e.k;
    }

    public static e i(v.c cVar, int i7) {
        v.c cVar2 = cVar.f37918f;
        if (cVar2 == null) {
            return null;
        }
        v.d dVar = cVar2.f37916d;
        n nVar = i7 == 0 ? dVar.f37953d : dVar.f37955e;
        int iD = AbstractC4428f.d(cVar2.f37917e);
        if (iD == 1 || iD == 2) {
            return nVar.f38436h;
        }
        if (iD == 3 || iD == 4) {
            return nVar.f38437i;
        }
        return null;
    }

    public final void c(e eVar, e eVar2, int i7, f fVar) {
        eVar.f38417l.add(eVar2);
        eVar.f38417l.add(this.f38433e);
        eVar.f38415h = i7;
        eVar.f38416i = fVar;
        eVar2.k.add(eVar);
        fVar.k.add(eVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i7, int i9) {
        int iMax;
        if (i9 == 0) {
            v.d dVar = this.f38430b;
            int i10 = dVar.f37981v;
            iMax = Math.max(dVar.f37980u, i7);
            if (i10 > 0) {
                iMax = Math.min(i10, i7);
            }
            if (iMax == i7) {
                return i7;
            }
        } else {
            v.d dVar2 = this.f38430b;
            int i11 = dVar2.f37984y;
            iMax = Math.max(dVar2.f37983x, i7);
            if (i11 > 0) {
                iMax = Math.min(i11, i7);
            }
            if (iMax == i7) {
                return i7;
            }
        }
        return iMax;
    }

    public long j() {
        if (this.f38433e.j) {
            return r0.f38414g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(v.c r12, v.c r13, int r14) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w.n.l(v.c, v.c, int):void");
    }
}
