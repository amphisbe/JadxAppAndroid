package com.kuaishou.weapon.p0;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile n f21420a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f21421b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f21422c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ThreadPoolExecutor f21423d;

    public static n a() {
        if (f21420a == null) {
            synchronized (n.class) {
                try {
                    if (f21420a == null) {
                        f21420a = new n();
                    }
                    if (f21423d == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f21421b, f21422c, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), new RejectedExecutionHandler() { // from class: com.kuaishou.weapon.p0.n.1
                            @Override // java.util.concurrent.RejectedExecutionHandler
                            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                            }
                        });
                        f21423d = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f21420a;
    }

    public static n a(int i7, int i9) {
        if (f21420a == null) {
            synchronized (n.class) {
                try {
                    if (f21420a == null) {
                        f21421b = i7;
                        f21422c = i9;
                        f21420a = new n();
                        if (f21423d == null) {
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f21421b, f21422c, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), new RejectedExecutionHandler() { // from class: com.kuaishou.weapon.p0.n.2
                                @Override // java.util.concurrent.RejectedExecutionHandler
                                public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                                }
                            });
                            f21423d = threadPoolExecutor;
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                        }
                    }
                } finally {
                }
            }
        }
        return f21420a;
    }

    public void a(Runnable runnable) {
        if (runnable != null) {
            try {
                f21423d.execute(runnable);
            } catch (Exception unused) {
            }
        }
    }
}
