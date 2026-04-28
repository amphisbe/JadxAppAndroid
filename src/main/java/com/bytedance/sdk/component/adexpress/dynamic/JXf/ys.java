package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.lw;

/* JADX INFO: loaded from: classes.dex */
public class ys extends uLe<com.bytedance.sdk.component.adexpress.HFI.qQ> {
    public ys(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        super(context, ysVar, qQVar);
        ZAy(qQVar);
    }

    private void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.CjQ(this.ed);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.ZAy.setLayoutParams(layoutParams);
        lw lwVar = this.ZAy;
        if (lwVar instanceof com.bytedance.sdk.component.adexpress.HFI.CjQ) {
            ((com.bytedance.sdk.component.adexpress.HFI.CjQ) lwVar).setButtonText(this.f18200pc.Al());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.uLe, com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.ed();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.uLe
    public void pc() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.uLe, com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }
}
