package w;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import m.AbstractC3879d;
import n7.C4040b;
import t.AbstractC4428f;
import t.C4425c;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f38423f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f38424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f38427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38428e;

    public final void a(ArrayList arrayList) {
        int size = this.f38424a.size();
        if (this.f38428e != -1 && size > 0) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                m mVar = (m) arrayList.get(i7);
                if (this.f38428e == mVar.f38425b) {
                    c(this.f38426c, mVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(C4425c c4425c, int i7) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f38424a;
        if (arrayList.size() == 0) {
            return 0;
        }
        v.e eVar = (v.e) ((v.d) arrayList.get(0)).f37940T;
        c4425c.t();
        eVar.b(c4425c, false);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ((v.d) arrayList.get(i9)).b(c4425c, false);
        }
        if (i7 == 0 && eVar.f38007z0 > 0) {
            v.j.a(eVar, c4425c, arrayList, 0);
        }
        if (i7 == 1 && eVar.f37986A0 > 0) {
            v.j.a(eVar, c4425c, arrayList, 1);
        }
        try {
            c4425c.p();
        } catch (Exception e2) {
            System.err.println(e2.toString() + "\n" + Arrays.toString(e2.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f38427d = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            v.d dVar = (v.d) arrayList.get(i10);
            C4040b c4040b = new C4040b();
            new WeakReference(dVar);
            C4425c.n(dVar.f37929I);
            C4425c.n(dVar.f37930J);
            C4425c.n(dVar.f37931K);
            C4425c.n(dVar.f37932L);
            C4425c.n(dVar.f37933M);
            this.f38427d.add(c4040b);
        }
        if (i7 == 0) {
            iN = C4425c.n(eVar.f37929I);
            iN2 = C4425c.n(eVar.f37931K);
            c4425c.t();
        } else {
            iN = C4425c.n(eVar.f37930J);
            iN2 = C4425c.n(eVar.f37932L);
            c4425c.t();
        }
        return iN2 - iN;
    }

    public final void c(int i7, m mVar) {
        for (v.d dVar : this.f38424a) {
            ArrayList arrayList = mVar.f38424a;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            int i9 = mVar.f38425b;
            if (i7 == 0) {
                dVar.f37971n0 = i9;
            } else {
                dVar.f37973o0 = i9;
            }
        }
        this.f38428e = mVar.f38425b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i7 = this.f38426c;
        sb2.append(i7 == 0 ? "Horizontal" : i7 == 1 ? "Vertical" : i7 == 2 ? "Both" : "Unknown");
        sb2.append(" [");
        String strP = AbstractC3879d.p(sb2, this.f38425b, "] <");
        for (v.d dVar : this.f38424a) {
            StringBuilder sbC = AbstractC4428f.c(strP, " ");
            sbC.append(dVar.f37962h0);
            strP = sbC.toString();
        }
        return AbstractC3879d.m(strP, " >");
    }
}
