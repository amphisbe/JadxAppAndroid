package D2;

import android.util.Log;
import c3.C1034b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P2.a f1329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.applinks.a f1330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1331e;

    public l(Class cls, Class cls2, Class cls3, List list, P2.a aVar, com.facebook.applinks.a aVar2) {
        this.f1327a = cls;
        this.f1328b = list;
        this.f1329c = aVar;
        this.f1330d = aVar2;
        this.f1331e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final B a(int i7, int i9, A0.o oVar, B2.h hVar, com.bumptech.glide.load.data.g gVar) {
        B bA;
        B2.l lVar;
        int iO0;
        boolean z3;
        boolean z7;
        boolean z10;
        boolean z11;
        Object c0376f;
        com.facebook.applinks.a aVar = this.f1330d;
        List list = (List) aVar.c();
        try {
            B b8 = b(gVar, i7, i9, hVar, list);
            aVar.a(list);
            k kVar = (k) oVar.f53c;
            kVar.getClass();
            Class<?> cls = b8.get().getClass();
            int i10 = oVar.f52b;
            i iVar = kVar.f1303a;
            B2.k kVarF = null;
            if (i10 != 4) {
                B2.l lVarE = iVar.e(cls);
                bA = lVarE.a(kVar.f1310h, b8, kVar.f1312l, kVar.f1313m);
                lVar = lVarE;
            } else {
                bA = b8;
                lVar = null;
            }
            if (!b8.equals(bA)) {
                b8.recycle();
            }
            if (((Pb.C) iVar.f1281c.f16575b.f11995d).f(bA.b()) != null) {
                C1034b c1034b = iVar.f1281c.f16575b;
                c1034b.getClass();
                kVarF = ((Pb.C) c1034b.f11995d).f(bA.b());
                if (kVarF == null) {
                    throw new com.bumptech.glide.h(bA.b());
                }
                iO0 = kVarF.o0(kVar.f1315o);
            } else {
                iO0 = 3;
            }
            B2.e eVar = kVar.f1321u;
            ArrayList arrayListB = iVar.b();
            int size = arrayListB.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    z3 = false;
                    break;
                }
                if (((H2.p) arrayListB.get(i11)).f3766a.equals(eVar)) {
                    z3 = true;
                    break;
                }
                i11++;
            }
            switch (kVar.f1314n.f1335a) {
                default:
                    z7 = true;
                    if (((z3 || i10 != 3) && i10 != 1) || iO0 != 2) {
                    }
                case 0:
                case 1:
                    z7 = false;
                    break;
            }
            if (z7) {
                if (kVarF == null) {
                    throw new com.bumptech.glide.h(bA.get().getClass());
                }
                int iD = AbstractC4428f.d(iO0);
                if (iD == 0) {
                    z10 = true;
                    z11 = false;
                    c0376f = new C0376f(kVar.f1321u, kVar.f1311i);
                } else {
                    if (iD != 1) {
                        throw new IllegalArgumentException("Unknown strategy: ".concat(iO0 != 1 ? iO0 != 2 ? iO0 != 3 ? "null" : "NONE" : "TRANSFORMED" : "SOURCE"));
                    }
                    z10 = true;
                    z11 = false;
                    c0376f = new D(iVar.f1281c.f16574a, kVar.f1321u, kVar.f1311i, kVar.f1312l, kVar.f1313m, lVar, cls, kVar.f1315o);
                }
                A a3 = (A) A.f1230e.c();
                a3.f1234d = z11;
                a3.f1233c = z10;
                a3.f1232b = bA;
                com.facebook.applinks.a aVar2 = kVar.f1308f;
                aVar2.f19557b = c0376f;
                aVar2.f19558c = kVarF;
                aVar2.f19559d = a3;
                bA = a3;
            }
            return this.f1329c.l(bA, hVar);
        } catch (Throwable th) {
            aVar.a(list);
            throw th;
        }
    }

    public final B b(com.bumptech.glide.load.data.g gVar, int i7, int i9, B2.h hVar, List list) throws w {
        List list2 = this.f1328b;
        int size = list2.size();
        B b8 = null;
        for (int i10 = 0; i10 < size; i10++) {
            B2.j jVar = (B2.j) list2.get(i10);
            try {
                if (jVar.a(gVar.d(), hVar)) {
                    b8 = jVar.b(gVar.d(), i7, i9, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e2);
                }
                list.add(e2);
            }
            if (b8 != null) {
                break;
            }
        }
        if (b8 != null) {
            return b8;
        }
        throw new w(this.f1331e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f1327a + ", decoders=" + this.f1328b + ", transcoder=" + this.f1329c + '}';
    }
}
