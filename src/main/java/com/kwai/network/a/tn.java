package com.kwai.network.a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class tn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f23349a;

    static {
        ExecutorService executorServiceNewFixedThreadPool;
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorServiceNewFixedThreadPool = threadPoolExecutor;
        } catch (Throwable unused) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        }
        f23349a = executorServiceNewFixedThreadPool;
    }
}
