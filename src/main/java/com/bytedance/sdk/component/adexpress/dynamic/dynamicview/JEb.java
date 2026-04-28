package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends HFI {
    public JEb(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            this.GEA = new ImageView(context);
        } else {
            this.GEA = new com.bytedance.sdk.component.adexpress.HFI.JEb(context);
        }
        this.GEA.setTag(3);
        addView(this.GEA, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.GEA);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            Drawable drawableZAy = com.bytedance.sdk.component.adexpress.pc.JXf.ZAy(getContext(), this.QgL);
            if (drawableZAy != null) {
                this.GEA.setBackground(drawableZAy);
            }
            int iPc = com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_close_btn");
            if (iPc > 0) {
                ((ImageView) this.GEA).setImageResource(iPc);
            }
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.uLe());
        View view = this.GEA;
        if (view instanceof com.bytedance.sdk.component.adexpress.HFI.JEb) {
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) view).setRadius((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.GEA()));
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) this.GEA).setStrokeWidth(iZAy);
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) this.GEA).setStrokeColor(this.QgL.NJ());
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) this.GEA).setBgColor(this.QgL.Ztl());
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) this.GEA).setDislikeColor(this.QgL.qQ());
            ((com.bytedance.sdk.component.adexpress.HFI.JEb) this.GEA).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, 1.0f));
        }
        return true;
    }
}
