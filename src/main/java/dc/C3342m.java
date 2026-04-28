package dc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w.C4547a;

/* JADX INFO: renamed from: dc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3342m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31231a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f31234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f31235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f31236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f31237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f31238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f31239i;

    public /* synthetic */ C3342m() {
    }

    public void a(w.e eVar, int i7, ArrayList arrayList, w.k kVar) {
        w.n nVar = eVar.f38411d;
        if (nVar.f38431c == null) {
            v.e eVar2 = (v.e) this.f31234d;
            if (nVar == eVar2.f37953d || nVar == eVar2.f37955e) {
                return;
            }
            if (kVar == null) {
                kVar = new w.k();
                kVar.f38420a = null;
                kVar.f38421b = new ArrayList();
                kVar.f38420a = nVar;
                arrayList.add(kVar);
            }
            nVar.f38431c = kVar;
            kVar.f38421b.add(nVar);
            w.e eVar3 = nVar.f38436h;
            for (w.d dVar : eVar3.k) {
                if (dVar instanceof w.e) {
                    a((w.e) dVar, i7, arrayList, kVar);
                }
            }
            w.e eVar4 = nVar.f38437i;
            for (w.d dVar2 : eVar4.k) {
                if (dVar2 instanceof w.e) {
                    a((w.e) dVar2, i7, arrayList, kVar);
                }
            }
            if (i7 == 1 && (nVar instanceof w.l)) {
                for (w.d dVar3 : ((w.l) nVar).k.k) {
                    if (dVar3 instanceof w.e) {
                        a((w.e) dVar3, i7, arrayList, kVar);
                    }
                }
            }
            Iterator it = eVar3.f38417l.iterator();
            while (it.hasNext()) {
                a((w.e) it.next(), i7, arrayList, kVar);
            }
            Iterator it2 = eVar4.f38417l.iterator();
            while (it2.hasNext()) {
                a((w.e) it2.next(), i7, arrayList, kVar);
            }
            if (i7 == 1 && (nVar instanceof w.l)) {
                Iterator it3 = ((w.l) nVar).k.f38417l.iterator();
                while (it3.hasNext()) {
                    a((w.e) it3.next(), i7, arrayList, kVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(v.e r17) {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C3342m.b(v.e):void");
    }

    public void c() {
        ArrayList<w.n> arrayList = (ArrayList) this.f31236f;
        arrayList.clear();
        v.e eVar = (v.e) this.f31235e;
        eVar.f37953d.f();
        eVar.f37955e.f();
        arrayList.add(eVar.f37953d);
        arrayList.add(eVar.f37955e);
        HashSet hashSet = null;
        for (v.d dVar : eVar.f37998q0) {
            if (dVar instanceof v.h) {
                w.h hVar = new w.h(dVar);
                dVar.f37953d.f();
                dVar.f37955e.f();
                hVar.f38434f = ((v.h) dVar).f38064u0;
                arrayList.add(hVar);
            } else {
                if (dVar.x()) {
                    if (dVar.f37949b == null) {
                        dVar.f37949b = new w.c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f37949b);
                } else {
                    arrayList.add(dVar.f37953d);
                }
                if (dVar.y()) {
                    if (dVar.f37951c == null) {
                        dVar.f37951c = new w.c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f37951c);
                } else {
                    arrayList.add(dVar.f37955e);
                }
                if (dVar instanceof v.i) {
                    arrayList.add(new w.i(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((w.n) it.next()).f();
        }
        for (w.n nVar : arrayList) {
            if (nVar.f38430b != eVar) {
                nVar.d();
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f31239i;
        arrayList2.clear();
        v.e eVar2 = (v.e) this.f31234d;
        e(eVar2.f37953d, 0, arrayList2);
        e(eVar2.f37955e, 1, arrayList2);
        this.f31232b = false;
    }

    public int d(v.e eVar, int i7) {
        ArrayList arrayList;
        int i9;
        int i10;
        long jMax;
        float f5;
        v.e eVar2 = eVar;
        ArrayList arrayList2 = (ArrayList) this.f31239i;
        int size = arrayList2.size();
        int i11 = 0;
        long jMax2 = 0;
        while (i11 < size) {
            w.n nVar = ((w.k) arrayList2.get(i11)).f38420a;
            if (!(nVar instanceof w.c) ? !(i7 != 0 ? (nVar instanceof w.l) : (nVar instanceof w.j)) : ((w.c) nVar).f38434f != i7) {
                w.e eVar3 = (i7 == 0 ? eVar2.f37953d : eVar2.f37955e).f38436h;
                w.e eVar4 = (i7 == 0 ? eVar2.f37953d : eVar2.f37955e).f38437i;
                boolean zContains = nVar.f38436h.f38417l.contains(eVar3);
                w.e eVar5 = nVar.f38437i;
                boolean zContains2 = eVar5.f38417l.contains(eVar4);
                long j = nVar.j();
                w.e eVar6 = nVar.f38436h;
                if (zContains && zContains2) {
                    long jB = w.k.b(eVar6, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i9 = size;
                    long jA = w.k.a(eVar5, 0L);
                    long j9 = jB - j;
                    int i12 = eVar5.f38413f;
                    arrayList = arrayList3;
                    i10 = i11;
                    if (j9 >= (-i12)) {
                        j9 += (long) i12;
                    }
                    long j10 = (-jA) - j;
                    long j11 = eVar6.f38413f;
                    long j12 = j10 - j11;
                    if (j12 >= j11) {
                        j12 -= j11;
                    }
                    v.d dVar = nVar.f38430b;
                    if (i7 == 0) {
                        f5 = dVar.f37954d0;
                    } else if (i7 == 1) {
                        f5 = dVar.f37956e0;
                    } else {
                        dVar.getClass();
                        f5 = -1.0f;
                    }
                    float f10 = f5 > 0.0f ? (long) ((j9 / (1.0f - f5)) + (j12 / f5)) : 0L;
                    jMax = (((long) eVar6.f38413f) + ((((long) ((f10 * f5) + 0.5f)) + j) + ((long) AbstractC3879d.e(1.0f, f5, f10, 0.5f)))) - ((long) eVar5.f38413f);
                } else {
                    arrayList = arrayList2;
                    i9 = size;
                    i10 = i11;
                    jMax = zContains ? Math.max(w.k.b(eVar6, eVar6.f38413f), ((long) eVar6.f38413f) + j) : zContains2 ? Math.max(-w.k.a(eVar5, eVar5.f38413f), ((long) (-eVar5.f38413f)) + j) : (nVar.j() + ((long) eVar6.f38413f)) - ((long) eVar5.f38413f);
                }
            } else {
                arrayList = arrayList2;
                i9 = size;
                i10 = i11;
                jMax = 0;
            }
            jMax2 = Math.max(jMax2, jMax);
            i11 = i10 + 1;
            eVar2 = eVar;
            size = i9;
            arrayList2 = arrayList;
        }
        return (int) jMax2;
    }

    public void e(w.n nVar, int i7, ArrayList arrayList) {
        w.e eVar;
        Iterator it = nVar.f38436h.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = nVar.f38437i;
            if (!zHasNext) {
                break;
            }
            w.d dVar = (w.d) it.next();
            if (dVar instanceof w.e) {
                a((w.e) dVar, i7, arrayList, null);
            } else if (dVar instanceof w.n) {
                a(((w.n) dVar).f38436h, i7, arrayList, null);
            }
        }
        for (w.d dVar2 : eVar.k) {
            if (dVar2 instanceof w.e) {
                a((w.e) dVar2, i7, arrayList, null);
            } else if (dVar2 instanceof w.n) {
                a(((w.n) dVar2).f38437i, i7, arrayList, null);
            }
        }
        if (i7 == 1) {
            for (w.d dVar3 : ((w.l) nVar).k.k) {
                if (dVar3 instanceof w.e) {
                    a((w.e) dVar3, i7, arrayList, null);
                }
            }
        }
    }

    public void f(int i7, int i9, int i10, int i11, v.d dVar) {
        w.b bVar = (w.b) this.f31238h;
        bVar.f38398a = i7;
        bVar.f38399b = i10;
        bVar.f38400c = i9;
        bVar.f38401d = i11;
        ((androidx.constraintlayout.widget.e) this.f31237g).b(dVar, bVar);
        dVar.O(bVar.f38402e);
        dVar.L(bVar.f38403f);
        dVar.f37926E = bVar.f38405h;
        dVar.I(bVar.f38404g);
    }

    public void g() {
        C4547a c4547a;
        for (v.d dVar : ((v.e) this.f31234d).f37998q0) {
            if (!dVar.f37947a) {
                int[] iArr = dVar.f37975p0;
                boolean z3 = false;
                int i7 = iArr[0];
                int i9 = iArr[1];
                int i10 = dVar.f37977r;
                int i11 = dVar.f37978s;
                boolean z7 = i7 == 2 || (i7 == 3 && i10 == 1);
                if (i9 == 2 || (i9 == 3 && i11 == 1)) {
                    z3 = true;
                }
                w.f fVar = dVar.f37953d.f38433e;
                boolean z10 = fVar.j;
                w.f fVar2 = dVar.f37955e.f38433e;
                boolean z11 = fVar2.j;
                if (z10 && z11) {
                    f(1, fVar.f38414g, 1, fVar2.f38414g, dVar);
                    dVar.f37947a = true;
                } else if (z10 && z3) {
                    f(1, fVar.f38414g, 2, fVar2.f38414g, dVar);
                    if (i9 == 3) {
                        dVar.f37955e.f38433e.f38418m = dVar.k();
                    } else {
                        dVar.f37955e.f38433e.d(dVar.k());
                        dVar.f37947a = true;
                    }
                } else if (z11 && z7) {
                    f(2, fVar.f38414g, 1, fVar2.f38414g, dVar);
                    if (i7 == 3) {
                        dVar.f37953d.f38433e.f38418m = dVar.q();
                    } else {
                        dVar.f37953d.f38433e.d(dVar.q());
                        dVar.f37947a = true;
                    }
                }
                if (dVar.f37947a && (c4547a = dVar.f37955e.f38422l) != null) {
                    c4547a.d(dVar.f37948a0);
                }
            }
        }
    }

    public String toString() {
        switch (this.f31231a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                if (this.f31232b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f31233c) {
                    arrayList.add("isDirectory");
                }
                Long l9 = (Long) this.f31235e;
                if (l9 != null) {
                    arrayList.add("byteCount=" + l9);
                }
                Long l10 = (Long) this.f31236f;
                if (l10 != null) {
                    arrayList.add("createdAt=" + l10);
                }
                Long l11 = (Long) this.f31237g;
                if (l11 != null) {
                    arrayList.add("lastModifiedAt=" + l11);
                }
                Long l12 = (Long) this.f31238h;
                if (l12 != null) {
                    arrayList.add("lastAccessedAt=" + l12);
                }
                Map map = (Map) this.f31239i;
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return K9.t.J0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public C3342m(boolean z3, boolean z7, A a3, Long l9, Long l10, Long l11, Long l12, Map extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f31232b = z3;
        this.f31233c = z7;
        this.f31234d = a3;
        this.f31235e = l9;
        this.f31236f = l10;
        this.f31237g = l11;
        this.f31238h = l12;
        this.f31239i = K9.F.I(extras);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3342m(boolean z3, boolean z7, A a3, Long l9, Long l10, Long l11, Long l12) {
        this(z3, z7, a3, l9, l10, l11, l12, K9.x.f4883a);
        K9.F.x();
    }
}
