package v;

import dc.C3342m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import t.C4425c;
import w.n;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f37986A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public b[] f37987B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public b[] f37988C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f37989D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f37990E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f37991F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public WeakReference f37992G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public WeakReference f37993H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public WeakReference f37994I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public WeakReference f37995J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final HashSet f37996K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final w.b f37997L0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ArrayList f37998q0 = new ArrayList();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final a2.f f37999r0 = new a2.f(this);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final C3342m f38000s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f38001t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public androidx.constraintlayout.widget.e f38002u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f38003v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final C4425c f38004w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f38005x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f38006y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f38007z0;

    public e() {
        C3342m c3342m = new C3342m();
        c3342m.f31232b = true;
        c3342m.f31233c = true;
        c3342m.f31236f = new ArrayList();
        new ArrayList();
        c3342m.f31237g = null;
        c3342m.f31238h = new w.b();
        c3342m.f31239i = new ArrayList();
        c3342m.f31234d = this;
        c3342m.f31235e = this;
        this.f38000s0 = c3342m;
        this.f38002u0 = null;
        this.f38003v0 = false;
        this.f38004w0 = new C4425c();
        this.f38007z0 = 0;
        this.f37986A0 = 0;
        this.f37987B0 = new b[4];
        this.f37988C0 = new b[4];
        this.f37989D0 = 257;
        this.f37990E0 = false;
        this.f37991F0 = false;
        this.f37992G0 = null;
        this.f37993H0 = null;
        this.f37994I0 = null;
        this.f37995J0 = null;
        this.f37996K0 = new HashSet();
        this.f37997L0 = new w.b();
    }

    public static void V(d dVar, androidx.constraintlayout.widget.e eVar, w.b bVar) {
        int i7;
        int i9;
        if (eVar == null) {
            return;
        }
        if (dVar.f37960g0 == 8 || (dVar instanceof h) || (dVar instanceof C4510a)) {
            bVar.f38402e = 0;
            bVar.f38403f = 0;
            return;
        }
        int[] iArr = dVar.f37975p0;
        bVar.f38398a = iArr[0];
        bVar.f38399b = iArr[1];
        bVar.f38400c = dVar.q();
        bVar.f38401d = dVar.k();
        bVar.f38406i = false;
        bVar.j = 0;
        boolean z3 = bVar.f38398a == 3;
        boolean z7 = bVar.f38399b == 3;
        boolean z10 = z3 && dVar.f37943W > 0.0f;
        boolean z11 = z7 && dVar.f37943W > 0.0f;
        if (z3 && dVar.t(0) && dVar.f37977r == 0 && !z10) {
            bVar.f38398a = 2;
            if (z7 && dVar.f37978s == 0) {
                bVar.f38398a = 1;
            }
            z3 = false;
        }
        if (z7 && dVar.t(1) && dVar.f37978s == 0 && !z11) {
            bVar.f38399b = 2;
            if (z3 && dVar.f37977r == 0) {
                bVar.f38399b = 1;
            }
            z7 = false;
        }
        if (dVar.A()) {
            bVar.f38398a = 1;
            z3 = false;
        }
        if (dVar.B()) {
            bVar.f38399b = 1;
            z7 = false;
        }
        int[] iArr2 = dVar.f37979t;
        if (z10) {
            if (iArr2[0] == 4) {
                bVar.f38398a = 1;
            } else if (!z7) {
                if (bVar.f38399b == 1) {
                    i9 = bVar.f38401d;
                } else {
                    bVar.f38398a = 2;
                    eVar.b(dVar, bVar);
                    i9 = bVar.f38403f;
                }
                bVar.f38398a = 1;
                bVar.f38400c = (int) (dVar.f37943W * i9);
            }
        }
        if (z11) {
            if (iArr2[1] == 4) {
                bVar.f38399b = 1;
            } else if (!z3) {
                if (bVar.f38398a == 1) {
                    i7 = bVar.f38400c;
                } else {
                    bVar.f38399b = 2;
                    eVar.b(dVar, bVar);
                    i7 = bVar.f38402e;
                }
                bVar.f38399b = 1;
                if (dVar.f37944X == -1) {
                    bVar.f38401d = (int) (i7 / dVar.f37943W);
                } else {
                    bVar.f38401d = (int) (dVar.f37943W * i7);
                }
            }
        }
        eVar.b(dVar, bVar);
        dVar.O(bVar.f38402e);
        dVar.L(bVar.f38403f);
        dVar.f37926E = bVar.f38405h;
        dVar.I(bVar.f38404g);
        bVar.j = 0;
    }

    @Override // v.d
    public final void C() {
        this.f38004w0.t();
        this.f38005x0 = 0;
        this.f38006y0 = 0;
        this.f37998q0.clear();
        super.C();
    }

    @Override // v.d
    public final void F(a2.f fVar) {
        super.F(fVar);
        int size = this.f37998q0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((d) this.f37998q0.get(i7)).F(fVar);
        }
    }

    @Override // v.d
    public final void P(boolean z3, boolean z7) {
        super.P(z3, z7);
        int size = this.f37998q0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((d) this.f37998q0.get(i7)).P(z3, z7);
        }
    }

    public final void R(d dVar, int i7) {
        if (i7 == 0) {
            int i9 = this.f38007z0 + 1;
            b[] bVarArr = this.f37988C0;
            if (i9 >= bVarArr.length) {
                this.f37988C0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f37988C0;
            int i10 = this.f38007z0;
            bVarArr2[i10] = new b(dVar, 0, this.f38003v0);
            this.f38007z0 = i10 + 1;
            return;
        }
        if (i7 == 1) {
            int i11 = this.f37986A0 + 1;
            b[] bVarArr3 = this.f37987B0;
            if (i11 >= bVarArr3.length) {
                this.f37987B0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f37987B0;
            int i12 = this.f37986A0;
            bVarArr4[i12] = new b(dVar, 1, this.f38003v0);
            this.f37986A0 = i12 + 1;
        }
    }

    public final void S(C4425c c4425c) {
        boolean zW = W(64);
        b(c4425c, zW);
        int size = this.f37998q0.size();
        boolean z3 = false;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar = (d) this.f37998q0.get(i7);
            boolean[] zArr = dVar.f37939S;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof C4510a) {
                z3 = true;
            }
        }
        if (z3) {
            for (int i9 = 0; i9 < size; i9++) {
                d dVar2 = (d) this.f37998q0.get(i9);
                if (dVar2 instanceof C4510a) {
                    C4510a c4510a = (C4510a) dVar2;
                    for (int i10 = 0; i10 < c4510a.f38067r0; i10++) {
                        d dVar3 = c4510a.f38066q0[i10];
                        if (c4510a.f37895t0 || dVar3.c()) {
                            int i11 = c4510a.f37894s0;
                            if (i11 == 0 || i11 == 1) {
                                dVar3.f37939S[0] = true;
                            } else if (i11 == 2 || i11 == 3) {
                                dVar3.f37939S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f37996K0;
        hashSet.clear();
        for (int i12 = 0; i12 < size; i12++) {
            d dVar4 = (d) this.f37998q0.get(i12);
            dVar4.getClass();
            boolean z7 = dVar4 instanceof g;
            if (z7 || (dVar4 instanceof h)) {
                if (z7) {
                    hashSet.add(dVar4);
                } else {
                    dVar4.b(c4425c, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                g gVar = (g) ((d) it.next());
                for (int i13 = 0; i13 < gVar.f38067r0; i13++) {
                    if (hashSet.contains(gVar.f38066q0[i13])) {
                        gVar.b(c4425c, zW);
                        hashSet.remove(gVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).b(c4425c, zW);
                }
                hashSet.clear();
            }
        }
        if (C4425c.f37373q) {
            HashSet<d> hashSet2 = new HashSet();
            for (int i14 = 0; i14 < size; i14++) {
                d dVar5 = (d) this.f37998q0.get(i14);
                dVar5.getClass();
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    hashSet2.add(dVar5);
                }
            }
            a(this, c4425c, hashSet2, this.f37975p0[0] == 2 ? 0 : 1, false);
            for (d dVar6 : hashSet2) {
                j.b(this, c4425c, dVar6);
                dVar6.b(c4425c, zW);
            }
        } else {
            for (int i15 = 0; i15 < size; i15++) {
                d dVar7 = (d) this.f37998q0.get(i15);
                if (dVar7 instanceof e) {
                    int[] iArr = dVar7.f37975p0;
                    int i16 = iArr[0];
                    int i17 = iArr[1];
                    if (i16 == 2) {
                        dVar7.M(1);
                    }
                    if (i17 == 2) {
                        dVar7.N(1);
                    }
                    dVar7.b(c4425c, zW);
                    if (i16 == 2) {
                        dVar7.M(i16);
                    }
                    if (i17 == 2) {
                        dVar7.N(i17);
                    }
                } else {
                    j.b(this, c4425c, dVar7);
                    if (!(dVar7 instanceof g) && !(dVar7 instanceof h)) {
                        dVar7.b(c4425c, zW);
                    }
                }
            }
        }
        if (this.f38007z0 > 0) {
            j.a(this, c4425c, null, 0);
        }
        if (this.f37986A0 > 0) {
            j.a(this, c4425c, null, 1);
        }
    }

    public final boolean T(int i7, boolean z3) {
        boolean z7;
        C3342m c3342m = this.f38000s0;
        e eVar = (e) c3342m.f31234d;
        boolean z10 = false;
        int iJ = eVar.j(0);
        int iJ2 = eVar.j(1);
        int iR = eVar.r();
        int iS = eVar.s();
        ArrayList<n> arrayList = (ArrayList) c3342m.f31236f;
        if (z3 && (iJ == 2 || iJ2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n nVar = (n) it.next();
                if (nVar.f38434f == i7 && !nVar.k()) {
                    z3 = false;
                    break;
                }
            }
            if (i7 == 0) {
                if (z3 && iJ == 2) {
                    eVar.M(1);
                    eVar.O(c3342m.d(eVar, 0));
                    eVar.f37953d.f38433e.d(eVar.q());
                }
            } else if (z3 && iJ2 == 2) {
                eVar.N(1);
                eVar.L(c3342m.d(eVar, 1));
                eVar.f37955e.f38433e.d(eVar.k());
            }
        }
        int[] iArr = eVar.f37975p0;
        if (i7 == 0) {
            int i9 = iArr[0];
            if (i9 == 1 || i9 == 4) {
                int iQ = eVar.q() + iR;
                eVar.f37953d.f38437i.d(iQ);
                eVar.f37953d.f38433e.d(iQ - iR);
                z7 = true;
            }
            z7 = false;
        } else {
            int i10 = iArr[1];
            if (i10 == 1 || i10 == 4) {
                int iK = eVar.k() + iS;
                eVar.f37955e.f38437i.d(iK);
                eVar.f37955e.f38433e.d(iK - iS);
                z7 = true;
            }
            z7 = false;
        }
        c3342m.g();
        for (n nVar2 : arrayList) {
            if (nVar2.f38434f == i7 && (nVar2.f38430b != eVar || nVar2.f38435g)) {
                nVar2.e();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = true;
                break;
            }
            n nVar3 = (n) it2.next();
            if (nVar3.f38434f == i7 && (z7 || nVar3.f38430b != eVar)) {
                if (!nVar3.f38436h.j || !nVar3.f38437i.j || (!(nVar3 instanceof w.c) && !nVar3.f38433e.j)) {
                    break;
                }
            }
        }
        eVar.M(iJ);
        eVar.N(iJ2);
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0675 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0818 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0824 A[LOOP:14: B:499:0x0822->B:500:0x0824, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v81, types: [int] */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v23 */
    /* JADX WARN: Type inference failed for: r21v24 */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27 */
    /* JADX WARN: Type inference failed for: r21v28 */
    /* JADX WARN: Type inference failed for: r21v29 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r31v0, types: [v.d, v.e] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r5v40, types: [int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v75, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v28, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U() {
        /*
            Method dump skipped, instruction units count: 2314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v.e.U():void");
    }

    public final boolean W(int i7) {
        return (this.f37989D0 & i7) == i7;
    }

    @Override // v.d
    public final void n(StringBuilder sb2) {
        sb2.append(this.j + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.f37941U);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f37942V);
        sb2.append("\n");
        Iterator it = this.f37998q0.iterator();
        while (it.hasNext()) {
            ((d) it.next()).n(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }
}
