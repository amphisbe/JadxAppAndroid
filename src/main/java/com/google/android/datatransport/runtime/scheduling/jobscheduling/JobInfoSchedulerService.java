package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import a2.f;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.applovin.impl.C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.b;
import o5.i;
import o5.o;
import u5.C4501f;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes2.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19989a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i7 = jobParameters.getExtras().getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        int i9 = jobParameters.getExtras().getInt("attemptNumber");
        o.b(getApplicationContext());
        f fVarA = i.a();
        fVarA.D(string);
        fVarA.f9078d = AbstractC4675a.b(i7);
        if (string2 != null) {
            fVarA.f9077c = Base64.decode(string2, 0);
        }
        C4501f c4501f = o.a().f35523d;
        i iVarI = fVarA.i();
        b bVar = new b(18, this, jobParameters);
        c4501f.getClass();
        c4501f.f37836e.execute(new C(c4501f, iVarI, i9, bVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
