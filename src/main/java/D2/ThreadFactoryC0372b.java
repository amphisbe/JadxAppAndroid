package D2;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: D2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0372b implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC0371a(runnable, 0), "glide-active-resources");
    }
}
