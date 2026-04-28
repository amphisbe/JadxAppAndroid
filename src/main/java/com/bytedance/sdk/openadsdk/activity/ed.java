package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.TH;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL;
import com.bytedance.sdk.openadsdk.component.reward.par;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.kuaishou.weapon.p0.t;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static com.bytedance.sdk.openadsdk.ZAy.JXf.ed JXf;
    private static com.bytedance.sdk.openadsdk.ZAy.ys.ZAy ed;
    private com.bytedance.sdk.openadsdk.ZAy.JXf.ed CjQ;
    private Bundle GEA;
    private final com.bytedance.sdk.openadsdk.QgL.JEb HFI;
    private final boolean JEb;
    private boolean NJ;
    private final boolean QgL;
    private Activity TH;
    private boolean VN;
    private Runnable YF;
    public par ZAy;
    private int bzE;
    private final boolean cMH;
    private com.bytedance.sdk.openadsdk.activity.JXf par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final hjQ f18359pc;
    private com.bytedance.sdk.openadsdk.ZAy.ys.ZAy qQ;
    private boolean uLe;
    private final Bundle ys = new Bundle();
    private final QgL.ed blP = new QgL.ed();

    public static class JXf implements Runnable {
        private final hjQ ZAy;

        public JXf(hjQ hjq) {
            this.ZAy = hjq;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ZAy.PU()) {
                return;
            }
            if (this.ZAy.Cxj()) {
                TH.ZAy(uLe.ZAy()).ZAy(this.ZAy.qzz());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.ys.ZAy(uLe.ZAy()).ZAy(this.ZAy.qzz());
            }
        }
    }

    public static class ZAy extends AbstractC0103ed {
        public ZAy(ed edVar, hjQ hjq, com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf) {
            super(edVar, hjq, jXf);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.ed.AbstractC0103ed
        public int ZAy(hjQ hjq) {
            if (hjq != null) {
                return hjq.PMK();
            }
            return 5;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.ed$ed, reason: collision with other inner class name */
    public static abstract class AbstractC0103ed implements Handler.Callback {
        private boolean GEA;
        protected float JXf;
        private float NJ;
        private boolean RMZ;
        private boolean TH;
        private int VN;
        private int Vgq;
        private int YF;
        protected final ed ZAy;
        private int Ztl;
        private int blP;
        private boolean bzE;
        private final com.bytedance.sdk.openadsdk.component.reward.top.JXf cMH;
        protected hjQ ed;
        private int hjQ;
        private int lw;
        private int nZD;
        private final Context par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        protected int f18362pc;
        private boolean uH;
        private boolean ycf;
        protected int ys;
        private boolean zJF;
        private final Handler JEb = new Handler(Looper.getMainLooper(), this);
        private final int QgL = 1000;
        protected int HFI = -1;
        private int uLe = 1000;
        private boolean lU = false;
        boolean qQ = false;
        public int CjQ = -1;

        public AbstractC0103ed(ed edVar, hjQ hjq, com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf) {
            this.ZAy = edVar;
            this.ed = hjq;
            this.cMH = jXf;
            this.par = jXf.getContext();
            this.f18362pc = ZAy(hjq);
        }

        private void CjQ() {
            if (this.ZAy.uH()) {
                this.cMH.showSkipButton();
                this.TH = true;
            } else {
                this.bzE = true;
                this.cMH.showCloseButton();
            }
            this.cMH.setShowPlayableNextAd(false, this.ed);
        }

        private void pc(int i7) {
            if (this.HFI > 0 && this.GEA && i7 == 3) {
                this.ys = i7;
                ZAy(i7, 1000);
            }
        }

        private void qQ() {
            int i7 = this.HFI;
            if (i7 > 0) {
                this.HFI = i7 - 1;
            }
            if (this.HFI == 0 && this.GEA) {
                this.GEA = false;
                ed edVar = this.ZAy;
                if (edVar == null || edVar.CjQ() == null) {
                    return;
                }
                CjQ CjQ = this.ZAy.CjQ();
                if (CjQ instanceof com.bytedance.sdk.openadsdk.activity.ys) {
                    ((com.bytedance.sdk.openadsdk.activity.ys) CjQ).zJF();
                }
            }
        }

        private void ys(int i7) {
            if (this.RMZ && i7 == 4) {
                this.ys = i7;
                ZAy(i7, 1000);
            }
        }

        public void HFI() {
            this.zJF = true;
        }

        public void JXf() {
            this.JEb.removeMessages(this.ys);
        }

        public int ZAy() {
            return this.f18362pc;
        }

        public abstract int ZAy(hjQ hjq);

        public void ed() {
            this.RMZ = false;
            this.qQ = false;
            this.Ztl = 0;
            this.CjQ = -1;
            this.lU = false;
            com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.cMH;
            if (jXf != null) {
                jXf.setShowPlayableNextAd(false, this.ed);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1 || i7 == 2) {
                ZAy(message);
            } else if (i7 == 3) {
                if (this.HFI > 0) {
                    qQ();
                    if (this.HFI >= 0) {
                        ZAy(message.what, 1000);
                    }
                }
            } else if (i7 == 4 && this.RMZ) {
                ys();
                if (this.RMZ && !this.uH) {
                    ZAy(message.what, 1000);
                }
            }
            return true;
        }

        public void JXf(int i7) {
            this.HFI = i7;
            if (i7 > 0) {
                this.GEA = true;
                if (this.f18362pc <= 0 || this.TH) {
                    pc(3);
                }
            }
        }

        public void ZAy(boolean z3) {
            this.ycf = z3;
            if (z3) {
                int i7 = this.nZD;
                int i9 = this.blP;
                this.YF = i7 - i9;
                this.hjQ = i9;
                this.lw = i7;
            }
        }

        public void pc() {
            if (this.TH || this.bzE) {
                return;
            }
            ZAy(-1);
            this.lU = true;
            com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.cMH;
            if (jXf != null) {
                jXf.setSkipText("");
                this.cMH.setShowEndCardNextAd(true, this.ed);
            }
        }

        public void ys() {
            int i7 = this.Vgq;
            boolean z3 = this.zJF;
            boolean z7 = this.ycf;
            boolean z10 = this.uH;
            if (z3 && this.RMZ) {
                if (this.bzE) {
                    this.RMZ = false;
                }
                if (z10) {
                    return;
                }
                int i9 = i7 + 1;
                this.Vgq = i9;
                if (z7) {
                    this.lw = this.nZD;
                } else {
                    this.lw = this.YF + this.blP;
                }
                if (i9 >= this.YF) {
                    if (!this.qQ) {
                        this.Ztl++;
                        this.qQ = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("click_countdown_remaining", this.f18362pc);
                            jSONObject.put("hint_sequence", this.Ztl);
                            com.bytedance.sdk.openadsdk.pc.JXf.HFI(this.ed, this.ZAy.CjQ().b_(), jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                    com.bytedance.sdk.openadsdk.activity.JXf jXf = this.ZAy.par;
                    int i10 = this.hjQ;
                    this.hjQ = i10 - 1;
                    jXf.ZAy(i10, this.f18362pc);
                } else {
                    this.qQ = false;
                    this.ZAy.par.ZAy(-1, this.f18362pc);
                }
                if (this.ycf && this.Vgq >= this.VN) {
                    boolean z11 = this.TH;
                    boolean z12 = this.bzE;
                    if (!z11 && !z12) {
                        this.cMH.setShowPlayableNextAd(true, this.ed);
                    }
                }
                if (this.Vgq < this.lw || this.ZAy.CjQ() == null) {
                    return;
                }
                CjQ CjQ = this.ZAy.CjQ();
                if (CjQ instanceof com.bytedance.sdk.openadsdk.activity.ys) {
                    this.JEb.removeMessages(4);
                    ((com.bytedance.sdk.openadsdk.activity.ys) CjQ).zJF();
                }
            }
        }

        public void ZAy(int i7) {
            int i9 = this.ys;
            if (i7 != -1) {
                this.CjQ = i7;
            }
            this.JEb.removeMessages(i9);
        }

        public void ed(int i7) {
            if (this.CjQ != 2 || i7 == 1) {
                if (i7 != -1) {
                    this.CjQ = i7;
                }
                if (this.JEb.hasMessages(this.ys) || this.lU) {
                    return;
                }
                ed edVar = this.ZAy;
                if (edVar == null || edVar.CjQ() == null || this.ZAy.CjQ().Vgq() == null || !this.ZAy.CjQ().Vgq().par.get()) {
                    int i9 = this.f18362pc;
                    boolean z3 = this.TH;
                    int i10 = this.ys;
                    if (i10 == 1 || i10 == 2) {
                        if (i9 < 0 || z3 || this.bzE) {
                            return;
                        }
                        this.JEb.sendEmptyMessageDelayed(i10, this.uLe);
                        return;
                    }
                    if (i10 == 3) {
                        pc(3);
                    } else if (i10 == 4) {
                        ys(4);
                    }
                }
            }
        }

        private void ZAy(Message message) {
            if (this.f18362pc > 0) {
                com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.cMH;
                StringBuilder sb2 = new StringBuilder();
                int i7 = this.f18362pc;
                this.f18362pc = i7 - 1;
                sb2.append(i7);
                sb2.append(t.f21490g);
                jXf.setSkipText(sb2.toString());
                qQ();
                ys();
                if (this.f18362pc >= 0) {
                    ZAy(message.what, this.uLe);
                    return;
                }
                return;
            }
            pc(3);
            ys(4);
            CjQ();
        }

        private void ZAy(int i7, int i9) {
            if (this.lU) {
                return;
            }
            this.JEb.removeMessages(i7);
            this.JEb.sendEmptyMessageDelayed(i7, i9);
        }

        public void ed(boolean z3) {
            if (z3) {
                this.uLe = (int) (1000.0f / this.NJ);
            } else {
                this.uLe = 1000;
            }
        }

        public void ZAy(hjQ hjq, boolean z3) {
            this.YF = Ztl.hjQ(hjq);
            this.blP = Ztl.uH(hjq);
            this.VN = Ztl.Ztl(hjq);
            this.nZD = Ztl.lU(hjq);
            this.hjQ = this.blP;
            this.zJF = false;
            this.ycf = false;
            this.Vgq = 0;
            this.RMZ = true;
            com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.cMH;
            if (jXf != null) {
                jXf.setShowPlayableNextAd(false, hjq);
            }
            this.uH = z3;
            if (this.f18362pc <= 0 || this.TH) {
                ys(4);
            }
        }

        public void ZAy(int i7, hjQ hjq) {
            if (hjq != null && hjq.lB() != null) {
                this.NJ = hjq.lB().ZAy();
                this.ed = hjq;
            }
            int i9 = this.f18362pc;
            boolean z3 = this.TH;
            boolean z7 = this.bzE;
            int i10 = this.ys;
            if (z3 || z7) {
                return;
            }
            float f5 = i7;
            this.JXf = f5;
            if (f5 <= i9) {
                this.ys = 2;
                this.f18362pc = (int) f5;
            } else if (i10 == 0) {
                this.ys = 1;
            }
            int i11 = this.ys;
            if (i10 == i11 && this.JEb.hasMessages(i11)) {
                return;
            }
            this.JEb.removeCallbacksAndMessages(null);
            this.JEb.sendEmptyMessage(this.ys);
        }
    }

    public static class pc extends AbstractC0103ed {
        private final int JEb;
        private int cMH;
        private boolean par;

        public pc(ed edVar, hjQ hjq, com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf) {
            super(edVar, hjq, jXf);
            if (hjq == null) {
                this.JEb = 100;
            } else if (hjq.Ka() >= 0) {
                this.JEb = Math.min(100, hjq.Ka());
            } else {
                this.JEb = uLe.pc().zJF(String.valueOf(hjq.mwh())).HFI;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.ed.AbstractC0103ed
        public int ZAy(hjQ hjq) {
            if (hjq != null) {
                return hjq.Ffz();
            }
            return 30;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.ed.AbstractC0103ed, android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (!this.par && this.f18362pc <= this.cMH) {
                this.par = true;
                CjQ CjQ = this.ZAy.CjQ();
                if (CjQ != null) {
                    CjQ.Zv();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.ed.AbstractC0103ed
        public void ZAy(int i7, hjQ hjq) {
            boolean z3 = this.ys == 0;
            int i9 = this.f18362pc;
            super.ZAy(i7, hjq);
            if (!z3) {
                if (this.JXf < i9) {
                    this.cMH = (int) ((1.0f - (this.JEb / 100.0f)) * this.f18362pc);
                    return;
                }
                return;
            }
            if (this.ys == 1) {
                this.cMH = 3;
            } else {
                this.cMH = (int) ((1.0f - (this.JEb / 100.0f)) * this.JXf);
            }
            par parVar = this.ZAy.ZAy;
            if (parVar != null) {
                parVar.ZAy(this.f18362pc);
            }
        }
    }

    public static class ys {
        public final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy JXf;
        public final Bundle ZAy = new Bundle();
        public final int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public boolean f18363pc;
        public boolean ys;

        public ys(int i7, com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
            this.ed = i7;
            this.JXf = zAy;
        }

        public String toString() {
            return super.toString();
        }
    }

    public ed(Activity activity, hjQ hjq) {
        this.f18359pc = hjq;
        this.TH = activity;
        this.HFI = new com.bytedance.sdk.openadsdk.QgL.JEb(activity.getApplicationContext());
        boolean zPOH = hjq.pOH();
        this.JEb = zPOH;
        boolean z3 = false;
        this.cMH = zPOH && 39 == hjq.iXK();
        if (zPOH && 40 == hjq.iXK()) {
            z3 = true;
        }
        this.QgL = z3;
        int iIXK = hjq.iXK();
        if (iIXK == 43 || iIXK == 44) {
            this.par = new com.bytedance.sdk.openadsdk.activity.pc(this.TH, hjq, this);
        } else {
            this.par = new JEb(this.TH, hjq, this);
        }
        this.par.ZAy();
        Vgq();
    }

    private void Vgq() {
        if (this.f18359pc.Cxj()) {
            this.ZAy = new par(new par.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.ed.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.par.ZAy
                public void ZAy() {
                    CjQ CjQ;
                    if (ed.this.JEb().getBoolean("reward_verify", false) || ed.this.TH() || ed.this.JEb().getBoolean("user_has_give_up_reward", false) || (CjQ = ed.this.CjQ()) != null) {
                        return;
                    }
                    CjQ.pc(1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean uH() {
        return this.par.ys();
    }

    public CjQ CjQ() {
        return this.par.QgL();
    }

    public boolean GEA() {
        return this.NJ;
    }

    public void HFI() {
        this.par.cMH();
    }

    public Bundle JEb() {
        return this.ys;
    }

    public void NJ() {
        this.NJ = true;
        this.par.uLe();
    }

    public void QgL() {
        if (GEA()) {
            return;
        }
        NJ();
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ZAy();
        } else {
            com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.CjQ;
            if (edVar != null) {
                edVar.ZAy();
            }
        }
        Runnable runnable = this.YF;
        if (runnable != null) {
            runnable.run();
            this.YF = null;
        }
    }

    public boolean TH() {
        return this.uLe;
    }

    public CjQ VN() {
        return this.par.bzE();
    }

    public boolean YF() {
        return this.par.HFI();
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.JXf blP() {
        return this.par.TH();
    }

    public void bzE() {
        this.uLe = true;
        par parVar = this.ZAy;
        if (parVar != null) {
            parVar.JXf();
        }
    }

    public void cMH() {
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.CjQ;
        if (edVar != null) {
            edVar.onAdClicked();
        }
    }

    public List<hjQ> hjQ() {
        return this.par.NJ();
    }

    public boolean lw() {
        return this.VN;
    }

    public boolean nZD() {
        return this.par instanceof com.bytedance.sdk.openadsdk.activity.pc;
    }

    public void par() {
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ed();
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.CjQ;
        if (edVar != null) {
            edVar.ed();
        }
    }

    public void pc(TTAdActivity tTAdActivity) {
        this.bzE = 5;
        this.par.CjQ();
    }

    public int qQ() {
        return this.par.par();
    }

    public com.bytedance.sdk.openadsdk.QgL.JEb uLe() {
        return this.HFI;
    }

    public void ycf() {
        this.par.YF();
    }

    public void ys(TTAdActivity tTAdActivity) {
        this.bzE = 6;
        this.par.pc();
        this.blP.ZAy(tTAdActivity);
        this.TH = null;
    }

    public int zJF() {
        return this.par.JEb();
    }

    public boolean JXf() {
        return this.JEb;
    }

    public boolean ZAy() {
        return this.QgL;
    }

    public boolean ed() {
        if (this.f18359pc != null && this.JEb) {
            return this.cMH || this.QgL;
        }
        return false;
    }

    public void JXf(TTAdActivity tTAdActivity) {
        this.bzE = 4;
        this.par.JXf();
        par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ZAy();
        }
    }

    public boolean ZAy(hjQ hjq) {
        return (hjq == null || hjq.gA() == null || hjq.gA().JXf() <= 0) ? false : true;
    }

    public void pc() {
        Activity activity = this.TH;
        if (activity != null) {
            activity.finish();
        }
    }

    public void ZAy(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy, com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar) {
        this.GEA = bundle;
        this.bzE = 1;
        this.qQ = zAy;
        this.CjQ = edVar;
        if (zAy == null && bundle != null) {
            this.qQ = ed;
            ed = null;
        }
        if (edVar == null && bundle != null) {
            this.CjQ = JXf;
            JXf = null;
        }
        this.par.ZAy(bundle);
    }

    public void ed(TTAdActivity tTAdActivity) {
        this.bzE = 3;
        this.par.ed();
        par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ed();
        }
        this.blP.ZAy(tTAdActivity, this.f18359pc.lAz(), this.f18359pc.zy());
    }

    public Activity ys() {
        return this.TH;
    }

    public void ed(CjQ cjQ) {
        cjQ.ZAy(this.TH, this.GEA);
        int i7 = this.bzE;
        if (i7 == 2) {
            cjQ.QgL();
            return;
        }
        if (i7 == 3) {
            cjQ.QgL();
            cjQ.JXf();
            cjQ.JXf(true);
        } else if (i7 == 4) {
            cjQ.JXf(false);
            cjQ.TH();
        } else {
            if (i7 != 5) {
                return;
            }
            cjQ.pc();
        }
    }

    public void ZAy(TTAdActivity tTAdActivity) {
        this.bzE = 2;
        this.par.qQ();
    }

    public void ZAy(boolean z3) {
        this.par.ZAy(z3);
    }

    public void ZAy(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(this.f18359pc, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle);
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.qQ;
        if (zAy != null) {
            ed = zAy;
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.CjQ;
        if (edVar != null) {
            JXf = edVar;
        }
    }

    public void ed(CjQ cjQ, ys ysVar) {
        this.par.ZAy(cjQ, ysVar);
    }

    public void ed(boolean z3) {
        this.VN = z3;
    }

    public void ed(CjQ cjQ, int i7) {
        this.par.ed(cjQ, i7);
    }

    public void ZAy(CjQ cjQ, ys ysVar) {
        this.par.ZAy(cjQ, null, ysVar);
    }

    public void ZAy(Activity activity) {
        this.par.ZAy(activity);
    }

    public void ZAy(final CjQ cjQ, final boolean z3, final int i7, final String str, final int i9, final String str2) {
        Activity activity;
        if (!this.NJ) {
            this.YF = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.ed.2
                @Override // java.lang.Runnable
                public void run() {
                    ed.this.ZAy(cjQ, z3, i7, str, i9, str2);
                }
            };
            return;
        }
        if (TH()) {
            return;
        }
        bzE();
        if (this.qQ == null || (activity = this.TH) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.ed.3
            @Override // java.lang.Runnable
            public void run() {
                ed.this.qQ.ZAy(z3, i7, str, i9, str2);
            }
        });
        if (JXf()) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), cjQ.JEb, cjQ.b_(), z3 ? "reward_success" : "reward_fail");
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.activity.ZAy zAy, boolean z3) {
        this.par.ZAy(zAy, z3);
    }

    public void ZAy(CjQ cjQ) {
        com.bytedance.sdk.openadsdk.activity.JXf jXf = this.par;
        if (jXf == null) {
            return;
        }
        jXf.ZAy(cjQ);
    }

    public void ZAy(CjQ cjQ, boolean z3) {
        com.bytedance.sdk.openadsdk.activity.JXf jXf = this.par;
        if (jXf == null) {
            return;
        }
        jXf.ZAy(cjQ, z3);
    }

    public void ZAy(View view) {
        this.par.ZAy(view);
    }

    public void ZAy(View view, boolean z3) {
        this.par.ZAy(view, z3);
    }

    public boolean ZAy(CjQ cjQ, int i7) {
        return this.par.ZAy(cjQ, i7);
    }

    public void ZAy(float f5) {
        this.par.ZAy(f5);
    }

    public void ZAy(Map<String, Object> map, CjQ cjQ, float f5, float f10) {
        this.par.ZAy(map, cjQ, f5, f10);
    }

    public void ZAy(CjQ cjQ, boolean z3, boolean z7, boolean z10, int i7) {
        this.par.ZAy(cjQ, z3, z7, z10, i7);
    }
}
