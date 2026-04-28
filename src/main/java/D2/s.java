package D2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Y2.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Z5.e f1352w = new Z5.e(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y2.e f1354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f1355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.applinks.a f1356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z5.e f1357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f1358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G2.b f1359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G2.b f1360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G2.b f1361i;
    public final AtomicInteger j;
    public t k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1363m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B f1364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w f1367q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1368r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f1369s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k f1370t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f1371u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1372v;

    public s(G2.b bVar, G2.b bVar2, G2.b bVar3, G2.b bVar4, o oVar, o oVar2, com.facebook.applinks.a aVar) {
        Z5.e eVar = f1352w;
        this.f1353a = new r(new ArrayList(2));
        this.f1354b = new Y2.e();
        this.j = new AtomicInteger();
        this.f1359g = bVar;
        this.f1360h = bVar2;
        this.f1361i = bVar4;
        this.f1358f = oVar;
        this.f1355c = oVar2;
        this.f1356d = aVar;
        this.f1357e = eVar;
    }

    @Override // Y2.b
    public final Y2.e a() {
        return this.f1354b;
    }

    public final synchronized void b(T2.f fVar, X2.f fVar2) {
        try {
            this.f1354b.a();
            r rVar = this.f1353a;
            rVar.getClass();
            rVar.f1351a.add(new q(fVar, fVar2));
            if (this.f1366p) {
                e(1);
                p pVar = new p(this, fVar, 1);
                fVar2.getClass();
                X2.m.i(pVar);
            } else if (this.f1368r) {
                e(1);
                p pVar2 = new p(this, fVar, 0);
                fVar2.getClass();
                X2.m.i(pVar2);
            } else {
                X2.g.a("Cannot add callbacks to a cancelled EngineJob", !this.f1371u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.f1371u = true;
        k kVar = this.f1370t;
        kVar.f1298A = true;
        h hVar = kVar.f1325y;
        if (hVar != null) {
            hVar.cancel();
        }
        o oVar = this.f1358f;
        t tVar = this.k;
        synchronized (oVar) {
            y yVar = oVar.f1339a;
            yVar.getClass();
            HashMap map = yVar.f1396a;
            if (equals(map.get(tVar))) {
                map.remove(tVar);
            }
        }
    }

    public final void d() {
        u uVar;
        synchronized (this) {
            try {
                this.f1354b.a();
                X2.g.a("Not yet complete!", f());
                int iDecrementAndGet = this.j.decrementAndGet();
                X2.g.a("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    uVar = this.f1369s;
                    g();
                } else {
                    uVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (uVar != null) {
            uVar.c();
        }
    }

    public final synchronized void e(int i7) {
        u uVar;
        X2.g.a("Not yet complete!", f());
        if (this.j.getAndAdd(i7) == 0 && (uVar = this.f1369s) != null) {
            uVar.a();
        }
    }

    public final boolean f() {
        return this.f1368r || this.f1366p || this.f1371u;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.k == null) {
            throw new IllegalArgumentException();
        }
        this.f1353a.f1351a.clear();
        this.k = null;
        this.f1369s = null;
        this.f1364n = null;
        this.f1368r = false;
        this.f1371u = false;
        this.f1366p = false;
        this.f1372v = false;
        k kVar = this.f1370t;
        j jVar = kVar.f1309g;
        synchronized (jVar) {
            jVar.f1295a = true;
            zA = jVar.a();
        }
        if (zA) {
            kVar.k();
        }
        this.f1370t = null;
        this.f1367q = null;
        this.f1365o = 0;
        this.f1356d.a(this);
    }

    public final synchronized void h(T2.f fVar) {
        try {
            this.f1354b.a();
            r rVar = this.f1353a;
            rVar.f1351a.remove(new q(fVar, X2.g.f8296b));
            if (this.f1353a.f1351a.isEmpty()) {
                c();
                if (this.f1366p || this.f1368r) {
                    if (this.j.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
