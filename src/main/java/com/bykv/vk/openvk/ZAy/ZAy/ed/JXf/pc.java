package com.bykv.vk.openvk.ZAy.ZAy.ed.JXf;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy;
import com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf;
import com.bytedance.sdk.component.CjQ.JEb;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc implements com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy, JXf.HFI, JXf.InterfaceC0047JXf, JXf.ZAy, JXf.ed, JXf.pc, JXf.qQ, JXf.ys, uH.ZAy {
    private static final SparseIntArray ZAy = new SparseIntArray();
    private SurfaceHolder HFI;
    private uH NJ;
    private boolean QgL;
    private volatile boolean SEt;
    private boolean TH;
    private boolean hjQ;
    private boolean uH;
    private ArrayList<Runnable> ycf;
    private SurfaceTexture ys;
    private final boolean ed = false;
    private final List<WeakReference<ZAy.InterfaceC0044ZAy>> JXf = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ZAy f16643pc = new ZAy();
    private int qQ = 0;
    private int CjQ = 3;
    private boolean JEb = false;
    private volatile JXf cMH = null;
    private boolean par = false;
    private volatile int bzE = 201;
    private long GEA = -1;
    private boolean uLe = false;
    private long YF = 0;
    private long blP = Long.MIN_VALUE;
    private long VN = 0;
    private long nZD = 0;
    private long lw = 0;
    private int zJF = 0;
    private String Vgq = "0";
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf Ztl = null;
    private boolean lU = false;
    private CountDownLatch RMZ = new CountDownLatch(1);
    private volatile int gp = 200;
    private AtomicBoolean ms = new AtomicBoolean(false);
    private Surface uBq = null;
    private long Dvk = 0;
    private long OB = 0;
    private boolean pOH = false;
    private final Runnable DZJ = new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.1
        @Override // java.lang.Runnable
        public void run() {
            if (pc.this.cMH == null) {
                return;
            }
            long jULe = pc.this.uLe();
            if (jULe > 0 && pc.this.HFI() && pc.this.blP != Long.MIN_VALUE) {
                try {
                    if (pc.this.blP == jULe) {
                        if (!pc.this.uLe && pc.this.VN >= 400) {
                            pc.this.ed(701, 800);
                            pc.this.uLe = true;
                        }
                        pc.this.VN += (long) pc.this.gp;
                    } else {
                        if (pc.this.uLe) {
                            pc.this.YF += pc.this.VN;
                            pc.this.ed(702, 800);
                            long unused = pc.this.YF;
                            int unused2 = pc.this.qQ;
                        }
                        pc.this.VN = 0L;
                        pc.this.uLe = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (pc.this.NJ() > 0) {
                if (pc.this.blP != jULe) {
                    if (com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ys()) {
                        long unused3 = pc.this.blP;
                    }
                    pc pcVar = pc.this;
                    pcVar.ZAy(jULe, pcVar.NJ());
                }
                pc.this.blP = jULe;
            }
            if (pc.this.ed()) {
                pc pcVar2 = pc.this;
                pcVar2.ZAy(pcVar2.NJ(), pc.this.NJ());
            } else if (pc.this.NJ != null) {
                pc.this.NJ.postDelayed(this, pc.this.gp);
            }
        }
    };

    public class ZAy implements Runnable {
        private boolean JXf;
        private long ed;

        public ZAy() {
        }

        public void ZAy(boolean z3) {
            this.JXf = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pc.this.cMH != null) {
                try {
                    if (!this.JXf) {
                        long jCMH = pc.this.cMH.cMH();
                        pc.this.GEA = Math.max(this.ed, jCMH);
                    }
                    long unused = pc.this.GEA;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (pc.this.NJ != null) {
                pc.this.NJ.sendEmptyMessageDelayed(100, 0L);
            }
        }

        public void ZAy(long j) {
            this.ed = j;
        }
    }

    public pc() {
        ZAy("SSMediaPlayerWrapper");
    }

    private void RMZ() {
        ArrayList<Runnable> arrayList = this.ycf;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.ycf.clear();
    }

    private void VN() {
        this.YF = 0L;
        this.qQ = 0;
        this.VN = 0L;
        this.uLe = false;
        this.blP = Long.MIN_VALUE;
    }

    private void Vgq() {
        this.JEb = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.lw;
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy(this, jElapsedRealtime);
            }
        }
    }

    private boolean ZAy(int i7, int i9) {
        boolean z3 = i7 == -1010 || i7 == -1007 || i7 == -1004 || i7 == -110 || i7 == 100 || i7 == 200;
        if (i9 == 1 || i9 == 700 || i9 == 800) {
            return true;
        }
        return z3;
    }

    private void Ztl() {
        if (this.QgL) {
            return;
        }
        this.QgL = true;
        Iterator it = new ArrayList(this.ycf).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.ycf.clear();
        this.QgL = false;
    }

    private void hjQ() {
        if (this.cMH == null) {
            return;
        }
        try {
            this.cMH.TH();
        } catch (Throwable unused) {
        }
        this.cMH.ZAy((JXf.ed) null);
        this.cMH.ZAy((JXf.qQ) null);
        this.cMH.ZAy((JXf.ZAy) null);
        this.cMH.ZAy((JXf.pc) null);
        this.cMH.ZAy((JXf.InterfaceC0047JXf) null);
        this.cMH.ZAy((JXf.ys) null);
        this.cMH.ZAy((JXf.HFI) null);
        try {
            this.cMH.QgL();
        } catch (Throwable unused2) {
        }
    }

    private void lU() {
        ArrayList<Runnable> arrayList = this.ycf;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Ztl();
    }

    private void lw() {
        ed(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.14
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.NJ != null) {
                    pc.this.NJ.sendEmptyMessage(104);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nZD() {
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.10
                @Override // java.lang.Runnable
                public void run() {
                    if (pc.this.cMH == null) {
                        try {
                            pc.this.cMH = new ed();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (pc.this.cMH == null) {
                            return;
                        }
                        JXf unused = pc.this.cMH;
                        pc.this.Vgq = "0";
                        pc.this.cMH.ZAy((JXf.ys) pc.this);
                        pc.this.cMH.ZAy((JXf.ed) pc.this);
                        pc.this.cMH.ZAy((JXf.InterfaceC0047JXf) pc.this);
                        pc.this.cMH.ZAy((JXf.ZAy) pc.this);
                        pc.this.cMH.ZAy((JXf.HFI) pc.this);
                        pc.this.cMH.ZAy((JXf.pc) pc.this);
                        pc.this.cMH.ZAy((JXf.qQ) pc.this);
                        try {
                            pc.this.cMH.JXf(false);
                        } catch (Throwable unused2) {
                        }
                        pc.this.par = false;
                    }
                }
            });
        }
    }

    private void uH() {
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        pc.this.cMH.CjQ();
                        pc.this.bzE = 207;
                        pc.this.SEt = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void ycf() {
        uH uHVar = this.NJ;
        if (uHVar == null || uHVar.getLooper() == null) {
            return;
        }
        try {
            this.NJ.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.6
                @Override // java.lang.Runnable
                public void run() {
                    if (pc.this.NJ == null || pc.this.NJ.getLooper() == null) {
                        return;
                    }
                    try {
                        com.bytedance.sdk.component.CjQ.ZAy.ZAy.ZAy().ZAy(pc.this.NJ);
                        pc.this.NJ = null;
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void zJF() {
        SparseIntArray sparseIntArray = ZAy;
        sparseIntArray.put(this.zJF, sparseIntArray.get(this.zJF) + 1);
    }

    public int GEA() {
        return this.qQ;
    }

    public long NJ() {
        long j = this.nZD;
        if (j != 0) {
            return j;
        }
        if (this.bzE == 206 || this.bzE == 207) {
            try {
                this.nZD = this.cMH.par();
            } catch (Throwable unused) {
            }
        }
        return this.nZD;
    }

    public void QgL() {
        if (CjQ()) {
            return;
        }
        this.TH = true;
        RMZ();
        uH uHVar = this.NJ;
        if (uHVar != null) {
            try {
                uHVar.removeCallbacksAndMessages(null);
                if (this.cMH != null) {
                    this.NJ.sendEmptyMessage(103);
                }
                ycf();
            } catch (Throwable unused) {
                ycf();
            }
        }
    }

    public boolean TH() {
        return this.bzE == 205;
    }

    public SurfaceHolder YF() {
        return this.HFI;
    }

    public SurfaceTexture blP() {
        return this.ys;
    }

    public long bzE() {
        if (this.uLe) {
            long j = this.VN;
            if (j > 0) {
                return this.YF + j;
            }
        }
        return this.YF;
    }

    public long uLe() {
        if (CjQ()) {
            return 0L;
        }
        if (this.bzE == 206 || this.bzE == 207) {
            try {
                return this.cMH.cMH();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean CjQ() {
        return this.TH;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean HFI() {
        uH uHVar;
        return (this.bzE == 206 || ((uHVar = this.NJ) != null && uHVar.hasMessages(100))) && !this.SEt;
    }

    public void JEb() {
        if (CjQ() || this.cMH == null) {
            return;
        }
        this.ms.set(true);
        if (this.bzE != 206) {
            VN();
            this.SEt = false;
            this.f16643pc.ZAy(true);
            ed(0L);
            uH uHVar = this.NJ;
            if (uHVar != null) {
                uHVar.removeCallbacks(this.DZJ);
                this.NJ.postDelayed(this.DZJ, this.gp);
            }
        }
        this.RMZ.countDown();
    }

    public void cMH() {
        if (CjQ() || this.NJ == null) {
            return;
        }
        this.ms.set(true);
        this.NJ.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.11
            @Override // java.lang.Runnable
            public void run() {
                if (!pc.this.qQ() || pc.this.cMH == null) {
                    return;
                }
                try {
                    pc.this.cMH.HFI();
                    for (WeakReference weakReference : pc.this.JXf) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((ZAy.InterfaceC0044ZAy) weakReference.get()).ys(pc.this);
                        }
                    }
                    pc.this.bzE = 206;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    public void par() {
        uH uHVar;
        if (CjQ() || (uHVar = this.NJ) == null) {
            return;
        }
        uHVar.removeMessages(100);
        this.SEt = true;
        if (this.pOH) {
            if (!this.JEb && !ed(this.Ztl)) {
                ZAy(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (pc.this.NJ != null) {
                            pc.this.NJ.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            uH uHVar2 = this.NJ;
            if (uHVar2 != null) {
                uHVar2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.hjQ && !ed(this.Ztl)) {
            ZAy(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.12
                @Override // java.lang.Runnable
                public void run() {
                    if (pc.this.NJ != null) {
                        pc.this.NJ.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        uH uHVar3 = this.NJ;
        if (uHVar3 != null) {
            uHVar3.sendEmptyMessage(101);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean qQ() {
        uH uHVar;
        return ((this.bzE != 207 && !this.SEt) || (uHVar = this.NJ) == null || uHVar.hasMessages(100)) ? false : true;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public int ys() {
        if (this.cMH == null || CjQ()) {
            return 0;
        }
        return this.cMH.GEA();
    }

    private void ed(long j) {
        this.f16643pc.ZAy(j);
        if (this.uH) {
            ed(this.f16643pc);
        } else if (ed(this.Ztl)) {
            ed(this.f16643pc);
        } else {
            ZAy(this.f16643pc);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean JXf() {
        return TH() || HFI() || qQ();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public int pc() {
        if (this.cMH == null || CjQ()) {
            return 0;
        }
        return this.cMH.bzE();
    }

    private void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) throws Throwable {
        jXf.NJ();
        this.cMH.ZAy(jXf);
        jXf.NJ();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.HFI
    public void JXf(JXf jXf) {
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy((com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy) this, true);
            }
        }
    }

    private boolean ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        return jXf != null && jXf.qQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(long j, long j9) {
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy(this, j, j9);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean ed() {
        return this.bzE == 209;
    }

    private void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, File file) {
        try {
            String strZAy = com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ZAy.ZAy(file);
            if (jXf.uLe().equals(strZAy)) {
                ZAy(file);
                return;
            }
            JSONObject jSONObjectJXf = jXf.JXf();
            boolean zEd = jXf.ed();
            if (jSONObjectJXf != null) {
                jSONObjectJXf.put(BarrageMaskInfo.KEY_MASK_FILE_HASH, jXf.uLe());
                jSONObjectJXf.put("file_real_hash", strZAy);
                jSONObjectJXf.put("is_change_play_type", zEd ? 1 : 0);
                jSONObjectJXf.put("error_real_code", 309);
                jSONObjectJXf.put("error_real_msg", "md5_not_match");
            }
            if (zEd) {
                boolean zDelete = file.delete();
                if (jSONObjectJXf != null) {
                    jSONObjectJXf.put("delete_cache_file", zDelete ? 1 : 0);
                }
                if (zDelete) {
                    JXf(jXf);
                    return;
                }
            }
            ZAy(file);
        } catch (Throwable unused) {
        }
    }

    private void ZAy(String str) {
        this.zJF = 0;
        this.NJ = com.bytedance.sdk.component.CjQ.ZAy.ZAy.ZAy().ZAy(this, JEb.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.pOH = true;
        nZD();
    }

    public void ZAy(final boolean z3) {
        if (CjQ()) {
            return;
        }
        this.uH = z3;
        if (this.cMH != null) {
            this.cMH.ZAy(z3);
            return;
        }
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.9
                @Override // java.lang.Runnable
                public void run() {
                    if (pc.this.cMH != null) {
                        pc.this.cMH.ZAy(z3);
                    }
                }
            });
        }
    }

    public void ZAy(boolean z3, long j, boolean z7) {
        if (CjQ()) {
            return;
        }
        nZD();
        this.lU = z7;
        this.ms.set(true);
        this.SEt = false;
        ed(z7);
        if (z3) {
            this.GEA = j;
            lw();
        } else {
            ed(j);
        }
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.removeCallbacks(this.DZJ);
            this.NJ.postDelayed(this.DZJ, this.gp);
        }
        this.RMZ.countDown();
    }

    private void ed(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.cMH.ZAy(fileInputStream.getFD());
        fileInputStream.close();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.pc
    public boolean ed(JXf jXf, int i7, int i9) {
        if (this.cMH != jXf) {
            return false;
        }
        if (i9 == -1004) {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(i7, i9);
            for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().ZAy(this, zAy);
                }
            }
        }
        ed(i7, i9);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(int i7, int i9) {
        if (i7 == 701) {
            this.Dvk = SystemClock.elapsedRealtime();
            this.qQ++;
            for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().ZAy(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i7 == 702) {
            if (this.Dvk > 0) {
                this.OB = (SystemClock.elapsedRealtime() - this.Dvk) + this.OB;
                this.Dvk = 0L;
            }
            for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference2 : this.JXf) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().ZAy((com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy) this, Integer.MAX_VALUE);
                }
            }
            return;
        }
        if (this.pOH && i7 == 3) {
            lU();
            Vgq();
            ed(this.lU);
        }
    }

    public void ZAy(final long j) {
        if (CjQ()) {
            return;
        }
        if (this.bzE == 207 || this.bzE == 206 || this.bzE == 209) {
            ed(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.2
                @Override // java.lang.Runnable
                public void run() {
                    if (pc.this.NJ != null) {
                        pc.this.NJ.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
    public boolean ZAy() {
        return this.JEb;
    }

    public void ZAy(final SurfaceTexture surfaceTexture) {
        if (CjQ()) {
            return;
        }
        this.ys = surfaceTexture;
        ZAy(true);
        ed(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.3
            @Override // java.lang.Runnable
            public void run() {
                pc.this.nZD();
                if (pc.this.NJ != null) {
                    pc.this.NJ.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void ZAy(final SurfaceHolder surfaceHolder) {
        if (CjQ()) {
            return;
        }
        this.HFI = surfaceHolder;
        ZAy(true);
        ed(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.4
            @Override // java.lang.Runnable
            public void run() {
                pc.this.nZD();
                if (pc.this.NJ != null) {
                    pc.this.NJ.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void ZAy(final com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        if (CjQ()) {
            return;
        }
        this.Ztl = jXf;
        if (jXf != null) {
            this.pOH = this.pOH && !jXf.qQ();
        }
        ed(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.5
            @Override // java.lang.Runnable
            public void run() {
                pc.this.nZD();
                if (pc.this.NJ != null) {
                    pc.this.NJ.obtainMessage(107, jXf).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.ys
    public void ed(JXf jXf) {
        if (CjQ()) {
            return;
        }
        this.bzE = 205;
        try {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf2 = this.Ztl;
            if (jXf2 != null) {
                float fGEA = jXf2.GEA();
                if (fGEA > 0.0f) {
                    com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed edVar = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed();
                    edVar.ZAy(fGEA);
                    this.cMH.ZAy(edVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.NJ != null) {
            if (this.SEt) {
                uH();
            } else {
                uH uHVar = this.NJ;
                uHVar.sendMessage(uHVar.obtainMessage(100, -1, -1));
            }
        }
        ZAy.delete(this.zJF);
        boolean z3 = this.pOH;
        boolean z7 = this.hjQ;
        if (!z3 && !z7) {
            Vgq();
            this.hjQ = true;
        }
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ed(this);
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        int i7 = this.bzE;
        int i9 = message.what;
        if (this.cMH != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.bzE == 205 || this.bzE == 207 || this.bzE == 209) {
                            this.cMH.HFI();
                            this.lw = SystemClock.elapsedRealtime();
                            this.bzE = 206;
                            if (this.GEA > 0) {
                                this.cMH.ZAy(this.GEA, this.CjQ);
                                this.GEA = -1L;
                            }
                            if (this.Ztl != null) {
                                ed(this.lU);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.uLe) {
                            this.YF += this.VN;
                        }
                        this.uLe = false;
                        this.VN = 0L;
                        this.blP = Long.MIN_VALUE;
                        if (this.bzE == 206 || this.bzE == 207 || this.bzE == 209) {
                            this.cMH.CjQ();
                            this.bzE = 207;
                            this.SEt = false;
                            for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().pc(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.cMH.TH();
                        this.bzE = 201;
                        return;
                    case 103:
                        try {
                            hjQ();
                            break;
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference2 : this.JXf) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().JXf(this);
                            }
                        }
                        this.bzE = 203;
                        return;
                    case 104:
                        if (this.bzE == 202 || this.bzE == 208) {
                            this.cMH.JEb();
                            return;
                        }
                        break;
                    case 105:
                        if (this.bzE == 205 || this.bzE == 206 || this.bzE == 208 || this.bzE == 207 || this.bzE == 209) {
                            this.cMH.qQ();
                            this.bzE = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.bzE == 206 || this.bzE == 207 || this.bzE == 209) {
                            this.cMH.ZAy(((Long) message.obj).longValue(), this.CjQ);
                            return;
                        }
                        break;
                    case 107:
                        VN();
                        if (this.bzE == 201 || this.bzE == 203) {
                            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf = (com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf) message.obj;
                            if (TextUtils.isEmpty(jXf.ys())) {
                                jXf.ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed());
                            }
                            if (jXf.zJF()) {
                                this.cMH.ZAy(jXf.NJ());
                                jXf.NJ();
                            } else {
                                File file = new File(jXf.ys(), jXf.uLe());
                                if (file.exists()) {
                                    ZAy(jXf, file);
                                } else {
                                    JXf(jXf);
                                }
                            }
                            this.bzE = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.cMH.ZAy((SurfaceHolder) message.obj);
                        this.cMH.ed(true);
                        this.RMZ.await(1L, TimeUnit.SECONDS);
                        lU();
                        return;
                    case 111:
                        this.uBq = new Surface((SurfaceTexture) message.obj);
                        this.cMH.ZAy(this.uBq);
                        this.cMH.ed(true);
                        this.RMZ.await(1L, TimeUnit.SECONDS);
                        lU();
                        return;
                }
                this.bzE = 200;
                if (this.par) {
                    return;
                }
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(308, i9);
                zAy.ZAy(i7 + "," + i9);
                for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference3 : this.JXf) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().ZAy(this, zAy);
                    }
                }
                this.par = true;
            } catch (Throwable unused2) {
            }
        }
    }

    private void ed(Runnable runnable) {
        if (runnable == null || CjQ()) {
            return;
        }
        if (!this.TH) {
            runnable.run();
        } else {
            ZAy(runnable);
        }
    }

    public void ed(final boolean z3) {
        uH uHVar;
        if (CjQ() || (uHVar = this.NJ) == null) {
            return;
        }
        uHVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc.8
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.CjQ() || pc.this.cMH == null) {
                    return;
                }
                try {
                    pc.this.lU = z3;
                    pc.this.cMH.pc(z3);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void ed(int i7) {
        this.CjQ = i7;
    }

    private void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, File file) {
        if (jXf.ZAy()) {
            ed(jXf, file);
        } else {
            ZAy(file);
        }
    }

    private void ZAy(File file) {
        file.getAbsolutePath();
        try {
            if (com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf()) {
                ed(file.getAbsolutePath());
            } else {
                this.cMH.ZAy(file.getAbsolutePath());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.ZAy
    public void ZAy(JXf jXf, int i7) {
        if (this.cMH != jXf) {
            return;
        }
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ed(this, i7);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.ed
    public void ZAy(JXf jXf) {
        this.bzE = 209;
        ZAy.delete(this.zJF);
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.removeCallbacks(this.DZJ);
        }
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.InterfaceC0047JXf
    public boolean ZAy(JXf jXf, int i7, int i9) {
        zJF();
        this.bzE = 200;
        uH uHVar = this.NJ;
        if (uHVar != null) {
            uHVar.removeCallbacks(this.DZJ);
        }
        if (ZAy(i7, i9)) {
            ycf();
        }
        if (!this.ms.get()) {
            return true;
        }
        this.ms.set(false);
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(i7, i9);
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy(this, zAy);
            }
        }
        return true;
    }

    private void ZAy(Runnable runnable) {
        try {
            if (this.ycf == null) {
                this.ycf = new ArrayList<>();
            }
            this.ycf.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf.qQ
    public void ZAy(JXf jXf, int i7, int i9, int i10, int i11) {
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ZAy((com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy) this, i7, i9);
            }
        }
    }

    public void ZAy(ZAy.InterfaceC0044ZAy interfaceC0044ZAy) {
        if (interfaceC0044ZAy == null) {
            return;
        }
        for (WeakReference<ZAy.InterfaceC0044ZAy> weakReference : this.JXf) {
            if (weakReference != null && weakReference.get() == interfaceC0044ZAy) {
                return;
            }
        }
        this.JXf.add(new WeakReference<>(interfaceC0044ZAy));
    }

    public void ZAy(int i7) {
        if (CjQ()) {
            return;
        }
        this.gp = i7;
    }

    public boolean ZAy(float f5) {
        PlaybackParams playbackParamsYs;
        if (f5 <= 0.0f) {
            return false;
        }
        try {
            if (this.cMH == null || !JXf()) {
                return false;
            }
            try {
                playbackParamsYs = this.cMH.ys();
            } catch (Throwable th) {
                VN.JXf("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
                playbackParamsYs = null;
            }
            if ((playbackParamsYs != null ? playbackParamsYs.getSpeed() : 0.0f) == f5) {
                return true;
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed edVar = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed();
            edVar.ZAy(f5);
            this.cMH.ZAy(edVar);
            return true;
        } catch (Throwable th2) {
            VN.ZAy("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
