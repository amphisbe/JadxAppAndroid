package com.bytedance.sdk.openadsdk.activity;

import Z1.a;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.bzE.par;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.JEb;
import com.bytedance.sdk.openadsdk.utils.bzE;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends JXf {
    private par CjQ;
    private CjQ GEA;
    private final List<CjQ> HFI;
    private com.bytedance.sdk.openadsdk.core.ys.JXf JEb;
    private int NJ;
    private ed.AbstractC0103ed QgL;
    private int TH;
    private ys bzE;
    private com.bytedance.sdk.openadsdk.core.ys.JXf cMH;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ par;
    private com.bytedance.sdk.openadsdk.component.reward.top.JXf qQ;
    public bzE ys;

    public JEb(Activity activity, hjQ hjq, ed edVar) {
        super(activity, hjq, edVar);
        this.HFI = new ArrayList();
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(activity);
        this.JEb = jXf;
        if (Build.VERSION.SDK_INT >= 35) {
            jXf.setFitsSystemWindows(true);
        }
        activity.setContentView(this.JEb);
    }

    private void JXf(CjQ cjQ) {
        par parVar = this.CjQ;
        if (parVar != null) {
            DZJ.qQ(parVar);
            this.CjQ = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.qQ;
        if (jXf != null) {
            DZJ.qQ(jXf);
            DZJ.qQ(this.qQ.getITopLayout());
            this.qQ = null;
        }
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed != null) {
            abstractC0103ed.JXf();
        }
        if (cjQ instanceof qQ) {
            ((qQ) cjQ).Zv();
        }
        bzE bze = this.ys;
        if (bze != null) {
            bze.JXf();
        }
    }

    private void VN() {
        boolean zTH = TH.JA().TH(String.valueOf(this.ed.mwh()));
        int iEd = this.f18345pc.JXf() ? ed(0, zTH) : 0;
        if (this.HFI.isEmpty() && !Ztl.JXf(this.ed)) {
            int i7 = iEd + 1;
            this.HFI.add(ZAy(this.f18345pc, this.ed, iEd, i7, true));
            iEd = i7;
        }
        ZAy(iEd, zTH);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0111 A[PHI: r11
  0x0111: PHI (r11v2 int) = (r11v1 int), (r11v3 int), (r11v1 int), (r11v1 int) binds: [B:17:0x0096, B:32:0x00f6, B:21:0x00a6, B:22:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int ed(int r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.JEb.ed(int, boolean):int");
    }

    private void nZD() {
        this.ys = com.bytedance.sdk.openadsdk.utils.JEb.ZAy(this.ZAy, new JEb.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.JEb.1
            @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
            public View ZAy() {
                if (JEb.this.qQ != null) {
                    return JEb.this.qQ.getCloseButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
            public void ed() {
                if (JEb.this.qQ != null) {
                    JEb.this.qQ.setSkipInvisiable();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void CjQ() {
        super.CjQ();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.pc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public ys GEA() {
        ys ysVar = this.bzE;
        if (ysVar != null) {
            return ysVar;
        }
        CjQ cjQ = this.GEA;
        int i7 = cjQ != null ? cjQ.par : -1;
        int size = this.HFI.size() - 1;
        while (true) {
            if (size <= i7) {
                break;
            }
            CjQ cjQ2 = this.HFI.get(size);
            if (cjQ2 instanceof ys) {
                ys ysVar2 = (ys) cjQ2;
                if (ysVar2.ZAy) {
                    this.bzE = ysVar2;
                    break;
                }
            }
            size--;
        }
        return this.bzE;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public int JEb() {
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed != null) {
            return abstractC0103ed.ZAy();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public List<hjQ> NJ() {
        return this.ed.OEd();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public CjQ QgL() {
        return this.GEA;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public com.bytedance.sdk.openadsdk.component.reward.top.JXf TH() {
        return this.qQ;
    }

    public int blP() {
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            return cjQ.par;
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public CjQ bzE() {
        CjQ cjQ = this.GEA;
        if (cjQ == null) {
            return null;
        }
        int i7 = cjQ.par;
        while (true) {
            i7++;
            if (i7 >= this.HFI.size()) {
                return null;
            }
            CjQ cjQ2 = this.HFI.get(i7);
            if (cjQ2 instanceof ZAy) {
                return cjQ2;
            }
            if ((cjQ2 instanceof ys) && Ztl.JXf(cjQ2.JEb) && cjQ2.uLe) {
                return cjQ2;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void cMH() {
        super.cMH();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.nZD();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public int par() {
        return this.NJ;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void pc() {
        super.pc();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.bE();
        }
        int iBlP = blP();
        for (CjQ cjQ2 : this.HFI) {
            if (cjQ2.par >= iBlP) {
                cjQ2.VN();
            }
        }
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed != null) {
            abstractC0103ed.JXf();
        }
        bzE bze = this.ys;
        if (bze != null) {
            bze.JXf();
        }
        CjQ cjQ3 = this.GEA;
        if (cjQ3 != null && !cjQ3.hjQ() && !this.ed.PU()) {
            com.bytedance.sdk.openadsdk.core.bzE.ed().post(new ed.JXf(this.ed));
        }
        this.GEA = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void qQ() {
        super.qQ();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.QgL();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public boolean ys() {
        if (this.HFI.isEmpty()) {
            return false;
        }
        CjQ cjQ = (CjQ) a.d(1, this.HFI);
        return (cjQ instanceof ys) && ((ys) cjQ).ZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy() {
        super.ZAy();
        VN();
    }

    private static CjQ ZAy(ed edVar, hjQ hjq, int i7, int i9, boolean z3) {
        boolean zCxj = hjq.Cxj();
        AdSlot adSlotQzz = hjq.qzz();
        if (adSlotQzz != null) {
            zCxj = adSlotQzz.getDurationSlotType() == 7;
        }
        if (zCxj) {
            return new qQ(edVar, hjq, i7, i9, z3);
        }
        return new HFI(edVar, hjq, i7, i9, z3);
    }

    private void ZAy(int i7, boolean z3) {
        if (GEA() == null && this.f18345pc.JXf()) {
            nZD();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(Bundle bundle) {
        super.ZAy(bundle);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this.ZAy);
        this.cMH = jXf;
        this.JEb.addView(jXf, new FrameLayout.LayoutParams(-1, -1));
        this.CjQ = new par(this.ZAy);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, DZJ.ed(this.ZAy, 2.0f));
        layoutParams.gravity = 80;
        this.JEb.addView(this.CjQ, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this.ZAy);
        this.par = cjQ;
        cjQ.setTextColor(-1);
        this.par.setTextSize(15.0f);
        this.par.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = DZJ.ed(this.ZAy, 60.0f);
        layoutParams2.rightMargin = DZJ.ed(this.ZAy, 16.0f);
        layoutParams2.gravity = 8388661;
        this.JEb.addView(this.par, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf2 = new com.bytedance.sdk.openadsdk.component.reward.top.JXf(this.ZAy);
        this.qQ = jXf2;
        this.JEb.addView(jXf2, new FrameLayout.LayoutParams(-1, -2));
        this.qQ.ZAy(this.ed);
        this.qQ.setShowDislike(true);
        ZAy(null, null, new ed.ys(1, null));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void JXf() {
        super.JXf();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.TH();
        }
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed != null) {
            abstractC0103ed.ZAy(-1);
        }
        bzE bze = this.ys;
        if (bze != null) {
            bze.ed();
        }
    }

    private void ed(CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
        hjQ hjq;
        hjQ hjq2;
        int iJXf;
        if (this.QgL == null) {
            if (cjQ2 instanceof HFI) {
                this.QgL = new ed.ZAy(this.f18345pc, this.ed, this.qQ);
            } else {
                this.QgL = new ed.pc(this.f18345pc, this.ed, this.qQ);
            }
        }
        this.QgL.ed();
        int iHFI = 0;
        for (int i7 = cjQ2.par; i7 < this.HFI.size(); i7++) {
            CjQ cjQ3 = this.HFI.get(i7);
            boolean z3 = cjQ3.uLe;
            if (cjQ3.OB() && !z3) {
                break;
            }
            if (cjQ3 instanceof ZAy) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = cjQ3.JEb.JA();
                iHFI = edVarJA != null ? (int) (edVarJA.HFI() + ((double) iHFI)) : (int) (((long) iHFI) + 10);
            } else if (cjQ3 instanceof ys) {
                if (z3) {
                    iJXf = Ztl.uH(cjQ3.JEb) + Ztl.hjQ(cjQ3.JEb);
                } else if (this.f18345pc.ed() && (hjq2 = cjQ3.JEb) != null && !hjq2.Vxg()) {
                    iJXf = cjQ3.JEb.gA().JXf();
                }
                iHFI = iJXf + iHFI;
            }
        }
        boolean z7 = cjQ2 instanceof ys;
        if (z7 && !((ys) cjQ2).ZAy && !cjQ2.uLe && (hjq = cjQ2.JEb) != null && hjq.Vxg()) {
            this.QgL.pc();
        } else {
            this.QgL.ZAy(iHFI, cjQ2.JEb);
            if (z7) {
                if (cjQ2.OB() && !cjQ2.uLe) {
                    JXf(cjQ);
                } else if (!cjQ2.uLe) {
                    this.QgL.JXf(cjQ2.JEb.gA().JXf());
                } else {
                    this.QgL.ZAy(cjQ2.JEb, cjQ2.YF);
                }
            }
        }
        bzE bze = this.ys;
        if (bze != null && cjQ == null) {
            bze.ZAy(iHFI * 1000);
        }
        if (cjQ2 instanceof ZAy) {
            this.NJ++;
            ZAy(0.0f);
            ed(cjQ2);
        } else if (z7) {
            if (cjQ2.uLe) {
                this.par.setVisibility(8);
                int i9 = cjQ2.QgL;
                int i10 = this.NJ;
                if (i9 >= i10) {
                    this.NJ = i10 + 1;
                    return;
                }
                return;
            }
            if (!((ys) cjQ2).ZAy) {
                ed(cjQ2);
            } else {
                this.par.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
        CjQ cjQ3 = this.GEA;
        if ((cjQ3 == null || cjQ3 == cjQ) && this.ZAy != null) {
            blP();
            if (cjQ2 == null) {
                CjQ cjQ4 = this.GEA;
                int i7 = cjQ4 != null ? cjQ4.par + 1 : 0;
                if (i7 < this.HFI.size()) {
                    cjQ2 = this.HFI.get(i7);
                }
                if (cjQ2 == null) {
                    this.f18345pc.pc();
                    return;
                }
            }
            CjQ cjQ5 = this.GEA;
            if (cjQ5 != null) {
                if (cjQ5 == cjQ2) {
                    return;
                }
                cjQ5.TH();
                this.GEA.pc();
                com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy = this.GEA.ZAy();
                if (jEbZAy != null) {
                    this.cMH.removeView(jEbZAy);
                }
                this.GEA.VN();
                this.GEA.TH = false;
                if (this.f18345pc.ed()) {
                    CjQ cjQ6 = this.GEA;
                    if (cjQ6 instanceof ZAy) {
                        int i9 = cjQ6.par + 1;
                        CjQ cjQ7 = i9 < this.HFI.size() ? this.HFI.get(i9) : null;
                        if ((cjQ7 instanceof ys) && cjQ7 != cjQ2) {
                            com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy2 = cjQ7.ZAy();
                            if (jEbZAy2 != null && jEbZAy2.getParent() != null && (jEbZAy2.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) jEbZAy2.getParent()).removeView(jEbZAy2);
                            }
                            cjQ7.VN();
                        }
                    }
                }
            }
            cjQ2.TH = true;
            CjQ cjQ8 = this.GEA;
            this.GEA = cjQ2;
            ed(cjQ8, cjQ2, ysVar);
            cjQ2.ed(this.ZAy, ysVar);
            com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy3 = cjQ2.ZAy();
            if (jEbZAy3 != null) {
                ViewParent parent = jEbZAy3.getParent();
                if (parent != null) {
                    if (parent == this.cMH) {
                        jEbZAy3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(jEbZAy3);
                    }
                }
                if (jEbZAy3.getParent() == null) {
                    this.cMH.addView(jEbZAy3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            for (int i10 = cjQ8 != null ? cjQ8.par : 0; i10 < this.HFI.size(); i10++) {
                this.HFI.get(i10).ZAy(cjQ8, this.GEA, ysVar);
            }
            this.f18345pc.ed(this.GEA);
        }
    }

    private void ed(CjQ cjQ) {
        try {
            this.par.setText(this.ZAy.getString(com.bytedance.sdk.component.utils.hjQ.ed(uLe.ZAy(), "tt_multiple_ad_indicator"), Integer.valueOf(cjQ.QgL + 1), Integer.valueOf(this.TH)));
            this.par.setVisibility(0);
        } catch (Throwable th) {
            VN.ZAy("SeqSwitchLayoutManager", "updateCurrentAdIndex: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ed() {
        super.ed();
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.JXf();
        }
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed != null) {
            abstractC0103ed.ed(-1);
        }
        bzE bze = this.ys;
        if (bze != null) {
            bze.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ed(CjQ cjQ, int i7) {
        ed.AbstractC0103ed abstractC0103ed = this.QgL;
        if (abstractC0103ed == null) {
            return;
        }
        if (i7 == 2) {
            abstractC0103ed.ZAy(i7);
            bzE bze = this.ys;
            if (bze != null) {
                bze.ed();
                return;
            }
            return;
        }
        if (i7 == 1) {
            abstractC0103ed.ed(i7);
            bzE bze2 = this.ys;
            if (bze2 != null) {
                bze2.ZAy();
                return;
            }
            return;
        }
        if (i7 == 3 || i7 == 4) {
            try {
                this.GEA.Vgq().hjQ.RMZ();
            } catch (Throwable th) {
                VN.JXf("SeqSwitchLayoutManager", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(int i7, int i9) {
        super.ZAy(i7, i9);
        if (i7 >= 0) {
            if (TextUtils.isEmpty(this.JXf)) {
                this.par.setText(this.ZAy.getString(com.bytedance.sdk.component.utils.hjQ.ed(uLe.ZAy(), "tt_multiple_playable_wait_tips"), Integer.valueOf(i7)));
            } else {
                this.par.setText(String.format(this.JXf, Integer.valueOf(i7)));
            }
            this.par.setVisibility(0);
            return;
        }
        this.par.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(float f5) {
        par parVar = this.CjQ;
        if (parVar == null) {
            return;
        }
        parVar.setProgress(f5);
        if (f5 == 0.0f && this.CjQ.getVisibility() == 0) {
            this.CjQ.setVisibility(4);
        } else {
            if (f5 <= 0.0f || this.CjQ.getVisibility() == 0) {
                return;
            }
            this.CjQ.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(CjQ cjQ, ed.ys ysVar) {
        CjQ cjQ2 = this.GEA;
        if (cjQ2 == null || cjQ2 == cjQ) {
            if (cjQ2 != null && (cjQ2 instanceof ZAy)) {
                final long jTH = (cjQ2.Vgq() == null || this.GEA.Vgq().hjQ == null) ? 0L : this.GEA.Vgq().hjQ.TH();
                final int i7 = this.GEA.QgL + 1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                CjQ cjQ3 = this.GEA;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(jCurrentTimeMillis, cjQ3.JEb, cjQ3.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.JEb.2
                    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                    public JSONObject ZAy() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", jTH);
                            JSONObject jSONObject2 = new JSONObject();
                            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(i7, jSONObject2);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        return jSONObject;
                    }
                });
            }
            CjQ cjQBzE = bzE();
            if (cjQBzE == null) {
                cjQBzE = GEA();
            }
            ZAy(this.GEA, cjQBzE, ysVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(CjQ cjQ, boolean z3, boolean z7, boolean z10, int i7) {
        ys ysVarGEA;
        CjQ cjQ2 = this.GEA;
        if ((cjQ2 == null || cjQ2 == cjQ) && (ysVarGEA = GEA()) != null) {
            ed.ys ysVar = new ed.ys(i7, cjQ != null ? cjQ.Vgq() : null);
            ysVar.ZAy.putBoolean("isSkip", z3);
            ysVar.ZAy.putBoolean("force", z7);
            ysVar.ZAy.putBoolean("isFromLandingPage", z10);
            ZAy(this.GEA, ysVarGEA, ysVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(ZAy zAy, boolean z3) {
        ed.AbstractC0103ed abstractC0103ed;
        super.ZAy(zAy, z3);
        if (zAy == null || zAy != this.GEA || (abstractC0103ed = this.QgL) == null) {
            return;
        }
        abstractC0103ed.ed(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(CjQ cjQ) {
        ed.AbstractC0103ed abstractC0103ed;
        super.ZAy(cjQ);
        if (cjQ == null) {
            return;
        }
        VN.ZAy("SeqSwitchLayoutManager", "onPlayableLoadingDismiss [scene=]" + cjQ + ",isActive=" + cjQ.TH);
        if (cjQ.TH && (abstractC0103ed = this.QgL) != null) {
            abstractC0103ed.HFI();
        }
        CjQ cjQBzE = bzE();
        if (cjQBzE instanceof ZAy) {
            ((ZAy) cjQBzE).lw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(CjQ cjQ, boolean z3) {
        ed.AbstractC0103ed abstractC0103ed;
        super.ZAy(cjQ, z3);
        if (cjQ == null) {
            return;
        }
        VN.ZAy("SeqSwitchLayoutManager", "setIsHappenInteraction [scene=]" + cjQ + ",isActive=" + cjQ.TH + ",isHappenInteraction=" + z3);
        if (!cjQ.TH || (abstractC0103ed = this.QgL) == null) {
            return;
        }
        abstractC0103ed.ZAy(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(View view) {
        super.ZAy(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.cMH.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(View view, boolean z3) {
        super.ZAy(view, z3);
        if (view.getParent() == null && this.cMH != null) {
            view.setVisibility(4);
            int childCount = this.cMH.getChildCount();
            if (z3) {
                this.cMH.addView(view, 0);
            } else {
                this.cMH.addView(view, childCount - 1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public boolean ZAy(CjQ cjQ, int i7) {
        return i7 == this.HFI.size() - 1 && this.HFI.get(i7) != null && (this.HFI.get(i7) instanceof ys);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(boolean z3) {
        super.ZAy(z3);
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.JXf(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(Activity activity) {
        super.ZAy(activity);
        CjQ cjQ = this.GEA;
        if (cjQ != null) {
            cjQ.ZAy(activity);
        }
    }
}
