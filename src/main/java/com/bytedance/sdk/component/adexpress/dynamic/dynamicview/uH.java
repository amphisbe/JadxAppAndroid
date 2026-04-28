package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class uH extends HFI implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    private int VN;
    int ZAy;
    boolean ed;
    private boolean lw;
    private int nZD;

    public uH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.nZD = 0;
        setTag(Integer.valueOf(getClickArea()));
        ZAy();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().Vgq()) {
            return;
        }
        View view = this.GEA;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void ZAy() {
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar = this.TH.par();
        if (listPar == null || listPar.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> it = listPar.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.cMH().ed())) {
                int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, next.CjQ() + (com.bytedance.sdk.component.adexpress.pc.ed() ? next.TH() : 0));
                this.VN = iZAy;
                this.ZAy = this.qQ - iZAy;
            }
        }
        this.nZD = this.qQ - this.ZAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.ed) {
            layoutParams.leftMargin = this.JEb;
        } else {
            layoutParams.leftMargin = this.JEb + this.nZD;
        }
        if (this.lw && this.QgL != null) {
            layoutParams.leftMargin = ((this.JEb + this.nZD) - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.JXf()))) - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc()));
        }
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            layoutParams.topMargin = this.cMH - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ed()));
        } else {
            layoutParams.topMargin = this.cMH;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        if (com.bytedance.sdk.component.adexpress.pc.HFI.ed(this.bzE.getRenderRequest().pc())) {
            return true;
        }
        super.JEb();
        setPadding((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.JXf()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ed()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.ZAy()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (this.lw && this.QgL != null) {
            setMeasuredDimension(this.VN + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.JXf())) + ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc())), this.CjQ);
        } else if (this.ed) {
            setMeasuredDimension(this.qQ, this.CjQ);
        } else {
            setMeasuredDimension(this.ZAy, this.CjQ);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        if (z7 && this.lw != z7) {
            this.lw = z7;
            HFI();
            return;
        }
        if (z3 && this.ed != z3) {
            this.ed = z3;
            HFI();
        }
        this.ed = z3;
    }
}
