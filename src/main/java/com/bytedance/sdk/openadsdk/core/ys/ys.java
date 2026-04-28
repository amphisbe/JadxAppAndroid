package com.bytedance.sdk.openadsdk.core.ys;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class ys extends LinearLayout {
    public ys(Context context) {
        super(context);
        init();
    }

    private void init() {
        setLayoutDirection(3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i7) {
        super.setGravity(JEb.ZAy(i7));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(JEb.ZAy(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i7, int i9, int i10, int i11) {
        super.setPaddingRelative(i7, i9, i10, i11);
    }

    public ys(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ys(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
