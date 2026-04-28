package com.bytedance.sdk.component.HFI.ZAy.ed;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ys;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private volatile com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf JEb;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> QgL;
    private volatile Handler cMH;
    private final Comparator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> par;
    public static final pc ZAy = new pc();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static final com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy f18137pc = new com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy();
    public static final AtomicLong ys = new AtomicLong(0);
    public static final AtomicLong HFI = new AtomicLong(0);
    public static final long qQ = System.currentTimeMillis();
    public static long CjQ = 0;
    public volatile boolean ed = false;
    public volatile boolean JXf = false;

    private pc() {
        Comparator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> comparator = new Comparator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>() { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.pc.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy2) {
                return pc.this.ZAy(zAy, zAy2);
            }
        };
        this.par = comparator;
        this.QgL = new PriorityBlockingQueue<>(8, comparator);
    }

    public void JXf() {
        if (this.JEb == null || !this.JEb.isAlive()) {
            return;
        }
        synchronized (this) {
            try {
                if (this.JEb != null && this.JEb.isAlive()) {
                    if (this.cMH != null) {
                        this.cMH.removeCallbacksAndMessages(null);
                    }
                    this.JEb.ZAy(false);
                    this.JEb.quitSafely();
                    this.JEb = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ed() {
        pc();
        ys();
    }

    public boolean pc() {
        try {
            if (this.JEb != null || com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
                return false;
            }
            synchronized (this) {
                if (this.JEb != null) {
                    return false;
                }
                this.JEb = new com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf(this.QgL);
                this.JEb.start();
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void ys() {
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(f18137pc.SEt(), 1);
        final com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf jXf = this.JEb;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (jXf != null) {
                jXf.JXf(2);
                return;
            }
            return;
        }
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ != null) {
            Executor executorPc = ysVarNJ.pc();
            if (executorPc == null) {
                executorPc = ysVarNJ.ys();
            }
            if (executorPc != null) {
                executorPc.execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("flush") { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.pc.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf jXf2 = jXf;
                        if (jXf2 != null) {
                            jXf2.JXf(2);
                        }
                    }
                });
            }
        }
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy() {
        return this.QgL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy2) {
        long jZAy;
        long jEd;
        long jEd2;
        long jZAy2;
        if (zAy == null) {
            return zAy2 == null ? 0 : -1;
        }
        if (zAy2 == null) {
            return 1;
        }
        if (zAy.ys() == zAy2.ys()) {
            if (zAy.ZAy() != null) {
                jZAy = zAy.ZAy().ZAy();
                jEd = zAy.ZAy().ed();
            } else {
                jZAy = 0;
                jEd = 0;
            }
            if (zAy2.ZAy() != null) {
                jZAy2 = zAy2.ZAy().ZAy();
                jEd2 = zAy2.ZAy().ed();
            } else {
                jEd2 = 0;
                jZAy2 = 0;
            }
            if (jZAy == 0 || jZAy2 == 0) {
                return 0;
            }
            long j = jZAy - jZAy2;
            if (Math.abs(j) > 2147483647L) {
                return 0;
            }
            if (j != 0) {
                return (int) j;
            }
            if (jEd == 0 || jEd2 == 0) {
                return 0;
            }
            return (int) (jEd - jEd2);
        }
        return zAy.ys() - zAy2.ys();
    }

    public void ZAy(Handler handler) {
        this.cMH = handler;
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        pc();
        ys ysVarNJ = CjQ.qQ().NJ();
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf jXf = this.JEb;
        if (jXf != null) {
            ZAy(ysVarNJ, zAy);
            jXf.ZAy(zAy, zAy.ys() == 4);
        }
    }

    private void ZAy(final ys ysVar, com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        if (ysVar != null) {
            try {
                if (ysVar.qQ()) {
                    final long jEd = (zAy == null || zAy.ZAy() == null) ? 0L : zAy.ZAy().ed();
                    if (jEd == 1) {
                        CjQ = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongGon = f18137pc.gon();
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(atomicLongGon, 1);
                    if (atomicLongGon.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor executorPc = ysVar.pc();
                            if (executorPc == null) {
                                executorPc = ysVar.ys();
                            }
                            if (executorPc != null) {
                                executorPc.execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("report") { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.pc.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        pc.this.ZAy(ysVar, jEd);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        ZAy(ysVar, jEd);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(ys ysVar, long j) {
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf jXf = this.JEb;
        if (ysVar == null || jXf == null) {
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy zAy = f18137pc;
        jXf.ZAy(ysVar.ZAy(zAy.ed(j)), true);
        zAy.XC();
    }
}
