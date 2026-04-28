package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    protected final Activity CjQ;
    protected boolean GEA;
    protected final hjQ JEb;
    protected FrameLayout NJ;
    protected boolean QgL;
    protected boolean TH;
    protected AtomicBoolean YF = new AtomicBoolean(false);
    protected boolean bzE;
    protected final String cMH;
    protected final ZAy par;
    protected volatile boolean qQ;
    protected com.bytedance.sdk.openadsdk.VN.ZAy.ZAy uLe;

    public cMH(ZAy zAy) {
        this.par = zAy;
        this.CjQ = zAy.DZJ;
        this.cMH = zAy.ys;
        hjQ hjq = zAy.ed;
        this.JEb = hjq;
        this.TH = Ztl.ys(hjq);
    }

    private void qQ() {
        int iAg = this.JEb.ag();
        if (iAg == -1) {
            if (Ztl.JEb(this.JEb)) {
                com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.uLe;
                if (zAy == null || !zAy.ys()) {
                    this.par.cA.ycf();
                    return;
                } else {
                    this.par.blP.set(true);
                    this.par.cA.GEA();
                }
            } else {
                this.par.blP.set(true);
                this.par.cA.GEA();
            }
        } else {
            if (iAg < 0) {
                return;
            }
            this.par.SEt.pc(false);
            if (Ztl.JEb(this.JEb)) {
                com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy2 = this.uLe;
                if (zAy2 == null || !zAy2.ys()) {
                    this.par.Bc.sendEmptyMessageDelayed(1, iAg);
                    return;
                }
                this.par.Bc.sendEmptyMessageDelayed(600, iAg);
            } else {
                this.par.Bc.sendEmptyMessageDelayed(600, iAg);
            }
        }
        ZAy zAy3 = this.par;
        if (zAy3.th == null || !zAy3.pc()) {
            return;
        }
        this.par.th.ZAy(iAg);
    }

    public void CjQ() {
    }

    public void HFI() {
        if (this.TH && !this.GEA) {
            this.GEA = true;
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.uLe;
            if (zAy != null) {
                zAy.pc();
            }
            FrameLayout frameLayout = this.NJ;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public boolean JEb() {
        return false;
    }

    public void JXf() {
        if (this.TH) {
            this.qQ = true;
            JXf(this.par.yZ);
            this.uLe.ZAy();
            qQ();
            if (Ztl.cMH(this.JEb)) {
                this.par.ms.HFI();
            }
        }
    }

    public void ZAy(int i7) {
    }

    public boolean cMH() {
        return this.qQ;
    }

    public void ed(boolean z3) {
        if (this.TH) {
            ZAy zAy = this.par;
            if (zAy.XC) {
                this.NJ = (FrameLayout) zAy.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.dGj);
                ZAy(z3);
            }
        }
    }

    public void par() {
        if (!this.YF.compareAndSet(false, true)) {
            this.par.ms.JEb();
            return;
        }
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.uLe;
        if (zAy != null) {
            zAy.ZAy(true);
        }
        this.par.ms.qQ(true);
        ZAy zAy2 = this.par;
        zAy2.Dvk.ZAy(true, zAy2.cA);
        if (this.par.Dvk.ys()) {
            this.par.th.ZAy(r0.CjQ);
            return;
        }
        ZAy zAy3 = this.par;
        zAy3.ms.ZAy(zAy3.yZ, true);
        this.par.ms.JXf(true);
        this.par.ms.ed(true);
        this.par.Bc.removeMessages(600);
    }

    public void pc() {
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy;
        if (!this.TH || this.YF.get() || (zAy = this.uLe) == null) {
            return;
        }
        zAy.ed();
    }

    public void ys() {
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy;
        if (!this.TH || this.YF.get() || (zAy = this.uLe) == null) {
            return;
        }
        zAy.JXf();
    }

    public void ZAy(long j) {
    }

    public void ZAy() {
        if (this.TH && !this.QgL) {
            this.QgL = true;
        }
    }

    public com.bytedance.sdk.openadsdk.QgL.HFI ed() {
        return new com.bytedance.sdk.openadsdk.QgL.HFI() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH.1
            @Override // com.bytedance.sdk.openadsdk.QgL.HFI
            public void ZAy() {
                cMH.this.par.NK.ed(false);
            }
        };
    }

    public void ZAy(boolean z3) {
        FrameLayout frameLayout = this.NJ;
        if (frameLayout != null) {
            ZAy zAy = this.par;
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy2 = new com.bytedance.sdk.openadsdk.VN.ZAy.ZAy(zAy.bE, this.JEb, zAy.Al, z3, frameLayout);
            this.uLe = zAy2;
            zAy2.ZAy(this.par.NK);
            this.uLe.ZAy(true, ed());
        }
    }

    public void JXf(boolean z3) {
        if (this.TH && this.uLe != null && this.qQ) {
            this.uLe.ZAy(z3);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy;
        if (this.TH && (zAy = this.uLe) != null) {
            zAy.ZAy(ysVar);
        }
    }
}
