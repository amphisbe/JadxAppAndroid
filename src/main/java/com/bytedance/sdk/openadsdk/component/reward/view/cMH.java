package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private final String CjQ;
    private final Activity HFI;
    private pc JEb;
    com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ZAy;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy cMH;
    Handler ed;
    private boolean par;
    private final hjQ qQ;
    boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    boolean f18447pc = false;
    boolean ys = false;

    public cMH(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.cMH = zAy;
        this.HFI = zAy.DZJ;
        this.qQ = zAy.ed;
        this.CjQ = zAy.ys;
    }

    public void CjQ() {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            pcVar.par();
        }
    }

    public void HFI() {
        if (this.par) {
            return;
        }
        this.par = true;
        pc pcVar = this.JEb;
        if (pcVar != null) {
            pcVar.QgL();
        }
        Handler handler = this.ed;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public boolean JEb() {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return false;
        }
        return pcVar.nZD();
    }

    public boolean JXf() {
        return this.JXf;
    }

    public void QgL() {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return;
        }
        pcVar.YF();
    }

    public void TH() {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return;
        }
        pcVar.blP();
        this.JEb.cMH();
    }

    public void ZAy(AdSlot adSlot, VN vn) {
        if (this.ys) {
            return;
        }
        this.ys = true;
        pc pcVar = new pc(this.cMH, adSlot, this.CjQ);
        this.JEb = pcVar;
        vn.ZAy(pcVar, pcVar.getVideoFrameLayout());
    }

    public void bzE() {
        if (hjQ.ys(this.qQ) && this.qQ.Gse() == 3 && this.qQ.TGa() == 0) {
            try {
                if (this.qQ.lAz() == 1) {
                    int iEd = DZJ.ed(uLe.ZAy(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.JEb.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iEd;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public int cMH() {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            return pcVar.getDynamicShowType();
        }
        return 0;
    }

    public FrameLayout ed() {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return null;
        }
        FrameLayout videoFrameLayout = pcVar.getVideoFrameLayout();
        if (this.JEb.nZD()) {
            bzE();
        }
        return videoFrameLayout;
    }

    public boolean par() {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            return pcVar.Ztl instanceof com.bytedance.sdk.component.adexpress.ys.ZAy;
        }
        return false;
    }

    public boolean pc() {
        return this.f18447pc;
    }

    public void qQ() {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            pcVar.cMH();
        }
    }

    public Handler ys() {
        if (this.ed == null) {
            this.ed = new Handler(Looper.getMainLooper());
        }
        return this.ed;
    }

    public pc ZAy() {
        return this.JEb;
    }

    public void ed(boolean z3) {
        this.f18447pc = z3;
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.CjQ.JEb jEb, com.bytedance.sdk.openadsdk.core.CjQ.CjQ cjQ) {
        hjQ hjq;
        if (this.JEb == null || (hjq = this.qQ) == null) {
            return;
        }
        this.ZAy = ZAy(hjq);
        jEb.ZAy(this.JEb);
        jEb.ZAy(this.ZAy);
        this.JEb.setClickListener(jEb);
        cjQ.ZAy((View) this.JEb);
        cjQ.ZAy(this.ZAy);
        this.JEb.setClickCreativeListener(cjQ);
    }

    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ZAy(hjQ hjq) {
        if (hjq.Ds() == 4) {
            return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.HFI, this.CjQ);
        }
        return null;
    }

    public void ZAy(GEA gea) {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return;
        }
        pcVar.setExpressVideoListenerProxy(gea);
    }

    public void ZAy(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        pc pcVar = this.JEb;
        if (pcVar == null) {
            return;
        }
        pcVar.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public JSONObject ZAy(JSONObject jSONObject) {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            return pcVar.ZAy(jSONObject, this.cMH.ed);
        }
        return null;
    }

    public void ZAy(int i7, boolean z3) {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            pcVar.ZAy(i7, z3, false);
        }
    }

    public void ZAy(int i7, String str) {
        pc pcVar = this.JEb;
        if (pcVar != null) {
            pcVar.ed(i7, str);
        }
    }
}
