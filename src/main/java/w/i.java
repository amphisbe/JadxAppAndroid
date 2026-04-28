package w;

import java.util.Iterator;
import v.C4510a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends n {
    @Override // w.d
    public final void a(d dVar) {
        C4510a c4510a = (C4510a) this.f38430b;
        int i7 = c4510a.f37894s0;
        e eVar = this.f38436h;
        Iterator it = eVar.f38417l.iterator();
        int i9 = 0;
        int i10 = -1;
        while (it.hasNext()) {
            int i11 = ((e) it.next()).f38414g;
            if (i10 == -1 || i11 < i10) {
                i10 = i11;
            }
            if (i9 < i11) {
                i9 = i11;
            }
        }
        if (i7 == 0 || i7 == 2) {
            eVar.d(i10 + c4510a.f37896u0);
        } else {
            eVar.d(i9 + c4510a.f37896u0);
        }
    }

    @Override // w.n
    public final void d() {
        v.d dVar = this.f38430b;
        if (dVar instanceof C4510a) {
            e eVar = this.f38436h;
            eVar.f38409b = true;
            C4510a c4510a = (C4510a) dVar;
            int i7 = c4510a.f37894s0;
            boolean z3 = c4510a.f37895t0;
            int i9 = 0;
            if (i7 == 0) {
                eVar.f38412e = 4;
                while (i9 < c4510a.f38067r0) {
                    v.d dVar2 = c4510a.f38066q0[i9];
                    if (z3 || dVar2.f37960g0 != 8) {
                        e eVar2 = dVar2.f37953d.f38436h;
                        eVar2.k.add(eVar);
                        eVar.f38417l.add(eVar2);
                    }
                    i9++;
                }
                m(this.f38430b.f37953d.f38436h);
                m(this.f38430b.f37953d.f38437i);
                return;
            }
            if (i7 == 1) {
                eVar.f38412e = 5;
                while (i9 < c4510a.f38067r0) {
                    v.d dVar3 = c4510a.f38066q0[i9];
                    if (z3 || dVar3.f37960g0 != 8) {
                        e eVar3 = dVar3.f37953d.f38437i;
                        eVar3.k.add(eVar);
                        eVar.f38417l.add(eVar3);
                    }
                    i9++;
                }
                m(this.f38430b.f37953d.f38436h);
                m(this.f38430b.f37953d.f38437i);
                return;
            }
            if (i7 == 2) {
                eVar.f38412e = 6;
                while (i9 < c4510a.f38067r0) {
                    v.d dVar4 = c4510a.f38066q0[i9];
                    if (z3 || dVar4.f37960g0 != 8) {
                        e eVar4 = dVar4.f37955e.f38436h;
                        eVar4.k.add(eVar);
                        eVar.f38417l.add(eVar4);
                    }
                    i9++;
                }
                m(this.f38430b.f37955e.f38436h);
                m(this.f38430b.f37955e.f38437i);
                return;
            }
            if (i7 != 3) {
                return;
            }
            eVar.f38412e = 7;
            while (i9 < c4510a.f38067r0) {
                v.d dVar5 = c4510a.f38066q0[i9];
                if (z3 || dVar5.f37960g0 != 8) {
                    e eVar5 = dVar5.f37955e.f38437i;
                    eVar5.k.add(eVar);
                    eVar.f38417l.add(eVar5);
                }
                i9++;
            }
            m(this.f38430b.f37955e.f38436h);
            m(this.f38430b.f37955e.f38437i);
        }
    }

    @Override // w.n
    public final void e() {
        v.d dVar = this.f38430b;
        if (dVar instanceof C4510a) {
            int i7 = ((C4510a) dVar).f37894s0;
            e eVar = this.f38436h;
            if (i7 == 0 || i7 == 1) {
                dVar.f37945Y = eVar.f38414g;
            } else {
                dVar.f37946Z = eVar.f38414g;
            }
        }
    }

    @Override // w.n
    public final void f() {
        this.f38431c = null;
        this.f38436h.c();
    }

    @Override // w.n
    public final boolean k() {
        return false;
    }

    public final void m(e eVar) {
        e eVar2 = this.f38436h;
        eVar2.k.add(eVar);
        eVar.f38417l.add(eVar2);
    }
}
