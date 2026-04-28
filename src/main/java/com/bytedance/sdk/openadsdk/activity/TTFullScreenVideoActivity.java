package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.core.Vgq;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.bzE;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.ZAy.JXf.ed bzE;
    private boolean GEA;
    private com.bytedance.sdk.openadsdk.ZAy.JXf.ed TH;

    /* JADX INFO: Access modifiers changed from: private */
    public void Vgq() {
        VN.ZAy("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.TH;
        if (edVar != null) {
            edVar.onAdClicked();
        }
    }

    private void uH() {
        if (this.qQ) {
            return;
        }
        this.qQ = true;
        VN.ZAy("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.TH;
        if (edVar != null) {
            edVar.ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void HFI() {
        Vgq();
        this.ed.ed.RQ();
        this.ed.ed.JXf(true);
        if (hjQ.ys(this.ed.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
            hjQ hjq = zAy.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, zAy.ys, hjq.Hgo());
        }
    }

    public void JXf(int i7) {
        int iDr = this.ed.ed.Dr();
        if (!uLe.pc().ys(String.valueOf(this.ed.HFI)) || (!hjQ.ys(this.ed.ed) && !this.ed.JXf)) {
            if (i7 >= iDr) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
                if (!zAy.gon) {
                    zAy.ZAy(true);
                }
                pc();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
        if (!zAy2.gon) {
            zAy2.ZAy(true);
        }
        if (i7 > iDr) {
            pc();
        } else {
            pc(iDr - i7);
            this.ed.SEt.ys(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void QgL() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar = this.TH;
            if (edVar != null) {
                edVar.ZAy();
            }
        }
        if (ycf()) {
            this.ed.Vgq.QgL();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void YF() {
        com.bytedance.sdk.openadsdk.component.reward.view.pc pcVarZAy;
        super.YF();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (pcVarZAy = zAy.Vgq.ZAy()) == null) {
            return;
        }
        pcVarZAy.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.ys
            public void ZAy() {
                TTFullScreenVideoActivity.this.Vgq();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void blP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
        if (this.ed.ed.zy() != 100.0f) {
            this.GEA = true;
        }
        Vgq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
    }

    public void finalize() throws Throwable {
        super.finalize();
        bzE = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.ed != null) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("videoForceBreak", this.ed.ed);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
            zAy.zJF.ZAy(zAy.mtK);
        }
        try {
            uH();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean hjQ() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void lw() {
        final View viewCMH = this.ed.OB.cMH();
        if (viewCMH != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTFullScreenVideoActivity.this.ed.ms.Vgq() && TTFullScreenVideoActivity.this.ed.cMH.get()) {
                        boolean zTH = TTFullScreenVideoActivity.this.ed.uBq.TH();
                        TTFullScreenVideoActivity.this.ed.ms.HFI(zTH);
                        TTFullScreenVideoActivity.this.ed.OB.HFI(8);
                        View view2 = viewCMH;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.ys.pc) {
                            ((com.bytedance.sdk.openadsdk.core.ys.pc) view2).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(TTFullScreenVideoActivity.this.ed.bE, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.ed.Bc.sendEmptyMessageDelayed(600, 5000L);
                        if (!hjQ.JXf(TTFullScreenVideoActivity.this.ed.ed)) {
                            return;
                        }
                        if (hjQ.JXf(TTFullScreenVideoActivity.this.ed.ed) && zTH) {
                            return;
                        }
                    }
                    TTFullScreenVideoActivity.this.ed.ms.uH();
                    TTFullScreenVideoActivity.this.ed.uBq.par();
                    TTFullScreenVideoActivity.this.ed.Ztl.HFI();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewCMH.setOnClickListener(onClickListener);
            viewCMH.setTag(viewCMH.getId(), onClickListener);
        }
        this.ed.SEt.ZAy(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                View view2 = viewCMH;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                com.bytedance.sdk.openadsdk.component.reward.view.pc pcVarZAy2;
                if (Ztl.HFI(TTFullScreenVideoActivity.this.ed.ed) || (Ztl.ys(TTFullScreenVideoActivity.this.ed.ed) && TTFullScreenVideoActivity.this.ed.zJF.CjQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ.ed))) {
                    if (Ztl.cMH(TTFullScreenVideoActivity.this.ed.ed)) {
                        TTFullScreenVideoActivity.this.ed.zJF.uLe();
                        return;
                    }
                    View view2 = viewCMH;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (Ztl.CjQ(TTFullScreenVideoActivity.this.ed.ed) && (Ztl.uLe(TTFullScreenVideoActivity.this.ed.ed) || TTFullScreenVideoActivity.this.ed.cMH.get())) {
                    if (TTFullScreenVideoActivity.this.ed.zJF.ZAy()) {
                        TTFullScreenVideoActivity.this.ed.zJF.ZAy(5);
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.ed.ms.CjQ();
                        return;
                    }
                }
                if (Ztl.uLe(TTFullScreenVideoActivity.this.ed.ed) || (com.bytedance.sdk.openadsdk.core.model.VN.ZAy(TTFullScreenVideoActivity.this.ed.ed) && !TTFullScreenVideoActivity.this.ed.NJ.get())) {
                    if (!Ztl.CjQ(TTFullScreenVideoActivity.this.ed.ed) && TTFullScreenVideoActivity.this.ed.zJF.ZAy()) {
                        TTFullScreenVideoActivity.this.ed.zJF.ZAy(4);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                GEA.ZAy zAy = new GEA.ZAy();
                zAy.ed(TTFullScreenVideoActivity.this.ed.hjQ.QgL());
                zAy.pc(TTFullScreenVideoActivity.this.ed.hjQ.zJF());
                zAy.JXf(TTFullScreenVideoActivity.this.ed.hjQ.NJ());
                zAy.JXf(3);
                zAy.pc(TTFullScreenVideoActivity.this.ed.hjQ.ycf());
                zAy.ZAy(TTFullScreenVideoActivity.this.ed.hjQ.ed());
                com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(TTFullScreenVideoActivity.this.ed.hjQ.CjQ(), zAy, TTFullScreenVideoActivity.this.ed.hjQ.ys());
                Vgq.JXf(TTFullScreenVideoActivity.this.ed.HFI);
                TTFullScreenVideoActivity.this.ed.hjQ.ZAy("skip", false);
                TTFullScreenVideoActivity.this.ed.SEt.pc(false);
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = TTFullScreenVideoActivity.this.ed;
                if (!zAy2.JXf || (com.bytedance.sdk.openadsdk.core.model.VN.JXf(zAy2.ed) && (pcVarZAy2 = TTFullScreenVideoActivity.this.ed.Vgq.ZAy()) != null && pcVarZAy2.f18449pc == 0)) {
                    TTFullScreenVideoActivity.this.finish();
                } else {
                    TTFullScreenVideoActivity.this.ZAy(true, 4);
                }
                hjQ hjq = TTFullScreenVideoActivity.this.ed.ed;
                if (hjq != null && (pcVarAM = hjq.AM()) != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    pcVarZAy.HFI(TTFullScreenVideoActivity.this.ed.hjQ.QgL());
                    pcVarZAy.ys(TTFullScreenVideoActivity.this.ed.hjQ.QgL());
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(TTFullScreenVideoActivity.this.ed.ed, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.ed.RMZ.ZAy(tTFullScreenVideoActivity.JXf);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.ed.yZ = !r0.yZ;
                com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = tTFullScreenVideoActivity.JXf;
                if (edVar != null && edVar.pc() != null) {
                    TTFullScreenVideoActivity.this.JXf.pc().ZAy(TTFullScreenVideoActivity.this.ed.yZ);
                }
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = TTFullScreenVideoActivity.this.ed;
                zAy.hjQ.ZAy(zAy.yZ, str);
                if (!Ztl.YF(TTFullScreenVideoActivity.this.ed.ed) || TTFullScreenVideoActivity.this.ed.cMH.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = TTFullScreenVideoActivity.this.ed;
                    zAy2.ms.ys(zAy2.yZ);
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTFullScreenVideoActivity.this.ed;
                    zAy3.zJF.HFI(zAy3.yZ);
                    hjQ hjq = TTFullScreenVideoActivity.this.ed.ed;
                    if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = TTFullScreenVideoActivity.this.ed;
                    if (zAy4.yZ) {
                        pcVarZAy.CjQ(zAy4.hjQ.QgL());
                    } else {
                        pcVarZAy.JEb(zAy4.hjQ.QgL());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || hjQ.ys(zAy.ed)) {
            return;
        }
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = this.ed.ed.JA();
        if (edVarJA == null) {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed();
            edVar.ZAy(10.0d);
            this.ed.ed.ZAy(edVar);
        } else if (edVarJA.HFI() <= 0.0d) {
            edVarJA.ZAy(10.0d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        uH();
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("recycleRes");
        }
        this.TH = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bzE = this.TH;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || !ed(zAy.ed) || ZAy(this.ed.ed)) {
            return;
        }
        if (this.GEA) {
            this.GEA = false;
            finish();
        } else if (this.ed.ms.uBq()) {
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pc() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.ed
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r0.ed
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.hjQ.ys(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.ed
            boolean r2 = r0.JXf
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            java.lang.String r2 = "X"
            r0.ZAy(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.ZAy(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.TH r0 = r0.SEt
            r1 = 1
            r0.ys(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.pc():void");
    }

    private boolean ed(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        return uLe.pc().blP(String.valueOf(this.ed.HFI));
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(String str, JSONObject jSONObject) {
    }

    private void ZAy(final String str) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.ed(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.ed.Zv, str);
                } catch (Throwable th) {
                    VN.JXf("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private void pc(int i7) {
        this.ed.SEt.ZAy(null, String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(uLe.ZAy(), "tt_skip_ad_time_text"), Integer.valueOf(i7)));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ZAy(Intent intent) {
        super.ZAy(intent);
        this.ed.mtK = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            this.TH = uH.ZAy().JXf();
        }
        if (this.TH != null || bundle == null) {
            return;
        }
        this.TH = bzE;
        bzE = null;
    }

    public boolean ZAy(long j, boolean z3) {
        com.bytedance.sdk.openadsdk.pc.qQ qQVar = new com.bytedance.sdk.openadsdk.pc.qQ();
        qQVar.ZAy(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar != null && (edVar instanceof com.bytedance.sdk.openadsdk.component.reward.ed.CjQ)) {
            this.ed.hjQ.ZAy(((com.bytedance.sdk.openadsdk.component.reward.ed.CjQ) edVar).lU(), qQVar);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
            zAy.hjQ.ZAy(zAy.OB.HFI(), qQVar);
        }
        JXf.ZAy zAy2 = new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean ZAy;

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, int i7) {
                bzE bze;
                if (this.ZAy) {
                    return;
                }
                this.ZAy = true;
                TTFullScreenVideoActivity.this.f18347pc.removeMessages(300);
                TTFullScreenVideoActivity.this.nZD();
                TTFullScreenVideoActivity.this.ed.hjQ.ZAy(j9, j9);
                TTFullScreenVideoActivity.this.ed.blP.set(true);
                if (TTFullScreenVideoActivity.this.ed.ed.iXK() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTFullScreenVideoActivity.this.ed;
                    if (zAy3.JXf) {
                        zAy3.ycf.JXf().JXf(TTFullScreenVideoActivity.this.ed.ed);
                        com.bytedance.sdk.openadsdk.utils.GEA.ed();
                    }
                }
                if (TTFullScreenVideoActivity.this.ed.ed.kKJ()) {
                    TTFullScreenVideoActivity.this.ed.ed.bE(1);
                    TTFullScreenVideoActivity.this.ed.OB.uLe();
                }
                if (TTFullScreenVideoActivity.this.ed.ed.iXK() == 21 && !TTFullScreenVideoActivity.this.ed.ed.bzE()) {
                    TTFullScreenVideoActivity.this.ed.ed.pc(true);
                    TTFullScreenVideoActivity.this.ed.OB.uLe();
                }
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.par && tTFullScreenVideoActivity.ed.Vgq.par()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = TTFullScreenVideoActivity.this.ed;
                if (!zAy4.JXf) {
                    if (zAy4.ed.XC()) {
                        TTFullScreenVideoActivity.this.ed.SEt.JXf();
                        return;
                    }
                    if (!hjQ.ys(TTFullScreenVideoActivity.this.ed.ed)) {
                        TTFullScreenVideoActivity.this.ed.hjQ.ZAy("skip", true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (zAy4.ed.XC()) {
                    TTFullScreenVideoActivity.this.ed.SEt.JXf();
                    return;
                }
                TTFullScreenVideoActivity.this.ZAy(false, 5);
                if (com.bytedance.sdk.openadsdk.core.model.VN.ed(TTFullScreenVideoActivity.this.ed.ed) && (bze = TTFullScreenVideoActivity.this.ed.th) != null) {
                    bze.ZAy(0L);
                }
                if (hjQ.ys(TTFullScreenVideoActivity.this.ed.ed)) {
                    return;
                }
                TTFullScreenVideoActivity.this.ed.hjQ.ZAy("skip", true);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ed(long j9, int i7) {
                TTFullScreenVideoActivity.this.f18347pc.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.VN vn = TTFullScreenVideoActivity.this.ed.OB.GEA;
                if (vn != null) {
                    vn.cMH();
                }
                if (TTFullScreenVideoActivity.this.ed.hjQ.HFI()) {
                    TTFullScreenVideoActivity.this.VN();
                    return;
                }
                TTFullScreenVideoActivity.this.ed.hjQ.blP();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (!tTFullScreenVideoActivity.ed.JXf) {
                    tTFullScreenVideoActivity.finish();
                    return;
                }
                tTFullScreenVideoActivity.ZAy(false, true, 3);
                NJ nj = TTFullScreenVideoActivity.this.ed.hjQ;
                nj.ZAy(!nj.SEt() ? 1 : 0, 2);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy() {
                TTFullScreenVideoActivity.this.f18347pc.removeMessages(300);
                TTFullScreenVideoActivity.this.nZD();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = tTFullScreenVideoActivity.ed;
                if (zAy3.JXf) {
                    NJ nj = zAy3.hjQ;
                    nj.ZAy(!nj.SEt() ? 1 : 0, !TTFullScreenVideoActivity.this.ed.hjQ.SEt() ? 1 : 0);
                    TTFullScreenVideoActivity.this.ZAy(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                TTFullScreenVideoActivity.this.ed.hjQ.blP();
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, long j10) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTFullScreenVideoActivity.this.ed;
                if (!zAy3.RW && zAy3.hjQ.HFI()) {
                    TTFullScreenVideoActivity.this.ed.hjQ.nZD();
                }
                if (TTFullScreenVideoActivity.this.ed.cMH.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.f18347pc.removeMessages(300);
                if (j9 != TTFullScreenVideoActivity.this.ed.hjQ.TH()) {
                    TTFullScreenVideoActivity.this.nZD();
                }
                TTFullScreenVideoActivity.this.ed.hjQ.ZAy(j9, j10);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j11 = j9 / 1000;
                tTFullScreenVideoActivity.HFI = (int) (tTFullScreenVideoActivity.ed.hjQ.Dvk() - j11);
                int i7 = (int) j11;
                if ((TTFullScreenVideoActivity.this.ed.VN.get() || TTFullScreenVideoActivity.this.ed.par.get()) && TTFullScreenVideoActivity.this.ed.hjQ.HFI()) {
                    TTFullScreenVideoActivity.this.ed.hjQ.nZD();
                }
                TTFullScreenVideoActivity.this.JXf(i7);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i9 = tTFullScreenVideoActivity2.HFI;
                if (i9 >= 0) {
                    tTFullScreenVideoActivity2.ed.SEt.ZAy(String.valueOf(i9), null);
                }
            }
        };
        this.ed.hjQ.ZAy(zAy2);
        com.bytedance.sdk.openadsdk.core.model.VN vn = this.ed.OB.GEA;
        if (vn != null) {
            vn.ZAy(zAy2);
        }
        return this.ed.hjQ.ZAy(j, z3, null, this.JXf);
    }

    private boolean ZAy(hjQ hjq) {
        return hjq == null || hjq.zy() == 100.0f;
    }
}
