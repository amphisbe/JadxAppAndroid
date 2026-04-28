package y2;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f39284c = new AtomicInteger(1);
    private static final long serialVersionUID = -9209200509960368598L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39286b;

    public p(String str) {
        StringBuilder sbC = AbstractC4428f.c(str, "-pool-");
        sbC.append(f39284c.getAndIncrement());
        sbC.append("-thread-");
        this.f39285a = sbC.toString();
        this.f39286b = 5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        n nVar = new n(runnable, this.f39285a + getAndIncrement());
        nVar.setDaemon(false);
        nVar.setUncaughtExceptionHandler(new o());
        nVar.setPriority(this.f39286b);
        return nVar;
    }
}
