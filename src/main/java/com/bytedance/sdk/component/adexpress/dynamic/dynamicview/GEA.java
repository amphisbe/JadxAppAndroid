package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends HFI {
    String ZAy;
    com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ ed;

    public GEA(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ, String str) {
        super(context, dynamicRootView, cjQ);
        this.ZAy = str;
        this.ed = cjQ;
        com.bytedance.sdk.component.adexpress.HFI.cMH lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.HFI.cMH getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.TH;
        if (cjQ == null || cjQ.cMH() == null || this.par == null || TextUtils.isEmpty(this.ZAy)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiYs = this.TH.cMH().ys();
        String strCA = hfiYs != null ? hfiYs.cA() : "";
        if (TextUtils.isEmpty(strCA)) {
            return null;
        }
        String strJ = e.j(new StringBuilder(), this.ZAy, "static/lotties/", strCA, ".json");
        com.bytedance.sdk.component.adexpress.HFI.cMH cmh = new com.bytedance.sdk.component.adexpress.HFI.cMH(this.par);
        cmh.setImageLottieTosPath(strJ);
        cmh.CjQ();
        return cmh;
    }
}
