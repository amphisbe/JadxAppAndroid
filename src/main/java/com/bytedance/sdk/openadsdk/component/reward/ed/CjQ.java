package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends ed {
    private com.bytedance.sdk.openadsdk.component.reward.view.JXf GEA;

    public CjQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    private boolean RMZ() {
        return hjQ.ys(this.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean HFI() {
        return RMZ();
    }

    public FrameLayout lU() {
        com.bytedance.sdk.openadsdk.component.reward.view.JXf jXf = this.GEA;
        if (jXf != null) {
            return jXf.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public ed.ZAy pc() {
        return new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ed.CjQ.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed.ZAy
            public void ZAy(boolean z3) {
                if (CjQ.this.GEA != null) {
                    CjQ.this.GEA.setIsMute(z3);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void qQ() {
        this.HFI.pc(8);
        this.HFI.ed(8);
        if (this.ed.zEM() == 2) {
            this.CjQ.ZAy(false);
            this.CjQ.JXf(false);
            this.CjQ.pc(false);
            this.HFI.HFI(8);
            return;
        }
        this.CjQ.ZAy(this.ed.PSH());
        this.CjQ.JXf(RMZ());
        this.CjQ.pc(RMZ());
        if (RMZ()) {
            this.HFI.HFI(8);
        } else {
            this.CjQ.ys();
            this.HFI.HFI(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean ys() {
        return RMZ();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.JXf jXf = new com.bytedance.sdk.openadsdk.component.reward.view.JXf(this.ZAy.DZJ, this.par);
        this.GEA = jXf;
        jXf.setDownloadListener(this.QgL);
        com.bytedance.sdk.openadsdk.component.reward.view.JXf jXf2 = this.GEA;
        hjQ hjq = this.ed;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        jXf2.ZAy(hjq, zAy.iXK, zAy.Al, this.JXf, this.f18443pc);
        frameLayout.addView(this.GEA.getInteractionStyleRootView());
    }

    public static boolean ZAy(hjQ hjq) {
        return (hjq.Cxj() || hjq.zy() == 100.0f) ? false : true;
    }
}
