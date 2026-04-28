package com.kwai.network.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Executor f21922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ScheduledExecutorService f21923b;

    public static void a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (f21923b == null) {
            synchronized (d7.class) {
                try {
                    if (f21923b == null) {
                        f21923b = w6.a();
                    }
                } finally {
                }
            }
        }
        f21923b.schedule(runnable, j, timeUnit);
    }

    public static void a(Runnable runnable) {
        if (f21922a == null) {
            synchronized (d7.class) {
                try {
                    if (f21922a == null) {
                        gc.a(w6.f23574c, "forAsync");
                        f21922a = w6.a("async", new v6());
                    }
                } finally {
                }
            }
        }
        f21922a.execute(runnable);
    }
}
