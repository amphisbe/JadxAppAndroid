package com.bytedance.sdk.openadsdk.ZAy.ed;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.NJ;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.ed.ZAy;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed extends CjQ implements JXf.InterfaceC0045JXf, JXf.pc, ZAy.InterfaceC0143ZAy {
    private JXf CjQ;
    private final com.bytedance.sdk.openadsdk.multipro.ed.ZAy JEb;
    private AdSlot QgL;
    private long TH;
    private boolean cMH;
    private boolean par;

    public ed(Context context, hjQ hjq, int i7, AdSlot adSlot) {
        super(context, hjq, i7, true);
        this.cMH = false;
        this.par = true;
        this.ys = i7;
        this.QgL = adSlot;
        this.JEb = new com.bytedance.sdk.openadsdk.multipro.ed.ZAy();
        ZAy(this.HFI);
        ZAy("embeded_ad");
        this.f18342pc.ZAy(this);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ed.ZAy.InterfaceC0143ZAy
    public com.bytedance.sdk.openadsdk.multipro.ed.ZAy HFI() {
        return this.JEb;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void g_() {
        JXf jXf = this.CjQ;
        if (jXf != null) {
            jXf.ZAy(this);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void h_() {
        JXf jXf = this.CjQ;
        if (jXf != null) {
            jXf.ed(this);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void j_() {
        JXf jXf = this.CjQ;
        if (jXf != null) {
            jXf.JXf(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.CjQ, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        ZAy zAy = this.f18342pc;
        if (zAy != null) {
            zAy.QgL();
        }
    }

    public View ys() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi;
        hjQ hjq = this.ed;
        if (hjq != null && this.JXf != null) {
            if (hjQ.ys(hjq)) {
                try {
                    hfi = new com.bytedance.sdk.openadsdk.core.QgL.ed.HFI(this.JXf, this.ed, this.ZAy.ZAy());
                    hjQ hjq2 = this.ed;
                    if (hjq2 != null && hjq2.EuA()) {
                        com.bytedance.sdk.openadsdk.core.par.HFI hfiZAy = hfi.ZAy((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        ZAy zAy = this.f18342pc;
                        if (zAy != null) {
                            zAy.ZAy(hfiZAy);
                        }
                    }
                    this.ZAy.ZAy(hfi.getNativeVideoController());
                    ZAy zAy2 = this.f18342pc;
                    if (zAy2 != null) {
                        zAy2.ZAy(hfi);
                    }
                    hfi.setVideoAdClickListenerTTNativeAd(this);
                    hfi.setAdCreativeClickListener(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ed.1
                        @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ZAy
                        public void ZAy(View view, int i7) {
                            NJ nj = ed.this.ZAy;
                            if (nj != null) {
                                nj.ZAy(view, i7);
                            }
                        }
                    });
                    hfi.setControllerStatusCallBack(new HFI.ed() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ed.2
                        @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ed
                        public void ZAy(boolean z3, long j, long j9, long j10, boolean z7) {
                            ed.this.JEb.ZAy = z3;
                            ed.this.JEb.ys = j;
                            ed.this.JEb.HFI = j9;
                            ed.this.JEb.qQ = j10;
                            ed.this.JEb.f18619pc = z7;
                        }
                    });
                    hfi.setVideoAdLoadListener(this);
                    hfi.setVideoAdInteractionListener(this);
                    if (5 == this.ys) {
                        hfi.setIsAutoPlay(this.cMH ? this.QgL.isAutoPlay() : this.par);
                    } else {
                        hfi.setIsAutoPlay(this.par);
                    }
                    hfi.ZAy(uLe.pc().ed(String.valueOf(this.HFI)), "feedGetAdView");
                } catch (Exception e2) {
                    ApmHelper.reportCustomError("", "getAdView null", e2);
                    hfi = null;
                }
                if (!hjQ.ys(this.ed) && hfi != null && hfi.ZAy(0L, true, false)) {
                    return hfi;
                }
                ApmHelper.reportCustomError(this.ed.GZ() + "," + hfi, "getAdView null", new RuntimeException());
            } else {
                hfi = null;
                if (!hjQ.ys(this.ed)) {
                }
                ApmHelper.reportCustomError(this.ed.GZ() + "," + hfi, "getAdView null", new RuntimeException());
            }
        }
        return null;
    }

    private void ZAy(int i7) {
        int iEd = uLe.pc().ed(i7);
        int iJXf = YF.JXf(uLe.ZAy());
        if (3 == iEd) {
            this.cMH = false;
            this.par = false;
        } else {
            if (1 == iEd && pOH.pc(iJXf)) {
                this.cMH = false;
            } else if (2 == iEd) {
                if (pOH.ys(iJXf) || pOH.pc(iJXf) || pOH.HFI(iJXf)) {
                    this.cMH = false;
                }
            } else if (4 == iEd) {
                this.cMH = true;
            } else if (5 == iEd && (pOH.pc(iJXf) || pOH.HFI(iJXf))) {
            }
            this.par = true;
        }
        ZAy zAy = this.f18342pc;
        if (zAy != null) {
            zAy.ZAy(this.cMH);
        }
    }

    public ed(Context context, hjQ hjq, int i7, AdSlot adSlot, ZAy zAy, NJ nj) {
        super(context, hjq, i7, false);
        this.cMH = false;
        this.par = true;
        this.f18342pc = zAy;
        this.ZAy = nj;
        this.ys = i7;
        this.QgL = adSlot;
        this.JEb = new com.bytedance.sdk.openadsdk.multipro.ed.ZAy();
        ZAy(this.HFI);
        ZAy("embeded_ad");
        zAy.ZAy(this);
    }

    public void ZAy(JXf jXf) {
        this.CjQ = jXf;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.pc
    public void ZAy(int i7, int i9) {
        JXf jXf = this.CjQ;
        if (jXf != null) {
            jXf.ZAy(i7, i9);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.InterfaceC0045JXf
    public void ZAy(long j, long j9) {
        this.TH = j;
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.CjQ
    public void ZAy(String str) {
        super.ZAy(str);
    }
}
