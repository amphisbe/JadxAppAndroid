package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.component.reward.par;
import com.bytedance.sdk.openadsdk.core.hjQ;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class CjQ {
    public String GEA;
    protected final hjQ JEb;
    public String NJ;
    public int QgL;
    public boolean TH;
    public boolean YF;
    private boolean ZAy;
    protected IListenerManager blP;
    public boolean bzE;
    protected final ed cMH;
    private boolean ed;
    public int par;
    public boolean uLe = false;
    protected com.bytedance.sdk.openadsdk.QgL.HFI VN = new com.bytedance.sdk.openadsdk.QgL.HFI() { // from class: com.bytedance.sdk.openadsdk.activity.CjQ.1
        @Override // com.bytedance.sdk.openadsdk.QgL.HFI
        public void ZAy() {
            CjQ.this.blP();
        }
    };

    public CjQ(ed edVar, hjQ hjq, int i7, int i9, boolean z3) {
        this.YF = false;
        this.cMH = edVar;
        this.JEb = hjq;
        this.par = i7;
        this.QgL = i9;
        this.YF = z3;
    }

    public void Bc() {
        if (this.cMH.GEA()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ed("onAdShow");
        } else {
            this.cMH.QgL();
        }
        this.cMH.NJ();
    }

    public Activity DZJ() {
        return this.cMH.ys();
    }

    public void Dvk() {
    }

    public void JXf() {
    }

    public abstract void JXf(boolean z3);

    public void NK() {
        if (this.JEb != null) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("videoForceBreak", this.JEb);
        }
        this.cMH.pc();
    }

    public boolean OB() {
        ed edVar = this.cMH;
        return edVar != null && edVar.ZAy(this, this.par);
    }

    public void QgL() {
    }

    public void RW() {
        VN.ZAy("Scene", "tryPreloadVideo scene = " + this + ",index =" + this.par);
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.JEb.DI()).ZAy(), this.JEb);
        edVarZAy.ZAy("material_meta", this.JEb);
        edVarZAy.ZAy("ad_slot", this.JEb.qzz());
        com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.activity.CjQ.5
            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
            }
        });
    }

    public void TH() {
    }

    public void VN() {
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy Vgq();

    public final void XC() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ed("onAdVideoBarClick");
        } else {
            this.cMH.cMH();
        }
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.view.JEb ZAy();

    public void ZAy(Activity activity) {
    }

    public abstract void ZAy(Activity activity, ed.ys ysVar);

    public abstract void ZAy(String str);

    public void Zv() {
        pc(0);
    }

    public abstract boolean a_();

    public void bE() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ed("onAdClose");
        } else {
            this.cMH.par();
        }
    }

    public abstract String b_();

    public void blP() {
    }

    public abstract void c_();

    public abstract boolean d_();

    public final void ed(Activity activity, ed.ys ysVar) {
        if (this.ZAy) {
            return;
        }
        this.ZAy = true;
        ZAy(activity, ysVar);
    }

    public void gp() {
    }

    public abstract boolean hjQ();

    public abstract void lU();

    public void nZD() {
    }

    public ed pOH() {
        return this.cMH;
    }

    public void pc() {
    }

    public boolean uH() {
        return false;
    }

    public boolean uk() {
        return this.ed;
    }

    public JSONObject yZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.NJ);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, this.GEA);
            jSONObject.put("trans_id", zJF.ZAy().replace("-", ""));
            if (Vgq() != null) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAyVgq = Vgq();
                jSONObject.put("duration", (int) zAyVgq.hjQ.Vgq());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, zAyVgq.ed.gon());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, zAyVgq.ed.mtK());
                jSONObject.put("network", YF.JXf(zAyVgq.bE));
                JSONObject jSONObjectDte = zAyVgq.ed.Dte();
                jSONObjectDte.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
                jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, jSONObjectDte);
                jSONObject.put("video_duration", zAyVgq.ed.JA().HFI());
                String strPc = "unKnow";
                int iOcr = zAyVgq.ed.ocr();
                if (iOcr == 2) {
                    strPc = pOH.ed();
                } else if (iOcr == 1) {
                    strPc = pOH.pc();
                }
                jSONObject.put("user_agent", strPc);
            }
            return jSONObject;
        } catch (Throwable th) {
            VN.ZAy("Scene", "", th);
            return null;
        }
    }

    public abstract String ycf();

    public void ys(boolean z3) {
        this.ed = z3;
    }

    private void JXf(final String str) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.CjQ.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CjQ.this.JXf(1).executeFullVideoCallback(CjQ.this.ycf(), str);
                } catch (Throwable th) {
                    VN.JXf("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void ZAy(Activity activity, Bundle bundle) {
    }

    public void pc(final int i7) {
        if (this.cMH.JEb().getBoolean("reward_verify", false) || this.cMH.TH() || this.cMH.JEb().getBoolean("user_has_give_up_reward", false)) {
            return;
        }
        this.cMH.JEb().putBoolean("reward_verify", true);
        if (Vgq() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAyVgq = Vgq();
        if (uLe.pc().GEA(String.valueOf(zAyVgq.HFI))) {
            ZAy(true, zAyVgq.ed.mtK(), zAyVgq.ed.gon(), 0, "", i7);
        } else {
            uLe.JXf().ZAy(yZ(), new lw.ed() { // from class: com.bytedance.sdk.openadsdk.activity.CjQ.4
                @Override // com.bytedance.sdk.openadsdk.core.lw.ed
                public void ZAy(int i9, String str) {
                    CjQ.this.ZAy(false, 0, "", i9, str, i7);
                }

                @Override // com.bytedance.sdk.openadsdk.core.lw.ed
                public void ZAy(hjQ.ed edVar) {
                    CjQ.this.ZAy(edVar.ed, edVar.JXf.ZAy(), edVar.JXf.ed(), 0, "", i7);
                }
            });
        }
    }

    public final IListenerManager JXf(int i7) {
        if (this.blP == null) {
            this.blP = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ZAy(i7));
        }
        return this.blP;
    }

    public void ZAy(CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
    }

    public void ZAy(Map<String, Object> map, float f5, float f10) {
    }

    public void ed(String str) {
        if (a_()) {
            ZAy(str, false, 0, "", 0, "");
        } else {
            JXf(str);
        }
    }

    public void ZAy(boolean z3, boolean z7, boolean z10, int i7) {
        this.cMH.ZAy(this, z3, z7, z10, i7);
    }

    private void ZAy(final String str, final boolean z3, final int i7, final String str2, final int i9, final String str3) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.CjQ.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CjQ.this.JXf(0).executeRewardVideoCallback(CjQ.this.ycf(), str, z3, i7, str2, i9, str3);
                } catch (Throwable th) {
                    VN.JXf("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void ZAy(boolean z3, int i7, String str, int i9, String str2, int i10) {
        if (this.cMH.TH()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onRewardVerify", z3, i7, str, i9, str2);
        } else {
            this.cMH.ZAy(this, z3, i7, str, i9, str2);
        }
        par.ZAy(this.JEb, z3, i10);
    }
}
