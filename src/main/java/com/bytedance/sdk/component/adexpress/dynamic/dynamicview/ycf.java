package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ycf extends HFI {
    private int ZAy;

    public ycf(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.ZAy = 0;
        com.bytedance.sdk.component.adexpress.HFI.ycf ycfVar = new com.bytedance.sdk.component.adexpress.HFI.ycf(context, null);
        this.GEA = ycfVar;
        ycfVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.GEA, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        layoutParams.topMargin = this.cMH;
        int i7 = this.JEb + this.ZAy;
        layoutParams.leftMargin = i7;
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        DynamicRootView dynamicRootView;
        super.JEb();
        double dTH = this.QgL.TH();
        if (com.bytedance.sdk.component.adexpress.pc.ed() && (dTH < 0.0d || dTH > 5.0d || ((dynamicRootView = this.bzE) != null && dynamicRootView.getRenderRequest() != null && this.bzE.getRenderRequest().cMH() != 4))) {
            this.GEA.setVisibility(8);
            return true;
        }
        double d9 = (dTH < 0.0d || dTH > 5.0d) ? 5.0d : dTH;
        this.GEA.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.HFI.ycf) this.GEA).ZAy(d9, this.QgL.qQ(), (int) this.QgL.ys(), ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ed())) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ZAy())) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ys())));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iZAy = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc()) + this.QgL.JXf()) + (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ys()) * 5.0f));
        if (this.qQ > iZAy && 4 == this.QgL.CjQ()) {
            this.ZAy = (this.qQ - iZAy) / 2;
        }
        this.qQ = iZAy;
        return new FrameLayout.LayoutParams(this.qQ, this.CjQ);
    }
}
