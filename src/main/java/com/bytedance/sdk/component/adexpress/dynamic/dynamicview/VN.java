package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class VN extends qQ implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    public VN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        int i7 = this.JEb;
        layoutParams.leftMargin = i7;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        if (i7 != 0) {
            ((TextView) this.GEA).setText(" | ".concat(String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_reward_full_skip_count_down"), Integer.valueOf(i7))));
        } else if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qQ, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (TextUtils.isEmpty(((TextView) this.GEA).getText())) {
            setMeasuredDimension(0, this.CjQ);
        }
    }
}
