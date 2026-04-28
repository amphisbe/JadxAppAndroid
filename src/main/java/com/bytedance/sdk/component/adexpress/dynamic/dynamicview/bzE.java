package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends HFI {
    public bzE(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        ImageView imageView = new ImageView(context);
        this.GEA = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            this.CjQ = Math.max(dynamicRootView.getLogoUnionHeight(), this.CjQ);
        }
        addView(this.GEA, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = this.bzE;
        if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || TextUtils.isEmpty(this.bzE.getRenderRequest().uH())) {
            setVisibility(8);
        } else {
            String strUH = this.bzE.getRenderRequest().uH();
            if (strUH.equals("logo")) {
                ((ImageView) this.GEA).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_ad_logo"));
            } else {
                com.bytedance.sdk.component.ys.cMH cmhYs = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ys().ZAy(strUH).ZAy(this.qQ).ed(this.CjQ).pc(this.qQ).ys(this.CjQ);
                String strBzE = this.bzE.getRenderRequest().bzE();
                if (!TextUtils.isEmpty(strBzE)) {
                    cmhYs.ed(strBzE);
                }
                cmhYs.ZAy((ImageView) this.GEA);
            }
        }
        ((ImageView) this.GEA).setColorFilter(this.QgL.qQ(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
