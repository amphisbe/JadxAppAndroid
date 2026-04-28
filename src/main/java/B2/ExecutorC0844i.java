package b2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: b2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0844i implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f10505b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Runnable f10507d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f10504a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10506c = new Object();

    public ExecutorC0844i(ExecutorService executorService) {
        this.f10505b = executorService;
    }

    public final void a() {
        synchronized (this.f10506c) {
            try {
                Runnable runnable = (Runnable) this.f10504a.poll();
                this.f10507d = runnable;
                if (runnable != null) {
                    this.f10505b.execute(this.f10507d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f10506c) {
            try {
                this.f10504a.add(new j6.b(10, this, runnable));
                if (this.f10507d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
