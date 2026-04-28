package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends HFI {
    public qQ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.ZAy zAy = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.ZAy(context);
        this.GEA = zAy;
        zAy.setTag(Integer.valueOf(getClickArea()));
        addView(this.GEA, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (TextUtils.equals("download-progress-button", this.TH.cMH().ed()) && TextUtils.isEmpty(this.QgL.cMH())) {
            this.GEA.setVisibility(4);
            return true;
        }
        this.GEA.setTextAlignment(this.QgL.CjQ());
        ((TextView) this.GEA).setText(this.QgL.cMH());
        ((TextView) this.GEA).setTextColor(this.QgL.qQ());
        ((TextView) this.GEA).setTextSize(this.QgL.ys());
        ((TextView) this.GEA).setGravity(17);
        ((TextView) this.GEA).setIncludeFontPadding(false);
        if ("fillButton".equals(this.TH.cMH().ed())) {
            this.GEA.setPadding(0, 0, 0, 0);
        } else {
            this.GEA.setPadding(this.QgL.JXf(), this.QgL.ed(), this.QgL.pc(), this.QgL.ZAy());
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (!com.bytedance.sdk.component.adexpress.pc.ed() || !"fillButton".equals(this.TH.cMH().ed())) {
            return super.getWidgetLayoutParams();
        }
        ((TextView) this.GEA).setEllipsize(TextUtils.TruncateAt.END);
        ((TextView) this.GEA).setMaxLines(1);
        FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
        widgetLayoutParams.width -= this.QgL.YF() * 2;
        widgetLayoutParams.height -= this.QgL.YF() * 2;
        widgetLayoutParams.topMargin = this.QgL.YF() + widgetLayoutParams.topMargin;
        int iYF = this.QgL.YF() + widgetLayoutParams.leftMargin;
        widgetLayoutParams.leftMargin = iYF;
        widgetLayoutParams.setMarginStart(iYF);
        widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
        return widgetLayoutParams;
    }
}
