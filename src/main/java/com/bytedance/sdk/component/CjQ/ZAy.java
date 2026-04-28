package com.bytedance.sdk.component.CjQ;

import android.os.Looper;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class ZAy extends ThreadPoolExecutor {
    private String ZAy;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.CjQ.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0070ZAy {
        private RejectedExecutionHandler CjQ;
        private String ZAy = "io";
        private int ed = 1;
        private long JXf = 30;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private TimeUnit f18115pc = TimeUnit.SECONDS;
        private int ys = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> HFI = null;
        private ThreadFactory qQ = null;
        private int JEb = 5;

        public C0070ZAy ZAy(String str) {
            this.ZAy = str;
            return this;
        }

        public C0070ZAy ed(int i7) {
            this.JEb = i7;
            return this;
        }

        public C0070ZAy ZAy(int i7) {
            this.ed = i7;
            return this;
        }

        public C0070ZAy ZAy(long j) {
            this.JXf = j;
            return this;
        }

        public C0070ZAy ZAy(TimeUnit timeUnit) {
            this.f18115pc = timeUnit;
            return this;
        }

        public C0070ZAy ZAy(BlockingQueue<Runnable> blockingQueue) {
            this.HFI = blockingQueue;
            return this;
        }

        public C0070ZAy ZAy(ThreadFactory threadFactory) {
            this.qQ = threadFactory;
            return this;
        }

        public C0070ZAy ZAy(RejectedExecutionHandler rejectedExecutionHandler) {
            this.CjQ = rejectedExecutionHandler;
            return this;
        }

        public ZAy ZAy() {
            if (this.qQ == null) {
                this.qQ = ys.ZAy().createThreadFactory(this.JEb, this.ZAy);
            }
            if (this.CjQ == null) {
                this.CjQ = HFI.CjQ();
            }
            if (this.HFI == null) {
                this.HFI = new LinkedBlockingQueue();
            }
            return new ZAy(this.ZAy, this.ed, this.ys, this.JXf, this.f18115pc, this.HFI, this.qQ, this.CjQ);
        }
    }

    public ZAy(String str, int i7, int i9, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i7, i9, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.ZAy = str;
    }

    private void ZAy(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e2) {
            ZAy(runnable, e2);
        } catch (Throwable th) {
            ZAy(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!HFI.qQ() || TextUtils.isEmpty(this.ZAy) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.ZAy;
        str.getClass();
        switch (str) {
            case "io":
                ZAy(queue, 2);
                break;
            case "log":
                ZAy(queue, 4);
                break;
            case "aidl":
                ZAy(queue, 2);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof CjQ) {
            ZAy(new ed((CjQ) runnable, this));
        } else {
            ZAy(new ed(new CjQ("unknown") { // from class: com.bytedance.sdk.component.CjQ.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!HFI.qQ() || TextUtils.isEmpty(this.ZAy) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.ZAy;
        str.getClass();
        switch (str) {
            case "io":
                ZAy(queue, HFI.ZAy + 2, getCorePoolSize() * 2);
                break;
            case "log":
                ZAy(queue, 8, 8);
                break;
            case "aidl":
                ZAy(queue, 5, 5);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.ZAy) || "aidl".equals(this.ZAy)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return ("io".equals(this.ZAy) || "aidl".equals(this.ZAy)) ? Collections.emptyList() : super.shutdownNow();
    }

    private void ZAy(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        ZAy(runnable, (Throwable) outOfMemoryError);
    }

    private void ZAy(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable unused) {
            }
        }
    }

    private void ZAy(BlockingQueue<Runnable> blockingQueue, int i7) {
        if (getCorePoolSize() == i7 || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i7);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void ZAy(BlockingQueue<Runnable> blockingQueue, int i7, int i9) {
        if (getCorePoolSize() == i7 || blockingQueue == null || blockingQueue.size() < i9) {
            return;
        }
        try {
            setCorePoolSize(i7);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public String ZAy() {
        return this.ZAy;
    }
}
