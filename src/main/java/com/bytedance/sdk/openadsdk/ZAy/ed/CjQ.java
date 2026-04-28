package com.bytedance.sdk.openadsdk.ZAy.ed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.core.NJ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.RMZ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends PAGNativeAd {
    private boolean CjQ;
    protected int HFI;
    private boolean JEb;
    protected final Context JXf;
    protected NJ ZAy;
    protected final hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected ZAy f18342pc;
    protected String qQ;
    protected int ys;

    public CjQ(Context context, hjQ hjq, int i7, boolean z3) {
        this.ed = hjq;
        this.JXf = context;
        this.ys = i7;
        this.HFI = hjq.mwh();
        String strJXf = pOH.JXf(i7);
        this.qQ = strJXf;
        if (z3) {
            this.f18342pc = new ZAy(context, hjq, strJXf);
            this.ZAy = new NJ(context, this, hjq, ZAy(i7), this.f18342pc);
        }
    }

    private List<View> ZAy(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                linkedList.add(list.get(i7));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                linkedList.add(list2.get(i9));
            }
        }
        return linkedList;
    }

    public ZAy CjQ() {
        return this.f18342pc;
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
            VN.JXf("TTNativeAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new pc(CjQ());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d9, String str, String str2) {
        if (this.JEb) {
            return;
        }
        RMZ.ZAy(this.ed, d9, str, str2);
        this.JEb = true;
    }

    public boolean qQ() {
        hjQ hjq = this.ed;
        return (hjq == null || hjq.Ds() == 5 || uLe.pc().JXf(this.HFI) != 1) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        ZAy(viewGroup, null, list, list2, view, new qQ(pAGNativeAdInteractionListener));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d9) {
        if (this.CjQ) {
            return;
        }
        RMZ.ZAy(this.ed, d9);
        this.CjQ = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    private String ZAy(int i7) {
        if (i7 == 1) {
            return "banner_ad";
        }
        if (i7 != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void ZAy(String str) {
        this.qQ = str;
    }

    public void ZAy(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final HFI hfi) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (qQ()) {
            list3 = ZAy(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && hfi != null && hfi.ed()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.CjQ.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String strZAy = zJF.ZAy();
                    TTDelegateActivity.ZAy(CjQ.this.ed, strZAy, new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.CjQ.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.JXf.qQ.ZAy
                        public void ZAy() {
                            hfi.ZAy();
                            JEb.ed().HFI(strZAy);
                            PAGMediaView pAGMediaViewZAy = CjQ.this.CjQ().ZAy();
                            if (pAGMediaViewZAy != null) {
                                pAGMediaViewZAy.close();
                            }
                        }
                    });
                }
            });
        }
        this.ZAy.ZAy(viewGroup, list, list2, list4, view, hfi);
        hjQ hjq = this.ed;
        com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(viewGroup, this.ed, (hjq == null || hjq.zEM() != 2) ? null : new ys.ZAy(this.ed.ju()));
    }
}
