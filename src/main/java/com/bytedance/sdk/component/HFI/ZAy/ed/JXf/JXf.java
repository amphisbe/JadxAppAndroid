package com.bytedance.sdk.component.HFI.ZAy.ed.JXf;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.pc;
import com.bytedance.sdk.component.HFI.ZAy.ys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends HandlerThread implements Handler.Callback {
    private static int blP = 200;
    private static int uLe = 10;
    private volatile long CjQ;
    private final AtomicInteger GEA;
    private volatile int HFI;
    private final AtomicInteger JEb;
    private final Object JXf;
    private final AtomicInteger NJ;
    private final AtomicInteger QgL;
    private volatile Handler TH;
    private final int VN;
    private long YF;
    protected pc ZAy;
    private final List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> bzE;
    private final long cMH;
    private volatile boolean ed;
    private final int lw;
    private final int nZD;
    private final long par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.HFI.ZAy.ed.JXf f18132pc;
    private volatile long qQ;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ys;

    public JXf(PriorityBlockingQueue<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> priorityBlockingQueue) {
        super("csj_log");
        this.ed = true;
        this.JXf = new Object();
        this.qQ = 0L;
        this.CjQ = 0L;
        this.JEb = new AtomicInteger(0);
        this.cMH = 5000L;
        this.par = 5000000000L;
        this.QgL = new AtomicInteger(0);
        this.bzE = new ArrayList();
        this.GEA = new AtomicInteger(0);
        this.NJ = new AtomicInteger(0);
        this.YF = 60000L;
        this.VN = 1;
        this.nZD = 2;
        this.lw = 3;
        this.ys = priorityBlockingQueue;
        this.ZAy = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed();
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
            return;
        }
        long jGEA = CjQ.qQ().NJ().GEA();
        if (jGEA > 0) {
            this.YF = jGEA;
        }
    }

    private boolean CjQ() {
        if (com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ed) {
            return this.HFI == 4 || this.HFI == 7 || this.HFI == 6 || this.HFI == 5 || this.HFI == 2;
        }
        return false;
    }

    private void HFI() {
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.lw(), 1);
        ZAy(false);
        com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.JXf();
    }

    private void JEb() {
        try {
            if (this.ys.size() == 0 && this.TH.hasMessages(11) && ZAy()) {
                ZAy(false);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void JXf() {
        pc();
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Dvk(), 1);
        JXf(1);
    }

    private void cMH() {
        long jNanoTime;
        com.bytedance.sdk.component.HFI.ZAy.ed.pc pcVar;
        if (this.TH.hasMessages(11)) {
            JEb();
        } else {
            ys(1);
        }
        com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy zAy = com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc;
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.ed(), 1);
        if (this.HFI == 2) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.qQ(), 1);
            synchronized (this.JXf) {
                try {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        this.JXf.wait(5000L);
                        jNanoTime = System.nanoTime() - jNanoTime2;
                        pcVar = com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy;
                        if (!pcVar.ed) {
                            boolean z3 = pcVar.JXf;
                        }
                    } catch (InterruptedException e2) {
                        e2.getMessage();
                    }
                    if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                        if (!pcVar.ed && !pcVar.JXf) {
                            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.OB(), 1);
                            JXf(2);
                            return;
                        }
                        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.par(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.cMH(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void pc() {
        if (!isAlive()) {
            com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.pc();
        } else {
            if (ZAy()) {
                return;
            }
            JXf(6);
        }
    }

    private void qQ() {
        if (this.ys.size() >= 100) {
            for (int i7 = 0; i7 < 100; i7++) {
                com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAyPoll = this.ys.poll();
                if (!(zAyPoll instanceof com.bytedance.sdk.component.HFI.ZAy.pc.ed) && zAyPoll != null) {
                    ZAy(zAyPoll);
                }
            }
        }
    }

    private void ys() {
        while (ZAy()) {
            try {
                com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy zAy = com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc;
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.CjQ(), 1);
                com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAyPoll = this.ys.poll(this.YF, TimeUnit.MILLISECONDS);
                int size = this.ys.size();
                if (zAyPoll instanceof com.bytedance.sdk.component.HFI.ZAy.pc.ed) {
                    ZAy(zAyPoll, size);
                } else if (zAyPoll == null) {
                    int iIncrementAndGet = this.JEb.incrementAndGet();
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.Bc(), 1);
                    if (pc(iIncrementAndGet)) {
                        HFI();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.HFI = 1;
                        ed((com.bytedance.sdk.component.HFI.ZAy.pc.ZAy) null);
                    }
                } else {
                    ZAy(zAyPoll);
                    ed(zAyPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.pOH(), 1);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i7 = message.what;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.JEb(), 1);
            ed();
            ZAy(true);
            ys();
        } else {
            if (i7 != 2 && i7 != 3) {
                if (i7 == 11) {
                    ArrayList arrayList = new ArrayList(this.bzE);
                    this.bzE.clear();
                    ZAy((List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>) arrayList, false, "timeout_dispatch");
                    cMH();
                }
                return true;
            }
            JXf();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.TH = new Handler(getLooper(), this);
        com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ZAy(this.TH);
        this.TH.sendEmptyMessage(1);
    }

    public static void ed(int i7) {
        blP = i7;
    }

    private void ed() {
        long jULe = CjQ.qQ().uLe();
        if (jULe <= 0) {
            return;
        }
        this.ZAy.ZAy(Integer.MAX_VALUE, jULe);
    }

    public static void ZAy(int i7) {
        uLe = i7;
    }

    public void JXf(int i7) {
        try {
            boolean zZAy = ZAy(i7, com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ed);
            if (i7 == 6 || zZAy) {
                com.bytedance.sdk.component.HFI.ZAy.pc.ed edVar = new com.bytedance.sdk.component.HFI.ZAy.pc.ed();
                edVar.ed(i7);
                this.ys.add(edVar);
                ys(3);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void ed(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy;
        if (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ed() && CjQ.qQ().ZAy()) {
            return;
        }
        int i7 = 0;
        if (CjQ()) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(this.HFI);
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.QgL(), 1);
            if (this.ys.size() != 0) {
                return;
            }
            if (!this.TH.hasMessages(2)) {
                com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ed = false;
                this.CjQ = 0L;
                this.qQ = 0L;
                this.GEA.set(0);
                this.NJ.set(0);
            } else {
                ZAy(false);
                return;
            }
        }
        do {
            boolean zZAy = ZAy(this.HFI, com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ed);
            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(zZAy, this.HFI, zAy);
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.TH(), 1);
            if (zZAy && (listZAy = this.ZAy.ZAy(this.HFI, -1, null)) != null) {
                listZAy.size();
                ZAy(listZAy);
            } else {
                JEb();
            }
            i7++;
            if (!zZAy) {
                return;
            }
        } while (i7 <= 6);
    }

    private boolean pc(int i7) {
        if (i7 < 4 || this.QgL.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.HFI.ZAy.ed.pc pcVar = com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy;
        return (pcVar.ed || pcVar.JXf) ? false : true;
    }

    public void ZAy(boolean z3) {
        this.ed = z3;
    }

    public boolean ZAy() {
        return this.ed;
    }

    public boolean ZAy(int i7, boolean z3) {
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || !ysVarNJ.ZAy(CjQ.qQ().HFI())) {
            return false;
        }
        return this.ZAy.ZAy(i7, z3);
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, boolean z3) {
        if (zAy == null) {
            return;
        }
        zAy.pc();
        if (z3) {
            if (this.TH != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(zAy);
                ZAy((List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.ys.add(zAy);
        ys(2);
    }

    private void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        this.JEb.set(0);
        if (i7 == 0) {
            this.HFI = ((com.bytedance.sdk.component.HFI.ZAy.pc.ed) zAy).par();
            if (this.HFI != 6) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.bE(), 1);
                ed(zAy);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.pc.ed edVar = (com.bytedance.sdk.component.HFI.ZAy.pc.ed) zAy;
        if (edVar.par() == 1) {
            this.HFI = 1;
            ed(zAy);
        } else if (edVar.par() == 2) {
            qQ();
            this.HFI = 2;
            ed(zAy);
        }
    }

    private void ys(int i7) {
        if (!ZAy()) {
            if (this.TH == null) {
                return;
            }
            com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy zAy = com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc;
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.JXf(), 1);
            if (this.TH.hasMessages(1)) {
                return;
            }
            if (i7 == 1) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.HFI(), 1);
            } else if (i7 == 2) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.pc(), 1);
            } else if (i7 == 3) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy.ys(), 1);
            }
            this.TH.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.ZAy(), 1);
    }

    private void ed(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        this.bzE.addAll(list);
        this.bzE.size();
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ != null && ysVarNJ.QgL() != null) {
            uLe = ysVarNJ.QgL().ed();
        }
        if (this.bzE.size() >= uLe) {
            if (this.TH.hasMessages(11)) {
                this.TH.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.bzE);
            this.bzE.clear();
            ZAy((List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>) arrayList, false, "max_size_dispatch");
            cMH();
            return;
        }
        if (this.ys.size() == 0) {
            ZAy(false);
            if (this.TH.hasMessages(11)) {
                this.TH.removeMessages(11);
            }
            if (this.TH.hasMessages(1)) {
                this.TH.removeMessages(1);
            }
            long jZAy = blP;
            if (ysVarNJ != null && ysVarNJ.QgL() != null) {
                jZAy = ysVarNJ.QgL().ZAy();
            }
            this.TH.sendEmptyMessageDelayed(11, jZAy);
            return;
        }
        this.bzE.size();
    }

    private void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        this.JEb.set(0);
        com.bytedance.sdk.component.HFI.ZAy.ed.pc pcVar = com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy;
        if (pcVar.ed) {
            this.HFI = 5;
        } else if (pcVar.JXf) {
            this.HFI = 7;
        } else {
            this.HFI = 4;
        }
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Dh(), 1);
        this.ZAy.ZAy(zAy, this.HFI);
        com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.qQ(zAy);
    }

    private void ZAy(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, String str) {
        ZAy(str);
        ZAy(list, false, str);
        cMH();
    }

    private void ZAy(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(list, this.ys.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.JXf()) {
                com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(0);
                if (zAy != null) {
                    if (zAy.ys() == 1) {
                        ZAy(list, "highPriority");
                        return;
                    }
                    if (zAy.pc() == 0 && zAy.ys() == 2) {
                        if (zAy.ed() == 3) {
                            ZAy(list, "version_v3");
                            return;
                        } else {
                            ed(list);
                            return;
                        }
                    }
                    if (zAy.pc() == 1) {
                        ZAy(list, "stats");
                        return;
                    } else if (zAy.pc() == 3) {
                        ZAy(list, "adType_v3");
                        return;
                    } else {
                        if (zAy.pc() == 2) {
                            ZAy(list, "other");
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            ZAy(list, "batchRead");
            return;
        }
        JEb();
    }

    private void ed(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, final boolean z3, final long j) {
        this.QgL.incrementAndGet();
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Ka(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.HFI.ZAy.pc.ZAy next = it.next();
                int iCMH = next == null ? 0 : next.cMH();
                if (map.get(Integer.valueOf(iCMH)) == null) {
                    map.put(Integer.valueOf(iCMH), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iCMH))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() != 0 && CjQ.qQ().JXf() != null && CjQ.qQ().JXf().get(num) != null) {
                    CjQ.qQ().JXf().get(num).ZAy(list, new com.bytedance.sdk.component.HFI.ZAy.ed.ed() { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.3
                        @Override // com.bytedance.sdk.component.HFI.ZAy.ed.ed
                        public void ZAy(List<ZAy> list2) {
                            try {
                                JXf.this.QgL.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ZAy zAy = list2.get(i7);
                                    if (zAy != null) {
                                        JXf.this.ZAy(z3, zAy.ZAy(), zAy.ed(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    this.f18132pc.ZAy(list, new com.bytedance.sdk.component.HFI.ZAy.ed.ed() { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.2
                        @Override // com.bytedance.sdk.component.HFI.ZAy.ed.ed
                        public void ZAy(List<ZAy> list2) {
                            try {
                                JXf.this.QgL.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ZAy zAy = list2.get(i7);
                                    if (zAy != null) {
                                        JXf.this.ZAy(z3, zAy.ZAy(), zAy.ed(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.pOH(), 1);
            this.QgL.decrementAndGet();
        }
    }

    private void ZAy(String str) {
        if (this.TH.hasMessages(11)) {
            this.TH.removeMessages(11);
        }
        if (this.bzE.size() != 0) {
            ArrayList arrayList = new ArrayList(this.bzE);
            this.bzE.clear();
            ZAy((List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>) arrayList, false, "before_".concat(String.valueOf(str)));
            cMH();
            arrayList.size();
        }
    }

    private void ZAy(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, boolean z3, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(list, this.HFI, str);
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf jXfCjQ = CjQ.qQ().CjQ();
        this.f18132pc = jXfCjQ;
        if (jXfCjQ != null) {
            ed(list, z3, jCurrentTimeMillis);
        } else {
            ZAy(list, z3, jCurrentTimeMillis);
        }
    }

    private void ZAy(final List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, final boolean z3, final long j) {
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ != null) {
            Executor executorYs = ysVarNJ.ys();
            if (list.get(0).ys() == 1) {
                executorYs = ysVarNJ.pc();
            }
            if (executorYs == null) {
                return;
            }
            this.QgL.incrementAndGet();
            executorYs.execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("csj_log_upload") { // from class: com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.1
                @Override // java.lang.Runnable
                public void run() {
                    JXf jXf = JXf.this;
                    jXf.ZAy((List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>) list, z3, j, jXf.HFI);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, boolean z3, long j, int i7) {
        ed edVarZAy;
        try {
            com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(0);
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Ka(), 1);
            if (zAy.pc() == 0) {
                edVarZAy = CjQ.ys().ZAy(list);
                ZAy(edVarZAy, list);
                if (edVarZAy != null) {
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(list, edVarZAy.f18134pc);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().qQ());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e2) {
                    e2.getMessage();
                }
                edVarZAy = CjQ.ys().ZAy(jSONObject);
            }
            ed edVar = edVarZAy;
            this.QgL.decrementAndGet();
            ZAy(z3, edVar, list, j);
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.pOH(), 1);
            this.QgL.decrementAndGet();
        }
    }

    private void ZAy(ed edVar, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        if (edVar == null || !edVar.ZAy) {
            return;
        }
        List<Object> listZAy = com.bytedance.sdk.component.HFI.ZAy.ed.ZAy();
        if (list == null || listZAy == null || listZAy.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy : list) {
            if (zAy.ys() == 1) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(zAy);
                com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ys(zAy);
                Iterator<Object> it = listZAy.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3, ed edVar, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, long j) {
        if (z3 || edVar == null) {
            return;
        }
        int i7 = edVar.ed;
        int i9 = -2;
        if (edVar.ys) {
            i7 = -1;
        } else if (i7 < 0) {
            i7 = -2;
        }
        if (i7 == 510 || i7 == 511) {
            i7 = -2;
        }
        if (edVar.ZAy || ((i7 < 500 || i7 >= 509) && i7 <= 513)) {
            i9 = i7;
        }
        if (list != null) {
            list.size();
            this.QgL.get();
        }
        ZAy(i9, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(int r6, java.util.List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> r7, long r8) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.ZAy(int, java.util.List, long):void");
    }

    public void ZAy(int i7, long j) {
        if (this.TH == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i7;
        if (i7 == 2) {
            this.TH.sendMessageDelayed(messageObtain, ((long) (((this.GEA.incrementAndGet() - 1) % 4) + 1)) * j);
        } else if (i7 == 3) {
            this.TH.sendMessageDelayed(messageObtain, ((long) (((this.NJ.incrementAndGet() - 1) % 4) + 1)) * j);
        }
    }
}
