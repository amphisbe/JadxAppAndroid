package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.CjQ.JEb;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf {
    private boolean GEA;
    private com.bytedance.sdk.openadsdk.component.JEb.qQ NJ;
    private final com.bytedance.sdk.openadsdk.component.HFI.ed TH;
    private com.bytedance.sdk.openadsdk.component.JEb.ed bzE;

    public ed(Activity activity, hjQ hjq, FrameLayout frameLayout, ZAy zAy, int i7, boolean z3, com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy2, com.bytedance.sdk.openadsdk.component.HFI.ed edVar) {
        super(activity, hjq, frameLayout, zAy, i7, z3, zAy2);
        this.TH = edVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void ys() {
        com.bytedance.sdk.openadsdk.component.JEb.ed edVar = this.bzE;
        if (edVar != null) {
            edVar.YF();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void JXf() {
        super.JXf();
        com.bytedance.sdk.openadsdk.component.JEb.ed edVar = this.bzE;
        if (edVar != null) {
            edVar.QgL();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void ed() {
        this.bzE.blP();
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public int pc() {
        return this.bzE.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void ZAy(ViewGroup viewGroup) {
        Pair<Float, Float> pairZAy = com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ZAy.ZAy(this.ZAy.getWindow(), this.qQ);
        com.bytedance.sdk.openadsdk.component.JEb.ed edVar = new com.bytedance.sdk.openadsdk.component.JEb.ed(this.ZAy, this.ed, new AdSlot.Builder().setCodeId(String.valueOf(this.ed.mwh())).setExpressViewAcceptedSize(((Float) pairZAy.first).floatValue(), ((Float) pairZAy.second).floatValue()).build(), "open_ad", this.ys, this.TH, this.QgL);
        this.bzE = edVar;
        edVar.setTopListener(this.ys);
        this.bzE.setExpressVideoListenerProxy(this.ys);
        this.bzE.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.ed.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i7) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i7) {
                ed.this.ys.pc();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f5, float f10) {
                if (ed.this.bzE.nZD()) {
                    ed.this.GEA = true;
                    if (ed.this.NJ != null) {
                        ed edVar2 = ed.this;
                        if (edVar2.f18407pc == edVar2.NJ.getParent()) {
                            ed edVar3 = ed.this;
                            edVar3.f18407pc.removeView(edVar3.NJ);
                        }
                    }
                    ed edVar4 = ed.this;
                    ed.super.ZAy((ViewGroup) edVar4.f18407pc);
                    ed.super.ZAy();
                    ed.super.ed();
                    return;
                }
                if (ed.this.ed.zJF()) {
                    ed.this.ys.JXf();
                    return;
                }
                ed edVar5 = ed.this;
                if (!edVar5.JXf) {
                    edVar5.ys.JXf();
                } else if (!edVar5.ZAy(edVar5.bzE.getVideoFrameLayout())) {
                    ed.this.ys.pc();
                } else {
                    ed.this.bzE.setVideoManager(ed.this.qQ());
                    ed.this.ys.JXf();
                }
            }
        });
        this.ed.GEA(1);
        this.f18407pc.addView(this.bzE, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.JEb.qQ qQVar = new com.bytedance.sdk.openadsdk.component.JEb.qQ(this.ZAy);
        this.NJ = qQVar;
        this.f18407pc.addView(qQVar);
        this.JEb = this.NJ.getTopDislike();
        this.cMH = this.NJ.getTopSkip();
        this.par = this.NJ.getTopCountDown();
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void ZAy() {
        JEb jEbZAy = com.bytedance.sdk.openadsdk.component.ZAy.ed.ZAy(this.ed, this.ZAy, this.QgL, this.bzE);
        jEbZAy.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.ed.2
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                ed.this.ys.ys();
            }
        });
        this.bzE.setClickListener(jEbZAy);
        CjQ cjQEd = com.bytedance.sdk.openadsdk.component.ZAy.ed.ed(this.ed, this.ZAy, this.QgL, this.bzE);
        this.bzE.setClickCreativeListener(cjQEd);
        cjQEd.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.ed.3
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                ed.this.ys.ys();
            }
        });
        super.HFI();
        this.bzE.setBackupListener(new com.bytedance.sdk.component.adexpress.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.component.ed.4
            @Override // com.bytedance.sdk.component.adexpress.ed.JXf
            public boolean ZAy(ViewGroup viewGroup, int i7) {
                StringBuilder sb2 = new StringBuilder("isUseBackup() called with: view = [");
                sb2.append(viewGroup);
                sb2.append("], errCode = [");
                sb2.append(i7);
                sb2.append("]");
                try {
                    ((VN) viewGroup).VN();
                    new com.bytedance.sdk.openadsdk.component.JEb.ZAy(ed.this.ZAy).ZAy((VN) ed.this.bzE);
                    return true;
                } catch (Exception e2) {
                    Log.e("AppOpenAdExpressManager", "", e2);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public void ZAy(int i7, boolean z3) {
        super.ZAy(i7, z3);
    }

    @Override // com.bytedance.sdk.openadsdk.component.JXf
    public JSONObject ZAy(JSONObject jSONObject) {
        return this.bzE.ZAy(jSONObject, this.ed);
    }

    public void ZAy(long j, long j9) {
        com.bytedance.sdk.openadsdk.component.JEb.ed edVar = this.bzE;
        if (edVar != null) {
            edVar.ZAy(j, j9);
        }
    }
}
