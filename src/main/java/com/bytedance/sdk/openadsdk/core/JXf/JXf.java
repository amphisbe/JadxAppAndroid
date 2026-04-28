package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends pc {
    private com.bytedance.sdk.openadsdk.ZAy.ZAy.ed CjQ;
    private int JEb;
    private int cMH;

    public JXf(Context context, hjQ hjq, AdSlot adSlot, boolean z3) {
        super(context, hjq, adSlot, z3);
        this.JEb = 1;
        this.cMH = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.JXf.pc
    public void JXf() {
        blP blp = new blP(this.ZAy, this.JXf, this.f18486pc, this.HFI, this.qQ) { // from class: com.bytedance.sdk.openadsdk.core.JXf.JXf.1
            @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
            public ys.ZAy JXf(int i7) {
                return JXf.this.ZAy(super.JXf(i7));
            }
        };
        this.ed = blp;
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf videoController = blp.getVideoController();
        if (videoController != null) {
            videoController.pc(this.JEb);
        }
        addView(this.ed, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.ys;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        VN vn = this.ed;
        if (vn != null) {
            ((blP) vn).setVideoAdListener(new com.bytedance.sdk.openadsdk.ZAy.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.core.JXf.JXf.2
                @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
                public void JXf(PAGNativeAd pAGNativeAd) {
                    if (JXf.this.CjQ != null) {
                        JXf.this.CjQ.ZAy();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
                public void ZAy(int i7, int i9) {
                }

                @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
                public void ed(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
                public void ZAy(PAGNativeAd pAGNativeAd) {
                    if (JXf.this.cMH == 3) {
                        JXf jXf = JXf.this;
                        jXf.ZAy(jXf.CjQ);
                    } else if (JXf.this.cMH == 2) {
                        JXf.this.ZAy();
                    }
                }
            });
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.ed.ZAy getVideoModel() {
        VN vn = this.ed;
        if (vn != null) {
            return ((blP) vn).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.JXf.pc
    public void pc() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf videoController;
        VN vn = this.ed;
        if ((vn instanceof blP) && (videoController = ((blP) vn).getVideoController()) != null) {
            this.JEb = videoController.DZJ();
        }
        super.pc();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ZAy.ZAy.ed edVar) {
        VN vn = this.ed;
        if (vn != null) {
            ((blP) vn).NJ();
            this.CjQ = edVar;
            this.cMH = 3;
        }
    }

    public void ed() {
        VN vn = this.ed;
        if (vn != null) {
            ((blP) vn).uLe();
        }
    }

    public void ZAy() {
        VN vn = this.ed;
        if (vn != null) {
            ((blP) vn).GEA();
            this.cMH = 2;
        }
    }
}
