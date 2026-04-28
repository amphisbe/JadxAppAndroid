package com.kwai.network.a;

import B.RunnableC0324a;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f22144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Handler f22145b;

    static {
        ExecutorService executorServiceNewFixedThreadPool;
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorServiceNewFixedThreadPool = threadPoolExecutor;
        } catch (Throwable unused) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        }
        f22144a = executorServiceNewFixedThreadPool;
        f22145b = new Handler(Looper.getMainLooper());
    }

    public static void a(Runnable runnable, long j) {
        f22145b.postDelayed(new RunnableC0324a(runnable, 29), j);
    }

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
