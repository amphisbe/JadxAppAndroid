package F9;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicInteger f3024d = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f3025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3026b = "ObjectBox-" + f3024d.incrementAndGet() + "-Thread-";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f3027c = new AtomicInteger();

    public b() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f3025a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f3025a, runnable, this.f3026b + this.f3027c.incrementAndGet());
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
