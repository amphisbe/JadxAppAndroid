package S1;

import C1.t;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.r;
import androidx.work.x;
import b2.AbstractC0842g;
import b2.C0841f;
import b2.ExecutorC0844i;
import b2.RunnableC0840e;
import b2.RunnableC0845j;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l extends x {
    public static l j;
    public static l k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f7212l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.b f7214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkDatabase f7215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.f f7216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f7218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0841f f7219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f7221i;

    static {
        r.e("WorkManagerImpl");
        j = null;
        k = null;
        f7212l = new Object();
    }

    public l(Context context, androidx.work.b bVar, a2.f fVar) {
        t tVarA;
        int i7 = 2;
        boolean z3 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context context2 = context.getApplicationContext();
        ExecutorC0844i executor = (ExecutorC0844i) fVar.f9076b;
        int i9 = WorkDatabase.f10388n;
        if (z3) {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            tVarA = new t(context2, WorkDatabase.class, null);
            tVarA.j = true;
        } else {
            String str = j.f7208a;
            tVarA = C1.k.a(context2, WorkDatabase.class, "androidx.work.workdb");
            tVarA.f805i = new H2.k(context2, i7);
        }
        Intrinsics.checkNotNullParameter(executor, "executor");
        tVarA.f803g = executor;
        f callback = new f();
        Intrinsics.checkNotNullParameter(callback, "callback");
        tVarA.f800d.add(callback);
        tVarA.a(i.f7201a);
        tVarA.a(new h(context2, 2, 3));
        tVarA.a(i.f7202b);
        tVarA.a(i.f7203c);
        tVarA.a(new h(context2, 5, 6));
        tVarA.a(i.f7204d);
        tVarA.a(i.f7205e);
        tVarA.a(i.f7206f);
        tVarA.a(new h(context2));
        tVarA.a(new h(context2, 10, 11));
        tVarA.a(i.f7207g);
        tVarA.f806l = false;
        tVarA.f807m = true;
        WorkDatabase workDatabase = (WorkDatabase) tVarA.b();
        Context applicationContext = context.getApplicationContext();
        r rVar = new r(bVar.f10362f);
        synchronized (r.class) {
            r.f10428b = rVar;
        }
        String str2 = d.f7191a;
        V1.b bVar2 = new V1.b(applicationContext, this);
        AbstractC0842g.a(applicationContext, SystemJobService.class, true);
        r.c().a(d.f7191a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        List listAsList = Arrays.asList(bVar2, new T1.b(applicationContext, bVar, fVar, this));
        b bVar3 = new b(context, bVar, fVar, workDatabase, listAsList);
        Context applicationContext2 = context.getApplicationContext();
        this.f7213a = applicationContext2;
        this.f7214b = bVar;
        this.f7216d = fVar;
        this.f7215c = workDatabase;
        this.f7217e = listAsList;
        this.f7218f = bVar3;
        this.f7219g = new C0841f(workDatabase);
        this.f7220h = false;
        if (applicationContext2.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f7216d.p(new RunnableC0840e(applicationContext2, this));
    }

    public static l b(Context context) {
        l lVar;
        Object obj = f7212l;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    lVar = j;
                    if (lVar == null) {
                        lVar = k;
                    }
                }
                return lVar;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (lVar != null) {
            return lVar;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public static void c(Context context, androidx.work.b bVar) {
        synchronized (f7212l) {
            try {
                l lVar = j;
                if (lVar != null && k != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (lVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (k == null) {
                        k = new l(applicationContext, bVar, new a2.f(bVar.f10358b));
                    }
                    j = k;
                }
            } finally {
            }
        }
    }

    public final void d() {
        synchronized (f7212l) {
            try {
                this.f7220h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f7221i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f7221i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        ArrayList arrayListE;
        WorkDatabase workDatabase = this.f7215c;
        Context context = this.f7213a;
        String str = V1.b.f7919e;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListE = V1.b.e(context, jobScheduler)) != null && !arrayListE.isEmpty()) {
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                V1.b.b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        D6.e eVarU = workDatabase.u();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) eVarU.f1488a;
        workDatabase_Impl.b();
        a2.e eVar = (a2.e) eVarU.f1496i;
        H1.k kVarA = eVar.a();
        workDatabase_Impl.c();
        try {
            kVarA.d();
            workDatabase_Impl.n();
            workDatabase_Impl.j();
            eVar.d(kVarA);
            d.a(this.f7214b, workDatabase, this.f7217e);
        } catch (Throwable th) {
            workDatabase_Impl.j();
            eVar.d(kVarA);
            throw th;
        }
    }

    public final void f(String str, a2.f fVar) {
        a2.f fVar2 = this.f7216d;
        C6.c cVar = new C6.c(14);
        cVar.f960b = this;
        cVar.f961c = str;
        cVar.f962d = fVar;
        fVar2.p(cVar);
    }

    public final void g(String str) {
        this.f7216d.p(new RunnableC0845j(this, str, false));
    }
}
