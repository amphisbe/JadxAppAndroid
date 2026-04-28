package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.GEA;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private TTAdDislikeToast JXf;
    private final ZAy ZAy;
    private com.bytedance.sdk.openadsdk.common.GEA ed;

    public JXf(ZAy zAy) {
        this.ZAy = zAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        TTAdDislikeToast tTAdDislikeToast = this.JXf;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        if (this.ZAy.DZJ.isFinishing()) {
            return;
        }
        if (this.ZAy.QgL.get() || ((cjQ = this.ZAy.Yh) != null && cjQ.pOH().lw())) {
            if (this.JXf == null) {
                this.JXf = new TTAdDislikeToast(this.ZAy.DZJ);
                ((FrameLayout) this.ZAy.DZJ.findViewById(R.id.content)).addView(this.JXf);
            }
            this.JXf.show(TTAdDislikeToast.getDislikeTip());
            this.ZAy.QgL.set(true);
            return;
        }
        if (this.ed == null) {
            try {
                ed(edVar);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy();
        }
    }

    public void ed() {
        TTAdDislikeToast tTAdDislikeToast = this.JXf;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void ed(final com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        if (this.ed == null) {
            ZAy zAy = this.ZAy;
            com.bytedance.sdk.openadsdk.common.GEA gea = new com.bytedance.sdk.openadsdk.common.GEA(zAy.DZJ, zAy.ed);
            this.ed = gea;
            gea.setCallback(new GEA.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JXf.1
                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ZAy(View view) {
                    JXf.this.ZAy.par.set(true);
                    String str = "landing_page";
                    if (!VN.ed(JXf.this.ZAy.ed) && !VN.pc(JXf.this.ZAy.ed) && !VN.ys(JXf.this.ZAy.ed)) {
                        if (!JXf.this.ZAy.cMH.get()) {
                            str = "video_player";
                        } else if (Ztl.ed(JXf.this.ZAy.ed)) {
                            str = "playable";
                        } else if (!JXf.this.ZAy.ed.RUe()) {
                            str = CampaignEx.JSON_NATIVE_VIDEO_ENDCARD;
                        }
                    }
                    JXf.this.ed.setDislikeSource(str);
                    if (JXf.this.ZAy.hjQ.ys) {
                        if (JXf.this.ZAy.Vgq != null) {
                            JXf.this.ZAy.Vgq.ZAy(8, false);
                            return;
                        }
                        return;
                    }
                    edVar.NJ();
                    if (JXf.this.ZAy.hjQ.HFI()) {
                        JXf.this.ZAy.hjQ.nZD();
                    }
                    if ((JXf.this.ZAy.Yh instanceof com.bytedance.sdk.openadsdk.activity.ys) && !JXf.this.ZAy.Yh.OB()) {
                        JXf.this.ZAy.Yh.pOH().ed(JXf.this.ZAy.Yh, 2);
                    }
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(JXf.this.ZAy.ed, 8);
                    JXf.this.ZAy.zJF.bzE();
                }

                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ed(View view) {
                    JXf.this.ZAy.par.set(false);
                    if (JXf.this.ZAy.hjQ.ys) {
                        if (JXf.this.ZAy.Vgq != null) {
                            JXf.this.ZAy.Vgq.ZAy(0, true);
                            return;
                        }
                        return;
                    }
                    JXf.this.ZAy.hjQ.ZAy(edVar);
                    if (JXf.this.ZAy.hjQ.JEb()) {
                        JXf.this.ZAy.hjQ.VN();
                    }
                    if ((JXf.this.ZAy.Yh instanceof com.bytedance.sdk.openadsdk.activity.ys) && !JXf.this.ZAy.Yh.OB()) {
                        JXf.this.ZAy.Yh.pOH().ed(JXf.this.ZAy.Yh, 1);
                    }
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(JXf.this.ZAy.ed, 4);
                    JXf.this.ZAy.zJF.ys(0);
                }

                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ZAy(FilterWord filterWord) {
                    if (JXf.this.ZAy.QgL.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    JXf.this.ZAy.QgL.set(true);
                    if (JXf.this.ZAy.Yh != null) {
                        JXf.this.ZAy.Yh.pOH().ed(true);
                    }
                    JXf.this.JXf();
                }
            });
            ((FrameLayout) this.ZAy.DZJ.findViewById(R.id.content)).addView(this.ed);
        }
        if (this.JXf == null) {
            this.JXf = new TTAdDislikeToast(this.ZAy.DZJ);
            ((FrameLayout) this.ZAy.DZJ.findViewById(R.id.content)).addView(this.JXf);
        }
    }

    public void ZAy() {
        TTAdDislikeToast tTAdDislikeToast = this.JXf;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
