package v;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38008a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f38011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f38012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f38013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f38014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38016i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f38022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f38023r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f38009b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38010c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f38017l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38018m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f38019n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f38020o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f38021p = 0;

    public f(g gVar, int i7, c cVar, c cVar2, c cVar3, c cVar4, int i9) {
        this.f38023r = gVar;
        this.f38015h = 0;
        this.f38016i = 0;
        this.j = 0;
        this.k = 0;
        this.f38022q = 0;
        this.f38008a = i7;
        this.f38011d = cVar;
        this.f38012e = cVar2;
        this.f38013f = cVar3;
        this.f38014g = cVar4;
        this.f38015h = gVar.f38056w0;
        this.f38016i = gVar.f38052s0;
        this.j = gVar.f38057x0;
        this.k = gVar.f38053t0;
        this.f38022q = i9;
    }

    public final void a(d dVar) {
        int i7 = this.f38008a;
        g gVar = this.f38023r;
        if (i7 == 0) {
            int iU = gVar.U(dVar, this.f38022q);
            if (dVar.f37975p0[0] == 3) {
                this.f38021p++;
                iU = 0;
            }
            this.f38017l = iU + (dVar.f37960g0 != 8 ? gVar.f38039P0 : 0) + this.f38017l;
            int iT = gVar.T(dVar, this.f38022q);
            if (this.f38009b == null || this.f38010c < iT) {
                this.f38009b = dVar;
                this.f38010c = iT;
                this.f38018m = iT;
            }
        } else {
            int iU2 = gVar.U(dVar, this.f38022q);
            int iT2 = gVar.T(dVar, this.f38022q);
            if (dVar.f37975p0[1] == 3) {
                this.f38021p++;
                iT2 = 0;
            }
            this.f38018m = iT2 + (dVar.f37960g0 != 8 ? gVar.f38040Q0 : 0) + this.f38018m;
            if (this.f38009b == null || this.f38010c < iU2) {
                this.f38009b = dVar;
                this.f38010c = iU2;
                this.f38017l = iU2;
            }
        }
        this.f38020o++;
    }

    public final void b(int i7, boolean z3, boolean z7) {
        g gVar;
        int i9;
        int i10;
        int i11;
        d dVar;
        int i12;
        char c5;
        int i13;
        float f5;
        float f10;
        int i14;
        float f11;
        int i15;
        int i16 = this.f38020o;
        int i17 = 0;
        while (true) {
            gVar = this.f38023r;
            if (i17 >= i16 || (i15 = this.f38019n + i17) >= gVar.f38051b1) {
                break;
            }
            d dVar2 = gVar.f38050a1[i15];
            if (dVar2 != null) {
                dVar2.D();
            }
            i17++;
        }
        if (i16 == 0 || this.f38009b == null) {
            return;
        }
        boolean z10 = z7 && i7 == 0;
        int i18 = -1;
        int i19 = -1;
        for (int i20 = 0; i20 < i16; i20++) {
            int i21 = this.f38019n + (z3 ? (i16 - 1) - i20 : i20);
            if (i21 >= gVar.f38051b1) {
                break;
            }
            d dVar3 = gVar.f38050a1[i21];
            if (dVar3 != null && dVar3.f37960g0 == 0) {
                if (i18 == -1) {
                    i18 = i20;
                }
                i19 = i20;
            }
        }
        if (this.f38008a != 0) {
            d dVar4 = this.f38009b;
            dVar4.f37964i0 = gVar.f38027D0;
            int i22 = this.f38015h;
            if (i7 > 0) {
                i22 += gVar.f38039P0;
            }
            c cVar = dVar4.f37929I;
            c cVar2 = dVar4.f37931K;
            if (z3) {
                cVar2.a(this.f38013f, i22);
                if (z7) {
                    cVar.a(this.f38011d, this.j);
                }
                if (i7 > 0) {
                    this.f38013f.f37916d.f37929I.a(cVar2, 0);
                }
            } else {
                cVar.a(this.f38011d, i22);
                if (z7) {
                    cVar2.a(this.f38013f, this.j);
                }
                if (i7 > 0) {
                    this.f38011d.f37916d.f37931K.a(cVar, 0);
                }
            }
            d dVar5 = null;
            for (int i23 = 0; i23 < i16; i23++) {
                int i24 = this.f38019n + i23;
                if (i24 >= gVar.f38051b1) {
                    return;
                }
                d dVar6 = gVar.f38050a1[i24];
                if (dVar6 != null) {
                    c cVar3 = dVar6.f37930J;
                    if (i23 == 0) {
                        dVar6.f(cVar3, this.f38012e, this.f38016i);
                        int i25 = gVar.f38028E0;
                        float f12 = gVar.f38034K0;
                        if (this.f38019n == 0) {
                            i11 = gVar.f38030G0;
                            i9 = i25;
                            i10 = -1;
                            if (i11 != -1) {
                                f12 = gVar.f38036M0;
                            }
                            dVar6.f37965j0 = i11;
                            dVar6.f37956e0 = f12;
                        } else {
                            i9 = i25;
                            i10 = -1;
                        }
                        if (!z7 || (i11 = gVar.f38032I0) == i10) {
                            i11 = i9;
                        } else {
                            f12 = gVar.f38038O0;
                        }
                        dVar6.f37965j0 = i11;
                        dVar6.f37956e0 = f12;
                    }
                    if (i23 == i16 - 1) {
                        dVar6.f(dVar6.f37932L, this.f38014g, this.k);
                    }
                    if (dVar5 != null) {
                        int i26 = gVar.f38040Q0;
                        c cVar4 = dVar5.f37932L;
                        cVar3.a(cVar4, i26);
                        if (i23 == i18) {
                            int i27 = this.f38016i;
                            if (cVar3.h()) {
                                cVar3.f37920h = i27;
                            }
                        }
                        cVar4.a(cVar3, 0);
                        if (i23 == i19 + 1) {
                            int i28 = this.k;
                            if (cVar4.h()) {
                                cVar4.f37920h = i28;
                            }
                        }
                    }
                    if (dVar6 != dVar4) {
                        c cVar5 = dVar6.f37931K;
                        c cVar6 = dVar6.f37929I;
                        if (z3) {
                            int i29 = gVar.f38041R0;
                            if (i29 == 0) {
                                cVar5.a(cVar2, 0);
                            } else if (i29 == 1) {
                                cVar6.a(cVar, 0);
                            } else if (i29 == 2) {
                                cVar6.a(cVar, 0);
                                cVar5.a(cVar2, 0);
                            }
                            dVar5 = dVar6;
                        } else {
                            int i30 = gVar.f38041R0;
                            if (i30 == 0) {
                                cVar6.a(cVar, 0);
                            } else if (i30 == 1) {
                                cVar5.a(cVar2, 0);
                            } else if (i30 == 2) {
                                if (z10) {
                                    cVar6.a(this.f38011d, this.f38015h);
                                    cVar5.a(this.f38013f, this.j);
                                } else {
                                    cVar6.a(cVar, 0);
                                    cVar5.a(cVar2, 0);
                                }
                            }
                            dVar5 = dVar6;
                        }
                    } else {
                        dVar5 = dVar6;
                    }
                }
            }
            return;
        }
        d dVar7 = this.f38009b;
        dVar7.f37965j0 = gVar.f38028E0;
        int i31 = this.f38016i;
        if (i7 > 0) {
            i31 += gVar.f38040Q0;
        }
        c cVar7 = this.f38012e;
        c cVar8 = dVar7.f37930J;
        cVar8.a(cVar7, i31);
        c cVar9 = dVar7.f37932L;
        if (z7) {
            cVar9.a(this.f38014g, this.k);
        }
        if (i7 > 0) {
            this.f38012e.f37916d.f37932L.a(cVar8, 0);
        }
        if (gVar.f38042S0 != 3 || dVar7.f37926E) {
            dVar = dVar7;
        } else {
            for (int i32 = 0; i32 < i16; i32++) {
                int i33 = this.f38019n + (z3 ? (i16 - 1) - i32 : i32);
                if (i33 >= gVar.f38051b1) {
                    break;
                }
                dVar = gVar.f38050a1[i33];
                if (dVar.f37926E) {
                    break;
                }
            }
            dVar = dVar7;
        }
        int i34 = 0;
        d dVar8 = null;
        while (i34 < i16) {
            int i35 = z3 ? (i16 - 1) - i34 : i34;
            int i36 = this.f38019n + i35;
            if (i36 >= gVar.f38051b1) {
                return;
            }
            d dVar9 = gVar.f38050a1[i36];
            if (dVar9 == null) {
                i12 = i16;
                c5 = 3;
            } else {
                c cVar10 = dVar9.f37929I;
                if (i34 == 0) {
                    dVar9.f(cVar10, this.f38011d, this.f38015h);
                }
                if (i35 == 0) {
                    int i37 = gVar.f38027D0;
                    if (z3) {
                        i13 = i37;
                        f5 = 1.0f - gVar.f38033J0;
                    } else {
                        i13 = i37;
                        f5 = gVar.f38033J0;
                    }
                    if (this.f38019n == 0) {
                        int i38 = gVar.f38029F0;
                        f10 = f5;
                        if (i38 != -1) {
                            f11 = z3 ? 1.0f - gVar.f38035L0 : gVar.f38035L0;
                            i14 = i38;
                        }
                        dVar9.f37964i0 = i14;
                        dVar9.f37954d0 = f11;
                    } else {
                        f10 = f5;
                    }
                    if (!z7 || (i14 = gVar.f38031H0) == -1) {
                        i14 = i13;
                        f11 = f10;
                    } else {
                        f11 = z3 ? 1.0f - gVar.f38037N0 : gVar.f38037N0;
                    }
                    dVar9.f37964i0 = i14;
                    dVar9.f37954d0 = f11;
                }
                if (i34 == i16 - 1) {
                    i12 = i16;
                    dVar9.f(dVar9.f37931K, this.f38013f, this.j);
                } else {
                    i12 = i16;
                }
                if (dVar8 != null) {
                    int i39 = gVar.f38039P0;
                    c cVar11 = dVar8.f37931K;
                    cVar10.a(cVar11, i39);
                    if (i34 == i18) {
                        int i40 = this.f38015h;
                        if (cVar10.h()) {
                            cVar10.f37920h = i40;
                        }
                    }
                    cVar11.a(cVar10, 0);
                    if (i34 == i19 + 1) {
                        int i41 = this.j;
                        if (cVar11.h()) {
                            cVar11.f37920h = i41;
                        }
                    }
                }
                if (dVar9 != dVar7) {
                    int i42 = gVar.f38042S0;
                    c5 = 3;
                    if (i42 == 3 && dVar.f37926E && dVar9 != dVar && dVar9.f37926E) {
                        dVar9.f37933M.a(dVar.f37933M, 0);
                    } else {
                        c cVar12 = dVar9.f37930J;
                        if (i42 != 0) {
                            c cVar13 = dVar9.f37932L;
                            if (i42 == 1) {
                                cVar13.a(cVar9, 0);
                            } else if (z10) {
                                cVar12.a(this.f38012e, this.f38016i);
                                cVar13.a(this.f38014g, this.k);
                            } else {
                                cVar12.a(cVar8, 0);
                                cVar13.a(cVar9, 0);
                            }
                        } else {
                            cVar12.a(cVar8, 0);
                        }
                    }
                } else {
                    c5 = 3;
                }
                dVar8 = dVar9;
            }
            i34++;
            i16 = i12;
        }
    }

    public final int c() {
        return this.f38008a == 1 ? this.f38018m - this.f38023r.f38040Q0 : this.f38018m;
    }

    public final int d() {
        return this.f38008a == 0 ? this.f38017l - this.f38023r.f38039P0 : this.f38017l;
    }

    public final void e(int i7) {
        g gVar;
        int i9;
        int i10 = this.f38021p;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f38020o;
        int i12 = i7 / i10;
        int i13 = 0;
        while (true) {
            gVar = this.f38023r;
            if (i13 >= i11 || (i9 = this.f38019n + i13) >= gVar.f38051b1) {
                break;
            }
            d dVar = gVar.f38050a1[i9];
            if (this.f38008a == 0) {
                if (dVar != null) {
                    int[] iArr = dVar.f37975p0;
                    if (iArr[0] == 3 && dVar.f37977r == 0) {
                        gVar.V(1, i12, iArr[1], dVar.k(), dVar);
                    }
                }
            } else if (dVar != null) {
                int[] iArr2 = dVar.f37975p0;
                if (iArr2[1] == 3 && dVar.f37978s == 0) {
                    gVar.V(iArr2[0], dVar.q(), 1, i12, dVar);
                }
            }
            i13++;
        }
        this.f38017l = 0;
        this.f38018m = 0;
        this.f38009b = null;
        this.f38010c = 0;
        int i14 = this.f38020o;
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = this.f38019n + i15;
            if (i16 >= gVar.f38051b1) {
                return;
            }
            d dVar2 = gVar.f38050a1[i16];
            if (this.f38008a == 0) {
                int iQ = dVar2.q();
                int i17 = gVar.f38039P0;
                if (dVar2.f37960g0 == 8) {
                    i17 = 0;
                }
                this.f38017l = iQ + i17 + this.f38017l;
                int iT = gVar.T(dVar2, this.f38022q);
                if (this.f38009b == null || this.f38010c < iT) {
                    this.f38009b = dVar2;
                    this.f38010c = iT;
                    this.f38018m = iT;
                }
            } else {
                int iU = gVar.U(dVar2, this.f38022q);
                int iT2 = gVar.T(dVar2, this.f38022q);
                int i18 = gVar.f38040Q0;
                if (dVar2.f37960g0 == 8) {
                    i18 = 0;
                }
                this.f38018m = iT2 + i18 + this.f38018m;
                if (this.f38009b == null || this.f38010c < iU) {
                    this.f38009b = dVar2;
                    this.f38010c = iU;
                    this.f38017l = iU;
                }
            }
        }
    }

    public final void f(int i7, c cVar, c cVar2, c cVar3, c cVar4, int i9, int i10, int i11, int i12, int i13) {
        this.f38008a = i7;
        this.f38011d = cVar;
        this.f38012e = cVar2;
        this.f38013f = cVar3;
        this.f38014g = cVar4;
        this.f38015h = i9;
        this.f38016i = i10;
        this.j = i11;
        this.k = i12;
        this.f38022q = i13;
    }
}
