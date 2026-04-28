package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.TH;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe;
import com.bytedance.sdk.openadsdk.component.reward.view.QgL;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    protected final TH CjQ;
    protected final QgL HFI;
    protected com.bytedance.sdk.openadsdk.core.QgL.pc.ed JEb;
    protected int JXf;
    protected com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ZAy;
    protected uH cMH;
    protected hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected int f18443pc;
    protected final uLe qQ;
    protected final NJ ys;

    public ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.ZAy = zAy;
        this.ed = zAy.ed;
        this.JXf = zAy.qld;
        this.f18443pc = zAy.bkN;
        this.ys = zAy.hjQ;
        this.HFI = zAy.OB;
        this.qQ = zAy.ms;
        this.CjQ = zAy.SEt;
    }

    public void JXf() {
        if (Ztl.ed(this.ZAy.ed) && DeviceUtils.qQ() == 0) {
            this.ZAy.yZ = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        zAy.SEt.ed(zAy.yZ);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, uH uHVar) {
        this.JEb = edVar;
        this.cMH = uHVar;
    }

    public boolean ed() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (zAy.Yh == null && zAy.hjQ.qQ() && (VN.JXf(this.ZAy.ed) || !hjQ.ys(this.ZAy.ed))) {
            return false;
        }
        if (!VN.ed(this.ZAy.ed) || !this.ZAy.blP.get()) {
            return (this.ZAy.cMH.get() || this.ZAy.par.get() || Ztl.uLe(this.ZAy.ed)) ? false : true;
        }
        FrameLayout frameLayoutHFI = this.ZAy.OB.HFI();
        frameLayoutHFI.setVisibility(4);
        frameLayoutHFI.setVisibility(0);
        return false;
    }

    public boolean ZAy() {
        return this.ZAy.ed.EuA() || this.ZAy.ed.GZ() == 15 || this.ZAy.ed.GZ() == 5 || this.ZAy.ed.GZ() == 50;
    }

    public void ZAy(boolean z3) {
        if (this.ZAy.cMH.get()) {
            return;
        }
        hjQ hjq = this.ed;
        if (hjq != null && hjq.RU()) {
            this.CjQ.JXf(false);
            this.CjQ.ZAy(true);
            this.ZAy.OB.ed(8);
            this.ZAy.OB.pc(8);
            return;
        }
        if (!z3) {
            this.CjQ.JXf(false);
            this.CjQ.ZAy(false);
            this.CjQ.pc(false);
            this.ZAy.OB.HFI(8);
        } else {
            this.CjQ.ZAy(this.ZAy.ed.PSH());
            if (Ztl.uLe(this.ZAy.ed) || ZAy()) {
                this.CjQ.JXf(true);
            }
            if (!ZAy() && (!(this instanceof qQ) || !this.ZAy.ed.ys())) {
                this.CjQ.ys();
                this.ZAy.OB.HFI(0);
            } else {
                this.CjQ.pc(true);
            }
        }
        if (z3) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            if (zAy.iXK != com.bytedance.sdk.openadsdk.component.reward.view.pc.ZAy) {
                zAy.OB.ed(8);
                this.ZAy.OB.pc(8);
                return;
            } else {
                zAy.OB.ed(0);
                this.ZAy.OB.JXf(0);
                this.ZAy.OB.pc(0);
                return;
            }
        }
        this.ZAy.OB.ed(4);
        this.ZAy.OB.JXf(8);
        this.ZAy.OB.pc(8);
    }
}
