package com.bytedance.sdk.openadsdk.core.QgL.ZAy;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.pc;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.QgL.ed.ys;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.HFI;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.blP;
import com.bytedance.sdk.openadsdk.pc.qQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements JXf, uH.ZAy, com.bytedance.sdk.openadsdk.core.QgL.ed.ZAy {
    protected final hjQ CjQ;
    protected com.bytedance.sdk.openadsdk.core.QgL.pc.JXf HFI;
    protected boolean NJ;
    protected long RMZ;
    private long SEt;
    protected final ViewGroup Vgq;
    protected JXf.ZAy Ztl;
    protected HFI lU;
    protected boolean lw;
    protected long ms;
    protected final Context par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected SurfaceHolder f18494pc;
    protected ys qQ;
    protected WeakReference<JXf.ed> uH;
    protected ed ycf;
    protected SurfaceTexture ys;
    protected boolean zJF;
    protected String ZAy = "TTAD.VideoController";
    protected final int ed = 100;
    protected final uH JXf = new uH(Looper.getMainLooper(), this);
    protected long JEb = 0;
    protected long cMH = 0;
    protected final List<Runnable> QgL = new ArrayList();
    protected boolean TH = false;
    protected boolean bzE = false;
    protected boolean GEA = true;
    protected boolean uLe = false;
    protected boolean YF = false;
    protected boolean blP = false;
    protected AtomicBoolean VN = new AtomicBoolean(false);
    protected AtomicBoolean nZD = new AtomicBoolean(false);
    protected boolean hjQ = true;
    protected boolean gp = false;
    protected Runnable uBq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z3 = ZAy.this.TH;
            ZAy.this.VN();
        }
    };
    private long Dvk = 0;
    private boolean OB = true;
    private int pOH = 1;
    private final AtomicBoolean DZJ = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[blP.ZAy.values().length];
            ZAy = iArr;
            try {
                iArr[blP.ZAy.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[blP.ZAy.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[blP.ZAy.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ZAy(Context context, hjQ hjq, ViewGroup viewGroup) {
        this.CjQ = hjq;
        this.par = context;
        this.Vgq = viewGroup;
        this.ZAy += hashCode();
    }

    private void Dvk() {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.pc(0);
            this.qQ.ZAy(false, false);
            this.qQ.JXf(false);
            this.qQ.ys();
            this.qQ.qQ();
        }
    }

    private boolean NJ() {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            return ysVar.TH() instanceof pc;
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final int CjQ() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return 0;
        }
        return jXf.GEA();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean GEA() {
        return true;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public long HFI() {
        return this.JEb;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final long JEb() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return 0L;
        }
        return jXf.NJ();
    }

    public void JXf(long j) {
        this.Dvk = j;
    }

    public final void RMZ() {
        this.gp = true;
        GEA.ZAy zAy = new GEA.ZAy();
        zAy.ed(HFI());
        zAy.pc(JEb() / ((long) ms()));
        zAy.JXf(qQ());
        zAy.ZAy(uLe());
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.qQ, zAy);
    }

    public final void SEt() {
        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(this.CjQ.OQ(), true, this.CjQ), 5, this.CjQ.dsM());
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean TH() {
        return this.bzE;
    }

    public void VN() {
        this.JXf.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                ZAy zAy = ZAy.this;
                if (zAy.HFI != null) {
                    boolean z3 = zAy.TH;
                    ZAy.this.HFI.cMH();
                }
            }
        });
    }

    public final boolean Vgq() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        return jXf == null || jXf.ed();
    }

    public void YF() {
        if (this.HFI == null) {
            return;
        }
        if (NJ()) {
            SurfaceTexture surfaceTexture = this.ys;
            if (surfaceTexture == null || surfaceTexture == this.HFI.blP()) {
                return;
            }
            this.HFI.ZAy(this.ys);
            return;
        }
        SurfaceHolder surfaceHolder = this.f18494pc;
        if (surfaceHolder == null || surfaceHolder == this.HFI.YF()) {
            return;
        }
        this.HFI.ZAy(this.f18494pc);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
    }

    public final void Ztl() {
        if (hjQ.HFI(this.CjQ) && this.nZD.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy.5
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                    try {
                        zAy.ed("video_player");
                        zAy.pc(pOH.ZAy(ZAy.this.CjQ));
                        zAy.ZAy(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return zAy;
                }
            });
        }
    }

    public void blP() {
        if (this.QgL.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.QgL).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.QgL.clear();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final boolean bzE() {
        return this.zJF;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final int cMH() {
        return com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(this.cMH, this.ms);
    }

    public void ed(long j) {
        this.JEb = j;
        this.cMH = Math.max(this.cMH, j);
    }

    public final void gp() {
        this.gp = true;
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.CjQ, this.qQ, this.ycf);
    }

    public boolean hjQ() {
        return this.uLe;
    }

    public final void lU() {
        this.gp = true;
        GEA.ZAy zAy = new GEA.ZAy();
        zAy.ed(HFI());
        zAy.pc(JEb() / ((long) ms()));
        zAy.JXf(qQ());
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed(QgL(), zAy);
    }

    public boolean lw() {
        return this.GEA;
    }

    public int ms() {
        return this.pOH;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    /* JADX INFO: renamed from: nZD, reason: merged with bridge method [inline-methods] */
    public final ys QgL() {
        return this.qQ;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy par() {
        return this.HFI;
    }

    public void pc(long j) {
        this.ms = j;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final long qQ() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return 0L;
        }
        return jXf.bzE();
    }

    public final long uBq() {
        return qQ() + HFI();
    }

    public final boolean uH() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        return jXf != null && jXf.HFI();
    }

    public long uLe() {
        return this.RMZ;
    }

    public boolean ycf() {
        return this.NJ;
    }

    public void ys(boolean z3) {
        this.hjQ = z3;
    }

    public boolean zJF() {
        return this.OB;
    }

    public void JXf(boolean z3) {
        this.blP = z3;
    }

    public void ZAy(JXf.pc pcVar) {
    }

    public final void pc(boolean z3) {
        this.OB = z3;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ys(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        ZAy(edVar, view, false);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.JEb();
        }
        ZAy(true, 3);
    }

    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view, boolean z3) {
    }

    public void ed(Runnable runnable) {
        this.QgL.add(runnable);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void pc(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        if (this.blP) {
            JXf(false);
            ys ysVar = this.qQ;
            if (ysVar != null) {
                ysVar.ed(this.Vgq);
            }
            ZAy(1);
            return;
        }
        ZAy(true, 3);
    }

    public final void ys(long j) {
        this.JEb = j;
        this.cMH = Math.max(this.cMH, j);
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
        }
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(true, this.JEb, this.NJ);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        if (!hjQ.HFI(this.CjQ)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy.2
            @Override // com.bytedance.sdk.openadsdk.uLe.pc
            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                try {
                    zAy.ed("video_player");
                    zAy.pc(pOH.ZAy(ZAy.this.CjQ));
                    zAy.ZAy(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return zAy;
            }
        });
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, SurfaceHolder surfaceHolder) {
        this.TH = false;
        this.f18494pc = null;
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(false);
        }
    }

    private boolean JXf(int i7) {
        return this.qQ.ed(i7);
    }

    public void ZAy(Runnable runnable) {
        if (this.qQ.lw() && this.TH) {
            runnable.run();
        } else {
            ed(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, SurfaceTexture surfaceTexture) {
        this.TH = false;
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(false);
        }
        this.ys = null;
        blP();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, SurfaceHolder surfaceHolder) {
        this.TH = true;
        this.f18494pc = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return;
        }
        jXf.ZAy(surfaceHolder);
        blP();
    }

    public final void ed(boolean z3) {
        this.bzE = z3;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, SurfaceTexture surfaceTexture) {
        this.TH = true;
        this.ys = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(surfaceTexture);
            this.HFI.ZAy(this.TH);
        }
        blP();
    }

    public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        ed edVar = (ed) jXf;
        this.ycf = edVar;
        this.NJ = edVar.par();
        jXf.pc(String.valueOf(this.CjQ.mwh()));
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        ed(edVar, view, false, false);
    }

    public final void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view, boolean z3, boolean z7) {
        JXf(!this.blP);
        Context context = this.par;
        if (context != null && (context instanceof Activity)) {
            if (this.blP) {
                ZAy(z3 ? 8 : 0);
                ys ysVar = this.qQ;
                if (ysVar != null) {
                    ysVar.ZAy(this.Vgq);
                    this.qQ.JXf(false);
                }
            } else {
                ZAy(1);
                ys ysVar2 = this.qQ;
                if (ysVar2 != null) {
                    ysVar2.ed(this.Vgq);
                    this.qQ.JXf(false);
                }
            }
            WeakReference<JXf.ed> weakReference = this.uH;
            JXf.ed edVar2 = weakReference != null ? weakReference.get() : null;
            if (edVar2 != null) {
                edVar2.ZAy(this.blP);
            }
        }
    }

    public void ZAy(boolean z3) {
        this.GEA = z3;
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.pc(z3);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final void ZAy(final boolean z3, String str) {
        this.NJ = z3;
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ed(z3);
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.qQ, z3, str);
        }
        if (this.lU != null) {
            if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
                this.lU.ZAy(z3);
            } else {
                this.JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ZAy.this.lU.ZAy(z3);
                    }
                });
            }
        }
    }

    public final void ZAy(JXf.ed edVar) {
        this.uH = new WeakReference<>(edVar);
    }

    public final void ZAy(int i7) {
        Context context = this.par;
        if (context == null) {
            return;
        }
        boolean z3 = i7 == 0 || i7 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i7);
            } catch (Throwable unused) {
            }
            if (!z3) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, int i7) {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.HFI();
        }
    }

    public final void ed(qQ qQVar) {
        this.gp = true;
        GEA.ZAy zAy = new GEA.ZAy();
        zAy.ed(HFI());
        zAy.pc(JEb() / ((long) ms()));
        zAy.JXf(qQ());
        zAy.pc(CjQ());
        zAy.ZAy(uLe());
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed(this.qQ, zAy, qQVar);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view, boolean z3, boolean z7) {
        if (this.GEA) {
            ed();
        }
        if (z3 && !this.GEA && !Vgq()) {
            this.qQ.ed(!uH(), false);
            this.qQ.ZAy(z7, true, false);
        }
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null && jXf.HFI()) {
            this.qQ.HFI();
            this.qQ.ys();
        } else {
            this.qQ.HFI();
        }
    }

    public void ed(int i7) {
        this.pOH = i7;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final void ed() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.par();
        }
        if (this.lw || !this.VN.get()) {
            return;
        }
        RMZ();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, int i7, boolean z3) {
        if (this.par == null) {
            return;
        }
        long j = (long) (((((long) i7) * r0) * 1.0f) / 100.0f);
        if (this.ms > 0) {
            this.SEt = (int) j;
        } else {
            this.SEt = 0L;
        }
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy(this.SEt);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public final void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, int i7) {
        if (this.HFI == null) {
            return;
        }
        ZAy(this.SEt, JXf(i7));
    }

    private void ZAy(long j, boolean z3) {
        if (this.HFI == null) {
            return;
        }
        if (z3) {
            Dvk();
        }
        this.HFI.ZAy(j);
    }

    public final void ZAy(qQ qQVar) {
        if (this.VN.compareAndSet(false, true)) {
            this.gp = true;
            HFI hfi = this.lU;
            if (hfi != null) {
                hfi.ZAy(JEb(), ycf());
            }
            GEA.ZAy zAy = new GEA.ZAy();
            zAy.ZAy(zJF());
            zAy.pc(JEb());
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(uLe.ZAy(), this.qQ, zAy, qQVar);
        }
    }

    public final void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy) {
        this.gp = true;
        GEA.ZAy zAy2 = new GEA.ZAy();
        zAy2.JXf(qQ());
        zAy2.pc(JEb() / ((long) ms()));
        zAy2.ed(HFI());
        zAy2.ZAy(zAy);
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.JXf(QgL(), zAy2);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public final void ZAy(JXf.ZAy zAy) {
        this.Ztl = zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ZAy
    public final void ZAy(blP.ZAy zAy, String str) {
        int i7 = AnonymousClass6.ZAy[zAy.ordinal()];
        if (i7 == 1) {
            ed();
            return;
        }
        if (i7 == 2) {
            pc();
        } else {
            if (i7 != 3) {
                return;
            }
            JXf();
            this.uLe = false;
            this.YF = true;
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(long j) {
        this.RMZ = j;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(float f5) {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.ZAy(f5);
        }
        return false;
    }

    public void ZAy(long j, long j9) {
        if (!this.DZJ.get() && com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().JXf() && (j * 1.0d) / j9 > 0.3d) {
            this.DZJ.set(true);
            if (this.CjQ != null) {
                com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("videoPercent30", this.CjQ);
            }
        }
    }
}
