package w6;

import G0.m;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: w6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4566a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T.c f38546a = new T.c(0);

    public static Task a(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        m mVar = new m(14, taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource);
        T.c cVar = f38546a;
        task.continueWithTask(cVar, mVar);
        task2.continueWithTask(cVar, mVar);
        return taskCompletionSource.getTask();
    }
}
