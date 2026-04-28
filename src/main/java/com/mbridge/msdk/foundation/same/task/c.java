package com.mbridge.msdk.foundation.same.task;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f25800a;

    public class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("mb-task-loader-thread");
            return thread;
        }
    }

    private static ThreadFactory a() {
        return new a();
    }

    public static ThreadPoolExecutor b() {
        c();
        if (f25800a == null) {
            int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
            f25800a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), a(), new ThreadPoolExecutor.DiscardPolicy());
            f25800a.allowCoreThreadTimeOut(true);
        }
        return f25800a;
    }

    private static void c() {
        if (f25800a != null) {
            return;
        }
        int iA = a(10, "c_t_l_t_p_c");
        int iA2 = a(50, "c_t_l_t_p_m");
        int iA3 = a(5, "c_t_l_t_p_t");
        int i7 = iA2 < iA ? iA : iA2;
        try {
            if (MBridgeConstans.DEBUG) {
                p0.a("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor for core " + iA + " max " + i7 + " timeout " + iA3);
            }
            long j = iA3;
            if (j <= 0) {
                j = 1;
            }
            f25800a = new ThreadPoolExecutor(iA, i7, j, TimeUnit.SECONDS, new LinkedBlockingDeque(), a(), new ThreadPoolExecutor.DiscardPolicy());
            f25800a.allowCoreThreadTimeOut(true);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor failed ", e2);
            }
        }
    }

    private static int a(int i7, String str) {
        try {
            int iB = r0.a().b(str, i7);
            return iB <= 0 ? i7 : iB;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return i7;
            }
            p0.b("CommonTaskLoaderThreadPool", e2.getMessage());
            return i7;
        }
    }
}
