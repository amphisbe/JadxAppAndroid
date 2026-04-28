package com.bytedance.sdk.component.CjQ;

import com.bytedance.sdk.component.CjQ.ZAy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ys {
    private static volatile ThreadPoolExecutor CjQ;
    private static volatile ThreadPoolExecutor HFI;
    private static volatile ThreadPoolExecutor JEb;
    private static volatile ThreadPoolExecutor cMH;
    public static JXf ed;
    private static volatile ScheduledExecutorService par;
    private static volatile ThreadPoolExecutor qQ;
    private static volatile ThreadPoolExecutor ys;
    public static final int ZAy = Runtime.getRuntime().availableProcessors();
    public static int JXf = 120;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static boolean f18109pc = true;

    public static RejectedExecutionHandler CjQ() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.CjQ.HFI.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static ScheduledExecutorService HFI() {
        if (par == null) {
            synchronized (HFI.class) {
                try {
                    if (par == null) {
                        par = Executors.newSingleThreadScheduledExecutor(ys.ZAy().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return par;
    }

    public static JXf JEb() {
        return ed;
    }

    public static ExecutorService JXf() {
        return ZAy(10);
    }

    public static void ZAy(CjQ cjQ) {
        if (ys == null) {
            ed();
        }
        if (cjQ == null || ys == null) {
            return;
        }
        ys.execute(cjQ);
    }

    public static ExecutorService cMH() {
        if (JEb == null) {
            synchronized (HFI.class) {
                try {
                    if (JEb == null) {
                        ZAy ZAy2 = new ZAy.C0070ZAy().ZAy("computation").ZAy(3).ed(10).ZAy(20L).ZAy(TimeUnit.SECONDS).ZAy(new PriorityBlockingQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(10, "computation")).ZAy();
                        JEb = ZAy2;
                        ZAy2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return JEb;
    }

    public static ExecutorService ed() {
        if (ys == null) {
            synchronized (HFI.class) {
                try {
                    if (ys == null) {
                        ys = new ZAy.C0070ZAy().ZAy("init").ZAy(0).ed(10).ZAy(5L).ZAy(TimeUnit.SECONDS).ZAy(new SynchronousQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(10, "init")).ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ys;
    }

    public static ExecutorService pc() {
        if (CjQ == null) {
            synchronized (HFI.class) {
                try {
                    if (CjQ == null) {
                        ZAy ZAy2 = new ZAy.C0070ZAy().ZAy("log").ed(10).ZAy(4).ZAy(20L).ZAy(TimeUnit.SECONDS).ZAy(new PriorityBlockingQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(10, "log")).ZAy();
                        CjQ = ZAy2;
                        ZAy2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return CjQ;
    }

    public static boolean qQ() {
        return f18109pc;
    }

    public static ExecutorService ys() {
        if (cMH == null) {
            synchronized (HFI.class) {
                try {
                    if (cMH == null) {
                        ZAy ZAy2 = new ZAy.C0070ZAy().ZAy("aidl").ed(10).ZAy(2).ZAy(30L).ZAy(TimeUnit.SECONDS).ZAy(new PriorityBlockingQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(10, "aidl")).ZAy();
                        cMH = ZAy2;
                        ZAy2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cMH;
    }

    public static void JXf(CjQ cjQ) {
        if (CjQ == null) {
            pc();
        }
        if (cjQ == null || CjQ == null) {
            return;
        }
        CjQ.execute(cjQ);
    }

    public static ExecutorService ZAy(int i7) {
        if (HFI == null) {
            synchronized (HFI.class) {
                try {
                    if (HFI == null) {
                        ZAy ZAy2 = new ZAy.C0070ZAy().ZAy("io").ZAy(2).ed(i7).ZAy(20L).ZAy(TimeUnit.SECONDS).ZAy(new LinkedBlockingQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(i7, "io")).ZAy();
                        HFI = ZAy2;
                        ZAy2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return HFI;
    }

    public static void JXf(CjQ cjQ, int i7) {
        if (cjQ != null) {
            cjQ.setPriority(i7);
        }
        pc(cjQ);
    }

    public static void JXf(int i7) {
        JXf = i7;
    }

    public static void ed(CjQ cjQ) {
        if (HFI == null) {
            JXf();
        }
        if (HFI != null) {
            HFI.execute(cjQ);
        }
    }

    public static void pc(CjQ cjQ) {
        if (cMH == null) {
            ys();
        }
        if (cjQ == null || cMH == null) {
            return;
        }
        cMH.execute(cjQ);
    }

    public static void ys(CjQ cjQ) {
        if (qQ == null) {
            ed(5);
        }
        if (cjQ == null || qQ == null) {
            return;
        }
        qQ.execute(cjQ);
    }

    public static void ed(CjQ cjQ, int i7) {
        if (cjQ != null) {
            cjQ.setPriority(i7);
        }
        JXf(cjQ);
    }

    public static void ZAy(CjQ cjQ, int i7) {
        ed(cjQ);
    }

    public static void ZAy(CjQ cjQ, int i7, int i9) {
        if (HFI == null) {
            ZAy(i9);
        }
        if (cjQ == null || HFI == null) {
            return;
        }
        cjQ.setPriority(i7);
        HFI.execute(cjQ);
    }

    public static ExecutorService ed(int i7) {
        if (qQ == null) {
            synchronized (HFI.class) {
                try {
                    if (qQ == null) {
                        ZAy ZAy2 = new ZAy.C0070ZAy().ZAy("ad").ZAy(2).ed(i7).ZAy(20L).ZAy(TimeUnit.SECONDS).ZAy(new LinkedBlockingQueue()).ZAy(CjQ()).ZAy(ys.ZAy().createThreadFactory(i7, "ad")).ZAy();
                        qQ = ZAy2;
                        ZAy2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return qQ;
    }

    public static void ZAy(boolean z3) {
        f18109pc = z3;
    }

    public static void ZAy(JXf jXf) {
        ed = jXf;
    }
}
