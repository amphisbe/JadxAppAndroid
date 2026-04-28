package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.RMZ;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends PAGBannerAd {
    private int CjQ;
    private ys HFI;
    private int JEb;
    protected AdSlot JXf;
    protected Context ZAy;
    private final AtomicBoolean cMH = new AtomicBoolean(false);
    protected hjQ ed;
    private List<com.bytedance.sdk.openadsdk.core.JXf.ZAy> par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18487pc;
    private boolean qQ;
    private boolean ys;

    public interface ZAy {
        void ZAy();
    }

    public qQ(Context context, hjQ hjq, AdSlot adSlot) {
        this.CjQ = 0;
        this.JEb = 0;
        this.ZAy = context;
        this.ed = hjq;
        this.JXf = adSlot;
        this.CjQ = (int) adSlot.getExpressViewAcceptedWidth();
        this.JEb = (int) this.JXf.getExpressViewAcceptedHeight();
        ZAy(this.ed);
        ed(hjq);
    }

    private void ed(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf;
        if (hjq == null || (zAyJXf = hjq.JXf()) == null) {
            return;
        }
        this.par = new ArrayList();
        int size = zAyJXf.pc().size();
        if (!this.qQ) {
            this.par.add(new com.bytedance.sdk.openadsdk.core.JXf.ZAy(this.ZAy, hjq, this.JXf, this, false));
            return;
        }
        this.HFI = new ys(zAyJXf.qQ(), this.ZAy, this.CjQ, this.JEb);
        for (int i7 = 0; i7 < size; i7++) {
            this.JXf.setExpressViewAccepted(((this.CjQ - DZJ.JXf(this.ZAy, zAyJXf.qQ().ys())) - DZJ.JXf(this.ZAy, zAyJXf.qQ().HFI())) - (DZJ.JXf(this.ZAy, zAyJXf.qQ().qQ()) * 2), this.JEb);
            hjQ hjq2 = zAyJXf.pc().get(i7);
            if (i7 != 0) {
                ZAy(i7, hjq2);
            }
            com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy = new com.bytedance.sdk.openadsdk.core.JXf.ZAy(this.ZAy, hjq2, this.JXf, this, true);
            zAy.ZAy(i7);
            this.par.add(zAy);
        }
        this.HFI.ZAy(this.par);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        try {
            List<com.bytedance.sdk.openadsdk.core.JXf.ZAy> list = this.par;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (this.qQ) {
                this.HFI.ZAy();
            } else {
                this.par.get(0).qQ();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.JXf != null ? new PAGBannerSize(this.CjQ, this.JEb) : new PAGBannerSize(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        try {
            List<com.bytedance.sdk.openadsdk.core.JXf.ZAy> list = this.par;
            if (list != null && !list.isEmpty()) {
                return this.qQ ? this.HFI.ed() : this.par.get(0).ZAy();
            }
        } catch (Throwable unused) {
        }
        return new View(this.ZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        hjQ hjq = this.ed;
        if (hjq == null || hjq.oS() == null) {
            return null;
        }
        try {
            return this.ed.oS().get(str);
        } catch (Throwable th) {
            VN.JXf("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        hjQ hjq = this.ed;
        if (hjq != null) {
            return hjq.oS();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d9, String str, String str2) {
        if (this.ys) {
            return;
        }
        RMZ.ZAy(this.ed, d9, str, str2);
        this.ys = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<com.bytedance.sdk.openadsdk.core.JXf.ZAy> list = this.par;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.par.size(); i7++) {
            this.par.get(i7).ZAy(new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.core.JXf.qQ.1
                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
                public void onAdShowFailed(PAGErrorModel pAGErrorModel) {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdShowFailed(pAGErrorModel);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2;
                    if (!qQ.this.cMH.compareAndSet(false, true) || (pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback) == null) {
                        return;
                    }
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(final PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<com.bytedance.sdk.openadsdk.core.JXf.ZAy> list = this.par;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.par.size(); i7++) {
            this.par.get(i7).ZAy(new PAGBannerAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.qQ.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2;
                    if (!qQ.this.cMH.compareAndSet(false, true) || (pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener) == null) {
                        return;
                    }
                    pAGBannerAdInteractionListener2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d9) {
        if (this.f18487pc) {
            return;
        }
        RMZ.ZAy(this.ed, d9);
        this.f18487pc = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L1d
            com.bytedance.sdk.openadsdk.core.model.ZAy r2 = r2.JXf()
            if (r2 == 0) goto L1d
            boolean r0 = r2.cMH()
            if (r0 == 0) goto L1a
            java.util.List r2 = r2.pc()
            int r2 = r2.size()
            r0 = 1
            if (r2 <= r0) goto L1a
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r1.qQ = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.JXf.qQ.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ):void");
    }

    public boolean ZAy() {
        return this.qQ;
    }

    private void ZAy(int i7, hjQ hjq) {
        if (i7 != 0) {
            if (!TextUtils.isEmpty(hjq.aM())) {
                hjq.bzE("0");
            }
            Map<String, Object> mapOS = hjq.oS();
            if (mapOS == null || !mapOS.containsKey("price")) {
                return;
            }
            mapOS.put("price", "0");
        }
    }
}
