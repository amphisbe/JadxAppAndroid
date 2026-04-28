package N0;

import h6.B;
import h6.M;
import h6.j0;
import h6.k0;
import h6.l0;
import h6.t0;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5902i;

    public h(C4655q c4655q, e eVar, int i7, String str) {
        int iD0;
        boolean z3 = false;
        this.f5895b = j.F0(i7, false);
        int i9 = c4655q.f39172d & (~eVar.f5879y);
        this.f5896c = (i9 & 1) != 0;
        this.f5897d = (i9 & 2) != 0;
        l0 l0Var = eVar.f39096r;
        l0 l0VarR = l0Var.isEmpty() ? M.r("") : l0Var;
        int i10 = 0;
        while (true) {
            if (i10 >= l0VarR.size()) {
                i10 = Integer.MAX_VALUE;
                iD0 = 0;
                break;
            } else {
                iD0 = j.D0(c4655q, (String) l0VarR.get(i10), eVar.f39098t);
                if (iD0 > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f5898e = i10;
        this.f5899f = iD0;
        int i11 = c4655q.f39173e;
        int iBitCount = Integer.bitCount(eVar.f39097s & i11);
        this.f5900g = iBitCount;
        this.f5902i = (i11 & 1088) != 0;
        int iD02 = j.D0(c4655q, str, j.H0(str) == null);
        this.f5901h = iD02;
        if (iD0 > 0 || ((l0Var.isEmpty() && iBitCount > 0) || this.f5896c || (this.f5897d && iD02 > 0))) {
            z3 = true;
        }
        this.f5894a = z3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        B bC = B.f32654a.c(this.f5895b, hVar.f5895b);
        Integer numValueOf = Integer.valueOf(this.f5898e);
        Integer numValueOf2 = Integer.valueOf(hVar.f5898e);
        k0 k0Var = j0.f32722a;
        k0Var.getClass();
        t0 t0Var = t0.f32764a;
        B b8 = bC.b(numValueOf, numValueOf2, t0Var);
        int i7 = this.f5899f;
        B bA = b8.a(i7, hVar.f5899f);
        int i9 = this.f5900g;
        B bC2 = bA.a(i9, hVar.f5900g).c(this.f5896c, hVar.f5896c);
        Boolean boolValueOf = Boolean.valueOf(this.f5897d);
        Boolean boolValueOf2 = Boolean.valueOf(hVar.f5897d);
        if (i7 != 0) {
            k0Var = t0Var;
        }
        B bA2 = bC2.b(boolValueOf, boolValueOf2, k0Var).a(this.f5901h, hVar.f5901h);
        if (i9 == 0) {
            bA2 = bA2.d(this.f5902i, hVar.f5902i);
        }
        return bA2.e();
    }
}
