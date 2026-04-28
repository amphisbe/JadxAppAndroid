package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class lw extends HFI implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    private int VN;
    private int ZAy;
    private int ed;

    public lw(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i7 = this.JEb;
        layoutParams.leftMargin = i7;
        layoutParams.topMargin = this.cMH;
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.JXf()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ed()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ZAy()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        this.VN = i7;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (this.VN == 0) {
            setMeasuredDimension(this.ed, this.CjQ);
        } else {
            setMeasuredDimension(this.ZAy, this.CjQ);
        }
    }

    private void ZAy() {
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar = this.TH.par();
        if (listPar == null || listPar.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ : listPar) {
            if (cjQ.cMH().ZAy() == 21) {
                this.ZAy = (int) (this.qQ - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, cjQ.CjQ()));
            }
            if (cjQ.cMH().ZAy() == 20) {
                this.ed = (int) (this.qQ - com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, cjQ.CjQ()));
            }
        }
    }
}
