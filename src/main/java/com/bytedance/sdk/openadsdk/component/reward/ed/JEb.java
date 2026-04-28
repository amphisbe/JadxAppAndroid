package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends ed {
    public JEb(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean HFI() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void VN() {
        super.VN();
        if (Ztl.uLe(this.ZAy.ed)) {
            this.cMH.removeMessages(600);
            this.ZAy.zJF.JXf("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void blP() {
        if (this.ZAy.zJF.CjQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ.JXf) && Ztl.uLe(this.ZAy.ed)) {
            this.ZAy.zJF.JXf("return_foreground");
            com.bytedance.sdk.openadsdk.core.widget.ed edVar = this.TH;
            if ((edVar == null || !edVar.isShowing()) && this.ZAy.zJF.ed() >= 0.0f) {
                this.ZAy.zJF.ys(0);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void nZD() {
        super.nZD();
        if (Ztl.uLe(this.ZAy.ed)) {
            this.cMH.removeMessages(600);
            this.ZAy.zJF.JXf("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void qQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void uLe() {
        if (Ztl.CjQ(this.ed) && this.ZAy.ms.pOH() && !this.ZAy.ms.bE()) {
            YF();
        }
        if (Ztl.qQ(this.ZAy.ed)) {
            if (DeviceUtils.qQ() == 0) {
                this.ZAy.yZ = true;
            }
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            if (zAy.yZ) {
                zAy.SEt.ed(true);
                this.ZAy.zJF.ys(true);
            }
        }
        this.ZAy.th.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean ys() {
        return true;
    }

    public static boolean ZAy(hjQ hjq) {
        return Ztl.qQ(hjq) || Ztl.uLe(hjq);
    }
}
