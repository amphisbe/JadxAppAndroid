package D2;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import m.AbstractC3879d;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC0377g, Runnable, Comparable, Y2.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public volatile boolean f1298A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f1299B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f1300C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f1301D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1302E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f1306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.applinks.a f1307e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.f f1310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B2.e f1311i;
    public com.bumptech.glide.g j;
    public t k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public m f1314n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B2.h f1315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s f1316p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1317q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1318r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f1319s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Thread f1320t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B2.e f1321u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public B2.e f1322v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f1323w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.bumptech.glide.load.data.e f1324x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile h f1325y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile boolean f1326z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f1303a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1304b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y2.e f1305c = new Y2.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.facebook.applinks.a f1308f = new com.facebook.applinks.a(3, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f1309g = new j();

    public k(n nVar, com.facebook.applinks.a aVar) {
        this.f1306d = nVar;
        this.f1307e = aVar;
    }

    @Override // Y2.b
    public final Y2.e a() {
        return this.f1305c;
    }

    @Override // D2.InterfaceC0377g
    public final void b(B2.e eVar, Exception exc, com.bumptech.glide.load.data.e eVar2, int i7) {
        eVar2.a();
        w wVar = new w("Fetching data failed", Collections.singletonList(exc));
        Class clsB = eVar2.b();
        wVar.f1392b = eVar;
        wVar.f1393c = i7;
        wVar.f1394d = clsB;
        this.f1304b.add(wVar);
        if (Thread.currentThread() == this.f1320t) {
            m();
            return;
        }
        this.f1301D = 2;
        s sVar = this.f1316p;
        (sVar.f1363m ? sVar.f1361i : sVar.f1360h).execute(this);
    }

    @Override // D2.InterfaceC0377g
    public final void c(B2.e eVar, Object obj, com.bumptech.glide.load.data.e eVar2, int i7, B2.e eVar3) {
        this.f1321u = eVar;
        this.f1323w = obj;
        this.f1324x = eVar2;
        this.f1302E = i7;
        this.f1322v = eVar3;
        this.f1299B = eVar != this.f1303a.a().get(0);
        if (Thread.currentThread() == this.f1320t) {
            f();
            return;
        }
        this.f1301D = 3;
        s sVar = this.f1316p;
        (sVar.f1363m ? sVar.f1361i : sVar.f1360h).execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k kVar = (k) obj;
        int iOrdinal = this.j.ordinal() - kVar.j.ordinal();
        return iOrdinal == 0 ? this.f1317q - kVar.f1317q : iOrdinal;
    }

    public final B d(com.bumptech.glide.load.data.e eVar, Object obj, int i7) {
        if (obj == null) {
            return null;
        }
        try {
            int i9 = X2.h.f8298b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            B bE = e(i7, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + bE, null);
            }
            return bE;
        } finally {
            eVar.a();
        }
    }

    public final B e(int i7, Object obj) {
        com.bumptech.glide.load.data.g gVarA;
        z zVarC = this.f1303a.c(obj.getClass());
        B2.h hVar = this.f1315o;
        boolean z3 = i7 == 4 || this.f1303a.f1294r;
        B2.g gVar = K2.p.f4656i;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool == null || (bool.booleanValue() && !z3)) {
            hVar = new B2.h();
            hVar.f477b.j(this.f1315o.f477b);
            hVar.f477b.put(gVar, Boolean.valueOf(z3));
        }
        B2.h hVar2 = hVar;
        com.bumptech.glide.load.data.h hVar3 = (com.bumptech.glide.load.data.h) this.f1310h.f16575b.f11996e;
        synchronized (hVar3) {
            try {
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) hVar3.f16624b).get(obj.getClass());
                if (fVar == null) {
                    Iterator it = ((HashMap) hVar3.f16624b).values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.b().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.h.f16622c;
                }
                gVarA = fVar.a(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return zVarC.a(this.f1312l, this.f1313m, new A0.o(i7, 3, this), hVar2, gVarA);
        } finally {
            gVarA.a();
        }
    }

    public final void f() {
        B bD;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.f1318r, "Retrieved data", "data: " + this.f1323w + ", cache key: " + this.f1321u + ", fetcher: " + this.f1324x);
        }
        A a3 = null;
        try {
            bD = d(this.f1324x, this.f1323w, this.f1302E);
        } catch (w e2) {
            B2.e eVar = this.f1322v;
            int i7 = this.f1302E;
            e2.f1392b = eVar;
            e2.f1393c = i7;
            e2.f1394d = null;
            this.f1304b.add(e2);
            bD = null;
        }
        if (bD == null) {
            m();
            return;
        }
        int i9 = this.f1302E;
        boolean z3 = this.f1299B;
        if (bD instanceof x) {
            ((x) bD).initialize();
        }
        if (((A) this.f1308f.f19559d) != null) {
            a3 = (A) A.f1230e.c();
            a3.f1234d = false;
            a3.f1233c = true;
            a3.f1232b = bD;
            bD = a3;
        }
        o();
        s sVar = this.f1316p;
        synchronized (sVar) {
            sVar.f1364n = bD;
            sVar.f1365o = i9;
            sVar.f1372v = z3;
        }
        synchronized (sVar) {
            try {
                sVar.f1354b.a();
                if (sVar.f1371u) {
                    sVar.f1364n.recycle();
                    sVar.g();
                } else {
                    if (sVar.f1353a.f1351a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (sVar.f1366p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    Z5.e eVar2 = sVar.f1357e;
                    B b8 = sVar.f1364n;
                    boolean z7 = sVar.f1362l;
                    t tVar = sVar.k;
                    o oVar = sVar.f1355c;
                    eVar2.getClass();
                    sVar.f1369s = new u(b8, z7, true, tVar, oVar);
                    sVar.f1366p = true;
                    r rVar = sVar.f1353a;
                    rVar.getClass();
                    ArrayList<q> arrayList = new ArrayList(rVar.f1351a);
                    sVar.e(arrayList.size() + 1);
                    sVar.f1358f.d(sVar, sVar.k, sVar.f1369s);
                    for (q qVar : arrayList) {
                        qVar.f1350b.execute(new p(sVar, qVar.f1349a, 1));
                    }
                    sVar.d();
                }
            } finally {
            }
        }
        this.f1300C = 5;
        try {
            com.facebook.applinks.a aVar = this.f1308f;
            if (((A) aVar.f19559d) != null) {
                n nVar = this.f1306d;
                B2.h hVar = this.f1315o;
                aVar.getClass();
                try {
                    nVar.a().a((B2.e) aVar.f19557b, new com.facebook.applinks.a(2, (B2.k) aVar.f19558c, (A) aVar.f19559d, hVar));
                    ((A) aVar.f19559d).c();
                } catch (Throwable th) {
                    ((A) aVar.f19559d).c();
                    throw th;
                }
            }
            j jVar = this.f1309g;
            synchronized (jVar) {
                jVar.f1296b = true;
                zA = jVar.a();
            }
            if (zA) {
                k();
            }
        } finally {
            if (a3 != null) {
                a3.c();
            }
        }
    }

    public final h g() {
        int iD = AbstractC4428f.d(this.f1300C);
        i iVar = this.f1303a;
        if (iD == 1) {
            return new C(iVar, this);
        }
        if (iD == 2) {
            return new C0375e(iVar.a(), iVar, this);
        }
        if (iD == 3) {
            return new G(iVar, this);
        }
        if (iD == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(AbstractC4549a.u(this.f1300C)));
    }

    public final int h(int i7) {
        boolean z3;
        boolean z7;
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            switch (this.f1314n.f1335a) {
                case 0:
                case 1:
                    z3 = false;
                    break;
                default:
                    z3 = true;
                    break;
            }
            if (z3) {
                return 2;
            }
            return h(2);
        }
        if (iD != 1) {
            if (iD == 2) {
                return 4;
            }
            if (iD == 3 || iD == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(AbstractC4549a.u(i7)));
        }
        switch (this.f1314n.f1335a) {
            case 0:
                z7 = false;
                break;
            case 1:
            default:
                z7 = true;
                break;
        }
        if (z7) {
            return 3;
        }
        return h(3);
    }

    public final void i(long j, String str, String str2) {
        StringBuilder sbC = AbstractC4428f.c(str, " in ");
        sbC.append(X2.h.a(j));
        sbC.append(", load key: ");
        sbC.append(this.k);
        sbC.append(str2 != null ? ", ".concat(str2) : "");
        sbC.append(", thread: ");
        sbC.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbC.toString());
    }

    public final void j() {
        boolean zA;
        o();
        w wVar = new w("Failed to load resource", new ArrayList(this.f1304b));
        s sVar = this.f1316p;
        synchronized (sVar) {
            sVar.f1367q = wVar;
        }
        synchronized (sVar) {
            try {
                sVar.f1354b.a();
                if (sVar.f1371u) {
                    sVar.g();
                } else {
                    if (sVar.f1353a.f1351a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (sVar.f1368r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    sVar.f1368r = true;
                    t tVar = sVar.k;
                    r rVar = sVar.f1353a;
                    rVar.getClass();
                    ArrayList<q> arrayList = new ArrayList(rVar.f1351a);
                    sVar.e(arrayList.size() + 1);
                    sVar.f1358f.d(sVar, tVar, null);
                    for (q qVar : arrayList) {
                        qVar.f1350b.execute(new p(sVar, qVar.f1349a, 0));
                    }
                    sVar.d();
                }
            } finally {
            }
        }
        j jVar = this.f1309g;
        synchronized (jVar) {
            jVar.f1297c = true;
            zA = jVar.a();
        }
        if (zA) {
            k();
        }
    }

    public final void k() {
        j jVar = this.f1309g;
        synchronized (jVar) {
            jVar.f1296b = false;
            jVar.f1295a = false;
            jVar.f1297c = false;
        }
        com.facebook.applinks.a aVar = this.f1308f;
        aVar.f19557b = null;
        aVar.f19558c = null;
        aVar.f19559d = null;
        i iVar = this.f1303a;
        iVar.f1281c = null;
        iVar.f1282d = null;
        iVar.f1290n = null;
        iVar.f1285g = null;
        iVar.k = null;
        iVar.f1287i = null;
        iVar.f1291o = null;
        iVar.j = null;
        iVar.f1292p = null;
        iVar.f1279a.clear();
        iVar.f1288l = false;
        iVar.f1280b.clear();
        iVar.f1289m = false;
        this.f1326z = false;
        this.f1310h = null;
        this.f1311i = null;
        this.f1315o = null;
        this.j = null;
        this.k = null;
        this.f1316p = null;
        this.f1300C = 0;
        this.f1325y = null;
        this.f1320t = null;
        this.f1321u = null;
        this.f1323w = null;
        this.f1302E = 0;
        this.f1324x = null;
        this.f1318r = 0L;
        this.f1298A = false;
        this.f1304b.clear();
        this.f1307e.a(this);
    }

    public final void l() {
        this.f1301D = 2;
        s sVar = this.f1316p;
        (sVar.f1363m ? sVar.f1361i : sVar.f1360h).execute(this);
    }

    public final void m() {
        this.f1320t = Thread.currentThread();
        int i7 = X2.h.f8298b;
        this.f1318r = SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.f1298A && this.f1325y != null && !(zA = this.f1325y.a())) {
            this.f1300C = h(this.f1300C);
            this.f1325y = g();
            if (this.f1300C == 4) {
                l();
                return;
            }
        }
        if ((this.f1300C == 6 || this.f1298A) && !zA) {
            j();
        }
    }

    public final void n() {
        int iD = AbstractC4428f.d(this.f1301D);
        if (iD == 0) {
            this.f1300C = h(1);
            this.f1325y = g();
            m();
        } else if (iD == 1) {
            m();
        } else if (iD == 2) {
            f();
        } else {
            int i7 = this.f1301D;
            throw new IllegalStateException("Unrecognized run reason: ".concat(i7 != 1 ? i7 != 2 ? i7 != 3 ? "null" : "DECODE_DATA" : "SWITCH_TO_SOURCE_SERVICE" : "INITIALIZE"));
        }
    }

    public final void o() {
        this.f1305c.a();
        if (this.f1326z) {
            throw new IllegalStateException("Already notified", this.f1304b.isEmpty() ? null : (Throwable) AbstractC3879d.j(1, this.f1304b));
        }
        this.f1326z = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f1324x;
        try {
            try {
                if (this.f1298A) {
                    j();
                    if (eVar != null) {
                        eVar.a();
                        return;
                    }
                    return;
                }
                n();
                if (eVar != null) {
                    eVar.a();
                }
            } catch (C0374d e2) {
                throw e2;
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f1298A + ", stage: " + AbstractC4549a.u(this.f1300C), th);
                }
                if (this.f1300C != 5) {
                    this.f1304b.add(th);
                    j();
                }
                if (!this.f1298A) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (eVar != null) {
                eVar.a();
            }
            throw th2;
        }
    }
}
