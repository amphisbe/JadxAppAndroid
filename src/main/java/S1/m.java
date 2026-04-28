package S1;

import C1.z;
import Za.J;
import android.content.Context;
import android.database.Cursor;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.n;
import androidx.work.o;
import androidx.work.p;
import androidx.work.q;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f7222t = r.e("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f7223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f7225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a2.f f7226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a2.j f7227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListenableWorker f7228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a2.f f7229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f7230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.work.b f7231i;
    public b j;
    public WorkDatabase k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public D6.e f7232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public qc.c f7233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public J f7234n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f7235o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f7236p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c2.k f7237q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j6.c f7238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f7239s;

    public final void a(q qVar) {
        boolean z3 = qVar instanceof p;
        String str = f7222t;
        if (!z3) {
            if (qVar instanceof o) {
                r.c().d(str, Z1.a.l("Worker result RETRY for ", this.f7236p), new Throwable[0]);
                c();
                return;
            }
            r.c().d(str, Z1.a.l("Worker result FAILURE for ", this.f7236p), new Throwable[0]);
            if (this.f7227e.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        r.c().d(str, Z1.a.l("Worker result SUCCESS for ", this.f7236p), new Throwable[0]);
        if (this.f7227e.c()) {
            d();
            return;
        }
        qc.c cVar = this.f7233m;
        String str2 = this.f7224b;
        D6.e eVar = this.f7232l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            eVar.q(3, str2);
            eVar.o(str2, ((p) this.f7230h).f10427a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str3 : cVar.o(str2)) {
                if (eVar.i(str3) == 5) {
                    z zVarA = z.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str3 == null) {
                        zVarA.O(1);
                    } else {
                        zVarA.g(1, str3);
                    }
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) cVar.f36529b;
                    workDatabase_Impl.b();
                    Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
                    try {
                        if (cursorS0.moveToFirst() && cursorS0.getInt(0) != 0) {
                            r.c().d(str, "Setting status to enqueued for " + str3, new Throwable[0]);
                            eVar.q(1, str3);
                            eVar.p(jCurrentTimeMillis, str3);
                        }
                    } finally {
                        cursorS0.close();
                        zVarA.release();
                    }
                }
            }
            workDatabase.n();
            workDatabase.j();
            e(false);
        } catch (Throwable th) {
            workDatabase.j();
            e(false);
            throw th;
        }
    }

    public final void b() {
        boolean zH = h();
        String str = this.f7224b;
        WorkDatabase workDatabase = this.k;
        if (!zH) {
            workDatabase.c();
            try {
                int i7 = this.f7232l.i(str);
                Y1.h hVarT = workDatabase.t();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) hVarT.f8618b;
                workDatabase_Impl.b();
                a2.e eVar = (a2.e) hVarT.f8620d;
                H1.k kVarA = eVar.a();
                if (str == null) {
                    kVarA.O(1);
                } else {
                    kVarA.g(1, str);
                }
                workDatabase_Impl.c();
                try {
                    kVarA.d();
                    workDatabase_Impl.n();
                    if (i7 == 0) {
                        e(false);
                    } else if (i7 == 2) {
                        a(this.f7230h);
                    } else if (!Z1.a.a(i7)) {
                        c();
                    }
                    workDatabase.n();
                    workDatabase.j();
                } finally {
                    workDatabase_Impl.j();
                    eVar.d(kVarA);
                }
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            }
        }
        List list = this.f7225c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(str);
            }
            d.a(this.f7231i, workDatabase, list);
        }
    }

    public final void c() {
        String str = this.f7224b;
        D6.e eVar = this.f7232l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            eVar.q(1, str);
            eVar.p(System.currentTimeMillis(), str);
            eVar.n(-1L, str);
            workDatabase.n();
        } finally {
            workDatabase.j();
            e(true);
        }
    }

    public final void d() {
        String str = this.f7224b;
        D6.e eVar = this.f7232l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            eVar.p(System.currentTimeMillis(), str);
            eVar.q(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) eVar.f1488a;
            workDatabase_Impl.b();
            a2.e eVar2 = (a2.e) eVar.f1494g;
            H1.k kVarA = eVar2.a();
            if (str == null) {
                kVarA.O(1);
            } else {
                kVarA.g(1, str);
            }
            workDatabase_Impl.c();
            try {
                kVarA.d();
                workDatabase_Impl.n();
                workDatabase_Impl.j();
                eVar2.d(kVarA);
                eVar.n(-1L, str);
                workDatabase.n();
            } catch (Throwable th) {
                workDatabase_Impl.j();
                eVar2.d(kVarA);
                throw th;
            }
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(boolean r6) {
        /*
            r5 = this;
            androidx.work.impl.WorkDatabase r0 = r5.k
            r0.c()
            androidx.work.impl.WorkDatabase r0 = r5.k     // Catch: java.lang.Throwable -> L42
            D6.e r0 = r0.u()     // Catch: java.lang.Throwable -> L42
            r0.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            r2 = 0
            C1.z r1 = C1.z.a(r2, r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.f1488a     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0     // Catch: java.lang.Throwable -> L42
            r0.b()     // Catch: java.lang.Throwable -> L42
            android.database.Cursor r0 = com.bumptech.glide.d.s0(r0, r1)     // Catch: java.lang.Throwable -> L42
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L2f
            r4 = 1
            if (r3 == 0) goto L31
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r3 = r4
            goto L32
        L2f:
            r6 = move-exception
            goto L90
        L31:
            r3 = r2
        L32:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.release()     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L44
            android.content.Context r0 = r5.f7223a     // Catch: java.lang.Throwable -> L42
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r1 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            b2.AbstractC0842g.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L42
            goto L44
        L42:
            r6 = move-exception
            goto L97
        L44:
            if (r6 == 0) goto L5a
            D6.e r0 = r5.f7232l     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.f7224b     // Catch: java.lang.Throwable -> L42
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L42
            r0.q(r4, r1)     // Catch: java.lang.Throwable -> L42
            D6.e r0 = r5.f7232l     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.f7224b     // Catch: java.lang.Throwable -> L42
            r2 = -1
            r0.n(r2, r1)     // Catch: java.lang.Throwable -> L42
        L5a:
            a2.j r0 = r5.f7227e     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            androidx.work.ListenableWorker r0 = r5.f7228f     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            boolean r0 = r0.isRunInForeground()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            S1.b r0 = r5.j     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.f7224b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r2 = r0.k     // Catch: java.lang.Throwable -> L42
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L42
            java.util.HashMap r3 = r0.f7187f     // Catch: java.lang.Throwable -> L79
            r3.remove(r1)     // Catch: java.lang.Throwable -> L79
            r0.h()     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            goto L7c
        L79:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r6     // Catch: java.lang.Throwable -> L42
        L7c:
            androidx.work.impl.WorkDatabase r0 = r5.k     // Catch: java.lang.Throwable -> L42
            r0.n()     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase r0 = r5.k
            r0.j()
            c2.k r0 = r5.f7237q
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r0.i(r6)
            return
        L90:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.release()     // Catch: java.lang.Throwable -> L42
            throw r6     // Catch: java.lang.Throwable -> L42
        L97:
            androidx.work.impl.WorkDatabase r0 = r5.k
            r0.j()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.m.e(boolean):void");
    }

    public final void f() {
        D6.e eVar = this.f7232l;
        String str = this.f7224b;
        int i7 = eVar.i(str);
        String str2 = f7222t;
        if (i7 == 2) {
            r.c().a(str2, AbstractC4549a.g("Status for ", str, " is RUNNING;not doing any work and rescheduling for later execution"), new Throwable[0]);
            e(true);
            return;
        }
        r rVarC = r.c();
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Status for ", str, " is ");
        sbK.append(Z1.a.C(i7));
        sbK.append("; not doing any work");
        rVarC.a(str2, sbK.toString(), new Throwable[0]);
        e(false);
    }

    public final void g() {
        String str = this.f7224b;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (!linkedList.isEmpty()) {
                String str2 = (String) linkedList.remove();
                D6.e eVar = this.f7232l;
                if (eVar.i(str2) != 6) {
                    eVar.q(4, str2);
                }
                linkedList.addAll(this.f7233m.o(str2));
            }
            this.f7232l.o(str, ((n) this.f7230h).f10426a);
            workDatabase.n();
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    public final boolean h() {
        if (!this.f7239s) {
            return false;
        }
        r.c().a(f7222t, Z1.a.l("Work interrupted for ", this.f7236p), new Throwable[0]);
        if (this.f7232l.i(this.f7224b) == 0) {
            e(false);
        } else {
            e(!Z1.a.a(r0));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0211  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.m.run():void");
    }
}
