package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.uLe;
import com.bytedance.sdk.openadsdk.core.CjQ.ycf;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends VN {
    public static float ZAy = 100.0f;
    private float HFI;
    uLe JXf;
    GEA ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public int f18449pc;
    private com.bytedance.sdk.openadsdk.VN.ZAy.ZAy qQ;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ys;

    public pc(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy, AdSlot adSlot, String str) {
        super(zAy.DZJ, zAy.ed, adSlot, str, zAy.yZ, !zAy.ju);
        this.f18449pc = 1;
        this.HFI = -1.0f;
        this.ys = zAy;
        setVideoBusiness(zAy.NK);
    }

    private void JXf(bzE bze) {
        FrameLayout frameLayoutNJ;
        boolean z3;
        boolean z7;
        try {
            if (!(bze instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.ed) || (frameLayoutNJ = ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ed) bze).NJ()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ys.Yh;
            boolean z10 = true;
            if (cjQ == null || cjQ.pOH() == null) {
                z3 = true;
                z7 = false;
            } else {
                com.bytedance.sdk.openadsdk.activity.CjQ CjQ = this.ys.Yh.pOH().CjQ();
                com.bytedance.sdk.openadsdk.activity.CjQ cjQ2 = this.ys.Yh;
                z7 = CjQ == cjQ2;
                if (!cjQ2.pOH().YF() && z7) {
                    z10 = false;
                }
                z3 = z10;
            }
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.VN.ZAy.ZAy(this.JEb, this.QgL, this.ys.Al, z3, frameLayoutNJ);
            this.qQ = zAy;
            zAy.ZAy(this.ys.NK);
            this.qQ.ZAy(false, (com.bytedance.sdk.openadsdk.QgL.HFI) null);
            this.qQ.ZAy();
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.FRExpressView", "initPlayable success mute = " + this.ys.yZ + ",isCurrentScene->" + z7 + ",isMute = " + z3);
        } catch (Throwable unused) {
        }
    }

    private void TH() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.pc.2
            @Override // com.bytedance.sdk.component.adexpress.ed.JXf
            public boolean ZAy(ViewGroup viewGroup, int i7) {
                try {
                    ((VN) viewGroup).VN();
                    pc.this.JXf = new uLe(viewGroup.getContext());
                    pc pcVar = pc.this;
                    pcVar.JXf.ZAy(((VN) pcVar).QgL, (VN) viewGroup, pc.this.ys.pOH);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc(bzE bze) {
        if (bze == null) {
            return;
        }
        double dYs = bze.ys();
        double dHFI = bze.HFI();
        double dQQ = bze.qQ();
        double dCjQ = bze.CjQ();
        int iEd = DZJ.ed(this.JEb, (float) dYs);
        int iEd2 = DZJ.ed(this.JEb, (float) dHFI);
        int iEd3 = DZJ.ed(this.JEb, (float) dQQ);
        int iEd4 = DZJ.ed(this.JEb, (float) dCjQ);
        if ((dCjQ != 0.0d && dQQ != 0.0d) || this.Ztl.JXf() == 7 || this.Ztl.JXf() == 10) {
            if ((this.Ztl.JXf() == 7 || this.Ztl.JXf() == 10) && (bze instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.ed)) {
                FrameLayout frameLayoutGEA = ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ed) bze).GEA();
                if (frameLayoutGEA != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutGEA.addView(this.TH, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.TH.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iEd3, iEd4);
            }
            layoutParams2.width = iEd3;
            layoutParams2.height = iEd4;
            layoutParams2.topMargin = iEd2;
            layoutParams2.leftMargin = iEd;
            layoutParams2.setMarginStart(iEd);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.TH.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public boolean CjQ() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ys.Yh;
        if (cjQ == null || !cjQ.pOH().nZD()) {
            return true;
        }
        return this.ys.RW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void HFI() {
        GEA gea = this.ed;
        if (gea != null) {
            gea.HFI();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public boolean JEb() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ys.Yh;
        return cjQ == null || !cjQ.pOH().nZD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void QgL() {
        try {
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.qQ;
            if (zAy != null) {
                zAy.pc();
            }
        } catch (Throwable unused) {
        }
        super.QgL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void cMH() {
        super.cMH();
        if (this.qQ != null) {
            com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ys.Yh;
            if (cjQ != null && cjQ.pOH() != null) {
                this.qQ.ZAy(this.ys.Yh.pOH().YF());
            }
            this.qQ.ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.model.VN vn;
        QgL qgL = this.ys.OB;
        if (qgL != null && (vn = qgL.GEA) != null && vn.JEb()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.HFI = motionEvent.getY();
            } else if (action == 1) {
            }
            if (DZJ.ZAy(this.HFI, motionEvent.getY(), this.JEb)) {
                vn.ZAy(5);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getBackupContainerBackgroundView() {
        if (nZD()) {
            return this.JXf.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return nZD() ? this.JXf.getVideoContainer() : this.TH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void par() {
        super.par();
        if (this.qQ != null) {
            com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ys.Yh;
            if (cjQ != null && cjQ.pOH() != null) {
                this.qQ.ZAy(true);
            }
            this.qQ.JXf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void qQ() {
        this.GEA = true;
        this.TH = new FrameLayout(this.JEb);
        if (!com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(this.QgL) && !com.bytedance.sdk.openadsdk.core.cMH.pc.ed(this.QgL)) {
            addView(this.TH, new FrameLayout.LayoutParams(-1, -1));
        }
        super.qQ();
        com.bytedance.sdk.component.JEb.HFI webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        TH();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.QgL.qQ() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.pc.1
            @Override // com.bytedance.sdk.openadsdk.QgL.qQ
            public void ZAy(bzE bze) {
                pc.this.ZAy(bze);
            }
        });
    }

    public void setExpressVideoListenerProxy(GEA gea) {
        this.ed = gea;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setSoundMute(boolean z3) {
        super.setSoundMute(z3);
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ZAy(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public int ys() {
        GEA gea = this.ed;
        if (gea == null) {
            return 0;
        }
        int iYs = gea.ys();
        qQ(iYs);
        return iYs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public boolean ed(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(this.ys);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.GEA
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar, bzE bze) {
        this.Ztl = pcVar;
        hjQ hjq = this.QgL;
        if (hjq != null && hjq.RU()) {
            super.ZAy(pcVar, bze);
            return;
        }
        if (pcVar instanceof ycf) {
            ycf ycfVar = (ycf) pcVar;
            if (ycfVar.NJ() != null) {
                ycfVar.NJ().ZAy((GEA) this);
            }
        }
        if (bze != null && bze.ed()) {
            ZAy(bze);
            int iJXf = pcVar.JXf();
            this.f18449pc = iJXf;
            if (iJXf == 10 && Ztl.JXf(this.QgL)) {
                JXf(bze);
            }
        }
        super.ZAy(pcVar, bze);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ed() {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ed(int i7) {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ed(i7);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long JXf() {
        GEA gea = this.ed;
        if (gea != null) {
            return gea.JXf();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public ys.ZAy JXf(int i7) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        ys.ZAy zAyJXf = super.JXf(i7);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ys;
        if (zAy.ju && (cjQ = zAy.Yh) != null) {
            zAyJXf.ed = cjQ.QgL;
        }
        return zAyJXf;
    }

    public void ZAy(final bzE bze) {
        if (bze == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.pc.3
            @Override // java.lang.Runnable
            public void run() {
                pc.this.pc(bze);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(String str, JSONObject jSONObject) {
        super.ZAy(str, jSONObject);
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(boolean z3, String str) {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy(z3, str);
        }
        setSoundMute(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public boolean ZAy(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        GEA gea = this.ed;
        if (gea != null) {
            return gea.ZAy(jSONObject);
        }
        return super.ZAy(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long pc() {
        GEA gea = this.ed;
        if (gea != null) {
            return gea.pc();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy() {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7) {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy(i7);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7, bzE bze) {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy(i7, bze);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.CjQ
    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
        if (i7 != -1 && jXf != null && i7 == 3) {
            HFI();
        } else {
            super.ZAy(view, i7, jXf);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7, String str) {
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy(i7, str);
        }
    }

    public void ZAy(long j, long j9) {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).ZAy(j, j9);
        }
    }
}
