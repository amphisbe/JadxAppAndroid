package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.par;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ed;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends CjQ implements uH.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed {
    private static String CjQ;
    private static String HFI;
    private static String nZD;
    private static String qQ;
    private static String ys;
    protected com.bytedance.sdk.openadsdk.component.reward.ed.ed JXf;
    private JSONObject RMZ;
    private boolean Vgq;
    public boolean ZAy;
    private String Ztl;
    protected final uH ed;
    private int gp;
    private int hjQ;
    private long lU;
    private Bundle lw;
    private boolean ms;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy f18370pc;
    private boolean uBq;
    private String uH;
    private ed.ys ycf;
    private boolean zJF;

    public ys(ed edVar, hjQ hjq, int i7, int i9, boolean z3, boolean z7, boolean z10) {
        super(edVar, hjq, i7, i9, z7);
        this.ed = new uH(Looper.getMainLooper(), this);
        boolean z11 = false;
        this.hjQ = 0;
        this.uBq = true;
        this.uLe = z3;
        this.bzE = edVar.ed();
        if (z3 && Ztl.JXf(hjq)) {
            z11 = true;
        }
        this.ms = z11;
        this.ZAy = z10;
        ZAy(hjq, this.lw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Al() {
        try {
            int iZJF = this.cMH.zJF();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(iZJF, 0));
            com.bytedance.sdk.openadsdk.pc.JXf.qQ(this.JEb, this.f18370pc.ys, jSONObject);
        } catch (Throwable unused) {
        }
        zJF();
    }

    private void Dh() {
        final View viewCMH = this.f18370pc.OB.cMH();
        if (viewCMH != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.ys.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ys.this.f18370pc.ms.Vgq()) {
                        boolean zTH = ys.this.f18370pc.uBq.TH();
                        ys.this.f18370pc.ms.HFI(zTH);
                        ys.this.f18370pc.OB.HFI(8);
                        View view2 = viewCMH;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.ys.pc) {
                            ((com.bytedance.sdk.openadsdk.core.ys.pc) view2).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(ys.this.f18370pc.bE, "tt_close_btn"));
                        }
                        ys.this.f18370pc.Bc.sendEmptyMessageDelayed(600, 5000L);
                        if (!hjQ.JXf(ys.this.f18370pc.ed)) {
                            return;
                        }
                        if (hjQ.JXf(ys.this.f18370pc.ed) && zTH) {
                            return;
                        }
                    }
                    ys.this.f18370pc.ms.uH();
                    ys.this.f18370pc.uBq.par();
                    ys.this.f18370pc.Ztl.HFI();
                    if (Ztl.pc(ys.this.f18370pc.ed) && ys.this.ZAy(true, true, (Runnable) null)) {
                        return;
                    }
                    ys.this.NK();
                }
            };
            viewCMH.setOnClickListener(onClickListener);
            viewCMH.setTag(viewCMH.getId(), onClickListener);
        }
        this.f18370pc.SEt.ZAy(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.ys.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                View view2 = viewCMH;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                ys ysVar = ys.this;
                if (ysVar.ZAy(Ztl.JXf(ysVar.f18370pc.ed), false, (Runnable) null) || ys.this.iXK()) {
                    return;
                }
                if (Ztl.ys(ys.this.f18370pc.ed)) {
                    if (Ztl.cMH(ys.this.f18370pc.ed)) {
                        ys.this.f18370pc.zJF.uLe();
                        return;
                    }
                    View view2 = viewCMH;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        ys.this.NK();
                        return;
                    }
                }
                if (Ztl.CjQ(ys.this.f18370pc.ed)) {
                    if (ys.this.f18370pc.zJF.ZAy()) {
                        ys.this.f18370pc.zJF.ZAy(5);
                        return;
                    } else {
                        ys.this.f18370pc.ms.CjQ();
                        return;
                    }
                }
                if (!Ztl.uLe(ys.this.f18370pc.ed) && (!VN.ZAy(ys.this.f18370pc.ed) || ys.this.f18370pc.NJ.get())) {
                    ys.this.NK();
                    return;
                }
                if (!Ztl.CjQ(ys.this.f18370pc.ed) && ys.this.f18370pc.zJF.ZAy()) {
                    ys.this.f18370pc.zJF.ZAy(4);
                }
                ys.this.NK();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                ys.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
                Log.e("TTAD.EndCardScene", "onPlayableChangeNext: click");
                ys.this.Al();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                ys.this.ZAy(str);
            }
        });
    }

    private void Zei() {
        try {
            ms();
        } catch (Throwable unused) {
            NK();
        }
        uBq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bkN() {
        ed.ys ysVar = new ed.ys(7, this.f18370pc);
        ysVar.f18363pc = this.f18370pc.yZ;
        this.cMH.ed(this, ysVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean iXK() {
        if ((!this.bzE && !this.uLe) || OB()) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.JEb, this.f18370pc.ys, "skip", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.ys.3
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", ys.this.lU);
                        jSONObject.put("percent", ys.this.gp);
                        if (ys.this.RMZ != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("scene_type", ys.this.f18370pc.ZAy);
                            ys.this.RMZ.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("ad_extra_data", ys.this.RMZ);
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
        this.cMH.ZAy(this, true, false, false, 4);
        return true;
    }

    private void ms() {
        if (this.Vgq) {
            return;
        }
        this.Vgq = true;
        if (!this.ZAy) {
            this.f18370pc.Gse = this.cMH.blP();
        }
        this.f18370pc.pOH.ZAy(this.JXf);
        this.JXf.ZAy(this, this.ed);
        this.JXf.par();
    }

    private boolean qld() {
        if (this.f18370pc.cMH.get() && this.f18370pc.qQ) {
            return false;
        }
        if (this.JEb.ys()) {
            return this.f18370pc.cMH.get();
        }
        return true;
    }

    private void uBq() {
        if (this.zJF) {
            return;
        }
        this.zJF = true;
        if (Ztl.qQ(this.f18370pc.ed) || com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            if (this.bzE) {
                this.cMH.ZAy(ZAy(), OB());
            } else {
                this.cMH.ZAy(ZAy());
            }
        }
        this.JXf.ZAy(this.VN);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final View GEA() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void JEb() {
        Bc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void NJ() {
        if (!this.f18370pc.bzE.getAndSet(true) || Ztl.uLe(this.f18370pc.ed)) {
            this.f18370pc.Ztl.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void QgL() {
        super.QgL();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
        if (zAy == null) {
            return;
        }
        zAy.ms.ms();
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(DZJ(), this.f18370pc.ed);
    }

    public boolean RMZ() {
        return this.f18370pc.ms.OB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void SEt() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void TH() {
        super.TH();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.VN();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void VN() {
        super.VN();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.lw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy Vgq() {
        return this.f18370pc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public List<hjQ> Ztl() {
        return this.cMH.hjQ();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean a_() {
        return this.f18370pc.f18437pc;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public String b_() {
        return this.f18370pc.ys;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void blP() {
        boolean z3 = false;
        boolean z7 = (1.0f - (this.f18370pc.zJF.ed() / ((float) this.f18370pc.ed.QTp()))) * 100.0f >= ((float) uLe.pc().zJF(String.valueOf(this.f18370pc.HFI)).HFI);
        int iZAy = uLe.pc().ZAy(String.valueOf(this.f18370pc.HFI));
        if (iZAy == 0) {
            boolean zHFI = this.f18370pc.ms.QgL().HFI();
            if (this.f18370pc.zJF.JXf()) {
                zHFI = true;
            }
            z3 = z7 && zHFI;
        } else if (iZAy == 1) {
            z3 = z7;
        }
        if (z3) {
            Zv();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void bzE() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void c_() {
        this.f18370pc.RMZ.ZAy(this.JXf);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean d_() {
        return this.f18370pc.yZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
        XC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
        pc(2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean hjQ() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
        return zAy != null && zAy.hjQ.gp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void lU() {
        NJ();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void nZD() {
        super.nZD();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar != null) {
            edVar.hjQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void par() {
        if (this.cMH == null) {
            return;
        }
        this.f18370pc.Dvk.ZAy(this.ycf.ZAy.getBoolean("isSkip", false), this.ycf.ZAy.getBoolean("force", false), this.ycf.ZAy.getBoolean("isFromLandingPage", false), this.JXf, this.ycf.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void pc(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void qQ() {
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.par + ",scene = " + this);
        ed edVar = this.cMH;
        if (edVar != null) {
            edVar.ZAy(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
        Zv();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public String ycf() {
        return this.f18370pc.Zv;
    }

    public void zJF() {
        if (OB()) {
            return;
        }
        ed.ys ysVar = new ed.ys(8, this.f18370pc);
        ysVar.f18363pc = this.f18370pc.yZ;
        ed edVar = this.cMH;
        if (edVar != null) {
            edVar.ZAy(this, ysVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void HFI() {
        XC();
        this.f18370pc.ed.RQ();
        this.f18370pc.ed.JXf(true);
        if (hjQ.ys(this.f18370pc.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
            hjQ hjq = zAy.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, zAy.ys, hjq.Hgo());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void JXf() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar;
        super.JXf();
        if (this.f18370pc == null || (edVar = this.JXf) == null) {
            return;
        }
        edVar.uLe();
        this.f18370pc.RW = true;
        if (qld()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
            zAy.SEt.ZAy(zAy.ed.PSH());
        }
        this.f18370pc.OB.GEA();
        this.f18370pc.ms.lw();
        this.f18370pc.zJF.TH();
        if (this.JXf.ed()) {
            this.f18370pc.hjQ.ZAy(this.JXf);
            this.f18370pc.hjQ.ZAy(false, this, this.hjQ != 0);
        }
        this.hjQ++;
        cMH cmh = this.f18370pc.Vgq;
        if (cmh != null) {
            cmh.qQ();
        }
        this.f18370pc.uH.ZAy(this.ed);
        this.JXf.blP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
        if (!z3 || this.f18370pc.ju) {
            return;
        }
        Zv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public boolean ZAy(long j, boolean z3) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void pc() {
        super.pc();
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.nZD();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final void ZAy(Activity activity, Bundle bundle) {
        this.lw = bundle;
        super.ZAy(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public final com.bytedance.sdk.openadsdk.component.reward.view.JEb ZAy() {
        return this.f18370pc.pOH;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Activity activity, ed.ys ysVar) {
        ed edVar;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        this.ycf = ysVar;
        Intent intent = activity.getIntent();
        this.Ztl = intent.getStringExtra("media_extra");
        this.uH = intent.getStringExtra(TTVideoEngineInterface.PLAY_API_KEY_USERID);
        try {
            if (CjQ == null) {
                CjQ = com.bytedance.sdk.component.utils.hjQ.ZAy(this.f18370pc.bE, "tt_reward_msg");
                ys = com.bytedance.sdk.component.utils.hjQ.ZAy(this.f18370pc.bE, "tt_msgPlayable");
                qQ = com.bytedance.sdk.component.utils.hjQ.ZAy(this.f18370pc.bE, "tt_negtiveBtnBtnText");
                nZD = com.bytedance.sdk.component.utils.hjQ.ZAy(this.f18370pc.bE, "tt_postiveBtnText");
                HFI = com.bytedance.sdk.component.utils.hjQ.ZAy(this.f18370pc.bE, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.EndCardScene", th.getMessage());
        }
        if (ysVar != null && (zAy = ysVar.JXf) != null) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.f18370pc;
            zAy2.zEM = zAy.zEM;
            zAy2.yZ = zAy.yZ;
            if ((this.bzE || this.uLe) && !OB()) {
                this.f18370pc.QgL.set(zAy.QgL.get());
            }
            if (!this.ms) {
                this.f18370pc.TH.set(zAy.TH.get());
                this.f18370pc.bzE.set(zAy.bzE.get());
            }
            this.f18370pc.hjQ.ZAy(zAy.hjQ.ys());
            ZAy(this.f18370pc, zAy);
        }
        if (this.bzE || this.uLe) {
            try {
                ms();
            } catch (Throwable unused) {
                NK();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.f18370pc;
        if (zAy3 != null && (edVar = this.cMH) != null) {
            zAy3.TGa = edVar.ZAy;
        }
        uBq();
        Dh();
        par();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void JXf(boolean z3) {
        par parVar;
        long j = this.uBq ? this.f18370pc.zEM : 0L;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
        if (zAy != null && (parVar = zAy.Ztl) != null) {
            parVar.ed(z3);
            this.f18370pc.Ztl.JXf(z3);
            if (z3 && j > 0) {
                this.f18370pc.zEM = j;
            }
        }
        if (z3) {
            this.uBq = false;
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy, com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2) {
        if (!this.bzE || OB() || zAy == null || zAy2 == null) {
            return;
        }
        try {
            this.lU = zAy2.hjQ.TH();
            if (this.JEb.XC()) {
                this.lU = zAy2.JXf();
            }
            this.gp = zAy2.hjQ.hjQ();
            this.RMZ = pOH.ZAy(this.JEb, zAy2.hjQ.NJ(), zAy2.hjQ.uLe());
        } catch (Throwable unused) {
        }
    }

    private void ZAy(hjQ hjq, Bundle bundle) {
        Activity activityDZJ = DZJ();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(activityDZJ, this.ed, hjq, this, 2);
        this.f18370pc = zAy;
        zAy.igG = this.uLe;
        zAy.ju = this.cMH.JXf();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.f18370pc;
        zAy2.jPh = this.bzE;
        zAy2.aM = this.cMH.ZAy();
        if (!this.ZAy) {
            this.f18370pc.Gse = this.cMH.blP();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.f18370pc;
        zAy3.Yh = this;
        zAy3.gp = this.cMH.uLe();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(this.f18370pc, activityDZJ.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVarZAy = com.bytedance.sdk.openadsdk.component.reward.ed.HFI.ZAy(this.f18370pc);
        this.JXf = edVarZAy;
        this.f18370pc.cA = edVarZAy;
        Objects.toString(edVarZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar != null && edVar.pc() != null) {
            this.JXf.pc().ZAy(this.f18370pc.yZ);
        }
        this.f18370pc.yZ = !r0.yZ;
        StringBuilder sb2 = new StringBuilder("will set is Mute ");
        sb2.append(this.f18370pc.yZ);
        sb2.append(" mLastVolume=");
        sb2.append(this.f18370pc.gp.ZAy());
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
        zAy.hjQ.ZAy(zAy.yZ, str);
        if (!Ztl.YF(this.f18370pc.ed) || this.f18370pc.cMH.get()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.f18370pc;
            zAy2.ms.ys(zAy2.yZ);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.f18370pc;
            zAy3.zJF.HFI(zAy3.yZ);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Activity activity) {
        super.ZAy(activity);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.f18370pc;
        if (zAy == null) {
            return;
        }
        zAy.uH.ZAy();
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public final void ZAy(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.ZAy(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.cMH == null || OB()) {
            return;
        }
        if (this.cMH.VN() == null && ZAy(Ztl.JXf(this.f18370pc.ed), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.ys.4
            @Override // java.lang.Runnable
            public void run() {
                ys.this.bkN();
            }
        })) {
            return;
        }
        bkN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(boolean z3) {
        ed edVar = this.cMH;
        if (edVar != null) {
            edVar.ZAy(this, z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        super.ZAy(cjQ, cjQ2, ysVar);
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.par + ",scene = " + this + ",newScene = " + cjQ2 + ",oldScene = " + cjQ + ",isPlayable = " + this.uLe);
        boolean z3 = this.par == cjQ2.par + 1;
        if (cjQ != null && (zAy = this.f18370pc) != null) {
            zAy.yZ = ysVar.f18363pc;
        }
        if (z3) {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.EndCardScene", "preload index =" + this.par + ",new index =" + cjQ2.par + ",isPlayableProxy = " + this.uLe);
            Zei();
        }
        if (cjQ == null && this.ZAy) {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.EndCardScene", "preload agg-endcard =" + this.par + ",new index =" + cjQ2.par + ",isPlayableProxy = " + this.uLe);
            Zei();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(final boolean z3, boolean z7, final Runnable runnable) {
        if (!this.f18370pc.f18437pc || this.cMH.JEb().getBoolean("reward_verify", false) || this.cMH.TH()) {
            return false;
        }
        if (!z7 && this.cMH.JEb().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!uLe.pc().qQ(String.valueOf(this.f18370pc.HFI))) {
            if (!z7) {
                return false;
            }
            if (runnable == null && z3) {
                NK();
                return true;
            }
        }
        this.f18370pc.VN.set(true);
        if (z3) {
            this.f18370pc.zJF.bzE();
        }
        final com.bytedance.sdk.openadsdk.core.widget.ed edVar = new com.bytedance.sdk.openadsdk.core.widget.ed(this.f18370pc.DZJ);
        this.JXf.TH = edVar;
        if (z3) {
            edVar.ZAy(ys).ed(HFI).JXf(qQ);
        } else {
            edVar.ZAy(CjQ).ed(nZD).JXf(qQ);
        }
        this.JXf.TH.ZAy(new ed.InterfaceC0140ed() { // from class: com.bytedance.sdk.openadsdk.activity.ys.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ZAy() {
                if (z3) {
                    ys.this.f18370pc.zJF.ys(1000);
                }
                edVar.dismiss();
                ys.this.f18370pc.VN.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ed() {
                edVar.dismiss();
                ys.this.cMH.JEb().putBoolean("user_has_give_up_reward", true);
                ys.this.f18370pc.VN.set(false);
                ys.this.f18370pc.zJF.HFI(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z3) {
                    ys.this.iXK();
                    return;
                }
                if (!Ztl.CjQ(ys.this.f18370pc.ed)) {
                    ys.this.f18370pc.Ztl.HFI();
                    if (ys.this.f18370pc.zJF.ZAy()) {
                        ys.this.f18370pc.zJF.ZAy(4);
                    }
                    ys.this.NK();
                    return;
                }
                if (ys.this.f18370pc.zJF.ZAy()) {
                    ys.this.f18370pc.zJF.ZAy(5);
                } else {
                    ys.this.f18370pc.ms.CjQ();
                    ys.this.iXK();
                }
            }
        }).show();
        return true;
    }
}
