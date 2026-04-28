package w;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38419a = new b();

    public static boolean a(v.d dVar) {
        int[] iArr = dVar.f37975p0;
        int i7 = iArr[0];
        int i9 = iArr[1];
        v.d dVar2 = dVar.f37940T;
        v.e eVar = dVar2 != null ? (v.e) dVar2 : null;
        if (eVar != null) {
            int i10 = eVar.f37975p0[0];
        }
        if (eVar != null) {
            int i11 = eVar.f37975p0[1];
        }
        boolean z3 = i7 == 1 || dVar.A() || i7 == 2 || (i7 == 3 && dVar.f37977r == 0 && dVar.f37943W == 0.0f && dVar.t(0)) || (i7 == 3 && dVar.f37977r == 1 && dVar.u(0, dVar.q()));
        boolean z7 = i9 == 1 || dVar.B() || i9 == 2 || (i9 == 3 && dVar.f37978s == 0 && dVar.f37943W == 0.0f && dVar.t(1)) || (i9 == 3 && dVar.f37978s == 1 && dVar.u(1, dVar.k()));
        if (dVar.f37943W <= 0.0f || !(z3 || z7)) {
            return z3 && z7;
        }
        return true;
    }

    public static m b(v.d dVar, int i7, ArrayList arrayList, m mVar) {
        int i9;
        int i10 = i7 == 0 ? dVar.f37971n0 : dVar.f37973o0;
        if (i10 != -1 && (mVar == null || i10 != mVar.f38425b)) {
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    break;
                }
                m mVar2 = (m) arrayList.get(i11);
                if (mVar2.f38425b == i10) {
                    if (mVar != null) {
                        mVar.c(i7, mVar2);
                        arrayList.remove(mVar);
                    }
                    mVar = mVar2;
                } else {
                    i11++;
                }
            }
        } else if (i10 != -1) {
            return mVar;
        }
        if (mVar == null) {
            if (dVar instanceof v.i) {
                v.i iVar = (v.i) dVar;
                int i12 = 0;
                while (true) {
                    if (i12 >= iVar.f38067r0) {
                        i9 = -1;
                        break;
                    }
                    v.d dVar2 = iVar.f38066q0[i12];
                    if ((i7 == 0 && (i9 = dVar2.f37971n0) != -1) || (i7 == 1 && (i9 = dVar2.f37973o0) != -1)) {
                        break;
                    }
                    i12++;
                }
                if (i9 != -1) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= arrayList.size()) {
                            break;
                        }
                        m mVar3 = (m) arrayList.get(i13);
                        if (mVar3.f38425b == i9) {
                            mVar = mVar3;
                            break;
                        }
                        i13++;
                    }
                }
            }
            if (mVar == null) {
                mVar = new m();
                mVar.f38424a = new ArrayList();
                mVar.f38427d = null;
                mVar.f38428e = -1;
                int i14 = m.f38423f;
                m.f38423f = i14 + 1;
                mVar.f38425b = i14;
                mVar.f38426c = i7;
            }
            arrayList.add(mVar);
        }
        ArrayList arrayList2 = mVar.f38424a;
        if (!arrayList2.contains(dVar)) {
            arrayList2.add(dVar);
            if (dVar instanceof v.h) {
                v.h hVar = (v.h) dVar;
                hVar.f38063t0.c(hVar.f38064u0 == 0 ? 1 : 0, arrayList, mVar);
            }
            int i15 = mVar.f38425b;
            if (i7 == 0) {
                dVar.f37971n0 = i15;
                dVar.f37929I.c(i7, arrayList, mVar);
                dVar.f37931K.c(i7, arrayList, mVar);
            } else {
                dVar.f37973o0 = i15;
                dVar.f37930J.c(i7, arrayList, mVar);
                dVar.f37933M.c(i7, arrayList, mVar);
                dVar.f37932L.c(i7, arrayList, mVar);
            }
            dVar.f37936P.c(i7, arrayList, mVar);
        }
        return mVar;
    }

    public static void c(int i7, androidx.constraintlayout.widget.e eVar, v.d dVar, boolean z3) {
        v.c cVar;
        v.c cVar2;
        v.c cVar3;
        v.c cVar4;
        if (dVar.f37968m) {
            return;
        }
        if (!(dVar instanceof v.e) && dVar.z() && a(dVar)) {
            v.e.V(dVar, eVar, new b());
        }
        v.c cVarI = dVar.i(2);
        v.c cVarI2 = dVar.i(4);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<v.c> hashSet = cVarI.f37913a;
        char c5 = 0;
        if (hashSet != null && cVarI.f37915c) {
            for (v.c cVar5 : hashSet) {
                v.d dVar2 = cVar5.f37916d;
                int i9 = i7 + 1;
                boolean zA = a(dVar2);
                if (dVar2.z() && zA) {
                    v.e.V(dVar2, eVar, new b());
                }
                v.c cVar6 = dVar2.f37929I;
                v.c cVar7 = dVar2.f37931K;
                char c8 = ((cVar5 == cVar6 && (cVar4 = cVar7.f37918f) != null && cVar4.f37915c) || (cVar5 == cVar7 && (cVar3 = cVar6.f37918f) != null && cVar3.f37915c)) ? (char) 1 : c5;
                int i10 = dVar2.f37975p0[c5];
                if (i10 != 3 || zA) {
                    if (!dVar2.z()) {
                        if (cVar5 == cVar6 && cVar7.f37918f == null) {
                            int iE = cVar6.e() + iD;
                            dVar2.J(iE, dVar2.q() + iE);
                            c(i9, eVar, dVar2, z3);
                        } else if (cVar5 == cVar7 && cVar6.f37918f == null) {
                            int iE2 = iD - cVar7.e();
                            dVar2.J(iE2 - dVar2.q(), iE2);
                            c(i9, eVar, dVar2, z3);
                        } else if (c8 != 0 && !dVar2.x()) {
                            d(i9, eVar, dVar2, z3);
                        }
                    }
                } else if (i10 == 3 && dVar2.f37981v >= 0 && dVar2.f37980u >= 0 && ((dVar2.f37960g0 == 8 || (dVar2.f37977r == 0 && dVar2.f37943W == 0.0f)) && !dVar2.x() && !dVar2.f37927F && c8 != 0 && !dVar2.x())) {
                    e(i9, dVar, eVar, dVar2, z3);
                }
                c5 = 0;
            }
        }
        if (dVar instanceof v.h) {
            return;
        }
        HashSet<v.c> hashSet2 = cVarI2.f37913a;
        if (hashSet2 != null && cVarI2.f37915c) {
            for (v.c cVar8 : hashSet2) {
                v.d dVar3 = cVar8.f37916d;
                int i11 = i7 + 1;
                boolean zA2 = a(dVar3);
                if (dVar3.z() && zA2) {
                    v.e.V(dVar3, eVar, new b());
                }
                v.c cVar9 = dVar3.f37929I;
                v.c cVar10 = dVar3.f37931K;
                boolean z7 = (cVar8 == cVar9 && (cVar2 = cVar10.f37918f) != null && cVar2.f37915c) || (cVar8 == cVar10 && (cVar = cVar9.f37918f) != null && cVar.f37915c);
                int i12 = dVar3.f37975p0[0];
                if (i12 != 3 || zA2) {
                    if (!dVar3.z()) {
                        if (cVar8 == cVar9 && cVar10.f37918f == null) {
                            int iE3 = cVar9.e() + iD2;
                            dVar3.J(iE3, dVar3.q() + iE3);
                            c(i11, eVar, dVar3, z3);
                        } else if (cVar8 == cVar10 && cVar9.f37918f == null) {
                            int iE4 = iD2 - cVar10.e();
                            dVar3.J(iE4 - dVar3.q(), iE4);
                            c(i11, eVar, dVar3, z3);
                        } else if (z7 && !dVar3.x()) {
                            d(i11, eVar, dVar3, z3);
                        }
                    }
                } else if (i12 == 3 && dVar3.f37981v >= 0 && dVar3.f37980u >= 0) {
                    if (dVar3.f37960g0 != 8) {
                        if (dVar3.f37977r == 0) {
                            if (dVar3.f37943W == 0.0f) {
                            }
                        }
                    }
                    if (!dVar3.x() && !dVar3.f37927F && z7 && !dVar3.x()) {
                        e(i11, dVar, eVar, dVar3, z3);
                    }
                }
            }
        }
        dVar.f37968m = true;
    }

    public static void d(int i7, androidx.constraintlayout.widget.e eVar, v.d dVar, boolean z3) {
        float f5 = dVar.f37954d0;
        v.c cVar = dVar.f37929I;
        int iD = cVar.f37918f.d();
        v.c cVar2 = dVar.f37931K;
        int iD2 = cVar2.f37918f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f5 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = dVar.q();
        int i9 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i9 = (iD - iD2) - iQ;
        }
        int i10 = ((int) (i9 > 0 ? (f5 * i9) + 0.5f : f5 * i9)) + iD;
        int i11 = i10 + iQ;
        if (iD > iD2) {
            i11 = i10 - iQ;
        }
        dVar.J(i10, i11);
        c(i7 + 1, eVar, dVar, z3);
    }

    public static void e(int i7, v.d dVar, androidx.constraintlayout.widget.e eVar, v.d dVar2, boolean z3) {
        float f5 = dVar2.f37954d0;
        v.c cVar = dVar2.f37929I;
        int iE = cVar.e() + cVar.f37918f.d();
        v.c cVar2 = dVar2.f37931K;
        int iD = cVar2.f37918f.d() - cVar2.e();
        if (iD >= iE) {
            int iQ = dVar2.q();
            if (dVar2.f37960g0 != 8) {
                int i9 = dVar2.f37977r;
                if (i9 == 2) {
                    iQ = (int) (dVar2.f37954d0 * 0.5f * (dVar instanceof v.e ? dVar.q() : dVar.f37940T.q()));
                } else if (i9 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(dVar2.f37980u, iQ);
                int i10 = dVar2.f37981v;
                if (i10 > 0) {
                    iQ = Math.min(i10, iQ);
                }
            }
            int i11 = iE + ((int) ((f5 * ((iD - iE) - iQ)) + 0.5f));
            dVar2.J(i11, iQ + i11);
            c(i7 + 1, eVar, dVar2, z3);
        }
    }

    public static void f(int i7, androidx.constraintlayout.widget.e eVar, v.d dVar) {
        float f5 = dVar.f37956e0;
        v.c cVar = dVar.f37930J;
        int iD = cVar.f37918f.d();
        v.c cVar2 = dVar.f37932L;
        int iD2 = cVar2.f37918f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f5 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = dVar.k();
        int i9 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i9 = (iD - iD2) - iK;
        }
        int i10 = (int) (i9 > 0 ? (f5 * i9) + 0.5f : f5 * i9);
        int i11 = iD + i10;
        int i12 = i11 + iK;
        if (iD > iD2) {
            i11 = iD - i10;
            i12 = i11 - iK;
        }
        dVar.K(i11, i12);
        i(i7 + 1, eVar, dVar);
    }

    public static void g(int i7, v.d dVar, androidx.constraintlayout.widget.e eVar, v.d dVar2) {
        float f5 = dVar2.f37956e0;
        v.c cVar = dVar2.f37930J;
        int iE = cVar.e() + cVar.f37918f.d();
        v.c cVar2 = dVar2.f37932L;
        int iD = cVar2.f37918f.d() - cVar2.e();
        if (iD >= iE) {
            int iK = dVar2.k();
            if (dVar2.f37960g0 != 8) {
                int i9 = dVar2.f37978s;
                if (i9 == 2) {
                    iK = (int) (f5 * 0.5f * (dVar instanceof v.e ? dVar.k() : dVar.f37940T.k()));
                } else if (i9 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(dVar2.f37983x, iK);
                int i10 = dVar2.f37984y;
                if (i10 > 0) {
                    iK = Math.min(i10, iK);
                }
            }
            int i11 = iE + ((int) ((f5 * ((iD - iE) - iK)) + 0.5f));
            dVar2.K(i11, iK + i11);
            i(i7 + 1, eVar, dVar2);
        }
    }

    public static boolean h(int i7, int i9, int i10, int i11) {
        return (i10 == 1 || i10 == 2 || (i10 == 4 && i7 != 2)) || (i11 == 1 || i11 == 2 || (i11 == 4 && i9 != 2));
    }

    public static void i(int i7, androidx.constraintlayout.widget.e eVar, v.d dVar) {
        v.c cVar;
        v.c cVar2;
        v.c cVar3;
        v.c cVar4;
        v.c cVar5;
        if (dVar.f37970n) {
            return;
        }
        if (!(dVar instanceof v.e) && dVar.z() && a(dVar)) {
            v.e.V(dVar, eVar, new b());
        }
        v.c cVarI = dVar.i(3);
        v.c cVarI2 = dVar.i(5);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<v.c> hashSet = cVarI.f37913a;
        if (hashSet != null && cVarI.f37915c) {
            for (v.c cVar6 : hashSet) {
                v.d dVar2 = cVar6.f37916d;
                int i9 = i7 + 1;
                boolean zA = a(dVar2);
                if (dVar2.z() && zA) {
                    v.e.V(dVar2, eVar, new b());
                }
                v.c cVar7 = dVar2.f37930J;
                v.c cVar8 = dVar2.f37932L;
                boolean z3 = (cVar6 == cVar7 && (cVar5 = cVar8.f37918f) != null && cVar5.f37915c) || (cVar6 == cVar8 && (cVar4 = cVar7.f37918f) != null && cVar4.f37915c);
                int i10 = dVar2.f37975p0[1];
                if (i10 != 3 || zA) {
                    if (!dVar2.z()) {
                        if (cVar6 == cVar7 && cVar8.f37918f == null) {
                            int iE = cVar7.e() + iD;
                            dVar2.K(iE, dVar2.k() + iE);
                            i(i9, eVar, dVar2);
                        } else if (cVar6 == cVar8 && cVar7.f37918f == null) {
                            int iE2 = iD - cVar8.e();
                            dVar2.K(iE2 - dVar2.k(), iE2);
                            i(i9, eVar, dVar2);
                        } else if (z3 && !dVar2.y()) {
                            f(i9, eVar, dVar2);
                        }
                    }
                } else if (i10 == 3 && dVar2.f37984y >= 0 && dVar2.f37983x >= 0 && (dVar2.f37960g0 == 8 || (dVar2.f37978s == 0 && dVar2.f37943W == 0.0f))) {
                    if (!dVar2.y() && !dVar2.f37927F && z3 && !dVar2.y()) {
                        g(i9, dVar, eVar, dVar2);
                    }
                }
            }
        }
        if (dVar instanceof v.h) {
            return;
        }
        HashSet<v.c> hashSet2 = cVarI2.f37913a;
        if (hashSet2 != null && cVarI2.f37915c) {
            for (v.c cVar9 : hashSet2) {
                v.d dVar3 = cVar9.f37916d;
                int i11 = i7 + 1;
                boolean zA2 = a(dVar3);
                if (dVar3.z() && zA2) {
                    v.e.V(dVar3, eVar, new b());
                }
                v.c cVar10 = dVar3.f37930J;
                v.c cVar11 = dVar3.f37932L;
                boolean z7 = (cVar9 == cVar10 && (cVar3 = cVar11.f37918f) != null && cVar3.f37915c) || (cVar9 == cVar11 && (cVar2 = cVar10.f37918f) != null && cVar2.f37915c);
                int i12 = dVar3.f37975p0[1];
                if (i12 != 3 || zA2) {
                    if (!dVar3.z()) {
                        if (cVar9 == cVar10 && cVar11.f37918f == null) {
                            int iE3 = cVar10.e() + iD2;
                            dVar3.K(iE3, dVar3.k() + iE3);
                            i(i11, eVar, dVar3);
                        } else if (cVar9 == cVar11 && cVar10.f37918f == null) {
                            int iE4 = iD2 - cVar11.e();
                            dVar3.K(iE4 - dVar3.k(), iE4);
                            i(i11, eVar, dVar3);
                        } else if (z7 && !dVar3.y()) {
                            f(i11, eVar, dVar3);
                        }
                    }
                } else if (i12 == 3 && dVar3.f37984y >= 0 && dVar3.f37983x >= 0) {
                    if (dVar3.f37960g0 != 8) {
                        if (dVar3.f37978s == 0) {
                            if (dVar3.f37943W == 0.0f) {
                            }
                        }
                    }
                    if (!dVar3.y() && !dVar3.f37927F && z7 && !dVar3.y()) {
                        g(i11, dVar, eVar, dVar3);
                    }
                }
            }
        }
        v.c cVarI3 = dVar.i(6);
        if (cVarI3.f37913a != null && cVarI3.f37915c) {
            int iD3 = cVarI3.d();
            for (v.c cVar12 : cVarI3.f37913a) {
                v.d dVar4 = cVar12.f37916d;
                int i13 = i7 + 1;
                boolean zA3 = a(dVar4);
                if (dVar4.z() && zA3) {
                    v.e.V(dVar4, eVar, new b());
                }
                if (dVar4.f37975p0[1] != 3 || zA3) {
                    if (!dVar4.z() && cVar12 == (cVar = dVar4.f37933M)) {
                        int iE5 = cVar12.e() + iD3;
                        if (dVar4.f37926E) {
                            int i14 = iE5 - dVar4.f37948a0;
                            int i15 = dVar4.f37942V + i14;
                            dVar4.f37946Z = i14;
                            dVar4.f37930J.l(i14);
                            dVar4.f37932L.l(i15);
                            cVar.l(iE5);
                            dVar4.f37967l = true;
                        }
                        i(i13, eVar, dVar4);
                    }
                }
            }
        }
        dVar.f37970n = true;
    }
}
