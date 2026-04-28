package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.lw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private ZAy JXf;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ZAy;
    private final com.bytedance.sdk.openadsdk.component.reward.view.CjQ ed;

    public interface ZAy {
        void ZAy(boolean z3, boolean z7, boolean z10, com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar, int i7);
    }

    public ys(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.ZAy = zAy;
        this.ed = new com.bytedance.sdk.openadsdk.component.reward.view.CjQ(zAy);
    }

    private int HFI() {
        int iSDZ = this.ZAy.ed.sDZ();
        if (iSDZ <= 5000 && iSDZ >= 0) {
            if (iSDZ < 1000) {
                iSDZ += 1000;
            }
            int iZAy = com.bytedance.sdk.openadsdk.core.uLe.pc().ZAy(this.ZAy.ed.mwh());
            if (iZAy <= 5000 && iZAy >= 0) {
                if (iZAy < 1000) {
                    iZAy += 1000;
                }
                return Math.min(iSDZ, iZAy);
            }
        }
        return -1;
    }

    private void qQ() {
        if (Ztl.YF(this.ZAy.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            if (zAy.yZ) {
                zAy.SEt.ed(true);
                this.ZAy.zJF.ys(true);
            }
        }
    }

    public boolean JXf(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        boolean z3;
        this.ZAy.CjQ = HFI();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        int i7 = zAy.CjQ;
        if (zAy.ed.GEA()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        int i9 = zAy2.CjQ;
        if (i9 == -1) {
            if (zAy2.Yh == null && Ztl.CjQ(zAy2.ed) && this.ZAy.ms.YF()) {
                edVar.ycf();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
                if (zAy3.Yh == null && Ztl.cMH(zAy3.ed) && this.ZAy.ms.YF()) {
                    edVar.ycf();
                } else {
                    edVar.GEA();
                    z3 = true;
                }
            }
            z3 = false;
        } else {
            if (i9 >= 0) {
                zAy2.nZD.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.ZAy;
                messageObtain.arg1 = zAy4.CjQ;
                zAy4.Bc.sendMessage(messageObtain);
                if (!Ztl.JEb(this.ZAy.ed)) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (this.ZAy.ms.Vgq() ? false : z3) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy5 = this.ZAy;
            if (zAy5.th == null || !zAy5.pc()) {
                return true;
            }
            this.ZAy.th.ZAy(r6.CjQ);
        }
        return true;
    }

    public void ZAy() {
        this.ed.ZAy();
    }

    public void ed() {
        this.ed.JXf();
    }

    public void pc() {
        ZAy(true);
    }

    public boolean ys() {
        return this.ed.ys();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        this.ed.ZAy(ysVar);
    }

    public void ed(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        int iAg = this.ZAy.ed.ag();
        if (Ztl.uLe(this.ZAy.ed)) {
            iAg = (this.ZAy.ed.QTp() + 1) * 1000;
        }
        if (iAg == -1) {
            if (Ztl.CjQ(this.ZAy.ed)) {
                if (Ztl.lw(this.ZAy.ed) && this.ZAy.zJF.qQ()) {
                    edVar.GEA();
                    return;
                } else {
                    edVar.ycf();
                    return;
                }
            }
            edVar.GEA();
        } else {
            if (iAg < 0) {
                return;
            }
            this.ZAy.SEt.pc(false);
            if (!Ztl.CjQ(this.ZAy.ed)) {
                this.ZAy.Bc.sendEmptyMessageDelayed(600, iAg);
            } else {
                if (!Ztl.lw(this.ZAy.ed) || !this.ZAy.zJF.qQ()) {
                    this.ZAy.Bc.sendEmptyMessageDelayed(1, iAg);
                    return;
                }
                this.ZAy.Bc.sendEmptyMessageDelayed(600, iAg);
            }
        }
        com.bytedance.sdk.openadsdk.utils.bzE bze = this.ZAy.th;
        if (bze != null) {
            bze.ZAy(iAg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(boolean r11, boolean r12, boolean r13, com.bytedance.sdk.openadsdk.component.reward.ed.ed r14, int r15) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ZAy.ys.ZAy(boolean, boolean, boolean, com.bytedance.sdk.openadsdk.component.reward.ed.ed, int):void");
    }

    private boolean ed(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.view.pc pcVarZAy;
        if (!VN.JXf(this.ZAy.ed) || (pcVarZAy = this.ZAy.Vgq.ZAy()) == null || pcVarZAy.f18449pc != 0 || z3) {
            return true;
        }
        this.ZAy.SEt.JXf(false);
        return false;
    }

    public void JXf() {
        this.ed.pc();
    }

    public void ZAy(boolean z3, com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        bzE bze;
        if (Ztl.uLe(this.ZAy.ed)) {
            return;
        }
        this.ZAy.YF.set(z3);
        edVar.bzE();
        if (this.ZAy.ed.EuA()) {
            this.ZAy.SEt.pc(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            zAy.SEt.pc(Ztl.uLe(zAy.ed));
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        zAy2.SEt.JXf(Ztl.qQ(zAy2.ed));
        if (this.ZAy.ed.ys() && Ztl.qQ(this.ZAy.ed) && z3) {
            this.ZAy.SEt.pc(true);
        }
        this.ZAy.ms.lU();
        VN vn = this.ZAy.OB.GEA;
        if (vn != null) {
            vn.ys();
        }
        this.ZAy.OB.JXf();
        com.bytedance.sdk.openadsdk.component.reward.view.cMH cmh = this.ZAy.Vgq;
        if (cmh != null) {
            cmh.HFI();
        }
        CjQ cjQ = this.ZAy.zJF;
        if (cjQ != null) {
            cjQ.qQ(CjQ.ed);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
        if (!TextUtils.isEmpty(hjQ.ZAy(zAy3.bE, zAy3.ed))) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.ZAy;
            lw.ZAy(zAy4.DZJ, Ztl.TH(zAy4.ed), this.ZAy.ed, ed.ZAy.JXf);
            return;
        }
        if (hjQ.JXf(this.ZAy.ed) && (bze = this.ZAy.uBq) != null) {
            bze.HFI();
        }
        if (!hjQ.ZAy(this.ZAy.ed) && (hjQ.JXf(this.ZAy.ed) || !this.ZAy.ms.DZJ())) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy5 = this.ZAy;
            if (hjQ.ZAy(zAy5.ed, zAy5.ms.YF(), this.ZAy.ms.Bc(), this.ZAy.uBq.QgL(), this.ZAy.ms.RMZ()) || Ztl.qQ(this.ZAy.ed)) {
                if (!hjQ.pc(this.ZAy.ed) && !Ztl.qQ(this.ZAy.ed) && !hjQ.JXf(this.ZAy.ed)) {
                    this.ZAy.ms.ZAy(true, 0, (String) null);
                }
                if (Ztl.qQ(this.ZAy.ed)) {
                    if (Ztl.lw(this.ZAy.ed) && !this.ZAy.ms.OB()) {
                        if (!this.ZAy.ms.YF()) {
                            if (this.ZAy.zJF.pc() != null) {
                                this.ZAy.zJF.pc().ZAy(2);
                            }
                            this.ZAy.zJF.ys();
                            return;
                        } else {
                            if (this.ZAy.zJF.pc() != null) {
                                this.ZAy.zJF.pc().ZAy(-1);
                            }
                            this.ZAy.zJF.HFI();
                            this.ZAy.SEt.pc(false);
                            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy6 = this.ZAy;
                            zAy6.zJF.ZAy(zAy6.Ztl.ys());
                            return;
                        }
                    }
                    if (this.ZAy.ms.OB() && this.ZAy.zJF.pc() != null) {
                        this.ZAy.zJF.pc().ZAy(1);
                    }
                    ed(edVar);
                } else {
                    JXf(edVar);
                }
                ZAy(edVar);
                return;
            }
        }
        pc();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        this.ZAy.ms.ZAy(0.0f);
        this.ZAy.OB.ZAy(0.0f);
        if (!hjQ.JXf(this.ZAy.ed)) {
            this.ZAy.uBq.ZAy(8);
            this.ZAy.ms.ZAy(0);
            this.ZAy.ms.NK();
        } else {
            this.ZAy.ms.ZAy(8);
            this.ZAy.uBq.ZAy(0);
            this.ZAy.uBq.qQ();
        }
        if (this.ZAy.qQ) {
            DZJ.ZAy((View) edVar.bzE, 0);
            this.ZAy.OB.HFI(8);
        }
        this.ZAy.OB.pc(8);
        this.ZAy.OB.qQ();
        if (hjQ.JXf(this.ZAy.ed)) {
            this.ZAy.Bc.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        this.ZAy.Bc.sendEmptyMessageDelayed(500, 100L);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        zAy.ms.ZAy(zAy.yZ, true);
        this.ZAy.ms.JXf(true);
        this.ZAy.ms.ed(true);
        ms msVarQgL = this.ZAy.ms.QgL();
        if (msVarQgL != null) {
            msVarQgL.ZAy("prerender_page_show", (JSONObject) null);
        }
    }

    public void ZAy(boolean z3) {
        if (!hjQ.pc(this.ZAy.ed)) {
            this.ZAy.ms.ZAy(false, 408, "end_card_timeout");
        }
        this.ZAy.ms.gp();
        this.ZAy.ms.ZAy(8);
        this.ZAy.uBq.ZAy(8);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (zAy.qQ) {
            DZJ.ZAy((View) zAy.cA.bzE, 8);
            this.ZAy.OB.HFI(0);
        }
        this.ZAy.OB.pc(8);
        if (this.ZAy.ed.EuA()) {
            if (!this.ed.ZAy(this.ZAy.hjQ)) {
                this.ZAy.DZJ.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ZAy.Yh;
            if (cjQ != null) {
                this.ed.ZAy(cjQ.pOH().qQ());
            }
            this.ed.ed();
        }
        this.ZAy.OB.qQ();
        if (z3) {
            JXf(this.ZAy.cA);
        }
        this.ZAy.SEt.JXf(false);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        zAy2.Ztl.ZAy(zAy2.ed.Cxj());
    }

    public void ZAy(ZAy zAy) {
        this.JXf = zAy;
    }
}
