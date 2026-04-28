package B;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: renamed from: B.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0339p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JobInfo f410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JobScheduler f411d;

    public C0339p(Context context, ComponentName componentName) {
        a();
        this.f410c = new JobInfo.Builder(123321, componentName).setOverrideDeadline(0L).build();
        this.f411d = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    public final void a() {
        if (!this.f408a) {
            this.f408a = true;
            this.f409b = 123321;
        } else {
            if (this.f409b == 123321) {
                return;
            }
            throw new IllegalArgumentException("Given job ID 123321 is different than previous " + this.f409b);
        }
    }
}
