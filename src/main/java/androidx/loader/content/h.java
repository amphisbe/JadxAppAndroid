package androidx.loader.content;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import v6.t;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Number f10214b;

    public h() {
        this.f10213a = 0;
        this.f10214b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f10213a) {
            case 0:
                return new Thread(runnable, "ModernAsyncTask #" + ((AtomicInteger) this.f10214b).getAndIncrement());
            default:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new t(runnable));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) this.f10214b).getAndIncrement());
                return threadNewThread;
        }
    }

    public h(AtomicLong atomicLong) {
        this.f10213a = 1;
        this.f10214b = atomicLong;
    }
}
