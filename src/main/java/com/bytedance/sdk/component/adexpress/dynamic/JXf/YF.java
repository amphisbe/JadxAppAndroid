package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class YF implements qQ<com.bytedance.sdk.component.adexpress.HFI.par> {
    private final com.bytedance.sdk.component.adexpress.HFI.par ZAy;

    public YF(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        com.bytedance.sdk.component.adexpress.HFI.par parVar = new com.bytedance.sdk.component.adexpress.HFI.par(context);
        this.ZAy = parVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, qQVar.yZ() > 0 ? qQVar.yZ() : com.bytedance.sdk.component.adexpress.pc.ed() ? 0 : 120);
        parVar.setLayoutParams(layoutParams);
        parVar.setClipChildren(false);
        parVar.setText(qQVar.Al());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        com.bytedance.sdk.component.adexpress.HFI.par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ZAy();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        com.bytedance.sdk.component.adexpress.HFI.par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ed();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.HFI.par JXf() {
        return this.ZAy;
    }
}
