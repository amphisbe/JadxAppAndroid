package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class hjQ extends HFI {
    public hjQ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        View view = new View(context);
        this.GEA = view;
        addView(view, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        this.GEA.setBackgroundColor(this.QgL.Ztl());
        return true;
    }
}
