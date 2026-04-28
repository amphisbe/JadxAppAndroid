package androidx.work;

import c2.C1029a;
import ob.p0;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenableWorker f10437b;

    public /* synthetic */ y(ListenableWorker listenableWorker, int i7) {
        this.f10436a = i7;
        this.f10437b = listenableWorker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10436a) {
            case 0:
                Worker worker = (Worker) this.f10437b;
                try {
                    worker.mFuture.i(worker.doWork());
                } catch (Throwable th) {
                    worker.mFuture.j(th);
                    return;
                }
                break;
            default:
                if (((CoroutineWorker) this.f10437b).getFuture$work_runtime_ktx_release().f11972a instanceof C1029a) {
                    ((p0) ((CoroutineWorker) this.f10437b).getJob$work_runtime_ktx_release()).a(null);
                }
                break;
        }
    }
}
