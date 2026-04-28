package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends HFI {
    public cMH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            ImageView imageView = new ImageView(context);
            this.GEA = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.qQ = this.CjQ;
        } else {
            this.GEA = new TextView(context);
        }
        this.GEA.setTag(3);
        addView(this.GEA, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.GEA);
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().CjQ() && dynamicRootView.getRenderRequest().Vgq()) {
                return;
            }
            this.GEA.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            Drawable drawableZAy = com.bytedance.sdk.component.adexpress.pc.JXf.ZAy(getContext(), this.QgL);
            if (drawableZAy != null) {
                ((ImageView) this.GEA).setBackground(drawableZAy);
            }
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iPc = com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_reward_full_feedback");
            if (iPc > 0) {
                ((ImageView) this.GEA).setImageResource(iPc);
            }
        }
        return true;
    }
}
