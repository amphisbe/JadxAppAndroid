package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements qQ {
    private com.bytedance.sdk.component.adexpress.HFI.ed ZAy;

    public ZAy(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        double dKa = qQVar.Ka();
        dKa = dKa == 0.0d ? 1.0d : dKa;
        double dNEt = qQVar.nEt();
        double d9 = dNEt != 0.0d ? dNEt : 1.0d;
        int dynamicWidth = (int) (((double) ysVar.getDynamicWidth()) * 0.32d * dKa);
        int dynamicWidth2 = (int) (((double) ysVar.getDynamicWidth()) * 0.32d * d9);
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.ed(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, qQVar.mtK() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, qQVar.zEM() - 3);
        this.ZAy.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public ViewGroup JXf() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.ed();
    }
}
