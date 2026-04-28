package y2;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class l extends LinkedBlockingQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile m f39280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39281b = 0;

    public l(int i7) {
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final boolean offer(Runnable runnable) {
        if (this.f39281b > size() || this.f39280a == null || this.f39280a.getPoolSize() >= this.f39280a.getMaximumPoolSize()) {
            return super.offer(runnable);
        }
        return false;
    }
}
