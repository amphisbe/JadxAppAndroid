package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.lw;

/* JADX INFO: loaded from: classes.dex */
public class pc extends uLe<com.bytedance.sdk.component.adexpress.HFI.qQ> {
    public pc(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        super(context, ysVar, qQVar);
        ZAy(qQVar);
    }

    private void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.qQ(this.ed);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, qQVar.yZ());
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setSlideText(this.f18200pc.Al());
        lw lwVar = this.ZAy;
        if (lwVar instanceof com.bytedance.sdk.component.adexpress.HFI.qQ) {
            ((com.bytedance.sdk.component.adexpress.HFI.qQ) lwVar).setButtonText(this.f18200pc.cMH());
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
