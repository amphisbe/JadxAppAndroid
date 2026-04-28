package w;

import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class l extends n {
    public e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C4547a f38422l;

    @Override // w.d
    public final void a(d dVar) {
        float f5;
        float f10;
        float f11;
        int i7;
        if (AbstractC4428f.d(this.j) == 3) {
            v.d dVar2 = this.f38430b;
            l(dVar2.f37930J, dVar2.f37932L, 1);
            return;
        }
        f fVar = this.f38433e;
        if (fVar.f38410c && !fVar.j && this.f38432d == 3) {
            v.d dVar3 = this.f38430b;
            int i9 = dVar3.f37978s;
            if (i9 == 2) {
                v.d dVar4 = dVar3.f37940T;
                if (dVar4 != null) {
                    if (dVar4.f37955e.f38433e.j) {
                        fVar.d((int) ((r5.f38414g * dVar3.f37985z) + 0.5f));
                    }
                }
            } else if (i9 == 3) {
                f fVar2 = dVar3.f37953d.f38433e;
                if (fVar2.j) {
                    int i10 = dVar3.f37944X;
                    if (i10 == -1) {
                        f5 = fVar2.f38414g;
                        f10 = dVar3.f37943W;
                    } else if (i10 == 0) {
                        f11 = fVar2.f38414g * dVar3.f37943W;
                        i7 = (int) (f11 + 0.5f);
                        fVar.d(i7);
                    } else if (i10 != 1) {
                        i7 = 0;
                        fVar.d(i7);
                    } else {
                        f5 = fVar2.f38414g;
                        f10 = dVar3.f37943W;
                    }
                    f11 = f5 / f10;
                    i7 = (int) (f11 + 0.5f);
                    fVar.d(i7);
                }
            }
        }
        e eVar = this.f38436h;
        if (eVar.f38410c) {
            e eVar2 = this.f38437i;
            if (eVar2.f38410c) {
                if (eVar.j && eVar2.j && fVar.j) {
                    return;
                }
                if (!fVar.j && this.f38432d == 3) {
                    v.d dVar5 = this.f38430b;
                    if (dVar5.f37977r == 0 && !dVar5.y()) {
                        e eVar3 = (e) eVar.f38417l.get(0);
                        e eVar4 = (e) eVar2.f38417l.get(0);
                        int i11 = eVar3.f38414g + eVar.f38413f;
                        int i12 = eVar4.f38414g + eVar2.f38413f;
                        eVar.d(i11);
                        eVar2.d(i12);
                        fVar.d(i12 - i11);
                        return;
                    }
                }
                if (!fVar.j && this.f38432d == 3 && this.f38429a == 1 && eVar.f38417l.size() > 0 && eVar2.f38417l.size() > 0) {
                    e eVar5 = (e) eVar.f38417l.get(0);
                    int i13 = (((e) eVar2.f38417l.get(0)).f38414g + eVar2.f38413f) - (eVar5.f38414g + eVar.f38413f);
                    int i14 = fVar.f38418m;
                    if (i13 < i14) {
                        fVar.d(i13);
                    } else {
                        fVar.d(i14);
                    }
                }
                if (fVar.j && eVar.f38417l.size() > 0 && eVar2.f38417l.size() > 0) {
                    e eVar6 = (e) eVar.f38417l.get(0);
                    e eVar7 = (e) eVar2.f38417l.get(0);
                    int i15 = eVar6.f38414g;
                    int i16 = eVar.f38413f + i15;
                    int i17 = eVar7.f38414g;
                    int i18 = eVar2.f38413f + i17;
                    float f12 = this.f38430b.f37956e0;
                    if (eVar6 == eVar7) {
                        f12 = 0.5f;
                    } else {
                        i15 = i16;
                        i17 = i18;
                    }
                    eVar.d((int) ((((i17 - i15) - fVar.f38414g) * f12) + i15 + 0.5f));
                    eVar2.d(eVar.f38414g + fVar.f38414g);
                }
            }
        }
    }

    @Override // w.n
    public final void d() {
        v.d dVar;
        v.d dVar2;
        v.d dVar3;
        v.d dVar4;
        v.d dVar5 = this.f38430b;
        boolean z3 = dVar5.f37947a;
        f fVar = this.f38433e;
        if (z3) {
            fVar.d(dVar5.k());
        }
        boolean z7 = fVar.j;
        e eVar = this.f38437i;
        e eVar2 = this.f38436h;
        if (!z7) {
            v.d dVar6 = this.f38430b;
            this.f38432d = dVar6.f37975p0[1];
            if (dVar6.f37926E) {
                this.f38422l = new C4547a(this);
            }
            int i7 = this.f38432d;
            if (i7 != 3) {
                if (i7 == 4 && (dVar4 = this.f38430b.f37940T) != null && dVar4.f37975p0[1] == 1) {
                    int iK = (dVar4.k() - this.f38430b.f37930J.e()) - this.f38430b.f37932L.e();
                    n.b(eVar2, dVar4.f37955e.f38436h, this.f38430b.f37930J.e());
                    n.b(eVar, dVar4.f37955e.f38437i, -this.f38430b.f37932L.e());
                    fVar.d(iK);
                    return;
                }
                if (i7 == 1) {
                    fVar.d(this.f38430b.k());
                }
            }
        } else if (this.f38432d == 4 && (dVar2 = (dVar = this.f38430b).f37940T) != null && dVar2.f37975p0[1] == 1) {
            n.b(eVar2, dVar2.f37955e.f38436h, dVar.f37930J.e());
            n.b(eVar, dVar2.f37955e.f38437i, -this.f38430b.f37932L.e());
            return;
        }
        boolean z10 = fVar.j;
        e eVar3 = this.k;
        if (z10) {
            v.d dVar7 = this.f38430b;
            if (dVar7.f37947a) {
                v.c[] cVarArr = dVar7.f37937Q;
                v.c cVar = cVarArr[2];
                v.c cVar2 = cVar.f37918f;
                if (cVar2 != null && cVarArr[3].f37918f != null) {
                    if (dVar7.y()) {
                        eVar2.f38413f = this.f38430b.f37937Q[2].e();
                        eVar.f38413f = -this.f38430b.f37937Q[3].e();
                    } else {
                        e eVarH = n.h(this.f38430b.f37937Q[2]);
                        if (eVarH != null) {
                            n.b(eVar2, eVarH, this.f38430b.f37937Q[2].e());
                        }
                        e eVarH2 = n.h(this.f38430b.f37937Q[3]);
                        if (eVarH2 != null) {
                            n.b(eVar, eVarH2, -this.f38430b.f37937Q[3].e());
                        }
                        eVar2.f38409b = true;
                        eVar.f38409b = true;
                    }
                    v.d dVar8 = this.f38430b;
                    if (dVar8.f37926E) {
                        n.b(eVar3, eVar2, dVar8.f37948a0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    e eVarH3 = n.h(cVar);
                    if (eVarH3 != null) {
                        n.b(eVar2, eVarH3, this.f38430b.f37937Q[2].e());
                        n.b(eVar, eVar2, fVar.f38414g);
                        v.d dVar9 = this.f38430b;
                        if (dVar9.f37926E) {
                            n.b(eVar3, eVar2, dVar9.f37948a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                v.c cVar3 = cVarArr[3];
                if (cVar3.f37918f != null) {
                    e eVarH4 = n.h(cVar3);
                    if (eVarH4 != null) {
                        n.b(eVar, eVarH4, -this.f38430b.f37937Q[3].e());
                        n.b(eVar2, eVar, -fVar.f38414g);
                    }
                    v.d dVar10 = this.f38430b;
                    if (dVar10.f37926E) {
                        n.b(eVar3, eVar2, dVar10.f37948a0);
                        return;
                    }
                    return;
                }
                v.c cVar4 = cVarArr[4];
                if (cVar4.f37918f != null) {
                    e eVarH5 = n.h(cVar4);
                    if (eVarH5 != null) {
                        n.b(eVar3, eVarH5, 0);
                        n.b(eVar2, eVar3, -this.f38430b.f37948a0);
                        n.b(eVar, eVar2, fVar.f38414g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof v.i) || dVar7.f37940T == null || dVar7.i(7).f37918f != null) {
                    return;
                }
                v.d dVar11 = this.f38430b;
                n.b(eVar2, dVar11.f37940T.f37955e.f38436h, dVar11.s());
                n.b(eVar, eVar2, fVar.f38414g);
                v.d dVar12 = this.f38430b;
                if (dVar12.f37926E) {
                    n.b(eVar3, eVar2, dVar12.f37948a0);
                    return;
                }
                return;
            }
        }
        if (z10 || this.f38432d != 3) {
            fVar.b(this);
        } else {
            v.d dVar13 = this.f38430b;
            int i9 = dVar13.f37978s;
            if (i9 == 2) {
                v.d dVar14 = dVar13.f37940T;
                if (dVar14 != null) {
                    f fVar2 = dVar14.f37955e.f38433e;
                    fVar.f38417l.add(fVar2);
                    fVar2.k.add(fVar);
                    fVar.f38409b = true;
                    fVar.k.add(eVar2);
                    fVar.k.add(eVar);
                }
            } else if (i9 == 3 && !dVar13.y()) {
                v.d dVar15 = this.f38430b;
                if (dVar15.f37977r != 3) {
                    f fVar3 = dVar15.f37953d.f38433e;
                    fVar.f38417l.add(fVar3);
                    fVar3.k.add(fVar);
                    fVar.f38409b = true;
                    fVar.k.add(eVar2);
                    fVar.k.add(eVar);
                }
            }
        }
        v.d dVar16 = this.f38430b;
        v.c[] cVarArr2 = dVar16.f37937Q;
        v.c cVar5 = cVarArr2[2];
        v.c cVar6 = cVar5.f37918f;
        if (cVar6 != null && cVarArr2[3].f37918f != null) {
            if (dVar16.y()) {
                eVar2.f38413f = this.f38430b.f37937Q[2].e();
                eVar.f38413f = -this.f38430b.f37937Q[3].e();
            } else {
                e eVarH6 = n.h(this.f38430b.f37937Q[2]);
                e eVarH7 = n.h(this.f38430b.f37937Q[3]);
                if (eVarH6 != null) {
                    eVarH6.b(this);
                }
                if (eVarH7 != null) {
                    eVarH7.b(this);
                }
                this.j = 4;
            }
            if (this.f38430b.f37926E) {
                c(eVar3, eVar2, 1, this.f38422l);
            }
        } else if (cVar6 != null) {
            e eVarH8 = n.h(cVar5);
            if (eVarH8 != null) {
                n.b(eVar2, eVarH8, this.f38430b.f37937Q[2].e());
                c(eVar, eVar2, 1, fVar);
                if (this.f38430b.f37926E) {
                    c(eVar3, eVar2, 1, this.f38422l);
                }
                if (this.f38432d == 3) {
                    v.d dVar17 = this.f38430b;
                    if (dVar17.f37943W > 0.0f) {
                        j jVar = dVar17.f37953d;
                        if (jVar.f38432d == 3) {
                            jVar.f38433e.k.add(fVar);
                            fVar.f38417l.add(this.f38430b.f37953d.f38433e);
                            fVar.f38408a = this;
                        }
                    }
                }
            }
        } else {
            v.c cVar7 = cVarArr2[3];
            if (cVar7.f37918f != null) {
                e eVarH9 = n.h(cVar7);
                if (eVarH9 != null) {
                    n.b(eVar, eVarH9, -this.f38430b.f37937Q[3].e());
                    c(eVar2, eVar, -1, fVar);
                    if (this.f38430b.f37926E) {
                        c(eVar3, eVar2, 1, this.f38422l);
                    }
                }
            } else {
                v.c cVar8 = cVarArr2[4];
                if (cVar8.f37918f != null) {
                    e eVarH10 = n.h(cVar8);
                    if (eVarH10 != null) {
                        n.b(eVar3, eVarH10, 0);
                        c(eVar2, eVar3, -1, this.f38422l);
                        c(eVar, eVar2, 1, fVar);
                    }
                } else if (!(dVar16 instanceof v.i) && (dVar3 = dVar16.f37940T) != null) {
                    n.b(eVar2, dVar3.f37955e.f38436h, dVar16.s());
                    c(eVar, eVar2, 1, fVar);
                    if (this.f38430b.f37926E) {
                        c(eVar3, eVar2, 1, this.f38422l);
                    }
                    if (this.f38432d == 3) {
                        v.d dVar18 = this.f38430b;
                        if (dVar18.f37943W > 0.0f) {
                            j jVar2 = dVar18.f37953d;
                            if (jVar2.f38432d == 3) {
                                jVar2.f38433e.k.add(fVar);
                                fVar.f38417l.add(this.f38430b.f37953d.f38433e);
                                fVar.f38408a = this;
                            }
                        }
                    }
                }
            }
        }
        if (fVar.f38417l.size() == 0) {
            fVar.f38410c = true;
        }
    }

    @Override // w.n
    public final void e() {
        e eVar = this.f38436h;
        if (eVar.j) {
            this.f38430b.f37946Z = eVar.f38414g;
        }
    }

    @Override // w.n
    public final void f() {
        this.f38431c = null;
        this.f38436h.c();
        this.f38437i.c();
        this.k.c();
        this.f38433e.c();
        this.f38435g = false;
    }

    @Override // w.n
    public final boolean k() {
        return this.f38432d != 3 || this.f38430b.f37978s == 0;
    }

    public final void m() {
        this.f38435g = false;
        e eVar = this.f38436h;
        eVar.c();
        eVar.j = false;
        e eVar2 = this.f38437i;
        eVar2.c();
        eVar2.j = false;
        e eVar3 = this.k;
        eVar3.c();
        eVar3.j = false;
        this.f38433e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f38430b.f37962h0;
    }
}
