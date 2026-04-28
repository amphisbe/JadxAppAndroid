package androidx.work;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    c2.k mFuture;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract q doWork();

    @Override // androidx.work.ListenableWorker
    public final j6.c startWork() {
        this.mFuture = new c2.k();
        getBackgroundExecutor().execute(new y(this, 0));
        return this.mFuture;
    }
}
