package V1;

import S1.c;
import S1.l;
import a2.C0699d;
import a2.j;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.r;
import b2.C0841f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7919e = r.e("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JobScheduler f7921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f7922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7923d;

    public b(Context context, l lVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        a aVar = new a(context);
        this.f7920a = context;
        this.f7922c = lVar;
        this.f7921b = jobScheduler;
        this.f7923d = aVar;
    }

    public static void b(JobScheduler jobScheduler, int i7) {
        try {
            jobScheduler.cancel(i7);
        } catch (Throwable th) {
            r.c().b(f7919e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i7)), th);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            r.c().b(f7919e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Override // S1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9) {
        /*
            r8 = this;
            android.content.Context r0 = r8.f7920a
            android.app.job.JobScheduler r1 = r8.f7921b
            java.util.ArrayList r0 = e(r0, r1)
            r2 = 0
            if (r0 != 0) goto Lc
            goto L49
        Lc:
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 2
            r3.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r0.next()
            android.app.job.JobInfo r4 = (android.app.job.JobInfo) r4
            java.lang.String r5 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r6 = r4.getExtras()
            if (r6 == 0) goto L35
            boolean r7 = r6.containsKey(r5)     // Catch: java.lang.NullPointerException -> L35
            if (r7 == 0) goto L35
            java.lang.String r5 = r6.getString(r5)     // Catch: java.lang.NullPointerException -> L35
            goto L36
        L35:
            r5 = r2
        L36:
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L16
            int r4 = r4.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            goto L16
        L48:
            r2 = r3
        L49:
            if (r2 == 0) goto L74
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L74
            java.util.Iterator r0 = r2.iterator()
        L55:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L69
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            b(r1, r2)
            goto L55
        L69:
            S1.l r0 = r8.f7922c
            androidx.work.impl.WorkDatabase r0 = r0.f7215c
            a2.f r0 = r0.r()
            r0.C(r9)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.b.a(java.lang.String):void");
    }

    @Override // S1.c
    public final void c(j... jVarArr) {
        int iA;
        l lVar = this.f7922c;
        WorkDatabase workDatabase = lVar.f7215c;
        C0841f c0841f = new C0841f(workDatabase);
        for (j jVar : jVarArr) {
            workDatabase.c();
            try {
                j jVarL = workDatabase.u().l(jVar.f9084a);
                String str = f7919e;
                if (jVarL == null) {
                    r.c().f(str, "Skipping scheduling " + jVar.f9084a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabase.n();
                } else if (jVarL.f9085b != 1) {
                    r.c().f(str, "Skipping scheduling " + jVar.f9084a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabase.n();
                } else {
                    C0699d c0699dV = workDatabase.r().v(jVar.f9084a);
                    if (c0699dV != null) {
                        iA = c0699dV.f9072b;
                    } else {
                        lVar.f7214b.getClass();
                        iA = c0841f.a(lVar.f7214b.f10363g);
                    }
                    if (c0699dV == null) {
                        lVar.f7215c.r().w(new C0699d(jVar.f9084a, iA));
                    }
                    f(jVar, iA);
                    workDatabase.n();
                }
            } finally {
                workDatabase.j();
            }
        }
    }

    @Override // S1.c
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(j jVar, int i7) {
        int i9;
        JobScheduler jobScheduler = this.f7921b;
        a aVar = this.f7923d;
        aVar.getClass();
        androidx.work.c cVar = jVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", jVar.f9084a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", jVar.c());
        JobInfo.Builder extras = new JobInfo.Builder(i7, aVar.f7918a).setRequiresCharging(cVar.f10367b).setRequiresDeviceIdle(cVar.f10368c).setExtras(persistableBundle);
        int i10 = cVar.f10366a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30 || i10 != 6) {
            int iD = AbstractC4428f.d(i10);
            if (iD == 0) {
                i9 = 0;
            } else if (iD == 1) {
                i9 = 1;
            } else if (iD != 2) {
                i9 = 3;
                if (iD != 3) {
                    i9 = 4;
                    if (iD != 4) {
                        r.c().a(a.f7917b, "API version too low. Cannot convert network type value ".concat(Z1.a.B(i10)), new Throwable[0]);
                        i9 = 1;
                    }
                }
            } else {
                i9 = 2;
            }
            extras.setRequiredNetworkType(i9);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!cVar.f10368c) {
            extras.setBackoffCriteria(jVar.f9094m, jVar.f9093l == 2 ? 0 : 1);
        }
        long jMax = Math.max(jVar.a() - System.currentTimeMillis(), 0L);
        if (i11 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!jVar.f9098q) {
            extras.setImportantWhileForeground(true);
        }
        if (cVar.f10373h.f10376a.size() > 0) {
            for (d dVar : cVar.f10373h.f10376a) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(dVar.f10374a, dVar.f10375b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(cVar.f10371f);
            extras.setTriggerContentMaxDelay(cVar.f10372g);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(cVar.f10369d);
        extras.setRequiresStorageNotLow(cVar.f10370e);
        byte b8 = jVar.k > 0;
        if (I.b.b() && jVar.f9098q && b8 == false) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        r rVarC = r.c();
        String str = jVar.f9084a;
        String str2 = f7919e;
        rVarC.a(str2, "Scheduling work ID " + str + " Job ID " + i7, new Throwable[0]);
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                r.c().f(str2, "Unable to schedule work ID " + jVar.f9084a, new Throwable[0]);
                if (jVar.f9098q && jVar.f9099r == 1) {
                    jVar.f9098q = false;
                    r.c().a(str2, "Scheduling a non-expedited job (work ID " + jVar.f9084a + ")", new Throwable[0]);
                    f(jVar, i7);
                }
            }
        } catch (IllegalStateException e2) {
            ArrayList arrayListE = e(this.f7920a, jobScheduler);
            int size = arrayListE != null ? arrayListE.size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            l lVar = this.f7922c;
            String str3 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(lVar.f7215c.u().g().size()), Integer.valueOf(lVar.f7214b.f10364h));
            r.c().b(str2, str3, new Throwable[0]);
            throw new IllegalStateException(str3, e2);
        } catch (Throwable th) {
            r.c().b(str2, "Unable to schedule " + jVar, th);
        }
    }
}
