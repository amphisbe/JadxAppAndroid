package w;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i7, int i9, int i10, int i11, float f5, int i12) {
        int i13 = i9 - i7;
        int i14 = i11 - i10;
        if (i12 != -1) {
            if (i12 == 0) {
                iArr[0] = (int) ((i14 * f5) + 0.5f);
                iArr[1] = i14;
                return;
            } else {
                if (i12 != 1) {
                    return;
                }
                iArr[0] = i13;
                iArr[1] = (int) ((i13 * f5) + 0.5f);
                return;
            }
        }
        int i15 = (int) ((i14 * f5) + 0.5f);
        int i16 = (int) ((i13 / f5) + 0.5f);
        if (i15 <= i13) {
            iArr[0] = i15;
            iArr[1] = i14;
        } else if (i16 <= i14) {
            iArr[0] = i13;
            iArr[1] = i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0267  */
    @Override // w.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(w.d r24) {
        /*
            Method dump skipped, instruction units count: 907
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w.j.a(w.d):void");
    }

    @Override // w.n
    public final void d() {
        v.d dVar;
        v.d dVar2;
        int i7;
        v.d dVar3;
        v.d dVar4;
        int i9;
        v.d dVar5 = this.f38430b;
        boolean z3 = dVar5.f37947a;
        f fVar = this.f38433e;
        if (z3) {
            fVar.d(dVar5.q());
        }
        boolean z7 = fVar.j;
        e eVar = this.f38437i;
        e eVar2 = this.f38436h;
        if (!z7) {
            v.d dVar6 = this.f38430b;
            int i10 = dVar6.f37975p0[0];
            this.f38432d = i10;
            if (i10 != 3) {
                if (i10 == 4 && (dVar4 = dVar6.f37940T) != null && ((i9 = dVar4.f37975p0[0]) == 1 || i9 == 4)) {
                    int iQ = (dVar4.q() - this.f38430b.f37929I.e()) - this.f38430b.f37931K.e();
                    n.b(eVar2, dVar4.f37953d.f38436h, this.f38430b.f37929I.e());
                    n.b(eVar, dVar4.f37953d.f38437i, -this.f38430b.f37931K.e());
                    fVar.d(iQ);
                    return;
                }
                if (i10 == 1) {
                    fVar.d(dVar6.q());
                }
            }
        } else if (this.f38432d == 4 && (dVar2 = (dVar = this.f38430b).f37940T) != null && ((i7 = dVar2.f37975p0[0]) == 1 || i7 == 4)) {
            n.b(eVar2, dVar2.f37953d.f38436h, dVar.f37929I.e());
            n.b(eVar, dVar2.f37953d.f38437i, -this.f38430b.f37931K.e());
            return;
        }
        if (fVar.j) {
            v.d dVar7 = this.f38430b;
            if (dVar7.f37947a) {
                v.c[] cVarArr = dVar7.f37937Q;
                v.c cVar = cVarArr[0];
                v.c cVar2 = cVar.f37918f;
                if (cVar2 != null && cVarArr[1].f37918f != null) {
                    if (dVar7.x()) {
                        eVar2.f38413f = this.f38430b.f37937Q[0].e();
                        eVar.f38413f = -this.f38430b.f37937Q[1].e();
                        return;
                    }
                    e eVarH = n.h(this.f38430b.f37937Q[0]);
                    if (eVarH != null) {
                        n.b(eVar2, eVarH, this.f38430b.f37937Q[0].e());
                    }
                    e eVarH2 = n.h(this.f38430b.f37937Q[1]);
                    if (eVarH2 != null) {
                        n.b(eVar, eVarH2, -this.f38430b.f37937Q[1].e());
                    }
                    eVar2.f38409b = true;
                    eVar.f38409b = true;
                    return;
                }
                if (cVar2 != null) {
                    e eVarH3 = n.h(cVar);
                    if (eVarH3 != null) {
                        n.b(eVar2, eVarH3, this.f38430b.f37937Q[0].e());
                        n.b(eVar, eVar2, fVar.f38414g);
                        return;
                    }
                    return;
                }
                v.c cVar3 = cVarArr[1];
                if (cVar3.f37918f != null) {
                    e eVarH4 = n.h(cVar3);
                    if (eVarH4 != null) {
                        n.b(eVar, eVarH4, -this.f38430b.f37937Q[1].e());
                        n.b(eVar2, eVar, -fVar.f38414g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof v.i) || dVar7.f37940T == null || dVar7.i(7).f37918f != null) {
                    return;
                }
                v.d dVar8 = this.f38430b;
                n.b(eVar2, dVar8.f37940T.f37953d.f38436h, dVar8.r());
                n.b(eVar, eVar2, fVar.f38414g);
                return;
            }
        }
        if (this.f38432d == 3) {
            v.d dVar9 = this.f38430b;
            int i11 = dVar9.f37977r;
            if (i11 == 2) {
                v.d dVar10 = dVar9.f37940T;
                if (dVar10 != null) {
                    f fVar2 = dVar10.f37955e.f38433e;
                    fVar.f38417l.add(fVar2);
                    fVar2.k.add(fVar);
                    fVar.f38409b = true;
                    fVar.k.add(eVar2);
                    fVar.k.add(eVar);
                }
            } else if (i11 == 3) {
                if (dVar9.f37978s == 3) {
                    eVar2.f38408a = this;
                    eVar.f38408a = this;
                    l lVar = dVar9.f37955e;
                    lVar.f38436h.f38408a = this;
                    lVar.f38437i.f38408a = this;
                    fVar.f38408a = this;
                    if (dVar9.y()) {
                        fVar.f38417l.add(this.f38430b.f37955e.f38433e);
                        this.f38430b.f37955e.f38433e.k.add(fVar);
                        l lVar2 = this.f38430b.f37955e;
                        lVar2.f38433e.f38408a = this;
                        fVar.f38417l.add(lVar2.f38436h);
                        fVar.f38417l.add(this.f38430b.f37955e.f38437i);
                        this.f38430b.f37955e.f38436h.k.add(fVar);
                        this.f38430b.f37955e.f38437i.k.add(fVar);
                    } else if (this.f38430b.x()) {
                        this.f38430b.f37955e.f38433e.f38417l.add(fVar);
                        fVar.k.add(this.f38430b.f37955e.f38433e);
                    } else {
                        this.f38430b.f37955e.f38433e.f38417l.add(fVar);
                    }
                } else {
                    f fVar3 = dVar9.f37955e.f38433e;
                    fVar.f38417l.add(fVar3);
                    fVar3.k.add(fVar);
                    this.f38430b.f37955e.f38436h.k.add(fVar);
                    this.f38430b.f37955e.f38437i.k.add(fVar);
                    fVar.f38409b = true;
                    fVar.k.add(eVar2);
                    fVar.k.add(eVar);
                    eVar2.f38417l.add(fVar);
                    eVar.f38417l.add(fVar);
                }
            }
        }
        v.d dVar11 = this.f38430b;
        v.c[] cVarArr2 = dVar11.f37937Q;
        v.c cVar4 = cVarArr2[0];
        v.c cVar5 = cVar4.f37918f;
        if (cVar5 != null && cVarArr2[1].f37918f != null) {
            if (dVar11.x()) {
                eVar2.f38413f = this.f38430b.f37937Q[0].e();
                eVar.f38413f = -this.f38430b.f37937Q[1].e();
                return;
            }
            e eVarH5 = n.h(this.f38430b.f37937Q[0]);
            e eVarH6 = n.h(this.f38430b.f37937Q[1]);
            if (eVarH5 != null) {
                eVarH5.b(this);
            }
            if (eVarH6 != null) {
                eVarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (cVar5 != null) {
            e eVarH7 = n.h(cVar4);
            if (eVarH7 != null) {
                n.b(eVar2, eVarH7, this.f38430b.f37937Q[0].e());
                c(eVar, eVar2, 1, fVar);
                return;
            }
            return;
        }
        v.c cVar6 = cVarArr2[1];
        if (cVar6.f37918f != null) {
            e eVarH8 = n.h(cVar6);
            if (eVarH8 != null) {
                n.b(eVar, eVarH8, -this.f38430b.f37937Q[1].e());
                c(eVar2, eVar, -1, fVar);
                return;
            }
            return;
        }
        if ((dVar11 instanceof v.i) || (dVar3 = dVar11.f37940T) == null) {
            return;
        }
        n.b(eVar2, dVar3.f37953d.f38436h, dVar11.r());
        c(eVar, eVar2, 1, fVar);
    }

    @Override // w.n
    public final void e() {
        e eVar = this.f38436h;
        if (eVar.j) {
            this.f38430b.f37945Y = eVar.f38414g;
        }
    }

    @Override // w.n
    public final void f() {
        this.f38431c = null;
        this.f38436h.c();
        this.f38437i.c();
        this.f38433e.c();
        this.f38435g = false;
    }

    @Override // w.n
    public final boolean k() {
        return this.f38432d != 3 || this.f38430b.f37977r == 0;
    }

    public final void n() {
        this.f38435g = false;
        e eVar = this.f38436h;
        eVar.c();
        eVar.j = false;
        e eVar2 = this.f38437i;
        eVar2.c();
        eVar2.j = false;
        this.f38433e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f38430b.f37962h0;
    }
}
