package com.bytedance.sdk.openadsdk.core.ys;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends FrameLayout {
    public JXf(Context context) {
        super(context);
        init();
    }

    private void init() {
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(JEb.ZAy(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i7, int i9, int i10, int i11) {
        super.setPaddingRelative(i7, i9, i10, i11);
    }

    public JXf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public JXf(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
