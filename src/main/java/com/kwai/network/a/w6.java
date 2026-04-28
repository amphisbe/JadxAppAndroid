package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f23572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f23573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f23574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Map<String, WeakReference<ExecutorService>> f23575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Map<String, Integer> f23576e;

    public interface a {
        @NonNull
        ExecutorService a();
    }

    public static class b implements a {
        @Override // com.kwai.network.a.w6.a
        @NonNull
        public ExecutorService a() {
            return new y6(w6.a("imageLoaderDistributor", e.CORE, 0), w6.a("imageLoaderDistributor", e.MAX, 10), w6.a("imageLoaderDistributor", e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new SynchronousQueue(), new c(5, "uil-pool-d-"), new ThreadPoolExecutor.DiscardPolicy());
        }
    }

    public static class c implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AtomicInteger f23577e = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23581d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f23579b = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f23578a = Thread.currentThread().getThreadGroup();

        public c(int i7, String str) {
            this.f23581d = i7;
            this.f23580c = "ksad-" + str + f23577e.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f23578a, runnable, this.f23580c + this.f23579b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.f23581d);
            return thread;
        }
    }

    public static class d implements a {
        @Override // com.kwai.network.a.w6.a
        @NonNull
        public ExecutorService a() {
            return new y6(w6.a("ksImageLoaderTask", e.CORE, 3), w6.a("ksImageLoaderTask", e.MAX, 3), w6.a("ksImageLoaderTask", e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new c(5, "uil-pool-"));
        }
    }

    public enum e {
        CORE,
        MAX,
        KEEP_ALIVE
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f23572a = iAvailableProcessors;
        f23573b = iAvailableProcessors > 0 ? iAvailableProcessors + 4 : 9;
        f23574c = "GlobalThreadPools";
        f23575d = new ConcurrentHashMap();
        f23576e = new ConcurrentHashMap();
    }

    @NonNull
    public static ExecutorService a(String str, @NonNull a aVar) {
        if (str == null) {
            return aVar.a();
        }
        WeakReference<ExecutorService> weakReference = f23575d.get(str);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        ExecutorService executorServiceA = aVar.a();
        f23575d.put(str, new WeakReference<>(executorServiceA));
        return executorServiceA;
    }

    public static synchronized ExecutorService b() {
        gc.a(f23574c, "forKsImageLoaderCachedImages");
        return a("ksImageLoaderTask", new d());
    }

    public static synchronized ExecutorService c() {
        gc.a(f23574c, "forKsImageLoaderTask");
        return a("ksImageLoaderTask", new d());
    }

    public static /* synthetic */ int a(String str, e eVar, int i7) {
        String str2;
        int iOrdinal = eVar.ordinal();
        if (iOrdinal == 0) {
            str2 = "_core";
        } else if (iOrdinal == 1) {
            str2 = "_max";
        } else {
            if (iOrdinal != 2) {
                return i7;
            }
            str2 = "_keep_alive";
        }
        String strM = AbstractC3879d.m(str, str2);
        return (!f23576e.containsKey(strM) || f23576e.get(strM) == null) ? i7 : f23576e.get(strM).intValue();
    }

    public static ScheduledExecutorService a() {
        ExecutorService executorService;
        gc.a(f23574c, "forAsyncSchedule");
        WeakReference<ExecutorService> weakReference = f23575d.get("async-schedule");
        if (weakReference == null || weakReference.get() == null) {
            x6 x6Var = new x6(1, new c(5, "async-schedule"));
            f23575d.put("async-schedule", new WeakReference<>(x6Var));
            executorService = x6Var;
        } else {
            executorService = weakReference.get();
        }
        return executorService instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorService : new x6(1, new c(5, "async-schedule"));
    }
}
