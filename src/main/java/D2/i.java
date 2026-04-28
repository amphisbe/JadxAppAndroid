package D2;

import c3.C1034b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1279a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1280b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.f f1281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class f1285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f1286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B2.h f1287i;
    public X2.c j;
    public Class k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B2.e f1290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.g f1291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f1292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1293q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1294r;

    public final ArrayList a() {
        boolean z3 = this.f1289m;
        ArrayList arrayList = this.f1280b;
        if (!z3) {
            this.f1289m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i7 = 0; i7 < size; i7++) {
                H2.p pVar = (H2.p) arrayListB.get(i7);
                if (!arrayList.contains(pVar.f3766a)) {
                    arrayList.add(pVar.f3766a);
                }
                int i9 = 0;
                while (true) {
                    List list = pVar.f3767b;
                    if (i9 < list.size()) {
                        if (!arrayList.contains(list.get(i9))) {
                            arrayList.add(list.get(i9));
                        }
                        i9++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z3 = this.f1288l;
        ArrayList arrayList = this.f1279a;
        if (!z3) {
            this.f1288l = true;
            arrayList.clear();
            List listH = this.f1281c.f16575b.h(this.f1282d);
            int size = listH.size();
            for (int i7 = 0; i7 < size; i7++) {
                H2.p pVarB = ((H2.q) listH.get(i7)).b(this.f1282d, this.f1283e, this.f1284f, this.f1287i);
                if (pVarB != null) {
                    arrayList.add(pVarB);
                }
            }
        }
        return arrayList;
    }

    public final z c(Class cls) {
        z zVar;
        ArrayList arrayList;
        P2.a aVar;
        C1034b c1034b = this.f1281c.f16575b;
        Class cls2 = this.f1285g;
        Class cls3 = this.k;
        S2.c cVar = (S2.c) c1034b.f12000i;
        X2.k kVar = (X2.k) cVar.f7245b.getAndSet(null);
        if (kVar == null) {
            kVar = new X2.k();
        }
        kVar.f8304a = cls;
        kVar.f8305b = cls2;
        kVar.f8306c = cls3;
        synchronized (cVar.f7244a) {
            zVar = (z) cVar.f7244a.getOrDefault(kVar, null);
        }
        cVar.f7245b.set(kVar);
        ((S2.c) c1034b.f12000i).getClass();
        if (S2.c.f7243c.equals(zVar)) {
            return null;
        }
        if (zVar != null) {
            return zVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls4 : ((qc.c) c1034b.f11994c).q(cls, cls2)) {
            for (Class cls5 : ((P2.c) c1034b.f11997f).b(cls4, cls3)) {
                qc.c cVar2 = (qc.c) c1034b.f11994c;
                synchronized (cVar2) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) cVar2.f36529b).iterator();
                    while (it.hasNext()) {
                        List<S2.d> list = (List) ((HashMap) cVar2.f36530c).get((String) it.next());
                        if (list != null) {
                            for (S2.d dVar : list) {
                                if (dVar.f7246a.isAssignableFrom(cls) && cls4.isAssignableFrom(dVar.f7247b)) {
                                    arrayList.add(dVar.f7248c);
                                }
                            }
                        }
                    }
                }
                P2.c cVar3 = (P2.c) c1034b.f11997f;
                synchronized (cVar3) {
                    if (!cls5.isAssignableFrom(cls4)) {
                        for (P2.b bVar : cVar3.f6300a) {
                            if (bVar.f6297a.isAssignableFrom(cls4) && cls5.isAssignableFrom(bVar.f6298b)) {
                                aVar = bVar.f6299c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                    aVar = P2.d.f6301b;
                }
                arrayList2.add(new l(cls, cls4, cls5, arrayList, aVar, (com.facebook.applinks.a) c1034b.j));
            }
        }
        z zVar2 = arrayList2.isEmpty() ? null : new z(cls, cls2, cls3, arrayList2, (com.facebook.applinks.a) c1034b.j);
        S2.c cVar4 = (S2.c) c1034b.f12000i;
        synchronized (cVar4.f7244a) {
            cVar4.f7244a.put(new X2.k(cls, cls2, cls3), zVar2 != null ? zVar2 : S2.c.f7243c);
        }
        return zVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = r3.f7241b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final B2.b d(java.lang.Object r6) {
        /*
            r5 = this;
            com.bumptech.glide.f r0 = r5.f1281c
            c3.b r0 = r0.f16575b
            java.lang.Object r0 = r0.f11993b
            P2.c r0 = (P2.c) r0
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.util.ArrayList r2 = r0.f6300a     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2b
        L13:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2b
            S2.a r3 = (S2.a) r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Class r4 = r3.f7240a     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L13
            B2.b r1 = r3.f7241b     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)
            goto L2f
        L2b:
            r6 = move-exception
            goto L42
        L2d:
            monitor-exit(r0)
            r1 = 0
        L2f:
            if (r1 == 0) goto L32
            return r1
        L32:
            com.bumptech.glide.h r0 = new com.bumptech.glide.h
            java.lang.Class r6 = r6.getClass()
            java.lang.String r1 = "Failed to find source encoder for data class: "
            java.lang.String r6 = Z1.a.i(r6, r1)
            r0.<init>(r6)
            throw r0
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.i.d(java.lang.Object):B2.b");
    }

    public final B2.l e(Class cls) {
        B2.l lVar = (B2.l) this.j.getOrDefault(cls, null);
        if (lVar == null) {
            Iterator it = ((Ja.G) this.j.entrySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    lVar = (B2.l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.j.isEmpty() || !this.f1293q) {
            return J2.c.f4331b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
