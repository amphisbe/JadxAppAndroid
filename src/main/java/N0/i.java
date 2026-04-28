package N0;

import h6.B;
import h6.j0;
import h6.k0;
import h6.l0;
import h6.t0;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5909g;

    public i(C4655q c4655q, e eVar, int i7, boolean z3) {
        this.f5904b = eVar;
        float f5 = c4655q.f39185s;
        int i9 = c4655q.f39184r;
        int i10 = c4655q.f39183q;
        int i11 = c4655q.f39176h;
        boolean z7 = true;
        int i12 = 0;
        this.f5903a = z3 && (i10 == -1 || i10 <= eVar.f39081a) && ((i9 == -1 || i9 <= eVar.f39082b) && ((f5 == -1.0f || f5 <= ((float) eVar.f39083c)) && (i11 == -1 || i11 <= eVar.f39084d)));
        if (!z3 || ((i10 != -1 && i10 < eVar.f39085e) || ((i9 != -1 && i9 < eVar.f39086f) || ((f5 != -1.0f && f5 < eVar.f39087g) || (i11 != -1 && i11 < eVar.f39088h))))) {
            z7 = false;
        }
        this.f5905c = z7;
        this.f5906d = j.F0(i7, false);
        this.f5907e = i11;
        this.f5908f = c4655q.b();
        while (true) {
            l0 l0Var = eVar.f39090l;
            if (i12 >= l0Var.size()) {
                i12 = Integer.MAX_VALUE;
                break;
            }
            String str = c4655q.f39178l;
            if (str != null && str.equals(l0Var.get(i12))) {
                break;
            } else {
                i12++;
            }
        }
        this.f5909g = i12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i iVar) {
        boolean z3 = this.f5906d;
        boolean z7 = this.f5903a;
        k0 k0VarA = (z7 && z3) ? j.f5911e : j.f5911e.a();
        B bC = B.f32654a.c(z3, iVar.f5906d).c(z7, iVar.f5903a).c(this.f5905c, iVar.f5905c);
        Integer numValueOf = Integer.valueOf(this.f5909g);
        Integer numValueOf2 = Integer.valueOf(iVar.f5909g);
        j0.f32722a.getClass();
        B b8 = bC.b(numValueOf, numValueOf2, t0.f32764a);
        int i7 = this.f5907e;
        Integer numValueOf3 = Integer.valueOf(i7);
        int i9 = iVar.f5907e;
        return b8.b(numValueOf3, Integer.valueOf(i9), this.f5904b.f39099u ? j.f5911e.a() : j.f5912f).b(Integer.valueOf(this.f5908f), Integer.valueOf(iVar.f5908f), k0VarA).b(Integer.valueOf(i7), Integer.valueOf(i9), k0VarA).e();
    }
}
