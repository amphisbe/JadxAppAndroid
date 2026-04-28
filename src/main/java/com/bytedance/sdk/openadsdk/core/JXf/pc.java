package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;

/* JADX INFO: loaded from: classes.dex */
public class pc extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    private int CjQ;
    protected String HFI;
    private boolean JEb;
    protected hjQ JXf;
    protected final Context ZAy;
    protected VN ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected AdSlot f18486pc;
    protected boolean qQ;
    protected PAGBannerAdWrapperListener ys;

    public pc(Context context, hjQ hjq, AdSlot adSlot, boolean z3) {
        super(context);
        this.HFI = "banner_ad";
        this.qQ = false;
        this.CjQ = -1;
        this.JEb = false;
        if (hjq != null && hjq.zEM() != 2) {
            hjq.GEA(1);
        }
        this.qQ = z3;
        this.ZAy = context;
        this.JXf = hjq;
        this.f18486pc = adSlot;
        JXf();
        AdSlot adSlot2 = this.f18486pc;
        if (adSlot2 != null) {
            ZAy(adSlot2.getExpressViewAcceptedWidth(), this.f18486pc.getExpressViewAcceptedHeight());
        }
    }

    public void JXf() {
        VN vn = new VN(this.ZAy, this.JXf, this.f18486pc, this.HFI) { // from class: com.bytedance.sdk.openadsdk.core.JXf.pc.1
            @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
            public ys.ZAy JXf(int i7) {
                return pc.this.ZAy(super.JXf(i7));
            }
        };
        this.ed = vn;
        addView(vn, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.ys;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public VN getCurView() {
        return this.ed;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.ed == null) {
            JXf();
        }
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, this.JXf);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void pc() {
        if (this.ed != null) {
            com.bytedance.sdk.openadsdk.core.JEb.ed().HFI(this.ed.getClosedListenerKey());
            removeView(this.ed);
            this.ed.QgL();
            this.ed = null;
        }
        com.bytedance.sdk.openadsdk.core.JEb.ed().nZD();
    }

    public void setCurrentIndex(int i7) {
        this.CjQ = i7;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.ys = pAGBannerAdWrapperListener;
        VN vn = this.ed;
        if (vn != null) {
            vn.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.core.JXf.pc.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.ys
                public void ZAy() {
                    pc.this.ys.onAdClicked();
                }
            });
            this.ed.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.pc.3
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    hjQ hjq = pc.this.JXf;
                    if (hjq == null || !hjq.Jk() || (pAGBannerAdWrapperListener2 = pc.this.ys) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i7) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i7) {
                    pc pcVar = pc.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = pcVar.ys;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(pcVar, str, i7);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f5, float f10) {
                    VN vn2 = pc.this.ed;
                    if (vn2 != null) {
                        vn2.setSoundMute(true);
                    }
                    VN vn3 = pc.this.ed;
                    if (vn3 != null && !com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(vn3.getDynamicShowType())) {
                        pc.this.ZAy(f5, f10);
                    }
                    if (pc.this.JEb) {
                        pc.this.ed.YF();
                    }
                    pc pcVar = pc.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = pcVar.ys;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(pcVar, f5, f10);
                    }
                }
            });
        }
    }

    public void setIsShow(boolean z3) {
        this.JEb = z3;
    }

    public void ys() {
        VN vn = this.ed;
        if (vn != null) {
            vn.blP();
        }
    }

    public ys.ZAy ZAy(ys.ZAy zAy) {
        int i7;
        if (this.qQ && (i7 = this.CjQ) >= 0) {
            zAy.ed = i7;
        }
        return zAy;
    }

    public void ZAy(float f5, float f10) {
        int iEd = DZJ.ed(this.ZAy, f5);
        int iEd2 = DZJ.ed(this.ZAy, f10);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iEd, iEd2);
        }
        layoutParams.width = iEd;
        layoutParams.height = iEd2;
        setLayoutParams(layoutParams);
    }
}
