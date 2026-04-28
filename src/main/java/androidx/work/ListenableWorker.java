package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import d2.InterfaceC3299a;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {
    private Context mAppContext;
    private boolean mRunInForeground;
    private volatile boolean mStopped;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f10351f;
    }

    public j6.c getForegroundInfoAsync() {
        c2.k kVar = new c2.k();
        kVar.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return kVar;
    }

    public final UUID getId() {
        return this.mWorkerParams.f10346a;
    }

    public final i getInputData() {
        return this.mWorkerParams.f10347b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f10349d.f9078d;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f10350e;
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f10348c;
    }

    public InterfaceC3299a getTaskExecutor() {
        return this.mWorkerParams.f10352g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f10349d.f9076b;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f10349d.f9077c;
    }

    public A getWorkerFactory() {
        return this.mWorkerParams.f10353h;
    }

    public boolean isRunInForeground() {
        return this.mRunInForeground;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final j6.c setForegroundAsync(k kVar) {
        this.mRunInForeground = true;
        b2.o oVar = this.mWorkerParams.j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        oVar.getClass();
        c2.k kVar2 = new c2.k();
        oVar.f10529a.p(new b2.n(oVar, kVar2, id, kVar, applicationContext));
        return kVar2;
    }

    public j6.c setProgressAsync(i iVar) {
        b2.q qVar = this.mWorkerParams.f10354i;
        getApplicationContext();
        UUID id = getId();
        qVar.getClass();
        c2.k kVar = new c2.k();
        qVar.f10539b.p(new b2.p(0, qVar, id, iVar, kVar));
        return kVar;
    }

    public void setRunInForeground(boolean z3) {
        this.mRunInForeground = z3;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract j6.c startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
