package com.kwai.network.a;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public class x6 extends ScheduledThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Runnable, Long> f23676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23678c;

    public x6(int i7, ThreadFactory threadFactory) {
        super(i7, threadFactory);
        this.f23676a = new ConcurrentHashMap<>();
        this.f23677b = 0L;
        this.f23678c = 0;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        super.execute(runnable);
    }
}
