package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.component.reward.par;
import com.bytedance.sdk.openadsdk.core.hjQ;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ed;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.GEA;
import com.bytedance.sdk.openadsdk.utils.bzE;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String NJ;
    private static String VN;
    private static String YF;
    private static String blP;
    private static com.bytedance.sdk.openadsdk.ZAy.ys.ZAy hjQ;
    private static String uLe;
    protected com.bytedance.sdk.openadsdk.ZAy.ys.ZAy GEA;
    protected int TH;
    private boolean Vgq;
    protected int bzE;
    private String lw;
    private String nZD;
    private final AtomicBoolean ycf = new AtomicBoolean(false);
    private int zJF = -1;

    private JSONObject RMZ() {
        JSONObject jSONObject = new JSONObject();
        int iVgq = (int) this.ed.hjQ.Vgq();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.ed.ed.gon());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.ed.ed.mtK());
            jSONObject.put("network", YF.JXf(getApplicationContext()));
            jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, BuildConfig.VERSION_NAME);
            int iOcr = this.ed.ed.ocr();
            String strPc = "unKnow";
            if (iOcr == 2) {
                strPc = pOH.ed();
            } else if (iOcr == 1) {
                strPc = pOH.pc();
            }
            jSONObject.put("user_agent", strPc);
            JSONObject jSONObjectDte = this.ed.ed.Dte();
            jSONObjectDte.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, jSONObjectDte);
            jSONObject.put("media_extra", this.nZD);
            jSONObject.put("video_duration", this.ed.ed.JA().HFI());
            jSONObject.put("play_start_ts", this.TH);
            jSONObject.put("play_end_ts", this.bzE);
            jSONObject.put("duration", iVgq);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, this.lw);
            jSONObject.put("trans_id", zJF.ZAy().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            VN.ZAy("TTAD.RVA", "", th);
            return null;
        }
    }

    private void gp() {
        par parVar;
        if (this.qQ) {
            return;
        }
        this.qQ = true;
        VN.ZAy("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy != null && (parVar = zAy.TGa) != null) {
            parVar.pc();
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy2 = this.GEA;
        if (zAy2 != null) {
            zAy2.ed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lU() {
        VN.ZAy("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.GEA;
        if (zAy != null) {
            zAy.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void uH() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.uH():void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void HFI() {
        lU();
        this.ed.ed.RQ();
        this.ed.ed.JXf(true);
        if (hjQ.ys(this.ed.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
            hjQ hjq = zAy.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, zAy.ys, hjq.Hgo());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void QgL() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = this.GEA;
            if (zAy != null) {
                zAy.ZAy();
            }
        }
        if (ycf()) {
            this.ed.Vgq.QgL();
        }
    }

    public void Vgq() {
        JXf(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void YF() {
        com.bytedance.sdk.openadsdk.component.reward.view.pc pcVarZAy;
        super.YF();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (pcVarZAy = zAy.Vgq.ZAy()) == null) {
            return;
        }
        pcVarZAy.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.ys
            public void ZAy() {
                TTRewardVideoActivity.this.lU();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(String str, JSONObject jSONObject) {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void blP() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.HFI r0 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.ed
            int r1 = r1.HFI
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.ed r0 = r0.zJF(r1)
            int r0 = r0.HFI
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.ed
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r1.ed
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.Ztl.YF(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L39
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            double r4 = r1.Dvk()
            int r1 = r8.HFI
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L36
            goto L37
        L36:
            r2 = r3
        L37:
            r3 = r2
            goto L8a
        L39:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.ed
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r1.ed
            int r1 = r1.QTp()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ r4 = r4.zJF
            float r4 = r4.ed()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L58
            r0 = r2
            goto L59
        L58:
            r0 = r3
        L59:
            com.bytedance.sdk.openadsdk.core.settings.HFI r1 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.ed
            int r4 = r4.HFI
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.ZAy(r4)
            if (r1 != 0) goto L87
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe r1 = r1.ms
            com.bytedance.sdk.openadsdk.core.ms r1 = r1.QgL()
            boolean r1 = r1.HFI()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ r4 = r4.zJF
            boolean r4 = r4.JXf()
            if (r4 == 0) goto L82
            r1 = r2
        L82:
            if (r0 == 0) goto L36
            if (r1 == 0) goto L36
            goto L37
        L87:
            if (r1 != r2) goto L8a
            r3 = r0
        L8a:
            if (r3 == 0) goto L8f
            r8.Vgq()
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.blP():void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
        lU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
        JXf(2);
    }

    public void finalize() throws Throwable {
        super.finalize();
        hjQ = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.ed != null) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("videoForceBreak", this.ed.ed);
        }
        gp();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean hjQ() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void lw() {
        final View viewCMH = this.ed.OB.cMH();
        if (viewCMH != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTRewardVideoActivity.this.ed.ms.Vgq() && TTRewardVideoActivity.this.ed.cMH.get()) {
                        boolean zTH = TTRewardVideoActivity.this.ed.uBq.TH();
                        TTRewardVideoActivity.this.ed.ms.HFI(zTH);
                        TTRewardVideoActivity.this.ed.OB.HFI(8);
                        View view2 = viewCMH;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.ys.pc) {
                            ((com.bytedance.sdk.openadsdk.core.ys.pc) view2).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(TTRewardVideoActivity.this.ed.bE, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.ed.Bc.sendEmptyMessageDelayed(600, 5000L);
                        if (!hjQ.JXf(TTRewardVideoActivity.this.ed.ed)) {
                            return;
                        }
                        if (hjQ.JXf(TTRewardVideoActivity.this.ed.ed) && zTH) {
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.ed.ms.uH();
                    TTRewardVideoActivity.this.ed.uBq.par();
                    TTRewardVideoActivity.this.ed.Ztl.HFI();
                    if (Ztl.pc(TTRewardVideoActivity.this.ed.ed)) {
                        TTRewardVideoActivity.this.ZAy(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewCMH.setOnClickListener(onClickListener);
            viewCMH.setTag(viewCMH.getId(), onClickListener);
        }
        this.ed.SEt.ZAy(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                View view2 = viewCMH;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.ZAy(Ztl.JXf(tTRewardVideoActivity.ed.ed), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.ed.RMZ.ZAy(tTRewardVideoActivity.JXf);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = TTRewardVideoActivity.this.JXf;
                if (edVar != null && edVar.pc() != null) {
                    TTRewardVideoActivity.this.JXf.pc().ZAy(TTRewardVideoActivity.this.ed.yZ);
                }
                TTRewardVideoActivity.this.ed.yZ = !r3.yZ;
                StringBuilder sb2 = new StringBuilder("will set is Mute ");
                sb2.append(TTRewardVideoActivity.this.ed.yZ);
                sb2.append(" mLastVolume=");
                sb2.append(TTRewardVideoActivity.this.ed.gp.ZAy());
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = TTRewardVideoActivity.this.ed;
                zAy.hjQ.ZAy(zAy.yZ, str);
                if (!Ztl.YF(TTRewardVideoActivity.this.ed.ed) || TTRewardVideoActivity.this.ed.cMH.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = TTRewardVideoActivity.this.ed;
                    zAy2.ms.ys(zAy2.yZ);
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTRewardVideoActivity.this.ed;
                    zAy3.zJF.HFI(zAy3.yZ);
                    hjQ hjq = TTRewardVideoActivity.this.ed.ed;
                    if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = TTRewardVideoActivity.this.ed;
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
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        hjQ hjq;
        super.onCreate(bundle);
        try {
            if (NJ == null) {
                NJ = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_reward_msg");
                uLe = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_msgPlayable");
                YF = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_negtiveBtnBtnText");
                blP = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_postiveBtnText");
                VN = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            VN.JXf("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (zAy = this.ed) == null || (hjq = zAy.ed) == null || !hjq.SEt()) {
            return;
        }
        this.ycf.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        gp();
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("recycleRes");
        }
        this.GEA = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        par parVar;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (parVar = zAy.TGa) == null) {
            return;
        }
        parVar.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        par parVar;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (parVar = zAy.TGa) == null) {
            return;
        }
        parVar.ed();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        if (bundle == null) {
            bundle = new Bundle();
        }
        hjQ = this.GEA;
        if (this.ycf.get() && (zAy = this.ed) != null) {
            zAy.ed.uBq();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
        Vgq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void JXf() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        super.JXf();
        if (this.ycf.get() || (zAy = this.ed) == null) {
            return;
        }
        zAy.TGa = new par(new par.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.par.ZAy
            public void ZAy() {
                if (TTRewardVideoActivity.this.ycf.get() || TTRewardVideoActivity.this.Vgq) {
                    return;
                }
                TTRewardVideoActivity.this.JXf(1);
            }
        });
    }

    public void ed(long j, long j9) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        boolean z3 = false;
        if (zAy != null) {
            if (zAy.ed.Ka() >= 0 && this.ed.ed.Yb() >= 0) {
                z3 = true;
            }
            if (z3) {
                j9 = this.ed.ed.Yb();
            }
        }
        long j10 = (((long) this.ed.uk) * 1000) + j;
        if (z3) {
            ZAy(j10, j9);
            return;
        }
        if (this.zJF == -1) {
            this.zJF = uLe.pc().zJF(String.valueOf(this.ed.HFI)).HFI;
        }
        if (j9 <= 0) {
            return;
        }
        if (j9 >= 30000 && j10 >= 27000) {
            Vgq();
        } else if ((j10 * 100) / j9 >= this.zJF) {
            Vgq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void pc() {
        this.ed.SEt.ZAy(null, TTAdDislikeToast.getSkipText());
        this.ed.SEt.ys(true);
    }

    public void JXf(final int i7) {
        if (this.ycf.get() || this.Vgq) {
            return;
        }
        this.ycf.set(true);
        par parVar = this.ed.TGa;
        if (parVar != null) {
            parVar.JXf();
        }
        if (uLe.pc().GEA(String.valueOf(this.ed.HFI))) {
            ZAy(true, this.ed.ed.mtK(), this.ed.ed.gon(), 0, "", i7);
        } else {
            uLe.JXf().ZAy(RMZ(), new lw.ed() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.9
                @Override // com.bytedance.sdk.openadsdk.core.lw.ed
                public void ZAy(int i9, String str) {
                    TTRewardVideoActivity.this.ZAy(false, 0, "", i9, str, i7);
                }

                @Override // com.bytedance.sdk.openadsdk.core.lw.ed
                public void ZAy(hjQ.ed edVar) {
                    boolean z3 = edVar.ed;
                    TTRewardVideoActivity.this.ZAy(edVar.ed, edVar.JXf.ZAy(), edVar.JXf.ed(), 0, "", i7);
                }
            });
        }
    }

    public void ZAy(String str) {
        ZAy(str, false, 0, "", 0, "");
    }

    private void ZAy(final String str, final boolean z3, final int i7, final String str2, final int i9, final String str3) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.ed(0).executeRewardVideoCallback(TTRewardVideoActivity.this.ed.Zv, str, z3, i7, str2, i9, str3);
                } catch (Throwable th) {
                    VN.JXf("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            this.GEA = uH.ZAy().ed();
        }
        if (this.GEA != null || bundle == null) {
            return;
        }
        this.GEA = hjQ;
        hjQ = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
        if (z3) {
            Vgq();
            return;
        }
        if ((1.0d - (((double) this.HFI) / this.ed.hjQ.Dvk())) * 100.0d >= uLe.pc().zJF(String.valueOf(this.ed.HFI)).HFI) {
            Vgq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final boolean z3, boolean z7) {
        if (!z7 && this.Vgq && this.ed.cMH.get()) {
            if (Ztl.CjQ(this.ed.ed)) {
                this.ed.ms.CjQ();
                return;
            } else if (Ztl.cMH(this.ed.ed)) {
                this.ed.zJF.uLe();
                return;
            }
        }
        if (!uLe.pc().qQ(String.valueOf(this.ed.HFI))) {
            if (!z7 && this.ed.cMH.get()) {
                if (Ztl.CjQ(this.ed.ed)) {
                    this.ed.ms.CjQ();
                    return;
                } else if (Ztl.cMH(this.ed.ed)) {
                    this.ed.zJF.uLe();
                    return;
                }
            }
            if (z3) {
                finish();
                return;
            } else {
                uH();
                return;
            }
        }
        if (this.ycf.get()) {
            if (this.ed.cMH.get()) {
                if (Ztl.CjQ(this.ed.ed)) {
                    this.ed.ms.CjQ();
                    return;
                } else if (Ztl.cMH(this.ed.ed)) {
                    this.ed.zJF.uLe();
                    return;
                }
            }
            if (z3) {
                finish();
                return;
            } else {
                uH();
                return;
            }
        }
        if (Ztl.CjQ(this.ed.ed) && this.ed.ms.par().getVisibility() == 0) {
            this.ed.ms.CjQ();
            return;
        }
        if (Ztl.cMH(this.ed.ed) && this.ed.ms.cMH().getVisibility() == 0) {
            this.ed.zJF.uLe();
            return;
        }
        this.ed.VN.set(true);
        this.ed.hjQ.nZD();
        if (z3) {
            this.ed.zJF.bzE();
        }
        final com.bytedance.sdk.openadsdk.core.widget.ed edVar = new com.bytedance.sdk.openadsdk.core.widget.ed(this);
        this.JXf.TH = edVar;
        if (z3) {
            edVar.ZAy(uLe).ed(VN).JXf(YF);
        } else {
            edVar.ZAy(NJ).ed(blP).JXf(YF);
        }
        this.JXf.TH.ZAy(new ed.InterfaceC0140ed() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ZAy() {
                TTRewardVideoActivity.this.ed.hjQ.VN();
                if (z3) {
                    TTRewardVideoActivity.this.ed.zJF.ys(1000);
                }
                edVar.dismiss();
                TTRewardVideoActivity.this.ed.VN.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ed() {
                edVar.dismiss();
                TTRewardVideoActivity.this.Vgq = true;
                TTRewardVideoActivity.this.ed.VN.set(false);
                TTRewardVideoActivity.this.ed.zJF.HFI(Integer.MAX_VALUE);
                if (z3) {
                    if (Ztl.uLe(TTRewardVideoActivity.this.ed.ed)) {
                        if (Ztl.CjQ(TTRewardVideoActivity.this.ed.ed)) {
                            if (TTRewardVideoActivity.this.ed.zJF.ZAy()) {
                                TTRewardVideoActivity.this.ed.zJF.ZAy(5);
                                return;
                            } else {
                                TTRewardVideoActivity.this.ed.ms.CjQ();
                                return;
                            }
                        }
                        TTRewardVideoActivity.this.ed.Ztl.HFI();
                        if (TTRewardVideoActivity.this.ed.zJF.ZAy()) {
                            TTRewardVideoActivity.this.ed.zJF.ZAy(4);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                    if (Ztl.HFI(TTRewardVideoActivity.this.ed.ed)) {
                        if (Ztl.cMH(TTRewardVideoActivity.this.ed.ed)) {
                            TTRewardVideoActivity.this.ed.zJF.uLe();
                            return;
                        } else {
                            TTRewardVideoActivity.this.ed.Ztl.HFI();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                }
                TTRewardVideoActivity.this.uH();
            }
        }).show();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ZAy(Intent intent) {
        super.ZAy(intent);
        this.nZD = intent.getStringExtra("media_extra");
        this.lw = intent.getStringExtra(TTVideoEngineInterface.PLAY_API_KEY_USERID);
    }

    public boolean ZAy(long j, boolean z3) {
        com.bytedance.sdk.openadsdk.pc.qQ qQVar = new com.bytedance.sdk.openadsdk.pc.qQ();
        qQVar.ZAy(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        zAy.hjQ.ZAy(zAy.OB.HFI(), qQVar);
        JXf.ZAy zAy2 = new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            boolean ZAy;

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, int i7) {
                bzE bze;
                if (this.ZAy) {
                    return;
                }
                this.ZAy = true;
                TTRewardVideoActivity.this.f18347pc.removeMessages(300);
                TTRewardVideoActivity.this.nZD();
                TTRewardVideoActivity.this.Vgq();
                TTRewardVideoActivity.this.ed.hjQ.ZAy(j9, j9);
                TTRewardVideoActivity.this.ed.blP.set(true);
                if (TTRewardVideoActivity.this.ed.ed.iXK() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTRewardVideoActivity.this.ed;
                    if (zAy3.JXf) {
                        zAy3.ycf.JXf().JXf(TTRewardVideoActivity.this.ed.ed);
                        GEA.ed();
                    }
                }
                if (TTRewardVideoActivity.this.ed.ed.kKJ()) {
                    TTRewardVideoActivity.this.ed.ed.bE(1);
                    TTRewardVideoActivity.this.ed.OB.uLe();
                }
                if (TTRewardVideoActivity.this.ed.ed.iXK() == 21 && !TTRewardVideoActivity.this.ed.ed.bzE()) {
                    TTRewardVideoActivity.this.ed.ed.pc(true);
                    TTRewardVideoActivity.this.ed.OB.uLe();
                }
                TTRewardVideoActivity.this.bzE = (int) (System.currentTimeMillis() / 1000);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.par && tTRewardVideoActivity.ed.Vgq.par()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.VN.pc(TTRewardVideoActivity.this.ed.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ed(TTRewardVideoActivity.this.ed.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ys(TTRewardVideoActivity.this.ed.ed)) {
                    TTRewardVideoActivity.this.ZAy(false, 5);
                    if (!com.bytedance.sdk.openadsdk.core.model.VN.ed(TTRewardVideoActivity.this.ed.ed) || (bze = TTRewardVideoActivity.this.ed.th) == null) {
                        return;
                    }
                    bze.ZAy(0L);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.VN.ZAy(TTRewardVideoActivity.this.ed.ed) && !TTRewardVideoActivity.this.ed.NJ.get()) {
                    TTRewardVideoActivity.this.ed.ZAy(true);
                    TTRewardVideoActivity.this.ed.SEt.ys(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = TTRewardVideoActivity.this.ed;
                if (!zAy4.JXf) {
                    if (zAy4.ed.XC()) {
                        TTRewardVideoActivity.this.ed.SEt.JXf();
                        return;
                    }
                    if (!com.bytedance.sdk.openadsdk.core.model.hjQ.ys(TTRewardVideoActivity.this.ed.ed)) {
                        TTRewardVideoActivity.this.ed.hjQ.ZAy("skip", true);
                    }
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                if (zAy4.ed.XC()) {
                    TTRewardVideoActivity.this.ed.SEt.JXf();
                    return;
                }
                TTRewardVideoActivity.this.ZAy(false, 5);
                if (com.bytedance.sdk.openadsdk.core.model.hjQ.ys(TTRewardVideoActivity.this.ed.ed)) {
                    return;
                }
                TTRewardVideoActivity.this.ed.hjQ.ZAy("skip", true);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ed(long j9, int i7) {
                TTRewardVideoActivity.this.f18347pc.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.VN vn = TTRewardVideoActivity.this.ed.OB.GEA;
                if (vn != null) {
                    vn.cMH();
                }
                if (TTRewardVideoActivity.this.ed.hjQ.HFI()) {
                    TTRewardVideoActivity.this.VN();
                    return;
                }
                TTRewardVideoActivity.this.ed.hjQ.blP();
                TTRewardVideoActivity.this.Vgq();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = tTRewardVideoActivity.ed;
                if (!zAy3.JXf) {
                    tTRewardVideoActivity.finish();
                    return;
                }
                NJ nj = zAy3.hjQ;
                nj.ZAy(!nj.SEt() ? 1 : 0, 2);
                TTRewardVideoActivity.this.ZAy(false, true, 3);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy() {
                TTRewardVideoActivity.this.f18347pc.removeMessages(300);
                TTRewardVideoActivity.this.nZD();
                TTRewardVideoActivity.this.Vgq();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = tTRewardVideoActivity.ed;
                if (zAy3.JXf) {
                    NJ nj = zAy3.hjQ;
                    nj.ZAy(!nj.SEt() ? 1 : 0, !TTRewardVideoActivity.this.ed.hjQ.SEt() ? 1 : 0);
                    TTRewardVideoActivity.this.ZAy(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                TTRewardVideoActivity.this.ed.hjQ.blP();
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, long j10) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTRewardVideoActivity.this.ed;
                if (!zAy3.RW && zAy3.hjQ.HFI()) {
                    TTRewardVideoActivity.this.ed.hjQ.nZD();
                }
                if (TTRewardVideoActivity.this.ed.cMH.get()) {
                    return;
                }
                TTRewardVideoActivity.this.f18347pc.removeMessages(300);
                if (j9 != TTRewardVideoActivity.this.ed.hjQ.TH()) {
                    TTRewardVideoActivity.this.nZD();
                }
                TTRewardVideoActivity.this.ed.hjQ.ZAy(j9, j10);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j11 = j9 / 1000;
                double d9 = j11;
                tTRewardVideoActivity.HFI = (int) (tTRewardVideoActivity.ed.hjQ.Dvk() - d9);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i7 = tTRewardVideoActivity2.HFI;
                if (i7 >= 0) {
                    tTRewardVideoActivity2.ed.SEt.ZAy(String.valueOf(i7), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                tTRewardVideoActivity3.HFI = (int) (tTRewardVideoActivity3.ed.hjQ.Dvk() - d9);
                int i9 = (int) j11;
                int iTkq = TTRewardVideoActivity.this.ed.ed.Tkq();
                boolean z7 = iTkq >= 0;
                if ((TTRewardVideoActivity.this.ed.VN.get() || TTRewardVideoActivity.this.ed.par.get()) && TTRewardVideoActivity.this.ed.hjQ.HFI()) {
                    TTRewardVideoActivity.this.ed.hjQ.nZD();
                }
                TTRewardVideoActivity.this.ed.OB.ys(i9);
                TTRewardVideoActivity.this.ed(j9, j10);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity4.HFI > 0) {
                    tTRewardVideoActivity4.ed.SEt.pc(true);
                    if (z7 && i9 >= iTkq) {
                        TTRewardVideoActivity.this.ed.ZAy(true);
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity5.ed.SEt.ZAy(String.valueOf(tTRewardVideoActivity5.HFI), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.ed.SEt.ys(true);
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity6.ed.SEt.ZAy(String.valueOf(tTRewardVideoActivity6.HFI), null);
                }
            }
        };
        this.ed.hjQ.ZAy(zAy2);
        com.bytedance.sdk.openadsdk.core.model.VN vn = this.ed.OB.GEA;
        if (vn != null) {
            vn.ZAy(zAy2);
        }
        boolean zZAy = this.ed.hjQ.ZAy(j, z3, null, this.JXf);
        if (zZAy && !z3) {
            this.TH = (int) (System.currentTimeMillis() / 1000);
        }
        return zZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final boolean z3, final int i7, final String str, final int i9, final String str2, final int i10) {
        StringBuilder sb2 = new StringBuilder("invoke callback onRewardVerify: ");
        sb2.append(z3);
        sb2.append(", ");
        sb2.append(i7);
        sb2.append(", ");
        AbstractC3879d.u(i9, str, ", ", ", ", sb2);
        sb2.append(str2);
        sb2.append("; ");
        sb2.append(this);
        VN.ZAy("BVA", sb2.toString());
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onRewardVerify", z3, i7, str, i9, str2);
            par.ZAy(this.ed.ed, z3, i10);
        } else {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy = TTRewardVideoActivity.this.GEA;
                    if (zAy != null) {
                        zAy.ZAy(z3, i7, str, i9, str2);
                        par.ZAy(TTRewardVideoActivity.this.ed.ed, z3, i10);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
        if (i7 == 10000) {
            Vgq();
        }
    }

    public void ZAy(long j, long j9) {
        if (j9 <= 0) {
            return;
        }
        if (this.zJF == -1) {
            this.zJF = Math.min(100, this.ed.ed.Ka());
        }
        if (((j / 1000.0f) / j9) * 100.0f >= this.zJF) {
            Vgq();
        }
    }
}
