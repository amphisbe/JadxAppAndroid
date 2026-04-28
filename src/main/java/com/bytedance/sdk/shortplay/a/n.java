package com.bytedance.sdk.shortplay.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadPoolExecutor f18977a = new ThreadPoolExecutor(4, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.shortplay.a.n.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f18979a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            String str;
            Thread thread = new Thread(runnable);
            if (runnable instanceof a) {
                str = "PSSDK_" + ((a) runnable).f18980h;
            } else {
                str = "PSSDK_" + this.f18979a.incrementAndGet();
            }
            thread.setName(str);
            return thread;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Handler f18978b = new Handler(Looper.getMainLooper());

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f18980h;

        public a(String str) {
            this.f18980h = str;
        }
    }

    public static void a(a aVar) {
        f18977a.submit(aVar);
    }

    public static ExecutorService b() {
        return f18977a;
    }

    public static void a(a aVar, boolean z3) {
        if (z3 || !a()) {
            f18978b.post(aVar);
        } else {
            aVar.run();
        }
    }

    public static void b(a aVar) {
        a(aVar, false);
    }

    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
