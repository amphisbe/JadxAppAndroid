package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class uLe extends HFI {
    private TextView VN;
    private TextView ZAy;
    private TextView ed;
    private LinearLayout hjQ;
    private TextView lw;
    private TextView nZD;

    public uLe(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.ZAy = new TextView(this.par);
        this.ed = new TextView(this.par);
        this.VN = new TextView(this.par);
        this.hjQ = new LinearLayout(this.par);
        this.nZD = new TextView(this.par);
        this.lw = new TextView(this.par);
        this.ZAy.setTag(9);
        this.ed.setTag(10);
        this.VN.setTag(12);
        this.hjQ.addView(this.VN);
        this.hjQ.addView(this.lw);
        this.hjQ.addView(this.ed);
        this.hjQ.addView(this.nZD);
        this.hjQ.addView(this.ZAy);
        addView(this.hjQ, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        this.VN.setText("Function");
        this.ed.setText("Permission list");
        this.nZD.setText(" | ");
        this.lw.setText(" | ");
        this.ZAy.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar = this.QgL;
        if (qQVar != null) {
            this.VN.setTextColor(qQVar.qQ());
            this.VN.setTextSize(this.QgL.ys());
            this.ed.setTextColor(this.QgL.qQ());
            this.ed.setTextSize(this.QgL.ys());
            this.nZD.setTextColor(this.QgL.qQ());
            this.lw.setTextColor(this.QgL.qQ());
            this.ZAy.setTextColor(this.QgL.qQ());
            this.ZAy.setTextSize(this.QgL.ys());
            return false;
        }
        this.VN.setTextColor(-1);
        this.VN.setTextSize(12.0f);
        this.ed.setTextColor(-1);
        this.ed.setTextSize(12.0f);
        this.nZD.setTextColor(-1);
        this.lw.setTextColor(-1);
        this.ZAy.setTextColor(-1);
        this.ZAy.setTextSize(12.0f);
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.qQ, this.CjQ);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public boolean pc() {
        this.ZAy.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.ZAy.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.ed.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.ed.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.VN.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.VN.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }
}
