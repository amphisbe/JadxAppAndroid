package com.kwai.network.a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class y6 extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Runnable, Long> f23743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23745c;

    public y6(int i7, int i9, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i7, i9, j, timeUnit, blockingQueue, threadFactory);
        this.f23743a = new ConcurrentHashMap<>();
        this.f23744b = 0L;
        this.f23745c = 0;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        super.execute(runnable);
    }

    public y6(int i7, int i9, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i7, i9, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.f23743a = new ConcurrentHashMap<>();
        this.f23744b = 0L;
        this.f23745c = 0;
    }
}
