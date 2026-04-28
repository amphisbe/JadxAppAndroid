package S1;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.n;
import androidx.work.r;
import b2.AbstractC0846k;
import b2.ExecutorC0844i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f7181l = r.e("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.b f7184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.f f7185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f7186e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f7189h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f7188g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f7187f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f7190i = new HashSet();
    public final ArrayList j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f7182a = null;
    public final Object k = new Object();

    public b(Context context, androidx.work.b bVar, a2.f fVar, WorkDatabase workDatabase, List list) {
        this.f7183b = context;
        this.f7184c = bVar;
        this.f7185d = fVar;
        this.f7186e = workDatabase;
        this.f7189h = list;
    }

    public static boolean b(String str, m mVar) {
        boolean zIsDone;
        if (mVar == null) {
            r.c().a(f7181l, Z1.a.l("WorkerWrapper could not be found for ", str), new Throwable[0]);
            return false;
        }
        mVar.f7239s = true;
        mVar.h();
        j6.c cVar = mVar.f7238r;
        if (cVar != null) {
            zIsDone = cVar.isDone();
            mVar.f7238r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = mVar.f7228f;
        if (listenableWorker == null || zIsDone) {
            r.c().a(m.f7222t, "WorkSpec " + mVar.f7227e + " is already done. Not interrupting.", new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
        r.c().a(f7181l, Z1.a.l("WorkerWrapper interrupted for ", str), new Throwable[0]);
        return true;
    }

    public final void a(a aVar) {
        synchronized (this.k) {
            this.j.add(aVar);
        }
    }

    public final boolean c(String str) {
        boolean z3;
        synchronized (this.k) {
            try {
                z3 = this.f7188g.containsKey(str) || this.f7187f.containsKey(str);
            } finally {
            }
        }
        return z3;
    }

    public final void d(a aVar) {
        synchronized (this.k) {
            this.j.remove(aVar);
        }
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        synchronized (this.k) {
            try {
                this.f7188g.remove(str);
                r.c().a(f7181l, b.class.getSimpleName() + " " + str + " executed; reschedule = " + z3, new Throwable[0]);
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).e(str, z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(String str, androidx.work.k kVar) {
        synchronized (this.k) {
            try {
                r.c().d(f7181l, "Moving WorkSpec (" + str + ") to the foreground", new Throwable[0]);
                m mVar = (m) this.f7188g.remove(str);
                if (mVar != null) {
                    if (this.f7182a == null) {
                        PowerManager.WakeLock wakeLockA = AbstractC0846k.a(this.f7183b, "ProcessorForegroundLck");
                        this.f7182a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f7187f.put(str, mVar);
                    C.h.startForegroundService(this.f7183b, Z1.b.c(this.f7183b, str, kVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(String str, a2.f fVar) {
        synchronized (this.k) {
            try {
                if (c(str)) {
                    r.c().a(f7181l, "Work " + str + " is already enqueued for processing", new Throwable[0]);
                    return false;
                }
                Context context = this.f7183b;
                androidx.work.b bVar = this.f7184c;
                a2.f fVar2 = this.f7185d;
                WorkDatabase workDatabase = this.f7186e;
                a2.f fVar3 = new a2.f(2);
                Context applicationContext = context.getApplicationContext();
                List list = this.f7189h;
                if (fVar == null) {
                    fVar = fVar3;
                }
                m mVar = new m();
                mVar.f7230h = new n();
                mVar.f7237q = new c2.k();
                mVar.f7238r = null;
                mVar.f7223a = applicationContext;
                mVar.f7229g = fVar2;
                mVar.j = this;
                mVar.f7224b = str;
                mVar.f7225c = list;
                mVar.f7226d = fVar;
                mVar.f7228f = null;
                mVar.f7231i = bVar;
                mVar.k = workDatabase;
                mVar.f7232l = workDatabase.u();
                mVar.f7233m = workDatabase.p();
                mVar.f7234n = workDatabase.v();
                c2.k kVar = mVar.f7237q;
                C6.c cVar = new C6.c(6);
                cVar.f960b = this;
                cVar.f961c = str;
                cVar.f962d = kVar;
                kVar.addListener(cVar, (I.i) this.f7185d.f9078d);
                this.f7188g.put(str, mVar);
                ((ExecutorC0844i) this.f7185d.f9076b).execute(mVar);
                r.c().a(f7181l, AbstractC3879d.n(b.class.getSimpleName(), ": processing ", str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (this.k) {
            try {
                if (this.f7187f.isEmpty()) {
                    Context context = this.f7183b;
                    String str = Z1.b.k;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f7183b.startService(intent);
                    } catch (Throwable th) {
                        r.c().b(f7181l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f7182a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f7182a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean i(String str) {
        boolean zB;
        synchronized (this.k) {
            r.c().a(f7181l, "Processor stopping foreground work " + str, new Throwable[0]);
            zB = b(str, (m) this.f7187f.remove(str));
        }
        return zB;
    }

    public final boolean j(String str) {
        boolean zB;
        synchronized (this.k) {
            r.c().a(f7181l, "Processor stopping background work " + str, new Throwable[0]);
            zB = b(str, (m) this.f7188g.remove(str));
        }
        return zB;
    }
}
