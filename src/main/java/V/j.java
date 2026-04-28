package v;

import t.C4425c;
import t.C4429g;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f38068a = new boolean[3];

    /* JADX WARN: Removed duplicated region for block: B:184:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x069f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x06ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0707 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(v.e r36, t.C4425c r37, java.util.ArrayList r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v.j.a(v.e, t.c, java.util.ArrayList, int):void");
    }

    public static void b(e eVar, C4425c c4425c, d dVar) {
        dVar.f37972o = -1;
        dVar.f37974p = -1;
        int i7 = eVar.f37975p0[0];
        int[] iArr = dVar.f37975p0;
        if (i7 != 2 && iArr[0] == 4) {
            c cVar = dVar.f37929I;
            int i9 = cVar.f37919g;
            int iQ = eVar.q();
            c cVar2 = dVar.f37931K;
            int i10 = iQ - cVar2.f37919g;
            cVar.f37921i = c4425c.k(cVar);
            cVar2.f37921i = c4425c.k(cVar2);
            c4425c.d(cVar.f37921i, i9);
            c4425c.d(cVar2.f37921i, i10);
            dVar.f37972o = 2;
            dVar.f37945Y = i9;
            int i11 = i10 - i9;
            dVar.f37941U = i11;
            int i12 = dVar.f37950b0;
            if (i11 < i12) {
                dVar.f37941U = i12;
            }
        }
        if (eVar.f37975p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        c cVar3 = dVar.f37930J;
        int i13 = cVar3.f37919g;
        int iK = eVar.k();
        c cVar4 = dVar.f37932L;
        int i14 = iK - cVar4.f37919g;
        cVar3.f37921i = c4425c.k(cVar3);
        cVar4.f37921i = c4425c.k(cVar4);
        c4425c.d(cVar3.f37921i, i13);
        c4425c.d(cVar4.f37921i, i14);
        if (dVar.f37948a0 > 0 || dVar.f37960g0 == 8) {
            c cVar5 = dVar.f37933M;
            C4429g c4429gK = c4425c.k(cVar5);
            cVar5.f37921i = c4429gK;
            c4425c.d(c4429gK, dVar.f37948a0 + i13);
        }
        dVar.f37974p = 2;
        dVar.f37946Z = i13;
        int i15 = i14 - i13;
        dVar.f37942V = i15;
        int i16 = dVar.f37952c0;
        if (i15 < i16) {
            dVar.f37942V = i16;
        }
    }

    public static final boolean c(int i7, int i9) {
        return (i7 & i9) == i9;
    }
}
