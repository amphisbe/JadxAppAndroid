package D0;

import java.util.ArrayList;
import java.util.TreeSet;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeSet f1192c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1193d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f1194e;

    public k(int i7, String str, p pVar) {
        this.f1190a = i7;
        this.f1191b = str;
        this.f1194e = pVar;
    }

    public final long a(long j, long j9) {
        A0.b.e(j >= 0);
        A0.b.e(j9 >= 0);
        v vVarB = b(j, j9);
        boolean z3 = vVarB.f1178d;
        long j10 = vVarB.f1177c;
        if (!z3) {
            return -Math.min(j10 != -1 ? j10 : Long.MAX_VALUE, j9);
        }
        long j11 = j + j9;
        long j12 = j11 >= 0 ? j11 : Long.MAX_VALUE;
        long jMax = vVarB.f1176b + j10;
        if (jMax < j12) {
            for (v vVar : this.f1192c.tailSet(vVarB, false)) {
                long j13 = vVar.f1176b;
                if (j13 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j13 + vVar.f1177c);
                if (jMax >= j12) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j9);
    }

    public final v b(long j, long j9) {
        v vVar = new v(this.f1191b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f1192c;
        v vVar2 = (v) treeSet.floor(vVar);
        if (vVar2 != null && vVar2.f1176b + vVar2.f1177c > j) {
            return vVar2;
        }
        v vVar3 = (v) treeSet.ceiling(vVar);
        if (vVar3 != null) {
            long j10 = vVar3.f1176b - j;
            j9 = j9 == -1 ? j10 : Math.min(j10, j9);
        }
        return new v(this.f1191b, j, j9, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j9) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1193d;
            if (i7 >= arrayList.size()) {
                return false;
            }
            j jVar = (j) arrayList.get(i7);
            long j10 = jVar.f1189b;
            long j11 = jVar.f1188a;
            if (j10 == -1) {
                if (j >= j11) {
                    return true;
                }
            } else if (j9 != -1 && j11 <= j && j + j9 <= j11 + j10) {
                return true;
            }
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f1190a == kVar.f1190a && this.f1191b.equals(kVar.f1191b) && this.f1192c.equals(kVar.f1192c) && this.f1194e.equals(kVar.f1194e);
    }

    public final int hashCode() {
        return this.f1194e.hashCode() + AbstractC3879d.f(this.f1190a * 31, 31, this.f1191b);
    }
}
