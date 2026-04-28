package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.par;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.ys;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.GEA;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy extends CjQ implements uH.ZAy, ys.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed {
    private Bundle CjQ;
    private final AtomicBoolean HFI;
    protected com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy JXf;
    private long Vgq;
    protected final uH ZAy;
    private CountDownTimer Ztl;
    protected com.bytedance.sdk.openadsdk.component.reward.ed.ed ed;
    private boolean hjQ;
    private boolean lw;
    private int nZD;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected int f18358pc;
    private int qQ;
    private boolean uH;
    private int ycf;
    protected boolean ys;
    private long zJF;

    public ZAy(ed edVar, hjQ hjq, int i7, int i9, boolean z3) {
        super(edVar, hjq, i7, i9, z3);
        this.ZAy = new uH(Looper.getMainLooper(), this);
        boolean z7 = false;
        this.HFI = new AtomicBoolean(false);
        this.qQ = 1;
        this.nZD = 0;
        this.lw = false;
        this.ys = false;
        this.ycf = 0;
        this.uH = false;
        if (Ztl.JXf(hjq) && hjq.jBV()) {
            z7 = true;
        }
        this.uH = z7;
        VN.ZAy("TTAD.AdScene", "current scene is isOnlyPlayable -> " + this.uH);
        if (this.uH) {
            int iQTp = hjq.QTp() * 1000;
            this.ycf = iQTp;
            this.Vgq = iQTp;
        }
    }

    private void Al() {
        this.ed.ZAy(this.VN);
        this.f18358pc = (int) this.JXf.hjQ.Dvk();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy.ju) {
            ZAy(zAy.Ztl.ys());
            ZAy(this.JXf.Ztl.pc());
        }
        ys();
        bkN();
    }

    private void Dh() {
        this.JXf.pOH.ZAy(this.ed);
        this.ed.ZAy(this, this.ZAy);
        this.ed.par();
    }

    private void bkN() {
        if (this.JEb.ys()) {
            return;
        }
        if (Ztl.uLe(this.JXf.ed)) {
            ZAy(false, ed.C0150ed.JXf);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar != null) {
            edVar.ZAy(this.JXf.OB.HFI());
            this.ed.Vgq();
        }
    }

    private boolean iXK() {
        if (this.JXf.cMH.get() && this.JXf.qQ) {
            return false;
        }
        if (this.JEb.ys()) {
            return this.JXf.cMH.get();
        }
        return true;
    }

    private void qld() {
        if (this.JEb.ys() && !this.lw) {
            this.lw = true;
            ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.ZAy.3
                @Override // java.lang.Runnable
                public void run() {
                    float[] fArrZAy;
                    if (ZAy.this.cMH.nZD()) {
                        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = ZAy.this.JXf;
                        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = ZAy.this.JXf;
                        fArrZAy = new float[]{DZJ.JXf(zAy.DZJ, zAy.pOH.getWidth()), DZJ.JXf(zAy2.DZJ, zAy2.pOH.getHeight())};
                    } else {
                        ZAy zAy3 = ZAy.this;
                        fArrZAy = zAy3.JXf.uH.ZAy(zAy3.qQ);
                    }
                    ZAy zAy4 = ZAy.this;
                    zAy4.JXf.lU.ZAy(fArrZAy, zAy4, zAy4.ed);
                }
            });
        }
    }

    public final void CjQ() {
        Message message = new Message();
        message.what = 400;
        if (this.JEb.Cxj()) {
            ZAy(10000);
        }
        this.ZAy.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final View GEA() {
        return this.JXf.hjQ.pOH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void HFI() {
        XC();
        this.JXf.ed.RQ();
        this.JXf.ed.JXf(true);
        if (hjQ.ys(this.JXf.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
            hjQ hjq = zAy.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, zAy.ys, hjq.Hgo());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void JEb() {
        if (this.HFI.compareAndSet(false, true)) {
            VN.ZAy("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            cMH();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void JXf() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar;
        super.JXf();
        if (this.JXf == null || (edVar = this.ed) == null) {
            return;
        }
        edVar.uLe();
        this.JXf.RW = true;
        if (iXK()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
            zAy.SEt.ZAy(zAy.ed.PSH());
        }
        this.JXf.OB.GEA();
        this.JXf.ms.lw();
        this.JXf.zJF.TH();
        if (this.ed.ed()) {
            this.JXf.hjQ.ZAy(this.ed);
            if (this.JXf.hjQ.XC()) {
                ZAy(this.JXf.hjQ.bzE(), true);
            } else if (this.JXf.hjQ.qQ() && this.cMH.nZD()) {
                Dvk();
            } else {
                this.JXf.hjQ.ZAy(false, this, this.nZD != 0);
            }
        }
        this.nZD++;
        qld();
        cMH cmh = this.JXf.Vgq;
        if (cmh != null) {
            cmh.qQ();
        }
        this.JXf.uH.ZAy(this.ZAy);
        if (this.cMH.nZD()) {
            this.JXf.Vgq.ZAy(0, false);
        }
        this.ed.blP();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.uH) {
            long j = this.zJF;
            if (j != 0 && jCurrentTimeMillis - j > this.Vgq) {
                VN.ZAy("TTAD.AdScene", "onResume: Exceed playable_duration_time, switch to next ad");
                pOH().ZAy(this, ed(8));
                return;
            }
            if (j != 0) {
                this.Vgq -= jCurrentTimeMillis - j;
            }
            VN.ZAy("TTAD.AdScene", "onResume: The playable display time has not yet arrived, continue the countdown -> remainingTime = " + this.Vgq);
            ZAy(this.Vgq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void NJ() {
        if (!this.JXf.bzE.getAndSet(true) || Ztl.JXf(this.JXf.ed)) {
            this.JXf.Ztl.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void QgL() {
        super.QgL();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null) {
            return;
        }
        zAy.ms.ms();
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(DZJ(), this.JXf.ed);
    }

    public void RMZ() {
        qld();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void SEt() {
        this.ys = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void TH() {
        super.TH();
        if (this.uH) {
            this.zJF = System.currentTimeMillis();
            VN.ZAy("TTAD.AdScene", "onPause: remainingTime = " + this.Vgq);
            CountDownTimer countDownTimer = this.Ztl;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar == null) {
            return;
        }
        edVar.VN();
        cMH cmh = this.JXf.Vgq;
        if (cmh != null) {
            cmh.CjQ();
        }
        if (this.cMH.nZD()) {
            this.JXf.Vgq.ZAy(8, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void VN() {
        super.VN();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar == null) {
            return;
        }
        edVar.lw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy Vgq() {
        return this.JXf;
    }

    public final void YF() {
        this.ZAy.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
    }

    public abstract void ZAy(Bundle bundle);

    public abstract boolean ZAy(long j, boolean z3);

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public List<hjQ> Ztl() {
        return this.cMH.hjQ();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void blP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void bzE() {
        this.JXf.hjQ.OB();
    }

    public abstract void cMH();

    public abstract void ed();

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void gp() {
        com.bytedance.sdk.openadsdk.component.reward.view.pc pcVarZAy;
        super.gp();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null || (pcVarZAy = zAy.Vgq.ZAy()) == null || !pcVarZAy.hjQ()) {
            return;
        }
        lU();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean hjQ() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        return zAy != null && zAy.hjQ.gp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void lU() {
        this.JXf.Ztl.ZAy();
    }

    public void lw() {
        if (this.hjQ) {
            VN.ZAy("TTAD.AdScene", "tryPreloadNextAdVideo: Already tried preloading the video");
        } else {
            this.hjQ = true;
            RW();
        }
    }

    public void ms() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null) {
            return;
        }
        zAy.hjQ.GEA();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void nZD() {
        super.nZD();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar != null) {
            edVar.hjQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void par() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar == null) {
            return;
        }
        edVar.TH();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void pc() {
        super.pc();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar == null) {
            return;
        }
        edVar.nZD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void qQ() {
        VN.ZAy("TTAD.AdScene", "onPlayableLoadingDismiss()---" + this.par);
    }

    public void uBq() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy != null && zAy.hjQ.JEb()) {
            this.JXf.hjQ.VN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean uH() {
        return this.JXf.Vgq.JEb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public String ycf() {
        return this.JXf.Zv;
    }

    public abstract void ys();

    public void zJF() {
        this.cMH.ZAy(this, ed(ed.C0150ed.ed));
    }

    public ed.ys ed(int i7) {
        ed.ys ysVar = new ed.ys(i7, this.JXf);
        ysVar.f18363pc = this.JXf.yZ;
        return ysVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void ZAy(Activity activity, Bundle bundle) {
        this.CjQ = bundle;
        super.ZAy(activity, bundle);
        ZAy(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void pc(boolean z3) {
        ed edVar = this.cMH;
        if (edVar != null) {
            edVar.ZAy(this, z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final com.bytedance.sdk.openadsdk.component.reward.view.JEb ZAy() {
        return this.JXf.pOH;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Activity activity, ed.ys ysVar) {
        this.qQ = this.JEb.lAz();
        ZAy(this.JEb, this.CjQ);
        if (this.JXf.ju && this.JEb.jBV()) {
            this.JXf.yZ = ysVar.f18363pc;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy.ju && this.par > 0) {
            zAy.yZ = ysVar.f18363pc;
        }
        try {
            Dh();
            Al();
        } catch (Throwable th) {
            VN.ZAy("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.GEA.JXf.ed();
            NK();
        }
    }

    private void ZAy(hjQ hjq, Bundle bundle) {
        Activity activityDZJ = DZJ();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(activityDZJ, this.ZAy, hjq, this, 1);
        this.JXf = zAy;
        zAy.ju = this.cMH.JXf();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.JXf;
        zAy2.jPh = this.bzE;
        zAy2.aM = this.cMH.ZAy();
        this.JXf.Gse = this.cMH.blP();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.JXf;
        zAy3.Yh = this;
        zAy3.gp = this.cMH.uLe();
        Intent intent = activityDZJ.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(this.JXf, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(intent, this.JXf);
            hjq.ZAy(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.JXf.gon) {
            ed();
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVarZAy = com.bytedance.sdk.openadsdk.component.reward.ed.HFI.ZAy(this.JXf);
        this.ed = edVarZAy;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.JXf;
        zAy4.cA = edVarZAy;
        zAy4.Dvk.ZAy(this);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy5 = this.JXf;
        if (zAy5.ju) {
            zAy5.hjQ.ZAy(new ZAy.InterfaceC0117ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.ZAy.1
                @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.InterfaceC0117ZAy
                public void ZAy(int i7) {
                    ZAy zAy6 = ZAy.this;
                    ed edVar = zAy6.cMH;
                    if (edVar == null) {
                        return;
                    }
                    edVar.ed(zAy6, i7);
                }
            });
            if (!this.cMH.nZD()) {
                this.cMH.blP().setShowSound(hjQ.ys(hjq));
            }
        }
        GEA.ZAy(this.JXf);
        Objects.toString(this.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void JXf(boolean z3) {
        par parVar;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null || (parVar = zAy.Ztl) == null) {
            return;
        }
        parVar.ed(z3);
        this.JXf.Ztl.JXf(z3);
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.ed.ed edVar) {
        if (edVar != null) {
            HashMap map = new HashMap();
            try {
                int i7 = this.QgL + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i7);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            edVar.ZAy(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Activity activity) {
        super.ZAy(activity);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null) {
            return;
        }
        zAy.uH.ZAy();
    }

    private void ZAy(long j) {
        this.Ztl = new CountDownTimer(j, 1000L) { // from class: com.bytedance.sdk.openadsdk.activity.ZAy.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                VN.ZAy("TTAD.AdScene", "onFinish: remainingTime = " + ZAy.this.Vgq);
                ed edVarPOH = ZAy.this.pOH();
                ZAy zAy = ZAy.this;
                edVarPOH.ZAy(zAy, zAy.ed(8));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j9) {
                ZAy.this.Vgq = j9;
                VN.ZAy("TTAD.AdScene", "onTick: remainingTime = " + ZAy.this.Vgq);
            }
        }.start();
    }

    public final void ZAy(boolean z3, int i7) {
        ZAy(z3, false, i7);
    }

    public final void ZAy(boolean z3, boolean z7, int i7) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        zAy.Dvk.ZAy(z3, z7, false, zAy.cA, i7);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.ed;
        if (edVar == null) {
            return;
        }
        edVar.ZAy(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(boolean z3) {
        VN.ZAy("TTAD.AdScene", "onPlayableHappenInteraction()---" + this.par + " isHappenInteraction:" + z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(String str, JSONObject jSONObject) {
        ed edVar;
        if (str == null || !"skipToNextAd".equals(str) || (edVar = this.cMH) == null) {
            return;
        }
        edVar.ed(this, ed(7));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.ys.ZAy
    public void ZAy(boolean z3, boolean z7, boolean z10, com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar, int i7) {
        ZAy(z3, z7, z10, i7);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
        super.ZAy(cjQ, cjQ2, ysVar);
        if (cjQ == this && (cjQ2 instanceof ys)) {
            int i7 = ysVar.ed;
            if (i7 == 3) {
                NJ nj = this.JXf.hjQ;
                nj.ZAy(!nj.SEt() ? 1 : 0, 2);
            } else if (i7 == 6) {
                NJ nj2 = this.JXf.hjQ;
                nj2.ZAy(!nj2.SEt() ? 1 : 0, !this.JXf.hjQ.SEt() ? 1 : 0);
            } else if (i7 == 5 && !hjQ.ys(this.JXf.ed) && ysVar.ys) {
                this.JXf.hjQ.ZAy("skip", true);
            }
            this.JXf.SEt.ZAy(false);
            this.JXf.SEt.pc(false);
        }
        VN.ZAy("TTAD.AdScene", "【onActiveSceneChanged】" + this.par + ",scene = " + this + ",newScene = " + cjQ2 + ",oldScene = " + cjQ + ",isPlayable = " + this.uLe + ",isNextShow=" + (this.par == cjQ2.par + 1));
        if (cjQ2.par != 0 || this.par == 0) {
            return;
        }
        this.JEb.tVt();
    }

    public void ZAy(float f5) {
        ed edVar = this.cMH;
        if (edVar == null) {
            return;
        }
        edVar.ZAy(f5);
        if (this.hjQ || this.JEb.iXK() == 43 || f5 < this.JEb.DZJ() / 100.0f) {
            return;
        }
        CjQ cjQVN = this.cMH.VN();
        if (cjQVN instanceof ZAy) {
            ((ZAy) cjQVN).lw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Map<String, Object> map, float f5, float f10) {
        super.ZAy(map, f5, f10);
        this.cMH.ZAy(map, this, f5, f10);
    }
}
