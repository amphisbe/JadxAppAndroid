package v;

import java.util.ArrayList;
import t.C4425c;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f38024A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public w.b f38025B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public androidx.constraintlayout.widget.e f38026C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f38027D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f38028E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f38029F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f38030G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f38031H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f38032I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public float f38033J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public float f38034K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public float f38035L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public float f38036M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public float f38037N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public float f38038O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f38039P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f38040Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f38041R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f38042S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f38043T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f38044U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f38045V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public ArrayList f38046W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public d[] f38047X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public d[] f38048Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int[] f38049Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public d[] f38050a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f38051b1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f38052s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f38053t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f38054u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f38055v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f38056w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f38057x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f38058y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f38059z0;

    @Override // v.i
    public final void S() {
        for (int i7 = 0; i7 < this.f38067r0; i7++) {
            d dVar = this.f38066q0[i7];
            if (dVar != null) {
                dVar.f37927F = true;
            }
        }
    }

    public final int T(d dVar, int i7) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f37975p0;
        if (iArr[1] == 3) {
            int i9 = dVar.f37978s;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (dVar.f37985z * i7);
                if (i10 != dVar.k()) {
                    dVar.f37959g = true;
                    V(iArr[0], dVar.q(), 1, i10, dVar);
                }
                return i10;
            }
            if (i9 == 1) {
                return dVar.k();
            }
            if (i9 == 3) {
                return (int) ((dVar.q() * dVar.f37943W) + 0.5f);
            }
        }
        return dVar.k();
    }

    public final int U(d dVar, int i7) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f37975p0;
        if (iArr[0] == 3) {
            int i9 = dVar.f37977r;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (dVar.f37982w * i7);
                if (i10 != dVar.q()) {
                    dVar.f37959g = true;
                    V(1, i10, iArr[1], dVar.k(), dVar);
                }
                return i10;
            }
            if (i9 == 1) {
                return dVar.q();
            }
            if (i9 == 3) {
                return (int) ((dVar.k() * dVar.f37943W) + 0.5f);
            }
        }
        return dVar.q();
    }

    public final void V(int i7, int i9, int i10, int i11, d dVar) {
        androidx.constraintlayout.widget.e eVar;
        d dVar2;
        while (true) {
            eVar = this.f38026C0;
            if (eVar != null || (dVar2 = this.f37940T) == null) {
                break;
            } else {
                this.f38026C0 = ((e) dVar2).f38002u0;
            }
        }
        w.b bVar = this.f38025B0;
        bVar.f38398a = i7;
        bVar.f38399b = i10;
        bVar.f38400c = i9;
        bVar.f38401d = i11;
        eVar.b(dVar, bVar);
        dVar.O(bVar.f38402e);
        dVar.L(bVar.f38403f);
        dVar.f37926E = bVar.f38405h;
        dVar.I(bVar.f38404g);
    }

    @Override // v.d
    public final void b(C4425c c4425c, boolean z3) {
        d dVar;
        float f5;
        int i7;
        super.b(c4425c, z3);
        d dVar2 = this.f37940T;
        boolean z7 = dVar2 != null && ((e) dVar2).f38003v0;
        int i9 = this.f38043T0;
        ArrayList arrayList = this.f38046W0;
        if (i9 != 0) {
            if (i9 == 1) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    ((f) arrayList.get(i10)).b(i10, z7, i10 == size + (-1));
                    i10++;
                }
            } else if (i9 != 2) {
                if (i9 == 3) {
                    int size2 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        ((f) arrayList.get(i11)).b(i11, z7, i11 == size2 + (-1));
                        i11++;
                    }
                }
            } else if (this.f38049Z0 != null && this.f38048Y0 != null && this.f38047X0 != null) {
                for (int i12 = 0; i12 < this.f38051b1; i12++) {
                    this.f38050a1[i12].D();
                }
                int[] iArr = this.f38049Z0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                float f10 = this.f38033J0;
                d dVar3 = null;
                int i15 = 0;
                while (i15 < i13) {
                    if (z7) {
                        i7 = (i13 - i15) - 1;
                        f5 = 1.0f - this.f38033J0;
                    } else {
                        f5 = f10;
                        i7 = i15;
                    }
                    d dVar4 = this.f38048Y0[i7];
                    if (dVar4 != null && dVar4.f37960g0 != 8) {
                        c cVar = dVar4.f37929I;
                        if (i15 == 0) {
                            dVar4.f(cVar, this.f37929I, this.f38056w0);
                            dVar4.f37964i0 = this.f38027D0;
                            dVar4.f37954d0 = f5;
                        }
                        if (i15 == i13 - 1) {
                            dVar4.f(dVar4.f37931K, this.f37931K, this.f38057x0);
                        }
                        if (i15 > 0 && dVar3 != null) {
                            int i16 = this.f38039P0;
                            c cVar2 = dVar3.f37931K;
                            dVar4.f(cVar, cVar2, i16);
                            dVar3.f(cVar2, cVar, 0);
                        }
                        dVar3 = dVar4;
                    }
                    i15++;
                    f10 = f5;
                }
                for (int i17 = 0; i17 < i14; i17++) {
                    d dVar5 = this.f38047X0[i17];
                    if (dVar5 != null && dVar5.f37960g0 != 8) {
                        c cVar3 = dVar5.f37930J;
                        if (i17 == 0) {
                            dVar5.f(cVar3, this.f37930J, this.f38052s0);
                            dVar5.f37965j0 = this.f38028E0;
                            dVar5.f37956e0 = this.f38034K0;
                        }
                        if (i17 == i14 - 1) {
                            dVar5.f(dVar5.f37932L, this.f37932L, this.f38053t0);
                        }
                        if (i17 > 0 && dVar3 != null) {
                            int i18 = this.f38040Q0;
                            c cVar4 = dVar3.f37932L;
                            dVar5.f(cVar3, cVar4, i18);
                            dVar3.f(cVar4, cVar3, 0);
                        }
                        dVar3 = dVar5;
                    }
                }
                for (int i19 = 0; i19 < i13; i19++) {
                    for (int i20 = 0; i20 < i14; i20++) {
                        int i21 = (i20 * i13) + i19;
                        if (this.f38045V0 == 1) {
                            i21 = (i19 * i14) + i20;
                        }
                        d[] dVarArr = this.f38050a1;
                        if (i21 < dVarArr.length && (dVar = dVarArr[i21]) != null && dVar.f37960g0 != 8) {
                            d dVar6 = this.f38048Y0[i19];
                            d dVar7 = this.f38047X0[i20];
                            if (dVar != dVar6) {
                                dVar.f(dVar.f37929I, dVar6.f37929I, 0);
                                dVar.f(dVar.f37931K, dVar6.f37931K, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.f(dVar.f37930J, dVar7.f37930J, 0);
                                dVar.f(dVar.f37932L, dVar7.f37932L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z7, true);
        }
        this.f38058y0 = false;
    }
}
