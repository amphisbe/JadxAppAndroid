package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class nZD extends qQ implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    private int VN;
    private int[] ZAy;
    private int ed;

    public nZD(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qQ, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        ((TextView) this.GEA).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        String strZAy = com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_reward_screen_skip_tx");
        if (i7 == 0) {
            this.GEA.setVisibility(0);
            ((TextView) this.GEA).setText("| ".concat(String.valueOf(strZAy)));
            this.GEA.measure(-2, -2);
            this.ZAy = new int[]{this.GEA.getMeasuredWidth() + 1, this.GEA.getMeasuredHeight()};
            View view = this.GEA;
            int[] iArr = this.ZAy;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.GEA).setGravity(17);
            ((TextView) this.GEA).setIncludeFontPadding(false);
            ZAy();
            this.GEA.setPadding(this.QgL.JXf(), this.ed, this.QgL.pc(), this.VN);
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (TextUtils.isEmpty(((TextView) this.GEA).getText())) {
            setMeasuredDimension(0, this.CjQ);
        } else {
            setMeasuredDimension(this.qQ, this.CjQ);
        }
    }

    private void ZAy() {
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ys());
        this.ed = ((this.CjQ - iZAy) / 2) - this.QgL.ZAy();
        this.VN = 0;
    }
}
