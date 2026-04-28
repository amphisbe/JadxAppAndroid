package w;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f38420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f38421b;

    public static long a(e eVar, long j) {
        n nVar = eVar.f38411d;
        if (nVar instanceof i) {
            return j;
        }
        ArrayList arrayList = eVar.k;
        int size = arrayList.size();
        long jMin = j;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof e) {
                e eVar2 = (e) dVar;
                if (eVar2.f38411d != nVar) {
                    jMin = Math.min(jMin, a(eVar2, ((long) eVar2.f38413f) + j));
                }
            }
        }
        if (eVar != nVar.f38437i) {
            return jMin;
        }
        long j9 = nVar.j();
        e eVar3 = nVar.f38436h;
        long j10 = j - j9;
        return Math.min(Math.min(jMin, a(eVar3, j10)), j10 - ((long) eVar3.f38413f));
    }

    public static long b(e eVar, long j) {
        n nVar = eVar.f38411d;
        if (nVar instanceof i) {
            return j;
        }
        ArrayList arrayList = eVar.k;
        int size = arrayList.size();
        long jMax = j;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof e) {
                e eVar2 = (e) dVar;
                if (eVar2.f38411d != nVar) {
                    jMax = Math.max(jMax, b(eVar2, ((long) eVar2.f38413f) + j));
                }
            }
        }
        if (eVar != nVar.f38436h) {
            return jMax;
        }
        long j9 = nVar.j();
        e eVar3 = nVar.f38437i;
        long j10 = j + j9;
        return Math.max(Math.max(jMax, b(eVar3, j10)), j10 - ((long) eVar3.f38413f));
    }
}
