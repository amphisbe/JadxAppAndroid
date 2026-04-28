package androidx.work.impl.background.systemjob;

import S1.a;
import S1.b;
import S1.l;
import a2.f;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.r;
import java.util.Arrays;
import java.util.HashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f10402c = r.e("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10404b = new HashMap();

    @Override // S1.a
    public final void e(String str, boolean z3) {
        JobParameters jobParameters;
        r.c().a(f10402c, AbstractC3879d.m(str, " executed on JobScheduler"), new Throwable[0]);
        synchronized (this.f10404b) {
            jobParameters = (JobParameters) this.f10404b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z3);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            l lVarB = l.b(getApplicationContext());
            this.f10403a = lVarB;
            lVarB.f7218f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            r.c().f(f10402c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        l lVar = this.f10403a;
        if (lVar != null) {
            lVar.f7218f.d(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras;
        if (this.f10403a == null) {
            r.c().a(f10402c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            r.c().b(f10402c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f10404b) {
            try {
                if (this.f10404b.containsKey(string)) {
                    r.c().a(f10402c, "Job is already being executed by SystemJobService: " + string, new Throwable[0]);
                    return false;
                }
                r.c().a(f10402c, "onStartJob for " + string, new Throwable[0]);
                this.f10404b.put(string, jobParameters);
                int i7 = Build.VERSION.SDK_INT;
                f fVar = new f(2);
                if (jobParameters.getTriggeredContentUris() != null) {
                    fVar.f9077c = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    fVar.f9076b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (i7 >= 28) {
                    fVar.f9078d = jobParameters.getNetwork();
                }
                this.f10403a.f(string, fVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        PersistableBundle extras;
        if (this.f10403a == null) {
            r.c().a(f10402c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            r.c().b(f10402c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        r.c().a(f10402c, Z1.a.l("onStopJob for ", string), new Throwable[0]);
        synchronized (this.f10404b) {
            this.f10404b.remove(string);
        }
        this.f10403a.g(string);
        b bVar = this.f10403a.f7218f;
        synchronized (bVar.k) {
            zContains = bVar.f7190i.contains(string);
        }
        return !zContains;
    }
}
