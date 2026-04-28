package w;

/* JADX INFO: loaded from: classes.dex */
public final class h extends n {
    @Override // w.d
    public final void a(d dVar) {
        e eVar = this.f38436h;
        if (eVar.f38410c && !eVar.j) {
            eVar.d((int) ((((e) eVar.f38417l.get(0)).f38414g * ((v.h) this.f38430b).f38060q0) + 0.5f));
        }
    }

    @Override // w.n
    public final void d() {
        v.d dVar = this.f38430b;
        v.h hVar = (v.h) dVar;
        int i7 = hVar.f38061r0;
        int i9 = hVar.f38062s0;
        int i10 = hVar.f38064u0;
        e eVar = this.f38436h;
        if (i10 == 1) {
            if (i7 != -1) {
                eVar.f38417l.add(dVar.f37940T.f37953d.f38436h);
                this.f38430b.f37940T.f37953d.f38436h.k.add(eVar);
                eVar.f38413f = i7;
            } else if (i9 != -1) {
                eVar.f38417l.add(dVar.f37940T.f37953d.f38437i);
                this.f38430b.f37940T.f37953d.f38437i.k.add(eVar);
                eVar.f38413f = -i9;
            } else {
                eVar.f38409b = true;
                eVar.f38417l.add(dVar.f37940T.f37953d.f38437i);
                this.f38430b.f37940T.f37953d.f38437i.k.add(eVar);
            }
            m(this.f38430b.f37953d.f38436h);
            m(this.f38430b.f37953d.f38437i);
            return;
        }
        if (i7 != -1) {
            eVar.f38417l.add(dVar.f37940T.f37955e.f38436h);
            this.f38430b.f37940T.f37955e.f38436h.k.add(eVar);
            eVar.f38413f = i7;
        } else if (i9 != -1) {
            eVar.f38417l.add(dVar.f37940T.f37955e.f38437i);
            this.f38430b.f37940T.f37955e.f38437i.k.add(eVar);
            eVar.f38413f = -i9;
        } else {
            eVar.f38409b = true;
            eVar.f38417l.add(dVar.f37940T.f37955e.f38437i);
            this.f38430b.f37940T.f37955e.f38437i.k.add(eVar);
        }
        m(this.f38430b.f37955e.f38436h);
        m(this.f38430b.f37955e.f38437i);
    }

    @Override // w.n
    public final void e() {
        v.d dVar = this.f38430b;
        int i7 = ((v.h) dVar).f38064u0;
        e eVar = this.f38436h;
        if (i7 == 1) {
            dVar.f37945Y = eVar.f38414g;
        } else {
            dVar.f37946Z = eVar.f38414g;
        }
    }

    @Override // w.n
    public final void f() {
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
