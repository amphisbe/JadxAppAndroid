package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public class blP extends VN implements JXf.InterfaceC0045JXf, JXf.pc {
    int CjQ;
    boolean HFI;
    boolean JXf;
    private long RMZ;
    private com.bytedance.sdk.openadsdk.core.QgL.ed.HFI SEt;
    private NJ ZAy;
    int ed;
    private long gp;
    private com.bytedance.sdk.openadsdk.multipro.ed.ZAy lU;
    private com.bytedance.sdk.openadsdk.ZAy.ed.JXf ms;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    boolean f18471pc;
    boolean qQ;
    private boolean uBq;
    int ys;

    public blP(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, AdSlot adSlot, String str, boolean z3) {
        super(context, hjq, adSlot, str, false, true);
        this.ed = 1;
        this.JXf = false;
        this.f18471pc = true;
        this.HFI = true;
        this.qQ = true;
        this.CjQ = -1;
        this.uBq = z3;
        bzE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        if (ZAy(bze, false)) {
            this.TH.removeAllViews();
            if (this.ZAy != null) {
                int i7 = this.CjQ;
                if ((i7 == 7 || i7 == 10) && (bze instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.ed)) {
                    FrameLayout frameLayoutGEA = ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ed) bze).GEA();
                    if (frameLayoutGEA != null) {
                        frameLayoutGEA.removeAllViews();
                        if (this.CjQ == 10) {
                            this.ZAy.setClickable(false);
                        }
                        frameLayoutGEA.addView(this.ZAy, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (bze.ZAy() == null) {
                    this.TH.addView(this.ZAy);
                } else if (this.qQ) {
                    bze.ZAy().setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.HFI, 1);
                    ((FrameLayout) bze.ZAy()).removeAllViews();
                    ((FrameLayout) bze.ZAy()).addView(this.ZAy, new FrameLayout.LayoutParams(-1, -1));
                    this.qQ = false;
                }
                this.ZAy.ZAy(0L, true, false);
                pc(this.ys);
                if (!com.bytedance.sdk.component.utils.YF.pc(this.JEb) && !this.f18471pc && this.HFI) {
                    this.ZAy.ys();
                }
                if (TextUtils.equals("embeded_ad", this.cMH)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    private void setShowAdInteractionView(boolean z3) {
        NJ nj = this.ZAy;
        if (nj != null) {
            nj.setShowAdInteractionView(z3);
        }
    }

    private void zJF() {
        try {
            this.lU = new com.bytedance.sdk.openadsdk.multipro.ed.ZAy();
            NJ nj = new NJ(this.JEb, this.QgL, this.cMH, this.zJF, this.uBq);
            this.ZAy = nj;
            nj.setShouldCheckNetChange(false);
            this.ZAy.setControllerStatusCallBack(new HFI.ed() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.blP.2
                @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ed
                public void ZAy(boolean z3, long j, long j9, long j10, boolean z7) {
                    blP.this.lU.ZAy = z3;
                    blP.this.lU.ys = j;
                    blP.this.lU.HFI = j9;
                    blP.this.lU.qQ = j10;
                    blP.this.lU.f18619pc = z7;
                }
            });
            this.ZAy.setVideoAdLoadListener(this);
            this.ZAy.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.cMH)) {
                this.ZAy.setIsAutoPlay(this.JXf ? this.par.isAutoPlay() : this.f18471pc);
            } else if ("open_ad".equals(this.cMH)) {
                this.ZAy.setIsAutoPlay(true);
            } else {
                this.ZAy.setIsAutoPlay(this.f18471pc);
            }
            if ("open_ad".equals(this.cMH)) {
                this.ZAy.ZAy(true, "initVideo");
            } else {
                boolean zEd = com.bytedance.sdk.openadsdk.core.uLe.pc().ed(String.valueOf(this.ys));
                this.lw = zEd;
                this.ZAy.ZAy(zEd, "initVideo");
            }
            this.ZAy.pc();
        } catch (Exception unused) {
            this.ZAy = null;
        }
    }

    public void GEA() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.SEt;
        if (hfi != null) {
            hfi.TH();
            return;
        }
        NJ nj = this.ZAy;
        if (nj != null) {
            nj.TH();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void HFI() {
    }

    public void NJ() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.SEt;
        if (hfi != null) {
            hfi.GEA();
            return;
        }
        NJ nj = this.ZAy;
        if (nj != null) {
            nj.GEA();
        }
    }

    public boolean TH() {
        return this.uBq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy() {
    }

    public void bzE() {
        this.TH = new FrameLayout(this.JEb);
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
        int iMwh = hjq != null ? hjq.mwh() : 0;
        this.ys = iMwh;
        pc(iMwh);
        zJF();
        addView(this.TH, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.QgL.qQ() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.blP.1
            @Override // com.bytedance.sdk.openadsdk.QgL.qQ
            public void ZAy(final com.bytedance.sdk.component.adexpress.ed.bzE bze) {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.blP.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        blP.this.ZAy(bze, true);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ed() {
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void g_() {
        this.HFI = false;
        this.ed = 2;
        com.bytedance.sdk.openadsdk.ZAy.ed.JXf jXf = this.ms;
        if (jXf != null) {
            jXf.ZAy(null);
        }
    }

    public NJ getExpressVideoView() {
        return this.ZAy;
    }

    public com.bytedance.sdk.openadsdk.ZAy.ed.JXf getVideoAdListener() {
        return this.ms;
    }

    public com.bytedance.sdk.openadsdk.core.QgL.ed.JXf getVideoController() {
        NJ nj = this.ZAy;
        if (nj != null) {
            return nj.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.ed.ZAy getVideoModel() {
        return this.lU;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void h_() {
        this.HFI = false;
        this.bzE = true;
        this.ed = 3;
        com.bytedance.sdk.openadsdk.ZAy.ed.JXf jXf = this.ms;
        if (jXf != null) {
            jXf.ed(null);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void i_() {
        this.HFI = false;
        this.bzE = false;
        this.ed = 2;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void j_() {
        this.HFI = false;
        this.ed = 5;
        com.bytedance.sdk.component.adexpress.ed.ed edVar = this.uH;
        if (edVar != null && edVar.ed() != null) {
            this.uH.ed().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.JXf jXf = this.ms;
        if (jXf != null) {
            jXf.JXf(null);
        }
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).onvideoComplate();
        }
    }

    public void pc(int i7) {
        int iEd = com.bytedance.sdk.openadsdk.core.uLe.pc().ed(i7);
        if (3 == iEd) {
            this.JXf = false;
            this.f18471pc = false;
        } else if (4 == iEd) {
            this.JXf = true;
        } else {
            int iJXf = com.bytedance.sdk.component.utils.YF.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            if (1 == iEd) {
                this.JXf = false;
                this.f18471pc = pOH.pc(iJXf);
            } else if (2 == iEd) {
                if (pOH.ys(iJXf) || pOH.pc(iJXf) || pOH.HFI(iJXf)) {
                    this.JXf = false;
                    this.f18471pc = true;
                }
            } else if (5 == iEd && (pOH.pc(iJXf) || pOH.HFI(iJXf))) {
                this.JXf = false;
                this.f18471pc = true;
            }
        }
        if (this.f18471pc) {
            return;
        }
        this.ed = 3;
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi) {
        this.SEt = hfi;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.ZAy.ed.JXf jXf) {
        this.ms = jXf;
    }

    public void uLe() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf videoController = getVideoController();
        if (videoController != null) {
            videoController.ZAy(3, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public int ys() {
        NJ nj;
        if (this.ed == 3 && (nj = this.ZAy) != null) {
            nj.pc();
        }
        NJ nj2 = this.ZAy;
        if (nj2 != null && nj2.getNativeVideoController().bzE()) {
            this.ed = 1;
        }
        qQ(this.ed);
        return this.ed;
    }

    private void ed(long j, long j9) {
        int iAbs = (int) Math.abs(((long) this.YF) - j);
        int i7 = this.YF;
        if (i7 < 0 || iAbs > 500 || i7 > j9 || iAbs >= 500 || this.VN.contains(this.blP)) {
            return;
        }
        if (this.YF > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.blP.4
                @Override // java.lang.Runnable
                public void run() {
                    blP.this.ZAy.setCanInterruptVideoPlay(true);
                    blP.this.ZAy.performClick();
                    blP blp = blP.this;
                    blp.ed(blp.YF, blp.blP);
                }
            }, iAbs);
        } else {
            this.ZAy.setCanInterruptVideoPlay(true);
            this.ZAy.performClick();
            ed(this.YF, this.blP);
        }
        this.VN.add(this.blP);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.GEA
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        this.Ztl = pcVar;
        this.CjQ = pcVar.JXf();
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar2 = this.Ztl;
        if ((pcVar2 instanceof ycf) && ((ycf) pcVar2).NJ() != null) {
            ((ycf) this.Ztl).NJ().ZAy((GEA) this);
        }
        if (bze != null && bze.ed()) {
            ZAy(bze);
        }
        super.ZAy(pcVar, bze);
    }

    private void ZAy(final com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        if (bze == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.blP.3
            @Override // java.lang.Runnable
            public void run() {
                blP.this.JXf(bze);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(com.bytedance.sdk.component.adexpress.ed.bzE bze, boolean z3) {
        int i7;
        double dYs = bze.ys();
        double dHFI = bze.HFI();
        double dQQ = bze.qQ();
        double dCjQ = bze.CjQ();
        if ((dQQ == 0.0d || dCjQ == 0.0d) && (i7 = this.CjQ) != 7 && i7 != 10 && i7 != 9) {
            return false;
        }
        int iEd = DZJ.ed(this.JEb, (float) dYs);
        int iEd2 = DZJ.ed(this.JEb, (float) dHFI);
        int iEd3 = DZJ.ed(this.JEb, (float) dQQ);
        int iEd4 = DZJ.ed(this.JEb, (float) dCjQ);
        float fMin = Math.min(Math.min(DZJ.ed(this.JEb, bze.par()), DZJ.ed(this.JEb, bze.QgL())), Math.min(DZJ.ed(this.JEb, bze.TH()), DZJ.ed(this.JEb, bze.bzE())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.TH.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iEd3, iEd4);
        }
        layoutParams.width = iEd3;
        layoutParams.height = iEd4;
        layoutParams.topMargin = iEd2;
        layoutParams.leftMargin = iEd;
        layoutParams.setMarginStart(iEd);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.TH.setLayoutParams(layoutParams);
        DZJ.ed(this.TH, fMin);
        NJ nj = this.ZAy;
        if (nj == null || !z3) {
            return true;
        }
        nj.ZAy(iEd3, iEd4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long pc() {
        return this.RMZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long JXf() {
        return this.RMZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(boolean z3, String str) {
        NJ nj;
        if (this.QgL.tA() || (nj = this.ZAy) == null) {
            return;
        }
        nj.ZAy(z3, str);
        setSoundMute(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7) {
        NJ nj = this.ZAy;
        if (nj == null) {
            return;
        }
        if (i7 == 1) {
            nj.ZAy(0L, true, false);
            return;
        }
        if (i7 == 2 || i7 == 3) {
            nj.setCanInterruptVideoPlay(true);
            this.ZAy.performClick();
        } else if (i7 == 4) {
            nj.getNativeVideoController().ys();
        } else {
            if (i7 != 5) {
                return;
            }
            nj.ZAy(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.CjQ
    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
        if (i7 == -1 || jXf == null) {
            return;
        }
        if (i7 == 11) {
            try {
                NJ nj = this.ZAy;
                if (nj != null) {
                    nj.setCanInterruptVideoPlay(true);
                    this.ZAy.performClick();
                    if (this.bzE) {
                        this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.NNl).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.ZAy(view, i7, jXf);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void ZAy(long j, long j9) {
        this.HFI = false;
        int i7 = this.ed;
        if (i7 != 5 && i7 != 3 && j > this.RMZ) {
            this.ed = 2;
        }
        this.RMZ = j;
        this.gp = j9;
        com.bytedance.sdk.component.adexpress.ed.ed edVar = this.uH;
        if (edVar != null && edVar.ed() != null) {
            this.uH.ed().setTimeUpdate(((int) (j9 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).setTimeUpdate(((int) (j9 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) this.Ztl).ZAy(j, j9);
        }
        ed(j, j9);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.pc
    public void ZAy(int i7, int i9) {
        this.RMZ = this.gp;
        this.ed = 4;
        com.bytedance.sdk.openadsdk.ZAy.ed.JXf jXf = this.ms;
        if (jXf != null) {
            jXf.ZAy(i7, i9);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7, String str) {
        this.YF = i7;
        this.blP = str;
    }
}
