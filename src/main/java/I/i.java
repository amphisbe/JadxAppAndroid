package I;

import D2.RunnableC0371a;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3875b;

    public /* synthetic */ i(Object obj, int i7) {
        this.f3874a = i7;
        this.f3875b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3874a) {
            case 0:
                runnable.getClass();
                Handler handler = (Handler) this.f3875b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                ((Handler) ((a2.f) this.f3875b).f9077c).post(runnable);
                return;
            default:
                ((ExecutorService) this.f3875b).execute(new RunnableC0371a(runnable, 1));
                return;
        }
    }
}
