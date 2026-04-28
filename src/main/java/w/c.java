package w;

import java.util.ArrayList;
import java.util.Iterator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n {
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f38407l;

    public c(v.d dVar, int i7) {
        v.d dVar2;
        super(dVar);
        this.k = new ArrayList();
        this.f38434f = i7;
        v.d dVar3 = this.f38430b;
        v.d dVarM = dVar3.m(i7);
        while (true) {
            v.d dVar4 = dVarM;
            dVar2 = dVar3;
            dVar3 = dVar4;
            if (dVar3 == null) {
                break;
            } else {
                dVarM = dVar3.m(this.f38434f);
            }
        }
        this.f38430b = dVar2;
        int i9 = this.f38434f;
        n nVar = i9 == 0 ? dVar2.f37953d : i9 == 1 ? dVar2.f37955e : null;
        ArrayList<n> arrayList = this.k;
        arrayList.add(nVar);
        v.d dVarL = dVar2.l(this.f38434f);
        while (dVarL != null) {
            int i10 = this.f38434f;
            arrayList.add(i10 == 0 ? dVarL.f37953d : i10 == 1 ? dVarL.f37955e : null);
            dVarL = dVarL.l(this.f38434f);
        }
        for (n nVar2 : arrayList) {
            int i11 = this.f38434f;
            if (i11 == 0) {
                nVar2.f38430b.f37949b = this;
            } else if (i11 == 1) {
                nVar2.f38430b.f37951c = this;
            }
        }
        if (this.f38434f == 0 && ((v.e) this.f38430b.f37940T).f38003v0 && arrayList.size() > 1) {
            this.f38430b = ((n) AbstractC3879d.j(1, arrayList)).f38430b;
        }
        this.f38407l = this.f38434f == 0 ? this.f38430b.f37964i0 : this.f38430b.f37965j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0153  */
    @Override // w.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(w.d r27) {
        /*
            Method dump skipped, instruction units count: 969
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w.c.a(w.d):void");
    }

    @Override // w.n
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((n) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        v.d dVar = ((n) arrayList.get(0)).f38430b;
        v.d dVar2 = ((n) arrayList.get(size - 1)).f38430b;
        int i7 = this.f38434f;
        e eVar = this.f38437i;
        e eVar2 = this.f38436h;
        if (i7 == 0) {
            v.c cVar = dVar.f37929I;
            v.c cVar2 = dVar2.f37931K;
            e eVarI = n.i(cVar, 0);
            int iE = cVar.e();
            v.d dVarM = m();
            if (dVarM != null) {
                iE = dVarM.f37929I.e();
            }
            if (eVarI != null) {
                n.b(eVar2, eVarI, iE);
            }
            e eVarI2 = n.i(cVar2, 0);
            int iE2 = cVar2.e();
            v.d dVarN = n();
            if (dVarN != null) {
                iE2 = dVarN.f37931K.e();
            }
            if (eVarI2 != null) {
                n.b(eVar, eVarI2, -iE2);
            }
        } else {
            v.c cVar3 = dVar.f37930J;
            v.c cVar4 = dVar2.f37932L;
            e eVarI3 = n.i(cVar3, 1);
            int iE3 = cVar3.e();
            v.d dVarM2 = m();
            if (dVarM2 != null) {
                iE3 = dVarM2.f37930J.e();
            }
            if (eVarI3 != null) {
                n.b(eVar2, eVarI3, iE3);
            }
            e eVarI4 = n.i(cVar4, 1);
            int iE4 = cVar4.e();
            v.d dVarN2 = n();
            if (dVarN2 != null) {
                iE4 = dVarN2.f37932L.e();
            }
            if (eVarI4 != null) {
                n.b(eVar, eVarI4, -iE4);
            }
        }
        eVar2.f38408a = this;
        eVar.f38408a = this;
    }

    @Override // w.n
    public final void e() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i7)).e();
            i7++;
        }
    }

    @Override // w.n
    public final void f() {
        this.f38431c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((n) it.next()).f();
        }
    }

    @Override // w.n
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i7 = 0; i7 < size; i7++) {
            n nVar = (n) arrayList.get(i7);
            j = ((long) nVar.f38437i.f38413f) + nVar.j() + j + ((long) nVar.f38436h.f38413f);
        }
        return j;
    }

    @Override // w.n
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!((n) arrayList.get(i7)).k()) {
                return false;
            }
        }
        return true;
    }

    public final v.d m() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i7 >= arrayList.size()) {
                return null;
            }
            v.d dVar = ((n) arrayList.get(i7)).f38430b;
            if (dVar.f37960g0 != 8) {
                return dVar;
            }
            i7++;
        }
    }

    public final v.d n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v.d dVar = ((n) arrayList.get(size)).f38430b;
            if (dVar.f37960g0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f38434f == 0 ? "horizontal : " : "vertical : ");
        for (n nVar : this.k) {
            sb2.append("<");
            sb2.append(nVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
