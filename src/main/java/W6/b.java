package w6;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.ss.ttvideoengine.strategy.f;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f38547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f38548b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Task f38549c = Tasks.forResult(null);

    public b(ExecutorService executorService) {
        this.f38547a = executorService;
    }

    public final Task a(Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f38548b) {
            taskContinueWithTask = this.f38549c.continueWithTask(this.f38547a, new f(runnable, 21));
            this.f38549c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f38547a.execute(runnable);
    }
}
