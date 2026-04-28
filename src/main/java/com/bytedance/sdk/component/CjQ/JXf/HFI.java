package com.bytedance.sdk.component.CjQ.JXf;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ThreadPoolExecutor {
    private int JXf;
    private final String ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18111pc;
    private boolean ys;

    public static class ZAy {
        private String ZAy = "cache";
        private int ed = 4;
        private int JXf = 100;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private int f18112pc = 0;
        private long ys = 30000;
        private boolean HFI = false;
        private TimeUnit qQ = TimeUnit.MILLISECONDS;
        private boolean CjQ = false;
        private BlockingQueue<Runnable> JEb = new PriorityBlockingQueue();
        private ThreadFactory cMH = null;

        public ZAy pc(int i7) {
            return this;
        }

        public ZAy ys(int i7) {
            return this;
        }

        public ZAy JXf(int i7) {
            this.f18112pc = i7;
            return this;
        }

        public ZAy ZAy(String str) {
            this.ZAy = str;
            return this;
        }

        public ZAy ed(int i7) {
            this.JXf = i7;
            return this;
        }

        public ZAy ZAy(int i7) {
            this.ed = i7;
            return this;
        }

        public ZAy ed(boolean z3) {
            this.CjQ = z3;
            return this;
        }

        public ZAy ZAy(long j) {
            this.ys = j;
            return this;
        }

        public ZAy ZAy(boolean z3) {
            this.HFI = z3;
            return this;
        }

        public HFI ZAy() {
            if (this.cMH == null) {
                this.cMH = new pc(this.ZAy);
            }
            if (this.ed < 0) {
                this.ed = 8;
            }
            if (this.ed == 0) {
                this.JEb = new SynchronousQueue();
            }
            if (this.JEb == null) {
                this.JEb = new LinkedBlockingQueue();
            }
            if (this.JXf > 100) {
                this.JXf = 100;
            }
            int i7 = this.JXf;
            int i9 = this.ed;
            if (i7 < i9) {
                this.JXf = i9;
            }
            return new HFI(this);
        }
    }

    private void JXf() {
        try {
            if (this.ed != 0 && getCorePoolSize() > this.ed && getQueue().size() == 0) {
                setCorePoolSize(this.ed);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void ed() {
        try {
            if (this.ed != 0 && getCorePoolSize() < this.JXf) {
                int size = getQueue().size();
                if (getActiveCount() < this.ed || size < this.f18111pc) {
                    return;
                }
                setCorePoolSize(this.JXf);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public void ZAy(ZAy zAy) {
        try {
            if (zAy.ed >= 0 && this.ed != zAy.ed) {
                int i7 = zAy.ed;
                this.ed = i7;
                setCorePoolSize(i7);
            }
            this.JXf = zAy.JXf;
            this.f18111pc = zAy.f18112pc;
            allowCoreThreadTimeOut(zAy.HFI);
            this.ys = zAy.CjQ;
        } catch (Throwable th) {
            th.getMessage();
        }
        String unused = zAy.ZAy;
        int unused2 = zAy.ed;
        int unused3 = zAy.JXf;
        long unused4 = zAy.ys;
        int unused5 = zAy.f18112pc;
        boolean unused6 = zAy.CjQ;
        BlockingQueue unused7 = zAy.JEb;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z3 = runnable instanceof ed;
        if (z3) {
            ((ed) runnable).JXf(SystemClock.elapsedRealtime());
        }
        super.afterExecute(runnable, th);
        if (z3) {
            ed edVar = (ed) runnable;
            edVar.ed();
            edVar.ZAy();
            edVar.JXf();
            edVar.pc();
            edVar.ys();
        }
        JXf();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof ed) {
            ((ed) runnable).ed(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.CjQ.JXf.ZAy ZAy2;
        if (!(runnable instanceof ed)) {
            runnable = new ed("unknown", runnable) { // from class: com.bytedance.sdk.component.CjQ.JXf.HFI.2
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnableHFI = HFI();
                    if (runnableHFI != null) {
                        runnableHFI.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.ZAy)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(pc.ZAy(this.ZAy)) && (ZAy2 = JXf.ZAy()) != null) {
                ZAy2.ZAy(this, (ed) runnable);
            }
        }
        ((ed) runnable).ZAy(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            ed();
        } catch (Throwable th) {
            ZAy(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.ZAy)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.ZAy) ? Collections.emptyList() : super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int iZAy;
        String strEd;
        runnable.getClass();
        final RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof ed) {
            ed edVar = (ed) runnable;
            iZAy = edVar.ZAy();
            strEd = edVar.ed();
        } else {
            iZAy = 6;
            strEd = "";
        }
        if (iZAy == 0 || TextUtils.isEmpty(strEd)) {
            new RuntimeException();
        }
        execute(new ed(iZAy, strEd) { // from class: com.bytedance.sdk.component.CjQ.JXf.HFI.1
            @Override // java.lang.Runnable
            public void run() {
                runnableFutureNewTaskFor.run();
            }
        });
        return runnableFutureNewTaskFor;
    }

    private HFI(ZAy zAy) {
        super(zAy.ed, Integer.MAX_VALUE, zAy.ys, zAy.qQ, (BlockingQueue<Runnable>) zAy.JEb, zAy.cMH);
        this.ys = false;
        String unused = zAy.ZAy;
        int unused2 = zAy.ed;
        int unused3 = zAy.JXf;
        long unused4 = zAy.ys;
        int unused5 = zAy.f18112pc;
        boolean unused6 = zAy.CjQ;
        BlockingQueue unused7 = zAy.JEb;
        this.ZAy = zAy.ZAy;
        this.ed = zAy.ed;
        this.JXf = zAy.JXf;
        this.f18111pc = zAy.f18112pc;
        allowCoreThreadTimeOut(zAy.HFI);
        this.ys = zAy.CjQ;
    }

    private void ZAy(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler handlerEd = JXf.ed();
                if (handlerEd != null) {
                    handlerEd.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    public boolean ZAy() {
        return this.ys;
    }
}
