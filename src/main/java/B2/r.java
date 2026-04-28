package b2;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class r implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10540a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
        threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f10540a);
        this.f10540a = this.f10540a + 1;
        return threadNewThread;
    }
}
