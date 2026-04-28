package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class bzE implements qQ<com.bytedance.sdk.component.adexpress.HFI.NJ> {
    private com.bytedance.sdk.component.adexpress.HFI.NJ ZAy;

    public bzE(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.NJ(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 20.0f);
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setGuideText(qQVar.Al());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.ed();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.HFI.NJ JXf() {
        return this.ZAy;
    }
}
