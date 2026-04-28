package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes.dex */
public class YF extends HFI {
    public ed ZAy;

    public YF(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        return super.JEb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public ed ZAy(Bitmap bitmap) {
        ZAy zAy = new ZAy(bitmap, this.ZAy);
        this.ZAy = zAy;
        return zAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public GradientDrawable getDrawable() {
        ed edVar = new ed();
        this.ZAy = edVar;
        return edVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public GradientDrawable ZAy(GradientDrawable.Orientation orientation, int[] iArr) {
        ed edVar = new ed(orientation, iArr);
        this.ZAy = edVar;
        return edVar;
    }
}
