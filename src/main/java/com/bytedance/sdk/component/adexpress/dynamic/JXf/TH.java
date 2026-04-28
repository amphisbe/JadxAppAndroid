package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class TH implements qQ {
    private com.bytedance.sdk.component.adexpress.HFI.GEA ZAy;

    public TH(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.GEA(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ysVar.getDynamicHeight(), ysVar.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.ZAy.setLayoutParams(layoutParams);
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
    public com.bytedance.sdk.component.adexpress.HFI.GEA JXf() {
        return this.ZAy;
    }
}
