package N0;

import A0.A;
import h6.B;
import h6.j0;
import h6.k0;
import h6.l0;
import h6.t0;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f5856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5862i;
    public final boolean j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5864m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5865n;

    public c(C4655q c4655q, e eVar, int i7) {
        int i9;
        int iD0;
        int iD02;
        this.f5856c = eVar;
        this.f5855b = j.H0(c4655q.f39171c);
        int i10 = 0;
        this.f5857d = j.F0(i7, false);
        int i11 = 0;
        while (true) {
            l0 l0Var = eVar.f39091m;
            i9 = Integer.MAX_VALUE;
            if (i11 >= l0Var.size()) {
                iD0 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                iD0 = j.D0(c4655q, (String) l0Var.get(i11), false);
                if (iD0 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.f5859f = i11;
        this.f5858e = iD0;
        this.f5860g = Integer.bitCount(c4655q.f39173e & eVar.f39092n);
        boolean z3 = true;
        this.j = (c4655q.f39172d & 1) != 0;
        int i12 = c4655q.f39191y;
        this.k = i12;
        this.f5863l = c4655q.f39192z;
        int i13 = c4655q.f39176h;
        this.f5864m = i13;
        if ((i13 != -1 && i13 > eVar.f39094p) || (i12 != -1 && i12 > eVar.f39093o)) {
            z3 = false;
        }
        this.f5854a = z3;
        String[] strArrR = A.r();
        int i14 = 0;
        while (true) {
            if (i14 >= strArrR.length) {
                iD02 = 0;
                i14 = Integer.MAX_VALUE;
                break;
            } else {
                iD02 = j.D0(c4655q, strArrR[i14], false);
                if (iD02 > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.f5861h = i14;
        this.f5862i = iD02;
        while (true) {
            l0 l0Var2 = eVar.f39095q;
            if (i10 < l0Var2.size()) {
                String str = c4655q.f39178l;
                if (str != null && str.equals(l0Var2.get(i10))) {
                    i9 = i10;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        this.f5865n = i9;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(c cVar) {
        boolean z3 = this.f5857d;
        boolean z7 = this.f5854a;
        k0 k0VarA = (z7 && z3) ? j.f5911e : j.f5911e.a();
        B bC = B.f32654a.c(z3, cVar.f5857d);
        Integer numValueOf = Integer.valueOf(this.f5859f);
        Integer numValueOf2 = Integer.valueOf(cVar.f5859f);
        j0.f32722a.getClass();
        t0 t0Var = t0.f32764a;
        B b8 = bC.b(numValueOf, numValueOf2, t0Var).a(this.f5858e, cVar.f5858e).a(this.f5860g, cVar.f5860g).c(z7, cVar.f5854a).b(Integer.valueOf(this.f5865n), Integer.valueOf(cVar.f5865n), t0Var);
        int i7 = this.f5864m;
        Integer numValueOf3 = Integer.valueOf(i7);
        int i9 = cVar.f5864m;
        B b10 = b8.b(numValueOf3, Integer.valueOf(i9), this.f5856c.f39099u ? j.f5911e.a() : j.f5912f).c(this.j, cVar.j).b(Integer.valueOf(this.f5861h), Integer.valueOf(cVar.f5861h), t0Var).a(this.f5862i, cVar.f5862i).b(Integer.valueOf(this.k), Integer.valueOf(cVar.k), k0VarA).b(Integer.valueOf(this.f5863l), Integer.valueOf(cVar.f5863l), k0VarA);
        Integer numValueOf4 = Integer.valueOf(i7);
        Integer numValueOf5 = Integer.valueOf(i9);
        if (!A.a(this.f5855b, cVar.f5855b)) {
            k0VarA = j.f5912f;
        }
        return b10.b(numValueOf4, numValueOf5, k0VarA).e();
    }
}
