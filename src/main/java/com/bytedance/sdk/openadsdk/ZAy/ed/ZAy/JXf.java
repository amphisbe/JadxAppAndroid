package com.bytedance.sdk.openadsdk.ZAy.ed.ZAy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ZAy.ed.CjQ;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.cMH.pc;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends CjQ {
    protected final Context CjQ;
    protected AdSlot JEb;
    private boolean QgL;
    protected VN cMH;
    protected String par;

    public JXf(Context context, hjQ hjq, AdSlot adSlot) {
        super(context, hjq, 5, true);
        this.par = "embeded_ad";
        this.QgL = false;
        this.ed.GEA(1);
        this.f18342pc.ZAy(this);
        this.CjQ = context;
        this.JEb = adSlot;
        ZAy();
        ed();
    }

    private void ed() {
        VN vn = this.cMH;
        if (vn != null) {
            vn.setBackupListener(new com.bytedance.sdk.component.adexpress.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf.1
                @Override // com.bytedance.sdk.component.adexpress.ed.JXf
                public boolean ZAy(ViewGroup viewGroup, int i7) {
                    ZAy zAy = new ZAy(JXf.this.cMH.getContext());
                    zAy.setExtraFuncationHelper(((CjQ) JXf.this).f18342pc);
                    zAy.ZAy(JXf.this.cMH);
                    return true;
                }
            });
        }
    }

    public void JXf() {
        VN vn = this.cMH;
        if (vn != null) {
            vn.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf.2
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
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f5, float f10) {
                    if (!JXf.this.cMH.nZD()) {
                        JXf.this.ZAy(f5, f10);
                        if (JXf.this.QgL) {
                            JXf.this.cMH.YF();
                            return;
                        }
                        return;
                    }
                    JXf jXf = JXf.this;
                    Context context = jXf.CjQ;
                    hjQ hjq = ((CjQ) jXf).ed;
                    JXf jXf2 = JXf.this;
                    com.bytedance.sdk.openadsdk.ZAy.ed.ed edVar = new com.bytedance.sdk.openadsdk.ZAy.ed.ed(context, hjq, 5, jXf2.JEb, ((CjQ) jXf2).f18342pc, ((CjQ) JXf.this).ZAy);
                    JXf jXf3 = JXf.this;
                    if (jXf3 instanceof ed) {
                        edVar.ZAy(((blP) jXf3.pc()).getVideoAdListener());
                    }
                    ((CjQ) JXf.this).f18342pc.ZAy((com.bytedance.sdk.openadsdk.core.ed.ZAy) JXf.this.cMH.getClickCreativeListener());
                    PAGMediaView pAGMediaViewJEb = ((CjQ) JXf.this).f18342pc.JEb();
                    if (pAGMediaViewJEb == null) {
                        pAGMediaViewJEb = new PAGMediaView(JXf.this.CjQ);
                    }
                    JXf.this.cMH.addView(pAGMediaViewJEb);
                }
            });
        }
    }

    public VN pc() {
        return this.cMH;
    }

    public void ys() {
        VN vn = this.cMH;
        if (vn != null) {
            vn.blP();
        }
    }

    public void ZAy() {
        this.cMH = new VN(this.CjQ, this.ed, this.JEb, this.par);
        JXf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(float f5, float f10) {
        VN vn = this.cMH;
        if (vn != null && pc.ZAy(vn.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.cMH.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.cMH.setLayoutParams(layoutParams);
            return;
        }
        int iEd = DZJ.ed(this.CjQ, f5);
        int iEd2 = DZJ.ed(this.CjQ, f10);
        ViewGroup.LayoutParams layoutParams2 = this.cMH.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iEd, iEd2);
        } else {
            layoutParams2.width = iEd;
            layoutParams2.height = iEd2;
        }
        this.cMH.setLayoutParams(layoutParams2);
    }

    public void ZAy(boolean z3) {
        this.QgL = z3;
    }
}
