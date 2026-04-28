package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.YF;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.model.NJ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.QgL;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends com.bytedance.sdk.openadsdk.core.CjQ.ZAy implements JXf.InterfaceC0045JXf, JXf.pc {
    private com.bytedance.sdk.openadsdk.core.QgL.ed.HFI GEA;
    private String NJ;
    private VN TH;
    private PAGBannerAdWrapperListener YF;
    public boolean ZAy;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI bzE;
    private long uLe;

    public static class ZAy {
        public com.bytedance.sdk.openadsdk.core.ys.pc JXf;
        public FrameLayout ZAy;
        public QgL ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public PAGLogoView f18481pc;
        public com.bytedance.sdk.openadsdk.core.ys.pc ys;

        private ZAy() {
        }
    }

    public JEb(Context context) {
        super(context);
        this.ZAy = true;
        this.ed = context;
    }

    private void ys() {
        YF yfZAy = ed.ZAy(this.TH.getExpectExpressWidth(), this.TH.getExpectExpressHeight());
        if (this.TH.getExpectExpressWidth() <= 0 || this.TH.getExpectExpressHeight() <= 0) {
            int iJXf = DZJ.JXf(this.ed);
            this.qQ = iJXf;
            this.CjQ = Float.valueOf(iJXf / yfZAy.ed).intValue();
        } else {
            this.qQ = DZJ.ed(this.ed, this.TH.getExpectExpressWidth());
            this.CjQ = DZJ.ed(this.ed, this.TH.getExpectExpressHeight());
        }
        int i7 = this.qQ;
        if (i7 > 0 && i7 > DZJ.JXf(this.ed)) {
            this.qQ = DZJ.JXf(this.ed);
            this.CjQ = Float.valueOf(this.CjQ * (DZJ.JXf(this.ed) / this.qQ)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.qQ, this.CjQ);
        }
        layoutParams.width = this.qQ;
        layoutParams.height = this.CjQ;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        ZAy(yfZAy);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.pc
    public void ZAy(int i7, int i9) {
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void g_() {
    }

    public long getVideoProgress() {
        return this.uLe;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void h_() {
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void j_() {
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.YF = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.NJ = str;
    }

    private ZAy ed(YF yf) {
        ZAy zAy = new ZAy();
        zAy.ZAy = new FrameLayout(this.ed);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        zAy.ZAy.setLayoutParams(layoutParams);
        zAy.ed = new QgL(this.ed);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        zAy.ed.setLayoutParams(layoutParams2);
        zAy.ZAy.addView(zAy.ed);
        int iEd = DZJ.ed(this.ed, 5.0f);
        if (yf == null || yf.ZAy != 1) {
            zAy.JXf = com.bytedance.sdk.openadsdk.core.widget.HFI.ed(getContext());
        } else {
            zAy.JXf = com.bytedance.sdk.openadsdk.core.widget.HFI.ZAy(getContext());
        }
        zAy.JXf.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388613;
        layoutParams3.setMargins(iEd, iEd, iEd, iEd);
        zAy.JXf.setLayoutParams(layoutParams3);
        zAy.ZAy.addView(zAy.JXf);
        zAy.f18481pc = PAGLogoView.createPAGLogoViewByMaterial(this.ed, this.JXf);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iEd, iEd, iEd, iEd);
        zAy.f18481pc.setLayoutParams(layoutParams4);
        zAy.ZAy.addView(zAy.f18481pc);
        zAy.ys = new com.bytedance.sdk.openadsdk.core.ys.pc(this.ed);
        int iEd2 = DZJ.ed(this.ed, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iEd2, iEd2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iEd;
        layoutParams5.bottomMargin = iEd;
        zAy.ys.setVisibility(8);
        zAy.ys.setScaleType(ImageView.ScaleType.FIT_CENTER);
        zAy.ys.setLayoutParams(layoutParams5);
        zAy.ZAy.addView(zAy.ys);
        return zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy(View view, int i7, NJ nj) {
        VN vn = this.TH;
        if (vn != null) {
            vn.ZAy(view, i7, nj);
            com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.GEA;
            if (hfi == null || hfi.getNativeVideoController() == null) {
                return;
            }
            this.GEA.getNativeVideoController().OB();
        }
    }

    public void ZAy(hjQ hjq, VN vn, com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi) {
        setBackgroundColor(-16777216);
        this.JXf = hjq;
        this.TH = vn;
        this.bzE = hfi;
        this.HFI = "banner_ad";
        vn.addView(this, new ViewGroup.LayoutParams(-2, -2));
        ys();
    }

    private void ZAy(YF yf) {
        View view;
        hjQ hjq = this.JXf;
        if (hjq != null) {
            int iGZ = hjq.GZ();
            ZAy zAyEd = ed(yf);
            if (zAyEd == null || (view = zAyEd.ZAy) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar = zAyEd.JXf;
            PAGLogoView pAGLogoView = zAyEd.f18481pc;
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = zAyEd.ys;
            if (pcVar2 != null && this.JXf.YF()) {
                DZJ.ZAy((View) pcVar2, 0);
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy((int) DZJ.ZAy(uLe.ZAy(), 11.0f, true), pcVar2, this.JXf);
            }
            com.bytedance.sdk.openadsdk.core.QgL.ed.HFI videoView = getVideoView();
            if (videoView != null) {
                this.GEA = videoView;
                videoView.setVideoAdLoadListener(this);
                this.GEA.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(pcVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(pcVar2, friendlyObstructionPurpose));
                this.GEA.ZAy(arrayList);
                this.GEA.setAdCreativeClickListener(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.JEb.1
                    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ZAy
                    public void ZAy(View view2, int i7) {
                        if (JEb.this.YF != null) {
                            JEb.this.YF.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.JEb.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JEb.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JEb.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JEb.this).HFI);
                    }
                });
            }
            if (pcVar != null) {
                pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.JEb.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        JEb.this.ZAy();
                    }
                });
                VN vn = this.TH;
                if (vn != null) {
                    if (vn.getClickListener() != null) {
                        this.TH.getClickListener().ed(pcVar);
                    }
                    if (this.TH.getClickCreativeListener() != null) {
                        this.TH.getClickCreativeListener().ed(pcVar);
                    }
                }
            }
            QgL qgL = zAyEd.ed;
            hjQ hjq2 = this.JXf;
            if (hjq2 != null && hjq2.RaE() != null && qgL != null) {
                int iPar = this.JXf.RaE().par();
                float fQgL = this.JXf.RaE().QgL();
                if (iPar > 0 && fQgL > 0.0f) {
                    qgL.setRatio(iPar / fQgL);
                } else if (iGZ == 15) {
                    qgL.setRatio(0.5625f);
                } else if (iGZ == 5) {
                    qgL.setRatio(1.7777778f);
                } else {
                    qgL.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && qgL != null) {
                qgL.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            ZAy((View) videoView, true);
            ZAy((View) this, true);
            ZAy(qgL);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.ys;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.JXf.JXf jXf = this.f18470pc;
        if (jXf != null) {
            jXf.ZAy();
        } else {
            TTDelegateActivity.ZAy(this.JXf, this.NJ);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void ZAy(long j, long j9) {
        this.uLe = j;
    }
}
