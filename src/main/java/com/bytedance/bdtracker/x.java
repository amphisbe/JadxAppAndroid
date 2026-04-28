package com.bytedance.bdtracker;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExecutorService f18048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BlockingQueue<Runnable> f18053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f18054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RejectedExecutionHandler f18055h;

    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Executors.newCachedThreadPool().execute(runnable);
        }
    }

    public static class b implements ThreadFactory {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f18056d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f18057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f18058b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f18059c;

        public b(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.f18057a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            StringBuilder sbC = AbstractC4428f.c(str, "-");
            sbC.append(f18056d.getAndIncrement());
            sbC.append("-Thread-");
            this.f18059c = sbC.toString();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f18057a, runnable, this.f18059c + this.f18058b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f18049b = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        f18050c = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6));
        int i7 = iMax * 2;
        f18051d = i7;
        int i9 = (iMax * 4) + 1;
        f18052e = i9;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        f18053f = linkedBlockingQueue;
        b bVar = new b("TTDefaultExecutors");
        f18054g = bVar;
        a aVar = new a();
        f18055h = aVar;
        y yVar = new y(i7, i9, 30L, TimeUnit.SECONDS, linkedBlockingQueue, bVar, aVar);
        f18048a = yVar;
        yVar.allowCoreThreadTimeOut(true);
    }
}
