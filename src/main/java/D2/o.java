package D2;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import r6.C4350b;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f1338h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4350b f1340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F2.e f1341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B6.e f1342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f1343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B8.d f1344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y1.h f1345g;

    public o(F2.e eVar, R1.q qVar, G2.b bVar, G2.b bVar2, G2.b bVar3, G2.b bVar4) {
        this.f1341c = eVar;
        n nVar = new n(qVar);
        Y1.h hVar = new Y1.h(5);
        this.f1345g = hVar;
        synchronized (this) {
            synchronized (hVar) {
                hVar.f8621e = this;
            }
        }
        this.f1340b = new C4350b();
        this.f1339a = new y(0);
        this.f1342d = new B6.e(bVar, bVar2, bVar3, bVar4, this, this);
        this.f1344f = new B8.d(nVar);
        this.f1343e = new F(0);
        eVar.f2910d = this;
    }

    public static void c(String str, long j, t tVar) {
        StringBuilder sbC = AbstractC4428f.c(str, " in ");
        sbC.append(X2.h.a(j));
        sbC.append("ms, key: ");
        sbC.append(tVar);
        Log.v("Engine", sbC.toString());
    }

    public static void f(B b8) {
        if (!(b8 instanceof u)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((u) b8).c();
    }

    public final com.facebook.applinks.a a(com.bumptech.glide.f fVar, Object obj, B2.e eVar, int i7, int i9, Class cls, Class cls2, com.bumptech.glide.g gVar, m mVar, X2.c cVar, boolean z3, boolean z7, B2.h hVar, boolean z10, boolean z11, T2.f fVar2, X2.f fVar3) {
        long jElapsedRealtimeNanos;
        if (f1338h) {
            int i10 = X2.h.f8298b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        long j = jElapsedRealtimeNanos;
        this.f1340b.getClass();
        t tVar = new t(obj, eVar, i7, i9, cVar, cls, cls2, hVar);
        synchronized (this) {
            try {
                u uVarB = b(tVar, z10, j);
                if (uVarB == null) {
                    return g(fVar, obj, eVar, i7, i9, cls, cls2, gVar, mVar, cVar, z3, z7, hVar, z10, z11, fVar2, fVar3, tVar, j);
                }
                fVar2.i(uVarB, 5, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final u b(t tVar, boolean z3, long j) {
        u uVar;
        Object obj;
        if (!z3) {
            return null;
        }
        Y1.h hVar = this.f1345g;
        synchronized (hVar) {
            C0373c c0373c = (C0373c) ((HashMap) hVar.f8619c).get(tVar);
            if (c0373c == null) {
                uVar = null;
            } else {
                uVar = (u) c0373c.get();
                if (uVar == null) {
                    hVar.o(c0373c);
                }
            }
        }
        if (uVar != null) {
            uVar.a();
        }
        if (uVar != null) {
            if (f1338h) {
                c("Loaded resource from active resources", j, tVar);
            }
            return uVar;
        }
        F2.e eVar = this.f1341c;
        synchronized (eVar) {
            X2.i iVar = (X2.i) eVar.f8301a.remove(tVar);
            if (iVar == null) {
                obj = null;
            } else {
                eVar.f8303c -= (long) iVar.f8300b;
                obj = iVar.f8299a;
            }
        }
        B b8 = (B) obj;
        u uVar2 = b8 == null ? null : b8 instanceof u ? (u) b8 : new u(b8, true, true, tVar, this);
        if (uVar2 != null) {
            uVar2.a();
            this.f1345g.d(tVar, uVar2);
        }
        if (uVar2 == null) {
            return null;
        }
        if (f1338h) {
            c("Loaded resource from cache", j, tVar);
        }
        return uVar2;
    }

    public final synchronized void d(s sVar, t tVar, u uVar) {
        if (uVar != null) {
            try {
                if (uVar.f1381a) {
                    this.f1345g.d(tVar, uVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y yVar = this.f1339a;
        yVar.getClass();
        sVar.getClass();
        HashMap map = yVar.f1396a;
        if (sVar.equals(map.get(tVar))) {
            map.remove(tVar);
        }
    }

    public final void e(t tVar, u uVar) {
        Y1.h hVar = this.f1345g;
        synchronized (hVar) {
            C0373c c0373c = (C0373c) ((HashMap) hVar.f8619c).remove(tVar);
            if (c0373c != null) {
                c0373c.f1267c = null;
                c0373c.clear();
            }
        }
        if (uVar.f1381a) {
        } else {
            this.f1343e.q(uVar, false);
        }
    }

    public final com.facebook.applinks.a g(com.bumptech.glide.f fVar, Object obj, B2.e eVar, int i7, int i9, Class cls, Class cls2, com.bumptech.glide.g gVar, m mVar, X2.c cVar, boolean z3, boolean z7, B2.h hVar, boolean z10, boolean z11, T2.f fVar2, X2.f fVar3, t tVar, long j) {
        s sVar = (s) this.f1339a.f1396a.get(tVar);
        if (sVar != null) {
            sVar.b(fVar2, fVar3);
            if (f1338h) {
                c("Added to existing load", j, tVar);
            }
            return new com.facebook.applinks.a(this, fVar2, sVar);
        }
        s sVar2 = (s) ((com.facebook.applinks.a) this.f1342d.f552g).c();
        synchronized (sVar2) {
            sVar2.k = tVar;
            sVar2.f1362l = z10;
            sVar2.f1363m = z11;
        }
        B8.d dVar = this.f1344f;
        k kVar = (k) ((com.facebook.applinks.a) dVar.f578d).c();
        int i10 = dVar.f576b;
        dVar.f576b = i10 + 1;
        i iVar = kVar.f1303a;
        iVar.f1281c = fVar;
        iVar.f1282d = obj;
        iVar.f1290n = eVar;
        iVar.f1283e = i7;
        iVar.f1284f = i9;
        iVar.f1292p = mVar;
        iVar.f1285g = cls;
        iVar.f1286h = kVar.f1306d;
        iVar.k = cls2;
        iVar.f1291o = gVar;
        iVar.f1287i = hVar;
        iVar.j = cVar;
        iVar.f1293q = z3;
        iVar.f1294r = z7;
        kVar.f1310h = fVar;
        kVar.f1311i = eVar;
        kVar.j = gVar;
        kVar.k = tVar;
        kVar.f1312l = i7;
        kVar.f1313m = i9;
        kVar.f1314n = mVar;
        kVar.f1315o = hVar;
        kVar.f1316p = sVar2;
        kVar.f1317q = i10;
        kVar.f1301D = 1;
        kVar.f1319s = obj;
        y yVar = this.f1339a;
        yVar.getClass();
        yVar.f1396a.put(tVar, sVar2);
        sVar2.b(fVar2, fVar3);
        synchronized (sVar2) {
            sVar2.f1370t = kVar;
            int iH = kVar.h(1);
            ((iH == 2 || iH == 3) ? sVar2.f1359g : sVar2.f1363m ? sVar2.f1361i : sVar2.f1360h).execute(kVar);
        }
        if (f1338h) {
            c("Started new load", j, tVar);
        }
        return new com.facebook.applinks.a(this, fVar2, sVar2);
    }
}
