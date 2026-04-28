package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements qQ {
    private com.bytedance.sdk.component.adexpress.HFI.bzE ZAy;

    public QgL(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.bzE(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 180.0f));
        layoutParams.gravity = 17;
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setGuideText(qQVar.Al());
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
