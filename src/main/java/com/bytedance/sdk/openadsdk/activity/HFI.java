package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.Vgq;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ZAy {
    private boolean CjQ;
    int HFI;
    private boolean qQ;

    public HFI(ed edVar, hjQ hjq, int i7, int i9, boolean z3) {
        super(edVar, hjq, i7, i9, z3);
    }

    private void HFI(int i7) {
        this.JXf.SEt.ZAy(null, new SpannableStringBuilder(String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(uLe.ZAy(), "tt_skip_ad_time_text"), Integer.valueOf(i7))));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void Dvk() {
        super.Dvk();
        this.CjQ = false;
        this.JXf.Vgq.ed(false);
        this.JXf.hjQ.bE();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    public void cMH() {
        Bc();
        if (this.JEb.ys()) {
            this.JXf.Vgq.QgL();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void c_() {
        this.JXf.RMZ.ZAy(((ZAy) this).ed);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean d_() {
        return this.JXf.yZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
        if (this.JXf.ed.zy() != 100.0f) {
            this.qQ = true;
        }
        XC();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ed() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r0.ed
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.hjQ.ys(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            boolean r2 = r0.JXf
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            java.lang.String r2 = "X"
            r0.ZAy(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.ZAy(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            r1 = 1
            r0.ys(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.HFI.ed():void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.activity.CjQ
    public void pc() {
        super.pc();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null || !ed(zAy.ed) || ZAy(this.JXf.ed)) {
            return;
        }
        if (this.qQ) {
            this.qQ = false;
            NK();
        } else if (this.JXf.ms.uBq()) {
            NK();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    public void ys() {
        final View viewCMH = this.JXf.OB.cMH();
        if (viewCMH != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.HFI.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (HFI.this.JXf.ms.Vgq() && HFI.this.JXf.cMH.get()) {
                        boolean zTH = HFI.this.JXf.uBq.TH();
                        HFI.this.JXf.ms.HFI(zTH);
                        HFI.this.JXf.OB.HFI(8);
                        HFI.this.JXf.Bc.sendEmptyMessageDelayed(600, 5000L);
                        if (!hjQ.JXf(HFI.this.JXf.ed)) {
                            return;
                        }
                        if (hjQ.JXf(HFI.this.JXf.ed) && zTH) {
                            return;
                        }
                    }
                    HFI.this.JXf.ms.uH();
                    HFI.this.JXf.uBq.par();
                    HFI.this.JXf.Ztl.HFI();
                    HFI.this.NK();
                }
            };
            viewCMH.setOnClickListener(onClickListener);
            viewCMH.setTag(viewCMH.getId(), onClickListener);
        }
        this.JXf.SEt.ZAy(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.HFI.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                View view2 = viewCMH;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                if (Ztl.CjQ(HFI.this.JXf.ed) && (Ztl.uLe(HFI.this.JXf.ed) || HFI.this.JXf.cMH.get())) {
                    if (HFI.this.JXf.zJF.ZAy()) {
                        HFI.this.JXf.zJF.ZAy(5);
                        return;
                    } else {
                        HFI.this.JXf.ms.CjQ();
                        return;
                    }
                }
                if (Ztl.uLe(HFI.this.JXf.ed) || (VN.ZAy(HFI.this.JXf.ed) && !HFI.this.JXf.NJ.get())) {
                    if (!Ztl.CjQ(HFI.this.JXf.ed) && HFI.this.JXf.zJF.ZAy()) {
                        HFI.this.JXf.zJF.ZAy(4);
                    }
                    HFI.this.NK();
                    return;
                }
                HFI.this.JXf.hjQ.RMZ();
                GEA.ZAy zAy = new GEA.ZAy();
                zAy.ed(HFI.this.JXf.hjQ.QgL());
                zAy.pc(HFI.this.JXf.hjQ.zJF());
                zAy.JXf(HFI.this.JXf.hjQ.NJ());
                zAy.JXf(3);
                zAy.pc(HFI.this.JXf.hjQ.ycf());
                zAy.ZAy(HFI.this.JXf.hjQ.ed());
                com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(HFI.this.JXf.hjQ.CjQ(), zAy, HFI.this.JXf.hjQ.ys());
                Vgq.JXf(HFI.this.JXf.HFI);
                HFI.this.JXf.hjQ.ZAy("skip", false);
                HFI.this.JXf.SEt.pc(false);
                HFI hfi = HFI.this;
                if (hfi.JXf.JXf) {
                    hfi.ZAy(true, 4);
                } else {
                    hfi.NK();
                }
                hjQ hjq = HFI.this.JXf.ed;
                if (hjq != null && hjq.AM() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = HFI.this.JXf;
                    if (zAy2.hjQ != null && (pcVarZAy = zAy2.ed.AM().ZAy()) != null) {
                        pcVarZAy.HFI(HFI.this.JXf.hjQ.QgL());
                        pcVarZAy.ys(HFI.this.JXf.hjQ.QgL());
                    }
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(HFI.this.JXf.ed, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                HFI.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                HFI.this.ZAy(str);
            }
        });
    }

    private boolean ZAy(hjQ hjq) {
        return hjq == null || hjq.zy() == 100.0f;
    }

    private boolean ed(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        return uLe.pc().blP(String.valueOf(this.JXf.HFI));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys(int i7) {
        int iDr = this.JXf.ed.Dr();
        if (!uLe.pc().ys(String.valueOf(this.JXf.HFI)) || (!hjQ.ys(this.JXf.ed) && !this.JXf.JXf)) {
            if (i7 >= iDr) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
                if (!zAy.gon) {
                    zAy.ZAy(true);
                }
                ed();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.JXf;
        if (!zAy2.gon) {
            zAy2.ZAy(true);
        }
        if (i7 <= iDr) {
            HFI(iDr - i7);
            this.JXf.SEt.ys(false);
        } else {
            ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        zAy.yZ = !zAy.yZ;
        cMH cmh = zAy.Vgq;
        if (cmh != null && cmh.ZAy() != null) {
            this.JXf.Vgq.ZAy().setSoundMute(this.JXf.yZ);
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = ((ZAy) this).ed;
        if (edVar != null && edVar.pc() != null) {
            ((ZAy) this).ed.pc().ZAy(this.JXf.yZ);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.JXf;
        zAy2.hjQ.ZAy(zAy2.yZ, str);
        if (!Ztl.YF(this.JXf.ed) || this.JXf.cMH.get()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.JXf;
            zAy3.ms.ys(zAy3.yZ);
            hjQ hjq = this.JXf.ed;
            if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.JXf;
            if (zAy4.yZ) {
                pcVarZAy.CjQ(zAy4.hjQ.QgL());
            } else {
                pcVarZAy.JEb(zAy4.hjQ.QgL());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ZAy(long r10, boolean r12) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.HFI.ZAy(long, boolean):boolean");
    }
}
