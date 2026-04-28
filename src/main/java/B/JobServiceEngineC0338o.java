package B;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.os.AsyncTask;

/* JADX INFO: renamed from: B.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class JobServiceEngineC0338o extends JobServiceEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractServiceC0340q f405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobParameters f407c;

    public JobServiceEngineC0338o(AbstractServiceC0340q abstractServiceC0340q) {
        super(abstractServiceC0340q);
        this.f406b = new Object();
        this.f405a = abstractServiceC0340q;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStartJob(JobParameters jobParameters) {
        this.f407c = jobParameters;
        AbstractServiceC0340q abstractServiceC0340q = this.f405a;
        if (abstractServiceC0340q.f415b != null) {
            return true;
        }
        AsyncTaskC0337n asyncTaskC0337n = new AsyncTaskC0337n(abstractServiceC0340q);
        abstractServiceC0340q.f415b = asyncTaskC0337n;
        asyncTaskC0337n.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStopJob(JobParameters jobParameters) {
        AsyncTaskC0337n asyncTaskC0337n = this.f405a.f415b;
        if (asyncTaskC0337n != null) {
            asyncTaskC0337n.cancel(false);
        }
        synchronized (this.f406b) {
            this.f407c = null;
        }
        return true;
    }
}
