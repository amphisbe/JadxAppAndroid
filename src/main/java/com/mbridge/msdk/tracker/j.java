package com.mbridge.msdk.tracker;

import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f28820a;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackThread");
        }
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f28822a;

        public b(Runnable runnable) {
            this.f28822a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.b(this.f28822a)) {
                return;
            }
            try {
                this.f28822a.run();
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", "execute error", e2);
                }
            }
        }
    }

    public void a(Runnable runnable) {
        if (this.f28820a == null) {
            this.f28820a = a();
        }
        if (this.f28820a.isShutdown()) {
            return;
        }
        this.f28820a.execute(new b(runnable));
    }

    private ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
