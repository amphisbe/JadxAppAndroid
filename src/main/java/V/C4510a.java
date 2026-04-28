package v;

import m.AbstractC3879d;
import t.AbstractC4428f;
import t.C4424b;
import t.C4425c;
import t.C4429g;

/* JADX INFO: renamed from: v.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4510a extends i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f37894s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f37895t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f37896u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f37897v0;

    @Override // v.d
    public final boolean A() {
        return this.f37897v0;
    }

    @Override // v.d
    public final boolean B() {
        return this.f37897v0;
    }

    public final boolean T() {
        int i7;
        int i9;
        int i10;
        boolean z3 = true;
        int i11 = 0;
        while (true) {
            i7 = this.f38067r0;
            if (i11 >= i7) {
                break;
            }
            d dVar = this.f38066q0[i11];
            if ((this.f37895t0 || dVar.c()) && ((((i9 = this.f37894s0) == 0 || i9 == 1) && !dVar.A()) || (((i10 = this.f37894s0) == 2 || i10 == 3) && !dVar.B()))) {
                z3 = false;
            }
            i11++;
        }
        if (!z3 || i7 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z7 = false;
        for (int i12 = 0; i12 < this.f38067r0; i12++) {
            d dVar2 = this.f38066q0[i12];
            if (this.f37895t0 || dVar2.c()) {
                if (!z7) {
                    int i13 = this.f37894s0;
                    if (i13 == 0) {
                        iMax = dVar2.i(2).d();
                    } else if (i13 == 1) {
                        iMax = dVar2.i(4).d();
                    } else if (i13 == 2) {
                        iMax = dVar2.i(3).d();
                    } else if (i13 == 3) {
                        iMax = dVar2.i(5).d();
                    }
                    z7 = true;
                }
                int i14 = this.f37894s0;
                if (i14 == 0) {
                    iMax = Math.min(iMax, dVar2.i(2).d());
                } else if (i14 == 1) {
                    iMax = Math.max(iMax, dVar2.i(4).d());
                } else if (i14 == 2) {
                    iMax = Math.min(iMax, dVar2.i(3).d());
                } else if (i14 == 3) {
                    iMax = Math.max(iMax, dVar2.i(5).d());
                }
            }
        }
        int i15 = iMax + this.f37896u0;
        int i16 = this.f37894s0;
        if (i16 == 0 || i16 == 1) {
            J(i15, i15);
        } else {
            K(i15, i15);
        }
        this.f37897v0 = true;
        return true;
    }

    public final int U() {
        int i7 = this.f37894s0;
        if (i7 == 0 || i7 == 1) {
            return 0;
        }
        return (i7 == 2 || i7 == 3) ? 1 : -1;
    }

    @Override // v.d
    public final void b(C4425c c4425c, boolean z3) {
        boolean z7;
        int i7;
        int i9;
        c[] cVarArr = this.f37937Q;
        c cVar = this.f37929I;
        cVarArr[0] = cVar;
        c cVar2 = this.f37930J;
        int i10 = 2;
        cVarArr[2] = cVar2;
        c cVar3 = this.f37931K;
        cVarArr[1] = cVar3;
        c cVar4 = this.f37932L;
        cVarArr[3] = cVar4;
        for (c cVar5 : cVarArr) {
            cVar5.f37921i = c4425c.k(cVar5);
        }
        int i11 = this.f37894s0;
        if (i11 < 0 || i11 >= 4) {
            return;
        }
        c cVar6 = cVarArr[i11];
        if (!this.f37897v0) {
            T();
        }
        if (this.f37897v0) {
            this.f37897v0 = false;
            int i12 = this.f37894s0;
            if (i12 == 0 || i12 == 1) {
                c4425c.d(cVar.f37921i, this.f37945Y);
                c4425c.d(cVar3.f37921i, this.f37945Y);
                return;
            } else {
                if (i12 == 2 || i12 == 3) {
                    c4425c.d(cVar2.f37921i, this.f37946Z);
                    c4425c.d(cVar4.f37921i, this.f37946Z);
                    return;
                }
                return;
            }
        }
        for (int i13 = 0; i13 < this.f38067r0; i13++) {
            d dVar = this.f38066q0[i13];
            if ((this.f37895t0 || dVar.c()) && ((((i9 = this.f37894s0) == 0 || i9 == 1) && dVar.f37975p0[0] == 3 && dVar.f37929I.f37918f != null && dVar.f37931K.f37918f != null) || ((i9 == 2 || i9 == 3) && dVar.f37975p0[1] == 3 && dVar.f37930J.f37918f != null && dVar.f37932L.f37918f != null))) {
                z7 = true;
                break;
            }
        }
        z7 = false;
        boolean z10 = cVar.g() || cVar3.g();
        boolean z11 = cVar2.g() || cVar4.g();
        int i14 = (z7 || !(((i7 = this.f37894s0) == 0 && z10) || ((i7 == 2 && z11) || ((i7 == 1 && z10) || (i7 == 3 && z11))))) ? 4 : 5;
        int i15 = 0;
        while (i15 < this.f38067r0) {
            d dVar2 = this.f38066q0[i15];
            if (this.f37895t0 || dVar2.c()) {
                C4429g c4429gK = c4425c.k(dVar2.f37937Q[this.f37894s0]);
                int i16 = this.f37894s0;
                c cVar7 = dVar2.f37937Q[i16];
                cVar7.f37921i = c4429gK;
                c cVar8 = cVar7.f37918f;
                int i17 = (cVar8 == null || cVar8.f37916d != this) ? 0 : cVar7.f37919g;
                if (i16 == 0 || i16 == i10) {
                    C4429g c4429g = cVar6.f37921i;
                    int i18 = this.f37896u0 - i17;
                    C4424b c4424bL = c4425c.l();
                    C4429g c4429gM = c4425c.m();
                    c4429gM.f37396d = 0;
                    c4424bL.c(c4429g, c4429gK, c4429gM, i18);
                    c4425c.c(c4424bL);
                } else {
                    C4429g c4429g2 = cVar6.f37921i;
                    int i19 = this.f37896u0 + i17;
                    C4424b c4424bL2 = c4425c.l();
                    C4429g c4429gM2 = c4425c.m();
                    c4429gM2.f37396d = 0;
                    c4424bL2.b(c4429g2, c4429gK, c4429gM2, i19);
                    c4425c.c(c4424bL2);
                }
                c4425c.e(cVar6.f37921i, c4429gK, this.f37896u0 + i17, i14);
            }
            i15++;
            i10 = 2;
        }
        int i20 = this.f37894s0;
        if (i20 == 0) {
            c4425c.e(cVar3.f37921i, cVar.f37921i, 0, 8);
            c4425c.e(cVar.f37921i, this.f37940T.f37931K.f37921i, 0, 4);
            c4425c.e(cVar.f37921i, this.f37940T.f37929I.f37921i, 0, 0);
            return;
        }
        if (i20 == 1) {
            c4425c.e(cVar.f37921i, cVar3.f37921i, 0, 8);
            c4425c.e(cVar.f37921i, this.f37940T.f37929I.f37921i, 0, 4);
            c4425c.e(cVar.f37921i, this.f37940T.f37931K.f37921i, 0, 0);
        } else if (i20 == 2) {
            c4425c.e(cVar4.f37921i, cVar2.f37921i, 0, 8);
            c4425c.e(cVar2.f37921i, this.f37940T.f37932L.f37921i, 0, 4);
            c4425c.e(cVar2.f37921i, this.f37940T.f37930J.f37921i, 0, 0);
        } else if (i20 == 3) {
            c4425c.e(cVar2.f37921i, cVar4.f37921i, 0, 8);
            c4425c.e(cVar2.f37921i, this.f37940T.f37930J.f37921i, 0, 4);
            c4425c.e(cVar2.f37921i, this.f37940T.f37932L.f37921i, 0, 0);
        }
    }

    @Override // v.d
    public final boolean c() {
        return true;
    }

    @Override // v.d
    public final String toString() {
        String strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("[Barrier] "), this.f37962h0, " {");
        for (int i7 = 0; i7 < this.f38067r0; i7++) {
            d dVar = this.f38066q0[i7];
            if (i7 > 0) {
                strI = AbstractC3879d.m(strI, ", ");
            }
            StringBuilder sbB = AbstractC4428f.b(strI);
            sbB.append(dVar.f37962h0);
            strI = sbB.toString();
        }
        return AbstractC3879d.m(strI, "}");
    }
}
